package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PencilColor
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.DeepInk
import com.example.ui.theme.SunshineGold

/**
 * Bottom horizontal 3D colored pencil tray (frees up full screen width so the
 * sketch canvas is MAXIMUM size!).
 * Shows upright 3D wooden pencils pointing upward toward the drawing canvas.
 * By default displays only the exact colors needed for the current picture
 * (e.g. Red for Apple, Green for Leaf, Brown for Stem), with a 1-tap toggle to All 24.
 */
@Composable
fun BottomPencilToolbar(
    pencils: List<PencilColor>,
    pencilPartHints: Map<String, String>,
    showAllPencils: Boolean,
    selectedPencilId: String,
    isEraserActive: Boolean,
    suggestedPencilId: String?,
    smartSuggestionsEnabled: Boolean,
    reducedMotion: Boolean,
    onSelectPencil: (PencilColor) -> Unit,
    onToggleShowAllPencils: () -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()

    LaunchedEffect(suggestedPencilId, smartSuggestionsEnabled, showAllPencils) {
        if (smartSuggestionsEnabled && suggestedPencilId != null) {
            val idx = pencils.indexOfFirst { it.id == suggestedPencilId }
            if (idx >= 0) {
                listState.animateScrollToItem((idx - 1).coerceAtLeast(0))
            }
        }
    }

    val pulseTransition = rememberInfiniteTransition(label = "suggest_pulse_bottom")
    val handOffset by pulseTransition.animateFloat(
        initialValue = 4f,
        targetValue = -5f,
        animationSpec = infiniteRepeatable(tween(520, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "hand_nudge_y"
    )
    val glowAlpha by pulseTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(tween(680, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "glow_alpha_bottom"
    )

    Surface(
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        color = Color(0xFFFFF8E8),
        shadowElevation = 10.dp,
        modifier = modifier
            .fillMaxWidth()
            .height(108.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LazyRow(
                state = listState,
                contentPadding = PaddingValues(horizontal = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(if (!showAllPencils) 12.dp else 6.dp),
                verticalAlignment = Alignment.Bottom,
                modifier = Modifier
                    .weight(1f)
                    .testTag("pencil_toolbar_list")
            ) {
                itemsIndexed(pencils, key = { _, p -> p.id }) { _, pencil ->
                    val isSelected = !isEraserActive && pencil.id == selectedPencilId
                    val isSuggested = smartSuggestionsEnabled && pencil.id == suggestedPencilId
                    val partHint = if (!showAllPencils) pencilPartHints[pencil.id] else null

                    Upright3DPencilItem(
                        pencil = pencil,
                        partHint = partHint,
                        isExpanded = !showAllPencils,
                        isSelected = isSelected,
                        isSuggested = isSuggested,
                        handNudgeY = if (reducedMotion) 0f else handOffset,
                        glowAlpha = if (reducedMotion) 0.78f else glowAlpha,
                        onClick = { onSelectPencil(pencil) }
                    )
                }
            }

            Spacer(Modifier.width(6.dp))

            // Compact side button to toggle between picture's exact colors and all 24 colors
            Box(
                modifier = Modifier
                    .width(62.dp)
                    .height(78.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(BerryPurple)
                    .border(2.dp, Color.White, RoundedCornerShape(16.dp))
                    .clickable(onClick = onToggleShowAllPencils)
                    .padding(4.dp)
                    .testTag("toggle_all_pencils_button"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (!showAllPencils) "All\n24 +" else "Only\nMatch",
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp),
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun Upright3DPencilItem(
    pencil: PencilColor,
    partHint: String?,
    isExpanded: Boolean,
    isSelected: Boolean,
    isSuggested: Boolean,
    handNudgeY: Float,
    glowAlpha: Float,
    onClick: () -> Unit
) {
    val liftOffset by animateDpAsState(
        targetValue = if (isSelected) (-10).dp else 0.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "pencil_lift"
    )
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.09f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "pencil_scale_up"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(if (isExpanded) 78.dp else 52.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                when {
                    isSelected -> pencil.color.copy(alpha = 0.24f)
                    isSuggested -> SunshineGold.copy(alpha = glowAlpha * 0.42f)
                    else -> Color.Transparent
                }
            )
            .clickable(onClick = onClick)
            .padding(top = 6.dp, bottom = 3.dp, start = 3.dp, end = 3.dp)
            .semantics { contentDescription = "${pencil.name} colored pencil" }
            .testTag("pencil_${pencil.id}")
    ) {
        Box(
            modifier = Modifier
                .width(42.dp)
                .height(72.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            // Upright 3D wooden colored pencil pointing UP toward the drawing canvas
            Canvas(
                modifier = Modifier
                    .offset(y = liftOffset)
                    .scale(scale)
                    .width(34.dp)
                    .height(68.dp)
            ) {
                val w = size.width
                val h = size.height
                val leftX = w * 0.14f
                val rightX = w * 0.86f
                val bodyW = rightX - leftX
                val midX = w * 0.5f

                val tipY = h * 0.02f
                val coneEndY = h * 0.28f
                val barrelEndY = h * 0.80f
                val ferruleEndY = h * 0.89f
                val botY = h * 0.99f

                // Soft shadow on right side
                drawRoundRect(
                    color = Color.Black.copy(alpha = if (isSelected) 0.22f else 0.12f),
                    topLeft = Offset(leftX + 4f, coneEndY),
                    size = Size(bodyW, botY - coneEndY),
                    cornerRadius = CornerRadius(8f, 8f)
                )

                // 1. Sharpened wooden cone pointing UP
                val woodPath = Path().apply {
                    moveTo(midX, tipY)
                    lineTo(rightX, coneEndY)
                    lineTo(leftX, coneEndY)
                    close()
                }
                drawPath(
                    path = woodPath,
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color(0xFFFDE4CF), Color(0xFFE6B89C), Color(0xFFC68B59)),
                        startX = leftX,
                        endX = rightX
                    )
                )

                // 2. Colored lead tip at top
                val leadEndY = tipY + (coneEndY - tipY) * 0.44f
                val leadHalfW = (bodyW * 0.5f) * 0.44f
                val leadPath = Path().apply {
                    moveTo(midX, tipY)
                    lineTo(midX + leadHalfW, leadEndY)
                    lineTo(midX - leadHalfW, leadEndY)
                    close()
                }
                drawPath(path = leadPath, color = pencil.color)

                // 3. 3D 3-facet vertical hexagonal barrel
                val facetW = bodyW / 3f
                drawRect(
                    color = pencil.lightShade,
                    topLeft = Offset(leftX, coneEndY),
                    size = Size(facetW, barrelEndY - coneEndY)
                )
                drawRect(
                    color = pencil.color,
                    topLeft = Offset(leftX + facetW, coneEndY),
                    size = Size(facetW, barrelEndY - coneEndY)
                )
                drawRect(
                    color = pencil.darkShade,
                    topLeft = Offset(leftX + facetW * 2f, coneEndY),
                    size = Size(facetW, barrelEndY - coneEndY)
                )
                drawLine(
                    color = Color.White.copy(alpha = 0.48f),
                    start = Offset(leftX + facetW * 0.45f, coneEndY + 4f),
                    end = Offset(leftX + facetW * 0.45f, barrelEndY - 4f),
                    strokeWidth = 2.2f
                )

                // 4. Metallic ferrule band
                drawRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color(0xFFFFF3B0), Color(0xFFD4A373), Color(0xFF9C6644)),
                        startX = leftX,
                        endX = rightX
                    ),
                    topLeft = Offset(leftX, barrelEndY),
                    size = Size(bodyW, ferruleEndY - barrelEndY)
                )

                // 5. Pink eraser base
                drawRoundRect(
                    color = Color(0xFFFF8FAB),
                    topLeft = Offset(leftX + 1f, ferruleEndY - 2f),
                    size = Size(bodyW - 2f, botY - ferruleEndY + 2f),
                    cornerRadius = CornerRadius(8f, 8f)
                )

                // Crisp outline
                val outline = Path().apply {
                    moveTo(midX, tipY)
                    lineTo(rightX, coneEndY)
                    lineTo(rightX, botY - 2f)
                    lineTo(leftX, botY - 2f)
                    lineTo(leftX, coneEndY)
                    close()
                }
                drawPath(
                    path = outline,
                    color = if (isSelected) DeepInk else Color(0xFF3A3D52).copy(alpha = 0.65f),
                    style = Stroke(width = if (isSelected) 3f else 1.8f)
                )
            }

            if (isSuggested && !isSelected) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(y = handNudgeY.dp)
                        .testTag("suggested_hand_indicator")
                ) {
                    Text(text = "👆", fontSize = 18.sp)
                }
            }
        }

        Text(
            text = if (isExpanded && partHint != null) partHint else pencil.name,
            style = MaterialTheme.typography.labelMedium.copy(fontSize = 10.sp),
            color = DeepInk,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
