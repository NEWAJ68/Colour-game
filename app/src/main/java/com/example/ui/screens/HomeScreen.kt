package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.catalog.ColoringCatalog
import com.example.data.local.SavedArtworkEntity
import com.example.data.local.UserSettings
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
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunshineGold
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun HomeScreen(
    artworks: List<SavedArtworkEntity>,
    settings: UserSettings,
    onStartColoring: () -> Unit,
    onOpenCategories: () -> Unit,
    onOpenGallery: () -> Unit,
    onOpenRewards: () -> Unit,
    onOpenParents: () -> Unit,
    onToggleSound: () -> Unit,
    onClaimDailyReward: () -> Unit
) {
    val totalStars = artworks.sumOf { it.starsEarned } + settings.bonusStars
    val completedCount = artworks.count { it.isCompleted }
    val totalPages = ColoringCatalog.allPages.size
    val canClaimDaily = settings.canClaimDailyReward()

    val infiniteTransition = rememberInfiniteTransition(label = "home_bg")
    val drift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(9000, easing = LinearEasing), RepeatMode.Reverse),
        label = "cloud_drift"
    )
    val bob by infiniteTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(tween(2200, easing = LinearEasing), RepeatMode.Reverse),
        label = "mascot_bob"
    )
    val twinkle by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1500, easing = LinearEasing), RepeatMode.Reverse),
        label = "star_twinkle"
    )

    val animDrift = if (settings.reducedMotion) 0.5f else drift
    val animBob = if (settings.reducedMotion) 0f else bob
    val animTwinkle = if (settings.reducedMotion) 0.9f else twinkle

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF4CC9F0),
                        Color(0xFF72EFDD),
                        Color(0xFFFFF3B0),
                        Color(0xFFFFCAD4)
                    )
                )
            )
    ) {
        // Animated rainbow clouds & twinkling stars background layer
        AnimatedSkyBackdrop(drift = animDrift, twinkle = animTwinkle)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Utility Row: Stars pill, Sound Toggle, Parental Controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 600.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.92f),
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .clickable(onClick = onOpenRewards)
                        .testTag("home_stars_pill")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = "Stars earned",
                            tint = SunshineGold,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "$totalStars Stars",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepInk
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.92f),
                        shadowElevation = 4.dp
                    ) {
                        IconButton(
                            onClick = onToggleSound,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("home_sound_toggle")
                        ) {
                            Icon(
                                imageVector = if (settings.soundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                                contentDescription = if (settings.soundEnabled) stringResource(R.string.sound_on) else stringResource(R.string.sound_off),
                                tint = if (settings.soundEnabled) BerryPurple else Color.Gray
                            )
                        }
                    }

                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.92f),
                        shadowElevation = 4.dp
                    ) {
                        IconButton(
                            onClick = onOpenParents,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("home_parents_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = stringResource(R.string.parents_zone),
                                tint = DeepInk
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            // Cute Cartoon Mascot Logo with gentle bounce
            Box(
                modifier = Modifier
                    .offset(y = animBob.dp)
                    .size(152.dp)
                    .shadow(14.dp, CircleShape, spotColor = BerryPurple.copy(alpha = 0.35f))
                    .clip(CircleShape)
                    .background(Color(0xFFFFF9EB))
                    .border(5.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_magic_logo_1796562357168),
                    contentDescription = "Magic Pencil World Mascot",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(Modifier.height(10.dp))

            // Colorful Title Banner
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 34.sp),
                color = DeepInk,
                textAlign = TextAlign.Center
            )
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White.copy(alpha = 0.85f),
                modifier = Modifier.padding(top = 4.dp)
            ) {
                Text(
                    text = "$totalPages Magical Pictures • 24 3D Pencils",
                    style = MaterialTheme.typography.labelLarge,
                    color = BerryPurple,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)
                )
            }

            Spacer(Modifier.height(20.dp))

            // BIG Primary START COLORING Button
            Button(
                onClick = onStartColoring,
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .height(74.dp)
                    .shadow(12.dp, RoundedCornerShape(28.dp), spotColor = CoralPink.copy(alpha = 0.5f))
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(RainbowRed, RainbowOrange, CoralPink)
                        )
                    )
                    .border(4.dp, Color.White, RoundedCornerShape(28.dp))
                    .testTag("start_coloring_button")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.25f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = stringResource(R.string.start_coloring),
                        style = MaterialTheme.typography.headlineLarge.copy(fontSize = 23.sp),
                        color = Color.White
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // Two Main Action Tiles: Categories & My Artwork Gallery
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                HomeFeatureTile(
                    title = stringResource(R.string.categories_title),
                    subtitle = "16 Fun Worlds",
                    icon = Icons.Rounded.Category,
                    gradientColors = listOf(Color(0xFF4361EE), SkyBlue),
                    onClick = onOpenCategories,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("categories_button")
                )
                HomeFeatureTile(
                    title = stringResource(R.string.my_artwork_gallery),
                    subtitle = "${artworks.size} Saved",
                    icon = Icons.Rounded.Collections,
                    gradientColors = listOf(BerryPurple, Color(0xFFF72585)),
                    onClick = onOpenGallery,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("gallery_button")
                )
            }

            Spacer(Modifier.height(16.dp))

            // Progress & Rewards Card + Daily Reward Chest
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.94f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .clickable(onClick = onOpenRewards)
                    .testTag("rewards_section_card")
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(SunshineGold.copy(alpha = 0.22f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = null,
                                    tint = Color(0xFFE09F00),
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = stringResource(R.string.rewards_and_learning),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = DeepInk
                                )
                                Text(
                                    text = "$completedCount / $totalPages Pictures Completed",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF5A607A)
                                )
                            }
                        }

                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = BerryPurple
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    // Rainbow Progress Bar
                    val progress = (completedCount.toFloat() / totalPages.coerceAtLeast(1)).coerceIn(0f, 1f)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFFEDE7F6))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progress.coerceAtLeast(0.04f))
                                .height(14.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(RainbowRed, RainbowYellow, RainbowGreen, RainbowBlue, RainbowPurple)
                                    )
                                )
                        )
                    }

                    Spacer(Modifier.height(14.dp))

                    // Daily Reward Gift Button
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = if (canClaimDaily) MintGreen else Color(0xFFE9F5F3),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onClaimDailyReward)
                            .testTag("daily_reward_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CardGiftcard,
                                contentDescription = null,
                                tint = if (canClaimDaily) Color.White else MintGreen,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = if (canClaimDaily) {
                                    "${stringResource(R.string.daily_reward_ready)} (+5 Stars)"
                                } else {
                                    "${stringResource(R.string.daily_reward_claimed)} • Streak: ${settings.dailyStreak}d"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = if (canClaimDaily) Color.White else DeepInk
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun HomeFeatureTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    gradientColors: List<Color>,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(118.dp)
            .shadow(10.dp, RoundedCornerShape(24.dp), spotColor = gradientColors.first().copy(alpha = 0.4f))
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(gradientColors))
            .border(3.dp, Color.White.copy(alpha = 0.9f), RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .padding(14.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.White.copy(alpha = 0.25f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    maxLines = 1
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
private fun AnimatedSkyBackdrop(drift: Float, twinkle: Float) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Soft pastel rainbow arc behind hero
        val rainbowColors = listOf(
            RainbowRed.copy(alpha = 0.16f),
            RainbowOrange.copy(alpha = 0.16f),
            RainbowYellow.copy(alpha = 0.18f),
            RainbowGreen.copy(alpha = 0.15f),
            RainbowBlue.copy(alpha = 0.15f)
        )
        rainbowColors.forEachIndexed { idx, col ->
            drawCircle(
                color = col,
                radius = w * (0.85f - idx * 0.08f),
                center = Offset(w * 0.5f, h * 0.44f)
            )
        }

        // Floating fluffy clouds
        fun drawCloud(cx: Float, cy: Float, scale: Float) {
            val c = Color.White.copy(alpha = 0.72f)
            drawCircle(c, 34f * scale, Offset(cx - 32f * scale, cy + 8f * scale))
            drawCircle(c, 44f * scale, Offset(cx, cy - 8f * scale))
            drawCircle(c, 34f * scale, Offset(cx + 36f * scale, cy + 8f * scale))
        }
        drawCloud(w * (0.14f + drift * 0.12f), h * 0.14f, 1.05f)
        drawCloud(w * (0.84f - drift * 0.10f), h * 0.21f, 0.92f)
        drawCloud(w * (0.20f + drift * 0.08f), h * 0.78f, 0.85f)

        // Twinkling 5-point stars
        fun drawTwinkleStar(cx: Float, cy: Float, r: Float, alpha: Float) {
            val path = Path()
            for (i in 0 until 10) {
                val rad = if (i % 2 == 0) r else r * 0.45f
                val angle = -PI / 2.0 + i * PI / 5.0
                val x = cx + (rad * cos(angle)).toFloat()
                val y = cy + (rad * sin(angle)).toFloat()
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            path.close()
            drawPath(path, Color(0xFFFFD166).copy(alpha = alpha))
        }
        drawTwinkleStar(w * 0.12f, h * 0.28f, 18f, twinkle)
        drawTwinkleStar(w * 0.88f, h * 0.12f, 22f, 1.35f - twinkle * 0.6f)
        drawTwinkleStar(w * 0.86f, h * 0.36f, 15f, twinkle)
        drawTwinkleStar(w * 0.16f, h * 0.56f, 16f, 1.3f - twinkle * 0.5f)
        drawTwinkleStar(w * 0.88f, h * 0.68f, 20f, twinkle)
    }
}
