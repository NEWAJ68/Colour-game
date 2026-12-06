package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.UserSettings
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.CoralPink
import com.example.ui.theme.DeepInk
import com.example.ui.theme.MintGreen
import com.example.ui.theme.WarmCream

/**
 * Parental Controls & Offline Accessibility Screen behind a child-safe Math Gate.
 */
@Composable
fun ParentsSettingsScreen(
    settings: UserSettings,
    onToggleSound: () -> Unit,
    onSetSmartSuggestions: (Boolean) -> Unit,
    onSetHighContrast: (Boolean) -> Unit,
    onSetJumboBrush: (Boolean) -> Unit,
    onSetReducedMotion: (Boolean) -> Unit,
    onClearAllLocalData: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    var unlocked by remember { mutableStateOf(false) }
    var gateError by remember { mutableStateOf(false) }
    var confirmClearAll by remember { mutableStateOf(false) }

    val challenge = remember { Triple(6, 7, 13) } // 6 + 7 = 13
    val options = remember { listOf(11, 13, 15, 17) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFEDE7F6), WarmCream)))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ScreenHeaderBar(
            title = stringResource(R.string.parents_zone),
            subtitle = "Parental Controls & Offline Accessibility",
            onBack = onBack
        )

        if (!unlocked) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 420.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(R.string.parental_gate_title),
                            style = MaterialTheme.typography.headlineLarge,
                            color = BerryPurple
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.parental_gate_subtitle),
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFF5A607A),
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(20.dp))
                        Text(
                            text = "What is ${challenge.first} + ${challenge.second}?",
                            style = MaterialTheme.typography.displayMedium,
                            color = DeepInk
                        )
                        if (gateError) {
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Oops! Try another answer.",
                                style = MaterialTheme.typography.labelLarge,
                                color = CoralPink
                            )
                        }
                        Spacer(Modifier.height(18.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            options.forEach { ans ->
                                Button(
                                    onClick = {
                                        if (ans == challenge.third) {
                                            unlocked = true
                                            gateError = false
                                        } else {
                                            gateError = true
                                        }
                                    },
                                    shape = RoundedCornerShape(18.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = BerryPurple),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(54.dp)
                                        .testTag("parent_gate_answer_$ans")
                                ) {
                                    Text("$ans", style = MaterialTheme.typography.titleLarge)
                                }
                            }
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Audio & Learning Guide",
                            style = MaterialTheme.typography.titleLarge,
                            color = BerryPurple
                        )
                        Spacer(Modifier.height(8.dp))
                        SettingsToggleRow(
                            title = "Celebration Music & Sounds",
                            subtitle = "Play cheerful completion music only when a picture is finished",
                            checked = settings.soundEnabled,
                            onCheckedChange = { onToggleSound() },
                            tag = "toggle_sound"
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                        SettingsToggleRow(
                            title = "Smart Color Suggestions",
                            subtitle = "Show animated pointing hand and friendly natural color tips",
                            checked = settings.smartSuggestionsEnabled,
                            onCheckedChange = onSetSmartSuggestions,
                            tag = "toggle_suggestions"
                        )
                    }
                }

                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Offline Accessibility",
                            style = MaterialTheme.typography.titleLarge,
                            color = MintGreen
                        )
                        Spacer(Modifier.height(8.dp))
                        SettingsToggleRow(
                            title = "Extra-Thick High-Contrast Outlines",
                            subtitle = "Makes black coloring boundaries bolder for easier visual focus",
                            checked = settings.highContrastOutlines,
                            onCheckedChange = onSetHighContrast,
                            tag = "toggle_high_contrast"
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                        SettingsToggleRow(
                            title = "Large Pencil Tip Default",
                            subtitle = "Start each picture with a wider brush for toddlers & fine-motor ease",
                            checked = settings.jumboBrushDefault,
                            onCheckedChange = onSetJumboBrush,
                            tag = "toggle_jumbo_brush"
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                        SettingsToggleRow(
                            title = "Reduced Motion Mode",
                            subtitle = "Calm mode: turns off floating clouds, confetti, and pulsing animations",
                            checked = settings.reducedMotion,
                            onCheckedChange = onSetReducedMotion,
                            tag = "toggle_reduced_motion"
                        )
                    }
                }

                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Privacy & 100% Offline Play",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepInk
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "No accounts, no ads, no internet required. All illustrations, synthesized celebration music, stars, and saved PNG artwork stay safely on this device.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF5A607A)
                        )
                        Spacer(Modifier.height(14.dp))
                        OutlinedButton(
                            onClick = { confirmClearAll = true },
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("clear_all_data_button")
                        ) {
                            Text("Reset All Saved Artworks & Stars", color = CoralPink)
                        }
                    }
                }
            }
        }
    }

    if (confirmClearAll) {
        AlertDialog(
            onDismissRequest = { confirmClearAll = false },
            title = { Text("Reset All Local Progress?") },
            text = { Text("This will remove all saved drawings and stars stored on this device.") },
            confirmButton = {
                Button(
                    onClick = {
                        confirmClearAll = false
                        onClearAllLocalData()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CoralPink)
                ) {
                    Text("Reset Everything")
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmClearAll = false }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

@Composable
private fun SettingsToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = DeepInk)
            Text(text = subtitle, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF5A607A))
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(tag)
        )
    }
}
