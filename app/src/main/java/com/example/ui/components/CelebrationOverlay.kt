package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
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
import kotlin.math.sin
import kotlin.random.Random

private data class ConfettiPiece(
    val xFraction: Float,
    val yOffset: Float,
    val speed: Float,
    val sizePx: Float,
    val color: Color,
    val spinSpeed: Float
)

/**
 * Unobtrusive 3.2-second "COLOR COMPLETE!" celebration banner + sparkling confetti shown
 * immediately when the picture reaches 100%, keeping the finished drawing brightly visible
 * in the center of the screen before the Next Picture modal appears.
 */
@Composable
fun ColorCompleteShowcaseOverlay(
    pictureTitle: String,
    reducedMotion: Boolean,
    durationMs: Int = 3200
) {
    val confetti = remember {
        val colors = listOf(RainbowRed, RainbowOrange, RainbowYellow, RainbowGreen, RainbowBlue, RainbowPurple, CoralPink, MintGreen)
        val rng = Random(4321)
        List(44) {
            ConfettiPiece(
                xFraction = rng.nextFloat(),
                yOffset = rng.nextFloat(),
                speed = 0.6f + rng.nextFloat() * 0.85f,
                sizePx = 12f + rng.nextFloat() * 14f,
                color = colors[it % colors.size],
                spinSpeed = 120f + rng.nextFloat() * 240f
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "complete_showcase")
    val fallProgress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2600, easing = LinearEasing), RepeatMode.Restart),
        label = "showcase_confetti"
    )
    val badgePulse by transition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(tween(520), RepeatMode.Reverse),
        label = "showcase_pulse"
    )
    val timerProgress = remember(pictureTitle) { Animatable(1f) }
    LaunchedEffect(pictureTitle) {
        timerProgress.snapTo(1f)
        timerProgress.animateTo(
            targetValue = 0f,
            animationSpec = tween(durationMillis = durationMs, easing = LinearEasing)
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .testTag("color_complete_showcase_overlay")
    ) {
        if (!reducedMotion) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                confetti.forEach { piece ->
                    val y = ((piece.yOffset + fallProgress * piece.speed) % 1.15f) * size.height - 36f
                    val sway = sin((fallProgress * 6.28f + piece.xFraction * 10f).toDouble()).toFloat() * 22f
                    val x = piece.xFraction * size.width + sway
                    val angle = fallProgress * piece.spinSpeed
                    rotate(degrees = angle, pivot = Offset(x, y)) {
                        drawRect(
                            color = piece.color,
                            topLeft = Offset(x - piece.sizePx / 2f, y - piece.sizePx / 3f),
                            size = Size(piece.sizePx, piece.sizePx * 0.65f)
                        )
                    }
                }
            }
        }

        // Floating celebratory banner at the top so the completed colored artwork stays 100% visible!
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = Color.White,
            shadowElevation = 16.dp,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 56.dp, start = 18.dp, end = 18.dp)
                .widthIn(max = 380.dp)
                .scale(if (reducedMotion) 1f else badgePulse)
                .border(
                    width = 4.dp,
                    brush = Brush.horizontalGradient(listOf(RainbowRed, RainbowYellow, RainbowGreen, RainbowBlue, RainbowPurple)),
                    shape = RoundedCornerShape(28.dp)
                )
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = SunshineGold,
                        modifier = Modifier.size(30.dp)
                    )
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = MintGreen,
                        modifier = Modifier.size(34.dp)
                    )
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = SunshineGold,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(Modifier.height(4.dp))

                Text(
                    text = stringResource(R.string.color_complete_title),
                    style = MaterialTheme.typography.headlineLarge.copy(fontSize = 26.sp),
                    color = MintGreen,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = stringResource(R.string.color_complete_subtitle, pictureTitle),
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepInk,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress = { timerProgress.value },
                    color = SunshineGold,
                    trackColor = Color(0xFFFFF3CD),
                    modifier = Modifier
                        .fillMaxWidth(0.72f)
                        .height(6.dp)
                        .clip(RoundedCornerShape(50))
                )
            }
        }
    }
}

