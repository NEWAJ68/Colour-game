package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Redo
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.UserSettings
import com.example.engine.PreparedColoringPage
import com.example.engine.ShapePathBuilder
import com.example.engine.buildSmoothAndroidPath
import com.example.model.ColoringStroke
import com.example.model.DetailSpec
import com.example.model.PencilColor
import com.example.ui.components.BottomPencilToolbar
import com.example.ui.components.CelebrationOverlay
import com.example.ui.components.ColorCompleteShowcaseOverlay
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.CoralPink
import com.example.ui.theme.DeepInk
import com.example.ui.theme.MintGreen
import com.example.ui.theme.RainbowBlue
import com.example.ui.theme.RainbowGreen
import com.example.ui.theme.RainbowOrange
import com.example.ui.theme.RainbowPurple
import com.example.ui.theme.RainbowRed
import com.example.ui.theme.RainbowYellow
import com.example.ui.theme.SunshineGold
import com.example.viewmodel.BrushSize
import com.example.viewmodel.ColoringUiState

/**
 * Primary Coloring Workspace Screen:
 * - LEFT: Vertical 3D Colored Pencil Toolbar (24 realistic pencils + selection + smart hand guide)
 * - CENTER: Large crisp white coloring canvas with enclosed thick black outlines & clipped finger drawing
 * - TOP: Kid-friendly tools (Undo, Redo, Eraser, Brush Size, Clear, Save, Sound) + Smart Suggestion Pill
 * - BOTTOM: Animated colorful banner "LET'S LEARN HOW TO COLOR!"
 */
