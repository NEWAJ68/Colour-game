package com.example.viewmodel

import android.app.Application
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEffectsManager
import com.example.data.catalog.ColoringCatalog
import com.example.data.local.AppDatabase
import com.example.data.local.ArtworkRepository
import com.example.data.local.SavedArtworkEntity
import com.example.data.local.SettingsRepository
import com.example.data.local.UserSettings
import com.example.engine.ArtworkRenderer
import com.example.engine.CompletionReport
import com.example.engine.PreparedColoringPage
import com.example.model.ColoringCategory
import com.example.model.ColoringPage
import com.example.model.ColoringStroke
import com.example.model.PencilColor
import com.example.model.PencilPalette
import com.example.model.StrokePoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed interface AppScreen {
    data object Home : AppScreen
    data object Categories : AppScreen
    data class CategoryPages(val category: ColoringCategory) : AppScreen
    data object Coloring : AppScreen
    data object Gallery : AppScreen
    data object Rewards : AppScreen
    data object Parents : AppScreen
}

enum class BrushSize(val label: String, val normalizedWidth: Float) {
    SMALL("S", 38f),
    MEDIUM("M", 62f),
    LARGE("L", 90f),
    JUMBO("XL", 122f)
}

data class ColoringUiState(
    val page: ColoringPage = ColoringCatalog.defaultStarterPage(),
    val preparedPage: PreparedColoringPage = PreparedColoringPage(ColoringCatalog.defaultStarterPage()),
    val selectedPencil: PencilColor = PencilPalette.byId("red"),
    val isEraserActive: Boolean = false,
    val brushSize: BrushSize = BrushSize.MEDIUM,
    val strokes: List<ColoringStroke> = emptyList(),
    val redoStack: List<ColoringStroke> = emptyList(),
    val activeStroke: ColoringStroke? = null,
    val activePointerNorm: StrokePoint? = null,
    val isActivelyColoring: Boolean = false,
    val showAllPencils: Boolean = false,
    val completionReport: CompletionReport = PreparedColoringPage(ColoringCatalog.defaultStarterPage()).evaluateCoverage(emptyList()),
    val hasCelebratedCurrentPage: Boolean = false,
    val showColorCompleteShowcase: Boolean = false,
    val showCelebrationOverlay: Boolean = false,
    val positiveMessage: String = "Tap a pencil and color with your finger!",
    val showClearConfirmDialog: Boolean = false
) {
    val suggestedRegion get() = completionReport.nextSuggestedRegion
    val suggestedPencil: PencilColor? get() = suggestedRegion?.let { PencilPalette.byId(it.suggestedColorId) }

    /**
     * Exact pencils needed for this picture (e.g., Apple -> Red, Green, Brown),
     * preserving the natural part order with no duplicates.
     */
    val requiredPencils: List<PencilColor>
        get() = page.regions
            .map { it.suggestedColorId }
            .distinct()
            .map { PencilPalette.byId(it) }

    /**
     * Maps each required pencil ID to the friendly part label (e.g., "red" -> "Apple", "green" -> "Leaf").
     */
    val pencilPartHints: Map<String, String>
        get() = page.regions
            .groupBy { it.suggestedColorId }
            .mapValues { (_, regs) -> regs.first().name }

    val displayedPencils: List<PencilColor>
        get() = if (showAllPencils) PencilPalette.pencils else requiredPencils

    val suggestionPrompt: String
        get() {
            val region = suggestedRegion
            val pencil = suggestedPencil
            return if (region != null && pencil != null) {
                "Choose ${pencil.name} Color for ${region.name}!"
            } else {
                "COLOR COMPLETE! WOW!"
            }
        }
}

class MagicPencilViewModel(application: Application) : AndroidViewModel(application) {

    private val appContext = application.applicationContext
    private val artworkRepo = ArtworkRepository(AppDatabase.getInstance(appContext).artworkDao())
    private val settingsRepo = SettingsRepository(appContext)
    val soundManager = SoundEffectsManager()

    private val _backStack = MutableStateFlow<List<AppScreen>>(listOf(AppScreen.Home))
    val backStack: StateFlow<List<AppScreen>> = _backStack.asStateFlow()