/**
 * Festive completion celebration overlay with falling colorful confetti,
 * animated stars, congratulatory banners, and Next Picture button.
 */
@Composable
fun CelebrationOverlay(
    pictureTitle: String,
    reducedMotion: Boolean,
    onNextPicture: () -> Unit,
    onKeepLooking: () -> Unit
) {
    val confetti = remember {
        val colors = listOf(RainbowRed, RainbowOrange, RainbowYellow, RainbowGreen, RainbowBlue, RainbowPurple, CoralPink, MintGreen)
        val rng = Random(1234)
        List(56) {
            ConfettiPiece(
                xFraction = rng.nextFloat(),
                yOffset = rng.nextFloat(),
                speed = 0.65f + rng.nextFloat() * 0.85f,
                sizePx = 14f + rng.nextFloat() * 14f,
                color = colors[it % colors.size],
                spinSpeed = 120f + rng.nextFloat() * 240f
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "celebration")
    val fallProgress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2800, easing = LinearEasing), RepeatMode.Restart),
        label = "confetti_fall"
    )
    val starPulse by transition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.14f,
        animationSpec = infiniteRepeatable(tween(650), RepeatMode.Reverse),
        label = "star_pulse"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.45f))
            .testTag("celebration_overlay"),
        contentAlignment = Alignment.Center
    ) {
        if (!reducedMotion) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                confetti.forEach { piece ->
                    val y = ((piece.yOffset + fallProgress * piece.speed) % 1.15f) * size.height - 40f
                    val sway = sin((fallProgress * 6.28f + piece.xFraction * 10f).toDouble()).toFloat() * 24f
                    val x = piece.xFraction * size.width + sway
                    val angle = fallProgress * piece.spinSpeed
                    rotate(degrees = angle, pivot = Offset(x, y)) {
                        drawRect(
                            color = piece.color,
                            topLeft = Offset(x - piece.sizePx / 2f, y - piece.sizePx / 3f),
                            size = Size(piece.sizePx, piece.sizePx * 0.65f)
                        )
                    }
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(32.dp),
            color = Color.White,
            shadowElevation = 18.dp,
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .widthIn(max = 420.dp)
                .border(
                    width = 5.dp,
                    brush = Brush.horizontalGradient(listOf(RainbowRed, RainbowYellow, RainbowGreen, RainbowBlue, RainbowPurple)),
                    shape = RoundedCornerShape(32.dp)
                )
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 3 Animated Golden Stars
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(3) { idx ->
                        val s = if (reducedMotion) 1f else if (idx == 1) starPulse * 1.15f else starPulse
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = "Celebration star",
                            tint = SunshineGold,
                            modifier = Modifier
                                .size(if (idx == 1) 62.dp else 48.dp)
                                .scale(s)
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))

                Surface(
                    shape = RoundedCornerShape(50),
                    color = MintGreen.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = stringResource(R.string.color_complete_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = MintGreen,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }

                Spacer(Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.wow_beautiful_coloring),
                    style = MaterialTheme.typography.headlineLarge.copy(fontSize = 24.sp),
                    color = BerryPurple,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = stringResource(R.string.you_did_it),
                    style = MaterialTheme.typography.displayMedium,
                    color = CoralPink,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(8.dp))

                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color(0xFFFFF8E1)
                ) {
                    Text(
                        text = "$pictureTitle Complete! +3 Stars Earned!",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepInk,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }

                Spacer(Modifier.height(22.dp))

                Button(
                    onClick = onNextPicture,
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MintGreen),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .testTag("celebration_next_picture_button")
                ) {
                    Text(
                        text = stringResource(R.string.next_picture),
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = Color.White
                    )
                }

                Spacer(Modifier.height(10.dp))

                OutlinedButton(
                    onClick = onKeepLooking,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("celebration_keep_looking_button")
                ) {
                    Text(
                        text = "Admire My Art",
                        style = MaterialTheme.typography.titleMedium,
                        color = BerryPurple
                    )
                }
            }
        }
    }
}
