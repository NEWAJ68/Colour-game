package com.example.ui.screens

import android.graphics.BitmapFactory
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.ColoringCatalog
import com.example.data.local.SavedArtworkEntity
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.CoralPink
import com.example.ui.theme.DeepInk
import com.example.ui.theme.MintGreen
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.WarmCream
import java.io.File

@Composable
fun GalleryScreen(
    artworks: List<SavedArtworkEntity>,
    onOpenArtwork: (SavedArtworkEntity) -> Unit,
    onDownloadPng: (SavedArtworkEntity) -> Unit,
    onShareArtwork: (SavedArtworkEntity) -> Unit,
    onDeleteArtwork: (SavedArtworkEntity) -> Unit,
    onStartColoring: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFFCE4EC), WarmCream)))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ScreenHeaderBar(
            title = stringResource(R.string.my_artwork_gallery),
            subtitle = "${artworks.size} Saved Masterpieces",
            onBack = onBack
        )

        if (artworks.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_empty_gallery_1796562358719),
                    contentDescription = "Empty art easel",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth(0.82f)
                        .aspectRatio(4f / 3f)
                        .clip(RoundedCornerShape(28.dp))
                        .border(4.dp, Color.White, RoundedCornerShape(28.dp))
                )
                Spacer(Modifier.height(18.dp))
                Text(
                    text = stringResource(R.string.empty_gallery_title),
                    style = MaterialTheme.typography.headlineLarge,
                    color = DeepInk,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = stringResource(R.string.empty_gallery_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF5A607A),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = onStartColoring,
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CoralPink),
                    modifier = Modifier
                        .height(54.dp)
                        .testTag("empty_gallery_start_button")
                ) {
                    Icon(Icons.Rounded.Brush, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.start_coloring), style = MaterialTheme.typography.titleMedium)
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 172.dp),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(artworks, key = { it.id }) { art ->
                    ArtworkGalleryCard(
                        artwork = art,
                        onOpen = { onOpenArtwork(art) },
                        onDownload = { onDownloadPng(art) },
                        onShare = { onShareArtwork(art) },
                        onDelete = { onDeleteArtwork(art) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ArtworkGalleryCard(
    artwork: SavedArtworkEntity,
    onOpen: () -> Unit,
    onDownload: () -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit
) {
    val thumbBitmap = remember(artwork.thumbnailPath, artwork.updatedAt) {
        val f = File(artwork.thumbnailPath)
        if (f.exists()) BitmapFactory.decodeFile(f.absolutePath)?.asImageBitmap() else null
    }
    val fallbackPage = remember(artwork.pageId) { ColoringCatalog.getById(artwork.pageId) }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 7.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("gallery_card_${artwork.id}")
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color.White)
                    .border(2.dp, Color(0xFFEDE7F6), RoundedCornerShape(18.dp))
                    .clickable(onClick = onOpen)
            ) {
                if (thumbBitmap != null) {
                    Image(
                        bitmap = thumbBitmap,
                        contentDescription = artwork.title,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    OutlinePreviewCanvas(page = fallbackPage, modifier = Modifier.fillMaxSize().padding(8.dp))
                }

                if (artwork.starsEarned > 0) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color(0xFFFFF8E1),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            repeat(artwork.starsEarned) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = null,
                                    tint = SunshineGold,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = artwork.title,
                style = MaterialTheme.typography.titleMedium,
                color = DeepInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(8.dp))

            // Action row: Reopen, Download PNG, Share, Delete
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = BerryPurple,
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .clickable(onClick = onOpen)
                        .testTag("gallery_open_${artwork.id}")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = stringResource(R.string.open_artwork),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }
                }

                IconButton(
                    onClick = onDownload,
                    modifier = Modifier
                        .size(40.dp)
                        .testTag("gallery_download_${artwork.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Download,
                        contentDescription = stringResource(R.string.download_png),
                        tint = MintGreen
                    )
                }

                IconButton(
                    onClick = onShare,
                    modifier = Modifier
                        .size(40.dp)
                        .testTag("gallery_share_${artwork.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = stringResource(R.string.share_artwork),
                        tint = CoralPink
                    )
                }

                IconButton(
                    onClick = onDelete,
                    modifier = Modifier
                        .size(40.dp)
                        .testTag("gallery_delete_${artwork.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = stringResource(R.string.delete_artwork),
                        tint = Color.Gray
                    )
                }
            }
        }
    }
}