@Composable
fun ColoringWorkspaceScreen(
    state: ColoringUiState,
    settings: UserSettings,
    onSelectPencil: (PencilColor) -> Unit,
    onToggleShowAllPencils: () -> Unit,
    onToggleEraser: () -> Unit,
    onSelectBrushSize: (BrushSize) -> Unit,
    onStrokeStart: (Float, Float) -> Unit,
    onStrokeMove: (Float, Float) -> Unit,
    onStrokeEnd: () -> Unit,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    onRequestClear: () -> Unit,
    onDismissClear: () -> Unit,
    onConfirmClear: () -> Unit,
    onSaveArtwork: () -> Unit,
    onToggleSound: () -> Unit,
    onNextPicture: () -> Unit,
    onDismissCelebration: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val bannerTransition = rememberInfiniteTransition(label = "banner_shimmer")
    val shimmerShift by bannerTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(3400, easing = LinearEasing), RepeatMode.Reverse),
        label = "shimmer_shift"
    )
    val hintPulse by bannerTransition.animateFloat(
        initialValue = 0.05f,
        targetValue = 0.16f,
        animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse),
        label = "region_hint_pulse"
    )
    val pencilWiggle by bannerTransition.animateFloat(
        initialValue = -4.5f,
        targetValue = 4.5f,
        animationSpec = infiniteRepeatable(tween(240, easing = LinearEasing), RepeatMode.Reverse),
        label = "pencil_scribble_wiggle"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF72EFDD), Color(0xFFFFF8E7), Color(0xFFFFE5EC))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            // 1. SLEEK COMPACT TOP BAR (Leaves maximum space for the sketch canvas!)
            WorkspaceTopBar(
                pageTitle = state.page.title,
                canUndo = state.strokes.isNotEmpty(),
                canRedo = state.redoStack.isNotEmpty(),
                isEraserActive = state.isEraserActive,
                brushSize = state.brushSize,
                soundEnabled = settings.soundEnabled,
                onBack = onBack,
                onUndo = onUndo,
                onRedo = onRedo,
                onToggleEraser = onToggleEraser,
                onSelectBrushSize = onSelectBrushSize,
                onRequestClear = onRequestClear,
                onSaveArtwork = onSaveArtwork,
                onToggleSound = onToggleSound
            )

            // 2. COMPACT SMART COLOR SUGGESTION PILL
            if (settings.smartSuggestionsEnabled) {
                SmartSuggestionBanner(
                    state = state,
                    onTapSuggestedColor = {
                        state.suggestedPencil?.let(onSelectPencil)
                    }
                )
            }

            // 3. MAXIMUM-SIZE FULL-WIDTH WHITE COLORING CANVAS
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = Color.White,
                shadowElevation = 8.dp,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 4.dp)
                    .border(3.dp, Color.White, RoundedCornerShape(22.dp))
            ) {
                ClippedColoringCanvas(
                    state = state,
                    highContrastOutlines = settings.highContrastOutlines,
                    showSuggestedHint = settings.smartSuggestionsEnabled,
                    hintPulseAlpha = if (settings.reducedMotion) 0.08f else hintPulse,
                    pencilWiggleDeg = if (settings.reducedMotion) 0f else pencilWiggle,
                    onStrokeStart = onStrokeStart,
                    onStrokeMove = onStrokeMove,
                    onStrokeEnd = onStrokeEnd,
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("coloring_canvas")
                )
            }

            // 4. BOTTOM 3D COLORED PENCIL TRAY (Upright pencils pointing toward canvas)
            BottomPencilToolbar(
                pencils = state.displayedPencils,
                pencilPartHints = state.pencilPartHints,
                showAllPencils = state.showAllPencils,
                selectedPencilId = state.selectedPencil.id,
                isEraserActive = state.isEraserActive,
                suggestedPencilId = state.suggestedPencil?.id,
                smartSuggestionsEnabled = settings.smartSuggestionsEnabled,
                reducedMotion = settings.reducedMotion,
                onSelectPencil = onSelectPencil,
                onToggleShowAllPencils = onToggleShowAllPencils
            )

            // 5. SLIM ANIMATED RAINBOW BANNER: "LET'S LEARN HOW TO COLOR!"
            AnimatedLearningBanner(
                shimmerProgress = if (settings.reducedMotion) 0.5f else shimmerShift,
                positiveMessage = state.positiveMessage
            )
        }

        // Clear Drawing Confirmation Dialog
        if (state.showClearConfirmDialog) {
            AlertDialog(
                onDismissRequest = onDismissClear,
                title = {
                    Text(
                        text = stringResource(R.string.clear_confirm_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = DeepInk
                    )
                },
                text = {
                    Text(
                        text = stringResource(R.string.clear_confirm_message),
                        style = MaterialTheme.typography.bodyLarge
                    )
                },
                confirmButton = {
                    Button(
                        onClick = onConfirmClear,
                        colors = ButtonDefaults.buttonColors(containerColor = CoralPink),
                        modifier = Modifier.testTag("confirm_clear_button")
                    ) {
                        Text(stringResource(R.string.clear_yes))
                    }
                },
                dismissButton = {
                    TextButton(onClick = onDismissClear) {
                        Text(stringResource(R.string.cancel))
                    }
                }
            )
        }

        // Stage 1: 3.2-second "COLOR COMPLETE!" Showcase keeping the finished artwork fully visible
        AnimatedVisibility(
            visible = state.showColorCompleteShowcase,
            enter = fadeIn(tween(260)) + scaleIn(initialScale = 0.9f, animationSpec = tween(320)),
            exit = fadeOut(tween(260))
        ) {
            ColorCompleteShowcaseOverlay(
                pictureTitle = state.page.title,
                reducedMotion = settings.reducedMotion
            )
        }

        // Stage 2: Full Completion Celebration Modal (appears after the 3.2s artwork showcase)
        AnimatedVisibility(
            visible = state.showCelebrationOverlay,
            enter = fadeIn(tween(300)) + scaleIn(initialScale = 0.92f, animationSpec = tween(320)),
            exit = fadeOut(tween(220))
        ) {
            CelebrationOverlay(
                pictureTitle = state.page.title,
                reducedMotion = settings.reducedMotion,
                onNextPicture = onNextPicture,
                onKeepLooking = onDismissCelebration
            )
        }
    }
}

