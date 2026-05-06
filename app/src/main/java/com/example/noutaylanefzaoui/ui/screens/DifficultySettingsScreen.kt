package com.example.noutaylanefzaoui.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noutaylanefzaoui.data.Difficulty
import com.example.noutaylanefzaoui.data.QuestionCategory

import com.example.noutaylanefzaoui.viewmodel.QuizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DifficultySettingsScreen(
    quizViewModel: QuizViewModel,
    category: QuestionCategory,
    onStartQuiz: (Difficulty?, Boolean) -> Unit,
    onBackPressed: () -> Unit
) {
    val uiState by quizViewModel.uiState.collectAsState()
    val isDarkMode = uiState.isDarkMode ?: androidx.compose.foundation.isSystemInDarkTheme()
    
    var selectedDifficulty by remember { mutableStateOf<Difficulty?>(null) }
    var isTimerEnabled by remember { mutableStateOf(uiState.isGlobalTimerEnabled) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "${category.icon} ${category.displayName}",
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = if (isDarkMode) Color(0xFF0D1B2A) else Color(0xFF1A5276)
                )
            )
        },
        containerColor = if (isDarkMode) Color(0xFF1B263B) else Color(0xFF2A7FAA)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // Difficulty Selection
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = if (isDarkMode) Color(0xFF415A77).copy(alpha = 0.9f) else Color(0xFFE8D5B7)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Select Difficulty",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) Color.White else Color(0xFF1A5276)
                    )

                    // Difficulty buttons using weight to fill space evenly
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DifficultyButton(
                            text = "Easy",
                            isSelected = selectedDifficulty == Difficulty.EASY,
                            onClick = { selectedDifficulty = Difficulty.EASY },
                            isDarkMode = isDarkMode,
                            modifier = Modifier.weight(1f)
                        )

                        DifficultyButton(
                            text = "Medium",
                            isSelected = selectedDifficulty == Difficulty.MEDIUM,
                            onClick = { selectedDifficulty = Difficulty.MEDIUM },
                            isDarkMode = isDarkMode,
                            modifier = Modifier.weight(1f)
                        )

                        DifficultyButton(
                            text = "Hard",
                            isSelected = selectedDifficulty == Difficulty.HARD,
                            onClick = { selectedDifficulty = Difficulty.HARD },
                            isDarkMode = isDarkMode,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    val questionCount = if (selectedDifficulty != null) 5 else 15
                    Text(
                        text = if (selectedDifficulty == null)
                            "All difficulties ($questionCount questions)"
                        else
                            "${selectedDifficulty!!.name} mode (5 questions)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (isDarkMode) Color.White.copy(alpha = 0.7f) else Color(0xFF3E2723)
                    )
                }
            }

            // Timer Settings
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = if (isDarkMode) Color(0xFF415A77).copy(alpha = 0.9f) else Color(0xFFE8D5B7)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Timer Mode",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (isDarkMode) Color.White else Color(0xFF1A5276)
                        )
                        Text(
                            text = "15 seconds per question",
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isDarkMode) Color.White.copy(alpha = 0.7f) else Color(0xFF3E2723)
                        )
                    }
                    Switch(
                        checked = isTimerEnabled,
                        onCheckedChange = { isTimerEnabled = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color(0xFFD4845A),
                            checkedTrackColor = Color(0xFFD4845A).copy(alpha = 0.5f)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Start Button
            Button(
                onClick = { onStartQuiz(selectedDifficulty, isTimerEnabled) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(28.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD4845A)
                )
            ) {
                Text(
                    text = "START QUIZ",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun DifficultyButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFFD4845A) else if (isDarkMode) Color(0xFF1A5276).copy(alpha = 0.6f) else Color(0xFF1A5276),
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = text,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            fontSize = 14.sp
        )
    }
}