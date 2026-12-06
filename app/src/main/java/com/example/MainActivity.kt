package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.catalog.ColoringCatalog
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.CategoryPagesScreen
import com.example.ui.screens.ColoringWorkspaceScreen
import com.example.ui.screens.GalleryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ParentsSettingsScreen
import com.example.ui.screens.RewardsAndLearningScreen
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.AppScreen
import com.example.viewmodel.MagicPencilViewModel
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MagicPencilWorldApp()
            }
        }
    }
}

@Composable
fun MagicPencilWorldApp(viewModel: MagicPencilViewModel = viewModel()) {
    val backStack by viewModel.backStack.collectAsStateWithLifecycle()
    val artworks by viewModel.savedArtworks.collectAsStateWithLifecycle()
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val coloringState by viewModel.coloringState.collectAsStateWithLifecycle()
    val statusBanner by viewModel.statusBanner.collectAsStateWithLifecycle()

    LaunchedEffect(statusBanner) {
        if (statusBanner != null) {
            delay(2800)
            viewModel.clearStatusBanner()
        }
    }

    val currentScreen = backStack.lastOrNull() ?: AppScreen.Home

    Box(modifier = Modifier.fillMaxSize()) {
        when (currentScreen) {
            is AppScreen.Home -> HomeScreen(
                artworks = artworks,
                settings = settings,
                onStartColoring = viewModel::startQuickColoring,
                onOpenCategories = { viewModel.navigateTo(AppScreen.Categories) },
                onOpenGallery = { viewModel.navigateTo(AppScreen.Gallery) },
                onOpenRewards = { viewModel.navigateTo(AppScreen.Rewards) },
                onOpenParents = { viewModel.navigateTo(AppScreen.Parents) },
                onToggleSound = viewModel::toggleSound,
                onClaimDailyReward = viewModel::claimDailyReward
            )

            is AppScreen.Categories -> CategoriesScreen(
                artworks = artworks,
                onSelectCategory = { cat -> viewModel.navigateTo(AppScreen.CategoryPages(cat)) },
                onBack = { viewModel.navigateBack() }
            )

            is AppScreen.CategoryPages -> CategoryPagesScreen(
                category = currentScreen.category,
                artworks = artworks,
                onSelectPage = { page -> viewModel.openPage(page) },
                onBack = { viewModel.navigateBack() }
            )

            is AppScreen.Coloring -> ColoringWorkspaceScreen(
                state = coloringState,
                settings = settings,
                onSelectPencil = viewModel::selectPencil,
                onToggleShowAllPencils = viewModel::toggleShowAllPencils,
                onToggleEraser = viewModel::toggleEraser,
                onSelectBrushSize = viewModel::selectBrushSize,
                onStrokeStart = viewModel::onStrokeStart,
                onStrokeMove = viewModel::onStrokeMove,
                onStrokeEnd = viewModel::onStrokeEnd,
                onUndo = viewModel::undo,
                onRedo = viewModel::redo,
                onRequestClear = viewModel::requestClearConfirmation,
                onDismissClear = viewModel::dismissClearConfirmation,
                onConfirmClear = viewModel::confirmClearDrawing,
                onSaveArtwork = { viewModel.saveCurrentArtwork(showFeedback = true) },
                onToggleSound = viewModel::toggleSound,
                onNextPicture = viewModel::openNextPicture,
                onDismissCelebration = viewModel::dismissCelebrationOverlay,
                onBack = { viewModel.navigateBack() }
            )

            is AppScreen.Gallery -> GalleryScreen(
                artworks = artworks,
                onOpenArtwork = { art ->
                    val page = ColoringCatalog.getById(art.pageId)
                    viewModel.openPage(page, savedEntity = art)
                },
                onDownloadPng = viewModel::downloadArtworkPng,
                onShareArtwork = viewModel::shareArtwork,
                onDeleteArtwork = viewModel::deleteArtwork,
                onStartColoring = viewModel::startQuickColoring,
                onBack = { viewModel.navigateBack() }
            )

            is AppScreen.Rewards -> RewardsAndLearningScreen(
                artworks = artworks,
                settings = settings,
                onClaimDailyReward = viewModel::claimDailyReward,
                onPlayColorTapSound = { viewModel.soundManager.playPencilSelectPop() },
                onBack = { viewModel.navigateBack() }
            )

            is AppScreen.Parents -> ParentsSettingsScreen(
                settings = settings,
                onToggleSound = viewModel::toggleSound,
                onSetSmartSuggestions = viewModel::setSmartSuggestions,
                onSetHighContrast = viewModel::setHighContrastOutlines,
                onSetJumboBrush = viewModel::setJumboBrushDefault,
                onSetReducedMotion = viewModel::setReducedMotion,
                onClearAllLocalData = viewModel::clearAllLocalData,
                onBack = { viewModel.navigateBack() }
            )
        }

        // Floating celebratory status toast banner
        AnimatedVisibility(
            visible = statusBanner != null,
            enter = slideInVertically { -it } + fadeIn(),
            exit = slideOutVertically { -it } + fadeOut(),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 12.dp, start = 20.dp, end = 20.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = BerryPurple,
                shadowElevation = 10.dp
            ) {
                Text(
                    text = statusBanner.orEmpty(),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                )
            }
        }
    }
}