    val savedArtworks: StateFlow<List<SavedArtworkEntity>> = artworkRepo.allArtworks.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val settings: StateFlow<UserSettings> = settingsRepo.settingsFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserSettings()
    )

    private val _coloringState = MutableStateFlow(ColoringUiState())
    val coloringState: StateFlow<ColoringUiState> = _coloringState.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    private var completionDelayJob: Job? = null

    private val positiveCompliments = listOf(
        "Great Job!",
        "Excellent Coloring!",
        "You Are a Little Artist!",
        "Super Star Colors!",
        "Wonderful Work!",
        "Amazing Creativity!"
    )

    init {
        viewModelScope.launch {
            settingsRepo.settingsFlow.collect { userSettings ->
                soundManager.soundEnabled = userSettings.soundEnabled
            }
        }
    }

    fun navigateTo(screen: AppScreen) {
        _backStack.update { stack ->
            if (stack.lastOrNull() == screen) stack else stack + screen
        }
    }

    fun navigateHome() {
        cancelCompletionShowcase()
        _backStack.value = listOf(AppScreen.Home)
    }

    fun navigateBack(): Boolean {
        val current = _backStack.value
        return if (current.size > 1) {
            if (current.lastOrNull() == AppScreen.Coloring) {
                cancelCompletionShowcase()
            }
            _backStack.value = current.dropLast(1)
            true
        } else {
            false
        }
    }

    private fun cancelCompletionShowcase() {
        completionDelayJob?.cancel()
        completionDelayJob = null
        _coloringState.update { it.copy(showColorCompleteShowcase = false) }
    }

    fun startQuickColoring() {
        openPage(ColoringCatalog.defaultStarterPage())
    }

    fun openPage(page: ColoringPage, savedEntity: SavedArtworkEntity? = null) {
        completionDelayJob?.cancel()
        completionDelayJob = null
        viewModelScope.launch {
            val existing = savedEntity ?: withContext(Dispatchers.IO) {
                artworkRepo.getByPageId(page.id)
            }
            val prepared = withContext(Dispatchers.Default) { PreparedColoringPage(page) }
            val loadedStrokes = existing?.let { ArtworkRenderer.deserializeStrokes(it.strokesSerialized) }.orEmpty()
            val report = withContext(Dispatchers.Default) { prepared.evaluateCoverage(loadedStrokes) }
            val initialPencil = report.nextSuggestedRegion?.let { PencilPalette.byId(it.suggestedColorId) }
                ?: PencilPalette.byId("red")
            val defaultBrush = if (settings.value.jumboBrushDefault) BrushSize.JUMBO else BrushSize.LARGE

            _coloringState.value = ColoringUiState(
                page = page,
                preparedPage = prepared,
                selectedPencil = initialPencil,
                isEraserActive = false,
                brushSize = defaultBrush,
                strokes = loadedStrokes,
                redoStack = emptyList(),
                activeStroke = null,
                activePointerNorm = null,
                isActivelyColoring = false,
                showAllPencils = false,
                completionReport = report,
                hasCelebratedCurrentPage = report.isFullyCompleted,
                showColorCompleteShowcase = false,
                showCelebrationOverlay = false,
                positiveMessage = if (loadedStrokes.isEmpty()) {
                    "Choose ${initialPencil.name} Color for ${report.nextSuggestedRegion?.name ?: page.title}!"
                } else {
                    "Welcome back, little artist!"
                }
            )
            navigateTo(AppScreen.Coloring)
        }
    }

    fun openNextPicture() {
        completionDelayJob?.cancel()
        completionDelayJob = null
        val next = ColoringCatalog.getNextPage(_coloringState.value.page.id)
        _coloringState.update { it.copy(showColorCompleteShowcase = false, showCelebrationOverlay = false) }
        openPage(next)
    }

    fun selectPencil(pencil: PencilColor) {
        soundManager.playPencilSelectPop()
        _coloringState.update { state ->
            val suggested = state.suggestedPencil
            val msg = when {
                suggested != null && pencil.id == suggested.id ->
                    "Yay! ${pencil.name} is perfect for ${state.suggestedRegion?.name}!"
                suggested != null ->
                    "Fun choice! Color freely with ${pencil.name}, or try ${suggested.name}!"
                else -> "Coloring with ${pencil.name}!"
            }
            state.copy(
                selectedPencil = pencil,
                isEraserActive = false,
                positiveMessage = msg
            )
        }
    }

    fun toggleEraser() {
        soundManager.playPencilSelectPop()
        _coloringState.update { state ->
            val next = !state.isEraserActive
            state.copy(
                isEraserActive = next,
                positiveMessage = if (next) "Eraser ready! Rub inside a shape to erase." else "Back to ${state.selectedPencil.name} pencil!"
            )
        }
    }

    fun toggleShowAllPencils() {
        soundManager.playPencilSelectPop()
        _coloringState.update { it.copy(showAllPencils = !it.showAllPencils) }
    }

    fun selectBrushSize(size: BrushSize) {
        soundManager.playPencilSelectPop()
        _coloringState.update { it.copy(brushSize = size) }
    }

    fun onStrokeStart(normX: Float, normY: Float) {
        val state = _coloringState.value
        val pointer = StrokePoint(normX, normY)
        val hitRegion = state.preparedPage.hitTestRegion(normX, normY)
        if (hitRegion == null) {
            _coloringState.update { it.copy(activePointerNorm = pointer, isActivelyColoring = false) }
            return
        }

        // Strict color-match rule: only the region's assigned natural color can paint this part
        // (Eraser works on any part; when Smart Suggestions is disabled in Parent Settings, free coloring is allowed)
        if (!state.isEraserActive &&
            settings.value.smartSuggestionsEnabled &&
            state.selectedPencil.id != hitRegion.suggestedColorId
        ) {
            val rightPencil = PencilPalette.byId(hitRegion.suggestedColorId)
            _coloringState.update {
                it.copy(
                    activeStroke = null,
                    activePointerNorm = pointer,
                    isActivelyColoring = false,
                    positiveMessage = "Pick ${rightPencil.name} pencil for ${hitRegion.name}!"
                )
            }
            return
        }

        val stroke = ColoringStroke(
            regionId = hitRegion.id,
            colorArgb = state.selectedPencil.color.toArgb(),
            isEraser = state.isEraserActive,
            brushWidthNormalized = state.brushSize.normalizedWidth,
            points = listOf(pointer)
        )
        // Only play sound once the pencil actually starts moving across the paper
        _coloringState.update {
            it.copy(
                activeStroke = stroke,
                activePointerNorm = pointer,
                isActivelyColoring = true
            )
        }
    }

    fun onStrokeMove(normX: Float, normY: Float) {
        val pointer = StrokePoint(normX, normY)
        val state = _coloringState.value
        val active = state.activeStroke

        // If finger slid from outside into a matching region while dragging, seamlessly start coloring!
        if (active == null) {
            val hitRegion = state.preparedPage.hitTestRegion(normX, normY)
            if (hitRegion != null && (state.isEraserActive || !settings.value.smartSuggestionsEnabled || state.selectedPencil.id == hitRegion.suggestedColorId)) {
                val started = ColoringStroke(
                    regionId = hitRegion.id,
                    colorArgb = state.selectedPencil.color.toArgb(),
                    isEraser = state.isEraserActive,
                    brushWidthNormalized = state.brushSize.normalizedWidth,
                    points = listOf(pointer)
                )
                soundManager.onPencilMoved(10f)
                _coloringState.update {
                    it.copy(
                        activeStroke = started,
                        activePointerNorm = pointer,
                        isActivelyColoring = true
                    )
                }
            } else {
                soundManager.stopScribbleSound()
                _coloringState.update { it.copy(activePointerNorm = pointer, isActivelyColoring = false) }
            }
            return
        }

        val last = active.points.lastOrNull()
        val dist = if (last != null) {
            val dx = normX - last.x
            val dy = normY - last.y
            kotlin.math.hypot(dx.toDouble(), dy.toDouble()).toFloat()
        } else 0f

        if (dist < 2.0f) {
            _coloringState.update { it.copy(activePointerNorm = pointer) }
            return
        }

        // Sound responds dynamically to how fast the child moves the pencil!
        soundManager.onPencilMoved(dist)
        _coloringState.update { current ->
            val currActive = current.activeStroke ?: return@update current.copy(activePointerNorm = pointer)
            current.copy(
                activeStroke = currActive.copy(points = currActive.points + pointer),
                activePointerNorm = pointer,
                isActivelyColoring = true
            )
        }
    }

    fun onStrokeEnd() {
        soundManager.stopScribbleSound()
        val current = _coloringState.value
        val finished = current.activeStroke
        if (finished == null) {
            _coloringState.update { it.copy(activePointerNorm = null, isActivelyColoring = false) }
            return
        }
        val updatedStrokes = current.strokes + finished
        val prevCompletedIds = current.completionReport.completedRegionIds
        val report = current.preparedPage.evaluateCoverage(updatedStrokes)

        val newlyCompletedRegions = report.completedRegionIds - prevCompletedIds
        val triggerCelebration = report.isFullyCompleted && !current.hasCelebratedCurrentPage

        val nextMsg = when {
            triggerCelebration -> "COLOR COMPLETE! WOW! BEAUTIFUL COLORING!"
            newlyCompletedRegions.isNotEmpty() -> {
                val nextReg = report.nextSuggestedRegion
                if (nextReg != null) {
                    val nextColor = PencilPalette.byId(nextReg.suggestedColorId)
                    "${positiveCompliments.random()} Now pick ${nextColor.name} for ${nextReg.name}!"
                } else {
                    positiveCompliments.random()
                }
            }
            else -> current.positiveMessage
        }

        // Strict audio rule: play completion celebration ONLY once upon 100% completion.
        if (triggerCelebration) {
            soundManager.playCompletionCelebration()
        } else if (newlyCompletedRegions.isNotEmpty()) {
            soundManager.playRegionSparkle()
        }

        _coloringState.value = current.copy(
            strokes = updatedStrokes,
            redoStack = emptyList(),
            activeStroke = null,
            activePointerNorm = null,
            isActivelyColoring = false,
            completionReport = report,
            hasCelebratedCurrentPage = current.hasCelebratedCurrentPage || triggerCelebration,
            showColorCompleteShowcase = current.showColorCompleteShowcase || triggerCelebration,
            showCelebrationOverlay = current.showCelebrationOverlay,
            positiveMessage = nextMsg
        )

        if (triggerCelebration) {
            saveCurrentArtwork(showFeedback = false)
            // Showcase the completed artwork + "COLOR COMPLETE!" banner for 3.2 seconds before the full modal card
            val completedPageId = current.page.id
            completionDelayJob?.cancel()
            completionDelayJob = viewModelScope.launch {
                delay(3200L)
                _coloringState.update { latest ->
                    if (latest.page.id == completedPageId &&
                        latest.showColorCompleteShowcase &&
                        latest.completionReport.isFullyCompleted
                    ) {
                        latest.copy(
                            showColorCompleteShowcase = false,
                            showCelebrationOverlay = true
                        )
                    } else {
                        latest
                    }
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        completionDelayJob?.cancel()
        soundManager.release()
    }

    fun undo() {
        val current = _coloringState.value
        if (current.strokes.isEmpty()) return
        completionDelayJob?.cancel()
        completionDelayJob = null
        soundManager.playPencilSelectPop()
        val popped = current.strokes.last()
        val remaining = current.strokes.dropLast(1)
        val report = current.preparedPage.evaluateCoverage(remaining)
        _coloringState.value = current.copy(
            strokes = remaining,
            redoStack = current.redoStack + popped,
            completionReport = report,
            showColorCompleteShowcase = false,
            showCelebrationOverlay = false
        )
    }

    fun redo() {
        val current = _coloringState.value
        if (current.redoStack.isEmpty()) return
        soundManager.playPencilSelectPop()
        val restored = current.redoStack.last()
        val updated = current.strokes + restored
        val report = current.preparedPage.evaluateCoverage(updated)
        _coloringState.value = current.copy(
            strokes = updated,
            redoStack = current.redoStack.dropLast(1),
            completionReport = report
        )
    }

    fun requestClearConfirmation() {
        _coloringState.update { it.copy(showClearConfirmDialog = true) }
    }

    fun dismissClearConfirmation() {
        _coloringState.update { it.copy(showClearConfirmDialog = false) }
    }

    fun confirmClearDrawing() {
        completionDelayJob?.cancel()
        completionDelayJob = null
        val current = _coloringState.value
        val report = current.preparedPage.evaluateCoverage(emptyList())
        _coloringState.value = current.copy(
            strokes = emptyList(),
            redoStack = emptyList(),
            activeStroke = null,
            completionReport = report,
            hasCelebratedCurrentPage = false,
            showColorCompleteShowcase = false,
            showCelebrationOverlay = false,
            showClearConfirmDialog = false,
            positiveMessage = "Fresh white page! Let's color!"
        )
    }

    fun dismissCelebrationOverlay() {
        completionDelayJob?.cancel()
        completionDelayJob = null
        _coloringState.update { it.copy(showColorCompleteShowcase = false, showCelebrationOverlay = false) }
    }

    fun saveCurrentArtwork(showFeedback: Boolean = true) {
        val state = _coloringState.value
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val artworkId = "art_${state.page.id}"
                val bmp = ArtworkRenderer.renderToBitmap(
                    page = state.page,
                    strokes = state.strokes,
                    sizePx = 420,
                    highContrastOutlines = settings.value.highContrastOutlines
                )
                val thumbPath = ArtworkRenderer.saveInternalThumbnail(appContext, artworkId, bmp)
                bmp.recycle()
                val entity = SavedArtworkEntity(
                    id = artworkId,
                    pageId = state.page.id,
                    title = state.page.title,
                    categoryId = state.page.category.id,
                    strokesSerialized = ArtworkRenderer.serializeStrokes(state.strokes),
                    thumbnailPath = thumbPath,
                    isCompleted = state.completionReport.isFullyCompleted,
                    starsEarned = if (state.completionReport.isFullyCompleted) 3 else if (state.strokes.isNotEmpty()) 1 else 0,
                    updatedAt = System.currentTimeMillis()
                )
                artworkRepo.saveArtwork(entity)
            }
            if (showFeedback) {
                showStatus("Saved '${state.page.title}' to My Artwork Gallery!")
            }
        }
    }

    fun downloadArtworkPng(entity: SavedArtworkEntity) {
        viewModelScope.launch {
            val ok = withContext(Dispatchers.IO) {
                val page = ColoringCatalog.getById(entity.pageId)
                val strokes = ArtworkRenderer.deserializeStrokes(entity.strokesSerialized)
                val bmp = ArtworkRenderer.renderToBitmap(page, strokes, 1080, settings.value.highContrastOutlines)
                val exported = ArtworkRenderer.exportPngToGallery(appContext, page.title, bmp)
                bmp.recycle()
                exported
            }
            showStatus(if (ok) "Saved PNG to Pictures/MagicPencilWorld!" else "Could not export PNG.")
        }
    }

    fun shareArtwork(entity: SavedArtworkEntity) {
        viewModelScope.launch {
            val bmp = withContext(Dispatchers.IO) {
                val page = ColoringCatalog.getById(entity.pageId)
                val strokes = ArtworkRenderer.deserializeStrokes(entity.strokesSerialized)
                ArtworkRenderer.renderToBitmap(page, strokes, 1080, settings.value.highContrastOutlines)
            }
            ArtworkRenderer.shareArtworkPng(appContext, entity.title, bmp)
            bmp.recycle()
        }
    }

    fun deleteArtwork(entity: SavedArtworkEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            artworkRepo.deleteArtwork(entity.id)
            runCatching { java.io.File(entity.thumbnailPath).delete() }
        }
        showStatus("Removed '${entity.title}' from gallery.")
    }

    fun toggleSound() {
        val next = !settings.value.soundEnabled
        viewModelScope.launch {
            settingsRepo.setSoundEnabled(next)
            if (next) soundManager.playPencilSelectPop()
        }
    }

    fun setSmartSuggestions(enabled: Boolean) {
        viewModelScope.launch { settingsRepo.setSmartSuggestions(enabled) }
    }

    fun setHighContrastOutlines(enabled: Boolean) {
        viewModelScope.launch { settingsRepo.setHighContrastOutlines(enabled) }
    }

    fun setJumboBrushDefault(enabled: Boolean) {
        viewModelScope.launch { settingsRepo.setJumboBrushDefault(enabled) }
    }

    fun setReducedMotion(enabled: Boolean) {
        viewModelScope.launch { settingsRepo.setReducedMotion(enabled) }
    }

    fun claimDailyReward() {
        viewModelScope.launch {
            val claimed = settingsRepo.claimDailyReward()
            if (claimed) {
                soundManager.playDailyGiftChime()
                showStatus("Yay! You earned +5 Daily Bonus Stars!")
            } else {
                showStatus("You already opened today's star gift! Come back tomorrow!")
            }
        }
    }

    fun clearAllLocalData() {
        viewModelScope.launch(Dispatchers.IO) {
            artworkRepo.clearAll()
            settingsRepo.resetRewards()
            java.io.File(appContext.filesDir, "artworks").deleteRecursively()
        }
        showStatus("All saved artworks and progress cleared.")
    }

    fun clearStatusBanner() {
        _statusBanner.value = null
    }

    private fun showStatus(message: String) {
        _statusBanner.value = message
    }
}