@Composable
private fun WorkspaceTopBar(
    pageTitle: String,
    canUndo: Boolean,
    canRedo: Boolean,
    isEraserActive: Boolean,
    brushSize: BrushSize,
    soundEnabled: Boolean,
    onBack: () -> Unit,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    onToggleEraser: () -> Unit,
    onSelectBrushSize: (BrushSize) -> Unit,
    onRequestClear: () -> Unit,
    onSaveArtwork: () -> Unit,
    onToggleSound: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 2.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Row 1: Back + Title + Undo/Redo/Eraser/Clear/Save/Sound
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                ToolCircleButton(
                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDesc = "Back",
                    bgColor = Color.White,
                    tint = DeepInk,
                    onClick = onBack,
                    tag = "workspace_back_button"
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = pageTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepInk,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                ToolCircleButton(
                    icon = Icons.AutoMirrored.Rounded.Undo,
                    contentDesc = "Undo",
                    bgColor = if (canUndo) Color.White else Color.White.copy(alpha = 0.5f),
                    tint = if (canUndo) DeepInk else Color.LightGray,
                    enabled = canUndo,
                    onClick = onUndo,
                    tag = "undo_button"
                )
                ToolCircleButton(
                    icon = Icons.AutoMirrored.Rounded.Redo,
                    contentDesc = "Redo",
                    bgColor = if (canRedo) Color.White else Color.White.copy(alpha = 0.5f),
                    tint = if (canRedo) DeepInk else Color.LightGray,
                    enabled = canRedo,
                    onClick = onRedo,
                    tag = "redo_button"
                )
                ToolCircleButton(
                    icon = Icons.Rounded.CleaningServices,
                    contentDesc = "Eraser",
                    bgColor = if (isEraserActive) CoralPink else Color.White,
                    tint = if (isEraserActive) Color.White else CoralPink,
                    onClick = onToggleEraser,
                    tag = "eraser_button"
                )
                ToolCircleButton(
                    icon = Icons.Rounded.DeleteSweep,
                    contentDesc = "Clear Drawing",
                    bgColor = Color.White,
                    tint = RainbowOrange,
                    onClick = onRequestClear,
                    tag = "clear_button"
                )
                ToolCircleButton(
                    icon = Icons.Rounded.Save,
                    contentDesc = stringResource(R.string.save_artwork),
                    bgColor = MintGreen,
                    tint = Color.White,
                    onClick = onSaveArtwork,
                    tag = "save_artwork_button"
                )
                ToolCircleButton(
                    icon = if (soundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                    contentDesc = if (soundEnabled) stringResource(R.string.sound_on) else stringResource(R.string.sound_off),
                    bgColor = Color.White,
                    tint = if (soundEnabled) BerryPurple else Color.Gray,
                    onClick = onToggleSound,
                    tag = "workspace_sound_toggle"
                )
            }
        }

        // Row 2: Slim Pencil Tip Size Selector
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White.copy(alpha = 0.9f),
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Tip:",
                        style = MaterialTheme.typography.labelMedium,
                        color = DeepInk
                    )
                    BrushSize.entries.forEachIndexed { idx, sz ->
                        val active = sz == brushSize
                        val dotDp = (9 + idx * 4).dp
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(if (active) BerryPurple.copy(alpha = 0.16f) else Color.Transparent)
                                .border(
                                    width = if (active) 2.dp else 0.dp,
                                    color = if (active) BerryPurple else Color.Transparent,
                                    shape = CircleShape
                                )
                                .clickable { onSelectBrushSize(sz) }
                                .testTag("brush_size_${sz.name.lowercase()}"),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(dotDp)
                                    .clip(CircleShape)
                                    .background(if (active) BerryPurple else Color(0xFF6C757D))
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ToolCircleButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDesc: String,
    bgColor: Color,
    tint: Color,
    enabled: Boolean = true,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        shape = CircleShape,
        color = bgColor,
        shadowElevation = if (enabled) 4.dp else 0.dp
    ) {
        IconButton(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier
                .size(44.dp)
                .testTag(tag)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDesc,
                tint = tint,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
private fun SmartSuggestionBanner(
    state: ColoringUiState,
    onTapSuggestedColor: () -> Unit
) {
    val suggestedPencil = state.suggestedPencil
    val doneCount = state.completionReport.completedRegionIds.size
    val totalCount = state.page.regions.size

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.95f),
        shadowElevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .clickable(enabled = suggestedPencil != null, onClick = onTapSuggestedColor)
            .testTag("smart_suggestion_banner")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                if (suggestedPencil != null) {
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(suggestedPencil.color)
                            .border(2.dp, DeepInk, CircleShape)
                    )
                    Spacer(Modifier.width(8.dp))
                } else {
                    Icon(
                        imageVector = Icons.Rounded.AutoFixHigh,
                        contentDescription = null,
                        tint = SunshineGold,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                }
                Text(
                    text = state.suggestionPrompt,
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepInk,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(8.dp))

            Surface(
                shape = RoundedCornerShape(50),
                color = Color(0xFFFFF8E1)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = SunshineGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "$doneCount/$totalCount",
                        style = MaterialTheme.typography.labelMedium,
                        color = DeepInk
                    )
                }
            }
        }
    }
}

