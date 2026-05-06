package com.example.noutaylanefzaoui.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brightness4
import androidx.compose.material.icons.filled.Brightness7
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noutaylanefzaoui.ui.utils.rememberWindowSizeClass
import com.example.noutaylanefzaoui.viewmodel.QuizViewModel

import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SettingsBackupRestore

@Composable
fun MainMenuScreen(
    quizViewModel: QuizViewModel,
    onStartQuiz: () -> Unit
) {
    val windowSizeClass = rememberWindowSizeClass()
    val uiState by quizViewModel.uiState.collectAsState()
    val isDarkMode = uiState.isDarkMode ?: androidx.compose.foundation.isSystemInDarkTheme()
    
    var showSettings by remember { mutableStateOf(false) }

    if (showSettings) {
        SettingsDialog(
            uiState = uiState,
            onDismiss = { showSettings = false },
            onToggleTheme = { quizViewModel.toggleDarkMode() },
            onToggleTimer = { quizViewModel.toggleGlobalTimer() },
            onToggleSound = { quizViewModel.toggleSound() },
            onToggleHaptics = { quizViewModel.toggleHaptics() },
            isDarkMode = isDarkMode
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (isDarkMode) {
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF0D1B2A), Color(0xFF1B263B))
                    )
                } else {
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF1A5276), Color(0xFF2A7FAA))
                    )
                }
            )
    ) {
        // Settings Button
        IconButton(
            onClick = { showSettings = true },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Settings",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(if (windowSizeClass.isCompact) 32.dp else 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "🏛️",
                fontSize = if (windowSizeClass.isCompact) 80.sp else 120.sp
            )

            Spacer(modifier = Modifier.height(if (windowSizeClass.isCompact) 16.dp else 24.dp))

            Text(
                text = "Tunisian Heritage Quiz",
                fontSize = if (windowSizeClass.isCompact) 28.sp else 36.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(if (windowSizeClass.isCompact) 8.dp else 12.dp))

            Text(
                text = "Test your knowledge of Tunisia's rich cultural heritage",
                fontSize = if (windowSizeClass.isCompact) 16.sp else 18.sp,
                color = Color(0xFFE8D5B7),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(if (windowSizeClass.isCompact) 48.dp else 64.dp))

            Button(
                onClick = onStartQuiz,
                modifier = Modifier
                    .fillMaxWidth(if (windowSizeClass.isExpanded) 0.5f else 1f)
                    .height(if (windowSizeClass.isCompact) 56.dp else 64.dp)
                    .clip(RoundedCornerShape(if (windowSizeClass.isCompact) 28.dp else 32.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD4845A),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "START QUIZ",
                    fontSize = if (windowSizeClass.isCompact) 20.sp else 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(if (windowSizeClass.isCompact) 16.dp else 24.dp))

            Text(
                text = "6 categories | Multiple choice | Score system",
                fontSize = if (windowSizeClass.isCompact) 14.sp else 16.sp,
                color = Color.White.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun SettingsDialog(
    uiState: com.example.noutaylanefzaoui.viewmodel.QuizUiState,
    onDismiss: () -> Unit,
    onToggleTheme: () -> Unit,
    onToggleTimer: () -> Unit,
    onToggleSound: () -> Unit,
    onToggleHaptics: () -> Unit,
    isDarkMode: Boolean
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("DONE", color = Color(0xFFD4845A), fontWeight = FontWeight.Bold)
            }
        },
        title = {
            Text(
                text = "Settings",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = if (isDarkMode) Color.White else Color(0xFF1A5276)
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                SettingRow(
                    label = "Dark Mode",
                    icon = "🌙",
                    checked = isDarkMode,
                    onCheckedChange = { onToggleTheme() },
                    isDarkMode = isDarkMode
                )
                SettingRow(
                    label = "Timer Enabled",
                    icon = "⏱️",
                    checked = uiState.isGlobalTimerEnabled,
                    onCheckedChange = { onToggleTimer() },
                    isDarkMode = isDarkMode
                )
                SettingRow(
                    label = "Sound Effects",
                    icon = "🔊",
                    checked = uiState.isSoundEnabled,
                    onCheckedChange = { onToggleSound() },
                    isDarkMode = isDarkMode
                )
                SettingRow(
                    label = "Haptic Feedback",
                    icon = "📳",
                    checked = uiState.isHapticEnabled,
                    onCheckedChange = { onToggleHaptics() },
                    isDarkMode = isDarkMode
                )
            }
        },
        containerColor = if (isDarkMode) Color(0xFF1B263B) else Color(0xFFFDF5E6),
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun SettingRow(
    label: String,
    icon: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    isDarkMode: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = icon, fontSize = 20.sp, modifier = Modifier.padding(end = 12.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = if (isDarkMode) Color.White else Color(0xFF3E2723)
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color(0xFFD4845A),
                checkedTrackColor = Color(0xFFD4845A).copy(alpha = 0.5f)
            )
        )
    }
}