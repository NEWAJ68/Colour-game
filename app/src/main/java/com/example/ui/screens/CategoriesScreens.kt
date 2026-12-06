package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.catalog.ColoringCatalog
import com.example.data.local.SavedArtworkEntity
import com.example.engine.PreparedColoringPage
import com.example.engine.ShapePathBuilder
import com.example.model.ColoringCategory
import com.example.model.ColoringPage
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.DeepInk
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.WarmCream

@Composable
fun CategoriesScreen(
    artworks: List<SavedArtworkEntity>,
    onSelectCategory: (ColoringCategory) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val completedPageIds = remember(artworks) { artworks.filter { it.isCompleted }.map { it.pageId }.toSet() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color(0xFFE0F7FA), WarmCream))
            )
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ScreenHeaderBar(
            title = stringResource(R.string.categories_title),
            subtitle = "${ColoringCatalog.allPages.size} Coloring Pictures",
            onBack = onBack
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 156.dp),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(ColoringCategory.entries, key = { it.id }) { category ->
                val catPages = remember(category) { ColoringCatalog.getByCategory(category) }
                val doneCount = catPages.count { it.id in completedPageIds }
                CategoryCard(
                    category = category,
                    totalCount = catPages.size,
                    completedCount = doneCount,
                    onClick = { onSelectCategory(category) }
                )
            }
        }
    }
}

@Composable
private fun CategoryCard(
    category: ColoringCategory,
    totalCount: Int,
    completedCount: Int,
    onClick: () -> Unit
) {
    val startColor = Color(category.accentHex)
    val endColor = Color(category.secondaryHex)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(152.dp)
            .shadow(8.dp, RoundedCornerShape(26.dp), spotColor = startColor.copy(alpha = 0.35f))
            .clip(RoundedCornerShape(26.dp))
            .background(Brush.linearGradient(listOf(startColor, endColor)))
            .border(3.dp, Color.White, RoundedCornerShape(26.dp))
            .clickable(onClick = onClick)
            .padding(14.dp)
            .testTag("category_card_${category.id}")
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.88f)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = category.badgeSymbol, fontSize = 30.sp)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = category.displayName,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.Black.copy(alpha = 0.18f),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(
                        text = "$completedCount / $totalCount Done",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryPagesScreen(
    category: ColoringCategory,
    artworks: List<SavedArtworkEntity>,
    onSelectPage: (ColoringPage) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val pages = remember(category) { ColoringCatalog.getByCategory(category) }
    val artworkByPageId = remember(artworks) { artworks.associateBy { it.pageId } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(category.accentHex).copy(alpha = 0.16f), WarmCream)
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ScreenHeaderBar(
            title = "${category.badgeSymbol} ${category.displayName}",
            subtitle = "Pick a picture to color!",
            onBack = onBack
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 148.dp),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(pages, key = { it.id }) { page ->
                val saved = artworkByPageId[page.id]
                IllustrationThumbnailCard(
                    page = page,
                    isCompleted = saved?.isCompleted == true,
                    onClick = { onSelectPage(page) }
                )
            }
        }
    }
}

@Composable
private fun IllustrationThumbnailCard(
    page: ColoringPage,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("page_card_${page.id}")
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFFAFAFD))
                    .border(2.dp, Color(0xFFECEAF5), RoundedCornerShape(16.dp))
            ) {
                OutlinePreviewCanvas(page = page, modifier = Modifier.fillMaxSize().padding(8.dp))

                if (isCompleted) {
                    Surface(
                        shape = CircleShape,
                        color = LeafGreen,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Completed",
                            tint = Color.White,
                            modifier = Modifier.padding(3.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = page.title,
                style = MaterialTheme.typography.titleMedium,
                color = DeepInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(top = 2.dp)
            ) {
                Text(
                    text = "${page.regions.size} parts",
                    style = MaterialTheme.typography.labelMedium,
                    color = BerryPurple
                )
                if (isCompleted) {
                    Spacer(Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = SunshineGold,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

/**
 * Renders an authentic crisp black-and-white vector line-art preview of any ColoringPage.
 */
@Composable
fun OutlinePreviewCanvas(
    page: ColoringPage,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val side = minOf(size.width, size.height)
        val scale = side / PreparedColoringPage.NORMALIZED_SIZE
        val ox = (size.width - side) / 2f
        val oy = (size.height - side) / 2f

        for (region in page.regions) {
            val composePath = ShapePathBuilder.buildPath(region.shape, scale, scale, ox, oy).asComposePath()
            drawPath(path = composePath, color = Color.White)
            drawPath(
                path = composePath,
                color = Color(0xFF1A1D2B),
                style = Stroke(width = (10f * scale).coerceAtLeast(1.8f))
            )
        }
    }
}

@Composable
fun ScreenHeaderBar(
    title: String,
    subtitle: String? = null,
    onBack: () -> Unit,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = Color.White,
            shadowElevation = 4.dp
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("header_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = DeepInk
                )
            }
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineLarge,
                color = DeepInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF5A607A)
                )
            }
        }

        if (trailing != null) {
            trailing()
        }
    }
}