/**
 * Interactive region-clipped finger coloring canvas.
 * Paint strokes are strictly clipped to their enclosed black outline Path — never spilling outside!
 */
@Composable
private fun ClippedColoringCanvas(
    state: ColoringUiState,
    highContrastOutlines: Boolean,
    showSuggestedHint: Boolean,
    hintPulseAlpha: Float,
    pencilWiggleDeg: Float,
    onStrokeStart: (Float, Float) -> Unit,
    onStrokeMove: (Float, Float) -> Unit,
    onStrokeEnd: () -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.background(Color.White)) {
        val page = state.page
        val allStrokes = remember(state.strokes, state.activeStroke) {
            if (state.activeStroke != null) state.strokes + state.activeStroke else state.strokes
        }
        val strokesByRegion = remember(allStrokes) { allStrokes.groupBy { it.regionId } }

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(page.id) {
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        // Scale illustration generously (1.14x zoom inside 1000x1000) so the sketch fills maximum canvas area!
                        val side = minOf(size.width.toFloat(), size.height.toFloat()) * 1.14f
                        val ox = (size.width - side) / 2f
                        val oy = (size.height - side) / 2f
                        val invScale = PreparedColoringPage.NORMALIZED_SIZE / side

                        fun toNorm(pos: Offset): Pair<Float, Float> =
                            ((pos.x - ox) * invScale) to ((pos.y - oy) * invScale)

                        down.consume()
                        val (nx0, ny0) = toNorm(down.position)
                        onStrokeStart(nx0, ny0)

                        while (true) {
                            val event = awaitPointerEvent()
                            val change = event.changes.firstOrNull { it.id == down.id } ?: break
                            if (!change.pressed) {
                                change.consume()
                                break
                            }
                            change.consume()
                            val (nx, ny) = toNorm(change.position)
                            onStrokeMove(nx, ny)
                        }
                        onStrokeEnd()
                    }
                }
        ) {
            val side = minOf(size.width, size.height) * 1.14f
            val scale = side / PreparedColoringPage.NORMALIZED_SIZE
            val ox = (size.width - side) / 2f
            val oy = (size.height - side) / 2f
            val outlineStrokeW = (if (highContrastOutlines) 16f else 11.5f) * scale
            val suggestedRegionId = state.suggestedRegion?.id
            val suggestedTint = state.suggestedPencil?.color

            val completedIds = state.completionReport.completedRegionIds

            for (region in page.regions) {
                val regionPath = ShapePathBuilder.buildPath(region.shape, scale, scale, ox, oy).asComposePath()

                // 1. Solid white interior base
                drawPath(path = regionPath, color = Color.White)

                // 2. Subtle gentle color suggestion hint glow inside next uncolored region
                if (showSuggestedHint && region.id == suggestedRegionId && suggestedTint != null) {
                    drawPath(path = regionPath, color = suggestedTint.copy(alpha = hintPulseAlpha))
                }

                // 3. Auto-fill completed region cleanly so toddlers never have leftover white side edges!
                val regionStrokes: List<ColoringStroke> = strokesByRegion[region.id].orEmpty()
                val lastColored = regionStrokes.lastOrNull { !it.isEraser }
                val isRegionAutoFilled = region.id in completedIds && lastColored != null &&
                    (state.activeStroke == null || state.activeStroke.regionId != region.id || !state.activeStroke.isEraser)

                if (isRegionAutoFilled && lastColored != null) {
                    drawPath(path = regionPath, color = Color(lastColored.colorArgb))
                } else if (regionStrokes.isNotEmpty()) {
                    clipPath(regionPath) {
                        for (s in regionStrokes) {
                            if (s.points.isEmpty()) continue
                            val drawColor = if (s.isEraser) Color.White else Color(s.colorArgb)
                            val widthPx = s.brushWidthNormalized * scale

                            if (s.points.size == 1) {
                                val p = s.points.first()
                                val center = Offset(p.x * scale + ox, p.y * scale + oy)
                                if (!s.isEraser) {
                                    drawCircle(
                                        color = drawColor.copy(alpha = 0.35f),
                                        radius = widthPx * 0.56f,
                                        center = center
                                    )
                                }
                                drawCircle(
                                    color = drawColor,
                                    radius = widthPx * 0.48f,
                                    center = center
                                )
                            } else {
                                val smoothPath = buildSmoothAndroidPath(s.points, scale, ox, oy).asComposePath()
                                if (!s.isEraser) {
                                    drawPath(
                                        path = smoothPath,
                                        color = drawColor.copy(alpha = 0.32f),
                                        style = Stroke(
                                            width = widthPx * 1.14f,
                                            cap = StrokeCap.Round,
                                            join = StrokeJoin.Round
                                        )
                                    )
                                }
                                drawPath(
                                    path = smoothPath,
                                    color = drawColor,
                                    style = Stroke(
                                        width = widthPx,
                                        cap = StrokeCap.Round,
                                        join = StrokeJoin.Round
                                    )
                                )
                            }
                        }
                    }
                }

                // 4. Thick, crystal-clear black outline always on top of paint
                drawPath(
                    path = regionPath,
                    color = Color.Black,
                    style = Stroke(
                        width = outlineStrokeW,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
            }

            // 5. Decorative cartoon features (cute eyes, smiles, seeds, stripes)
            val detailBoost = if (highContrastOutlines) 1.3f else 1f
            for (detail in page.details) {
                when (detail) {
                    is DetailSpec.Dot -> {
                        val center = Offset(detail.cx * scale + ox, detail.cy * scale + oy)
                        if (detail.filled) {
                            drawCircle(Color.Black, detail.r * scale, center)
                        } else {
                            drawCircle(Color.Black, detail.r * scale, center, style = Stroke(8f * scale * detailBoost))
                        }
                    }
                    is DetailSpec.Line -> {
                        drawLine(
                            color = Color.Black,
                            start = Offset(detail.x1 * scale + ox, detail.y1 * scale + oy),
                            end = Offset(detail.x2 * scale + ox, detail.y2 * scale + oy),
                            strokeWidth = detail.strokeWidth * scale * detailBoost,
                            cap = StrokeCap.Round
                        )
                    }
                    is DetailSpec.Smile -> {
                        drawArc(
                            color = Color.Black,
                            startAngle = detail.startDeg,
                            sweepAngle = detail.sweepDeg,
                            useCenter = false,
                            topLeft = Offset((detail.cx - detail.rx) * scale + ox, (detail.cy - detail.ry) * scale + oy),
                            size = Size(detail.rx * 2f * scale, detail.ry * 2f * scale),
                            style = Stroke(width = 9f * scale * detailBoost, cap = StrokeCap.Round)
                        )
                    }
                    is DetailSpec.CuteEyes -> {
                        val half = detail.spacing / 2f
                        val r = detail.eyeR * scale
                        val leftEye = Offset((detail.cx - half) * scale + ox, detail.cy * scale + oy)
                        val rightEye = Offset((detail.cx + half) * scale + ox, detail.cy * scale + oy)
                        drawCircle(Color.Black, r, leftEye)
                        drawCircle(Color.Black, r, rightEye)
                        val shineOffset = Offset(-detail.eyeR * 0.25f * scale, -detail.eyeR * 0.25f * scale)
                        drawCircle(Color.White, r * 0.34f, leftEye + shineOffset)
                        drawCircle(Color.White, r * 0.34f, rightEye + shineOffset)
                    }
                    is DetailSpec.CurvePath -> {
                        val raw = ShapePathBuilder.parseSvgPath(detail.pathData)
                        val matrix = android.graphics.Matrix().apply {
                            setScale(scale, scale)
                            postTranslate(ox, oy)
                        }
                        raw.transform(matrix)
                        drawPath(
                            path = raw.asComposePath(),
                            color = Color.Black,
                            style = Stroke(
                                width = detail.strokeWidth * scale * detailBoost,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }
                }
            }

            // 6. Visible 3D Colored Pencil (or 3D Eraser) moving live right with the child's finger!
            val pointer = state.activePointerNorm
            if (pointer != null) {
                val tipX = pointer.x * scale + ox
                val tipY = pointer.y * scale + oy
                val tiltDeg = if (state.isActivelyColoring) -42f + pencilWiggleDeg else -42f
                drawActiveDrawingPencil(
                    tip = Offset(tipX, tipY),
                    pencil = state.selectedPencil,
                    isEraser = state.isEraserActive,
                    isColoring = state.isActivelyColoring,
                    angleDeg = tiltDeg
                )
            }
        }
    }
}

/**
 * Draws a charming, realistic 3D colored pencil (or cute pink/blue eraser) whose tip
 * rests directly on the child's active finger point while coloring.
 */
private fun DrawScope.drawActiveDrawingPencil(
    tip: Offset,
    pencil: PencilColor,
    isEraser: Boolean,
    isColoring: Boolean,
    angleDeg: Float
) {
    // Big, chunky, toddler-friendly 3D pencil scaled cleanly in dp for all phone densities!
    val pencilLen = 158.dp.toPx()
    val pencilThick = 34.dp.toPx()
    val halfT = pencilThick / 2f

    // Joyful colored crayon dust sparkles right around the tip when actively coloring
    if (isColoring && !isEraser) {
        drawCircle(
            color = pencil.color.copy(alpha = 0.30f),
            radius = 18.dp.toPx(),
            center = tip
        )
        drawCircle(
            color = pencil.lightShade.copy(alpha = 0.9f),
            radius = 4.5.dp.toPx(),
            center = Offset(tip.x - 14.dp.toPx(), tip.y - 8.dp.toPx())
        )
        drawCircle(
            color = pencil.color.copy(alpha = 0.85f),
            radius = 4.dp.toPx(),
            center = Offset(tip.x + 12.dp.toPx(), tip.y + 12.dp.toPx())
        )
        drawCircle(
            color = SunshineGold.copy(alpha = 0.9f),
            radius = 3.5.dp.toPx(),
            center = Offset(tip.x - 8.dp.toPx(), tip.y + 14.dp.toPx())
        )
    }

    // Soft ground contact shadow under the pencil tip
    drawOval(
        color = Color.Black.copy(alpha = 0.20f),
        topLeft = Offset(tip.x - 12.dp.toPx(), tip.y + 2.dp.toPx()),
        size = Size(28.dp.toPx(), 10.dp.toPx())
    )

    // Rotate around exact tip so the big 3D pencil extends diagonally up-and-right above the child's finger
    rotate(degrees = angleDeg, pivot = tip) {
        if (isEraser) {
            val erLen = 78.dp.toPx()
            val erH = pencilThick + 4.dp.toPx()
            val cr = 10.dp.toPx()
            drawRoundRect(
                color = Color.Black.copy(alpha = 0.18f),
                topLeft = Offset(tip.x + 5.dp.toPx(), tip.y - halfT + 6.dp.toPx()),
                size = Size(erLen, erH),
                cornerRadius = CornerRadius(cr, cr)
            )
            drawRoundRect(
                color = Color(0xFFFF8FAB),
                topLeft = Offset(tip.x, tip.y - halfT),
                size = Size(erLen * 0.58f, erH),
                cornerRadius = CornerRadius(cr, cr)
            )
            drawRoundRect(
                color = Color(0xFF4CC9F0),
                topLeft = Offset(tip.x + erLen * 0.50f, tip.y - halfT),
                size = Size(erLen * 0.50f, erH),
                cornerRadius = CornerRadius(cr, cr)
            )
            drawRoundRect(
                color = DeepInk,
                topLeft = Offset(tip.x, tip.y - halfT),
                size = Size(erLen, erH),
                cornerRadius = CornerRadius(cr, cr),
                style = Stroke(width = 2.6.dp.toPx())
            )
        } else {
            val coneLen = pencilLen * 0.23f
            val barrelStart = tip.x + coneLen
            val barrelLen = pencilLen * 0.56f
            val ferruleStart = barrelStart + barrelLen
            val ferruleLen = pencilLen * 0.09f
            val eraserStart = ferruleStart + ferruleLen
            val eraserLen = pencilLen * 0.12f
            val cr = 10.dp.toPx()

            // Drop shadow along big tilted barrel
            drawRoundRect(
                color = Color.Black.copy(alpha = 0.18f),
                topLeft = Offset(barrelStart - 4.dp.toPx(), tip.y - halfT + 7.dp.toPx()),
                size = Size(barrelLen + ferruleLen + eraserLen + 4.dp.toPx(), pencilThick),
                cornerRadius = CornerRadius(cr, cr)
            )

            // 1. Sharpened natural wood cone
            val woodPath = Path().apply {
                moveTo(tip.x, tip.y)
                lineTo(barrelStart, tip.y - halfT)
                lineTo(barrelStart, tip.y + halfT)
                close()
            }
            drawPath(
                path = woodPath,
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFDE4CF), Color(0xFFE6B89C), Color(0xFFC68B59)),
                    startY = tip.y - halfT,
                    endY = tip.y + halfT
                )
            )

            // 2. Colored graphite/wax lead tip right at the contact point
            val leadEnd = tip.x + coneLen * 0.44f
            val leadHalfH = halfT * 0.44f
            val leadPath = Path().apply {
                moveTo(tip.x, tip.y)
                lineTo(leadEnd, tip.y - leadHalfH)
                lineTo(leadEnd, tip.y + leadHalfH)
                close()
            }
            drawPath(path = leadPath, color = pencil.color)

            // 3. Big 3D 3-facet hexagonal colored barrel
            val facetH = pencilThick / 3f
            drawRect(
                color = pencil.lightShade,
                topLeft = Offset(barrelStart, tip.y - halfT),
                size = Size(barrelLen, facetH)
            )
            drawRect(
                color = pencil.color,
                topLeft = Offset(barrelStart, tip.y - halfT + facetH),
                size = Size(barrelLen, facetH)
            )
            drawRect(
                color = pencil.darkShade,
                topLeft = Offset(barrelStart, tip.y - halfT + facetH * 2f),
                size = Size(barrelLen, facetH)
            )
            drawLine(
                color = Color.White.copy(alpha = 0.55f),
                start = Offset(barrelStart + 6.dp.toPx(), tip.y - halfT + facetH * 0.45f),
                end = Offset(barrelStart + barrelLen - 6.dp.toPx(), tip.y - halfT + facetH * 0.45f),
                strokeWidth = 2.6.dp.toPx()
            )

            // 4. Metallic gold ferrule collar
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFF3B0), Color(0xFFD4A373), Color(0xFF9C6644)),
                    startY = tip.y - halfT,
                    endY = tip.y + halfT
                ),
                topLeft = Offset(ferruleStart, tip.y - halfT),
                size = Size(ferruleLen, pencilThick)
            )

            // 5. Rounded pink eraser cap
            drawRoundRect(
                color = Color(0xFFFF8FAB),
                topLeft = Offset(eraserStart - 3.dp.toPx(), tip.y - halfT + 1.dp.toPx()),
                size = Size(eraserLen + 3.dp.toPx(), pencilThick - 2.dp.toPx()),
                cornerRadius = CornerRadius(cr, cr)
            )

            // Crisp comic outline around the big 3D pencil
            val outline = Path().apply {
                moveTo(tip.x, tip.y)
                lineTo(barrelStart, tip.y - halfT)
                lineTo(tip.x + pencilLen, tip.y - halfT)
                lineTo(tip.x + pencilLen, tip.y + halfT)
                lineTo(barrelStart, tip.y + halfT)
                close()
            }
            drawPath(
                path = outline,
                color = DeepInk,
                style = Stroke(width = 2.4.dp.toPx(), join = StrokeJoin.Round)
            )
        }
    }
}

@Composable
private fun AnimatedLearningBanner(
    shimmerProgress: Float,
    positiveMessage: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        RainbowRed,
                        RainbowOrange,
                        RainbowYellow,
                        RainbowGreen,
                        RainbowBlue,
                        RainbowPurple
                    ),
                    startX = -200f + shimmerProgress * 220f,
                    endX = 1100f + shimmerProgress * 220f
                )
            )
            .padding(horizontal = 12.dp, vertical = 5.dp)
            .testTag("bottom_learning_banner"),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "${stringResource(R.string.lets_learn_how_to_color)}  •  $positiveMessage",
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
            color = Color.White,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
