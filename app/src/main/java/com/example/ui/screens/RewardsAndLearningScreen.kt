package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.ColoringCatalog
import com.example.data.local.SavedArtworkEntity
import com.example.data.local.UserSettings
import com.example.model.PencilPalette
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.CoralPink
import com.example.ui.theme.DeepInk
import com.example.ui.theme.MintGreen
import com.example.ui.theme.SunshineGold
import com.example.ui.theme.WarmCream

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RewardsAndLearningScreen(
    artworks: List<SavedArtworkEntity>,
    settings: UserSettings,
    onClaimDailyReward: () -> Unit,
    onPlayColorTapSound: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val totalStars = artworks.sumOf { it.starsEarned } + settings.bonusStars
    val completedCount = artworks.count { it.isCompleted }
    val totalPages = ColoringCatalog.allPages.size
    val canClaim = settings.canClaimDailyReward()

    val artistTitle = when {
        totalStars >= 60 -> "Master Rainbow Artist!"
        totalStars >= 25 -> "Super Color Wizard!"
        totalStars >= 10 -> "Little Star Painter!"
        else -> "You Are a Little Artist!"
    }

    var selectedLearningColor by remember { mutableStateOf(PencilPalette.pencils.first()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFFFF3B0), WarmCream)))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ScreenHeaderBar(
            title = stringResource(R.string.rewards_and_learning),
            subtitle = artistTitle,
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Stats Overview Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatHighlightCard(
                    label = "Total Stars",
                    value = "$totalStars",
                    accent = SunshineGold,
                    icon = Icons.Rounded.Star,
                    modifier = Modifier.weight(1f)
                )
                StatHighlightCard(
                    label = "Completed",
                    value = "$completedCount / $totalPages",
                    accent = BerryPurple,
                    icon = Icons.Rounded.EmojiEvents,
                    modifier = Modifier.weight(1f)
                )
            }

            // Daily Reward Card
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Daily Star Gift Chest",
                        style = MaterialTheme.typography.titleLarge,
                        color = DeepInk
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (canClaim) "Open your daily gift for +5 bonus stars!" else "Come back tomorrow to grow your ${settings.dailyStreak}-day streak!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF5A607A),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = onClaimDailyReward,
                        enabled = canClaim,
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MintGreen),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("rewards_daily_claim_button")
                    ) {
                        Icon(Icons.Rounded.CardGiftcard, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (canClaim) "Claim +5 Stars!" else "Gift Claimed Today",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }

            // Color Recognition Learning Station
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Palette,
                            contentDescription = null,
                            tint = CoralPink,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Learn All 24 Colors!",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepInk
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    // Selected color spotlight card
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = selectedLearningColor.color.copy(alpha = 0.16f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, selectedLearningColor.color, RoundedCornerShape(20.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .background(selectedLearningColor.color)
                                    .border(3.dp, Color.White, CircleShape)
                            )
                            Spacer(Modifier.width(14.dp))
                            Column {
                                Text(
                                    text = selectedLearningColor.name,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DeepInk
                                )
                                Text(
                                    text = selectedLearningColor.funExample,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF424760)
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(14.dp))

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        PencilPalette.pencils.forEach { pencil ->
                            val active = pencil.id == selectedLearningColor.id
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(pencil.color)
                                    .border(
                                        width = if (active) 4.dp else 2.dp,
                                        color = if (active) DeepInk else Color(0xFFD6D2E4),
                                        shape = CircleShape
                                    )
                                    .clickable {
                                        selectedLearningColor = pencil
                                        onPlayColorTapSound()
                                    }
                                    .testTag("learn_color_${pencil.id}")
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun StatHighlightCard(
    label: String,
    value: String,
    accent: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(26.dp))
            }
            Spacer(Modifier.height(8.dp))
            Text(text = value, style = MaterialTheme.typography.headlineLarge, color = DeepInk)
            Text(text = label, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF5A607A))
        }
    }
}
