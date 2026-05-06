package com.example.noutaylanefzaoui.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.noutaylanefzaoui.viewmodel.QuizViewModel

@Composable
fun ResultScreen(
    quizViewModel: QuizViewModel,
    percentage: Int,
    score: Int,
    totalQuestions: Int,
    categoryName: String,
    onPlayAgain: () -> Unit,
    onMainMenu: () -> Unit
) {
    val uiState by quizViewModel.uiState.collectAsState()
    val isDarkMode = uiState.isDarkMode ?: androidx.compose.foundation.isSystemInDarkTheme()
    
    val maxScore = totalQuestions * 10
    val performanceMessage = when (percentage) {
        in 90..100 -> "🏆 Excellent! You're a Tunisian Heritage Expert!"
        in 75..89 -> "🎉 Great job! You know Tunisia well!"
        in 50..74 -> "👍 Good effort! Keep learning about Tunisia!"
        else -> "📚 Keep exploring Tunisia's rich heritage!"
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = when (percentage) {
                    in 90..100 -> "🏆"
                    in 75..89 -> "🎉"
                    in 50..74 -> "👍"
                    else -> "📚"
                },
                fontSize = 64.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Quiz Complete!",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Category: $categoryName",
                style = MaterialTheme.typography.titleMedium,
                color = if (isDarkMode) Color.White.copy(alpha = 0.7f) else Color(0xFFE8D5B7)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Score Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDarkMode) Color(0xFF415A77).copy(alpha = 0.9f) else Color(0xFFE8D5B7)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "$percentage%",
                        fontSize = 56.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) Color.White else Color(0xFF1A5276)
                    )

                    Divider(
                        modifier = Modifier.width(100.dp),
                        color = if (isDarkMode) Color.White.copy(alpha = 0.3f) else Color(0xFF1A5276)
                    )

                    Text(
                        text = "$score / $maxScore points",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isDarkMode) Color.White else Color(0xFF1A5276)
                    )

                    Text(
                        text = "$totalQuestions questions answered",
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (isDarkMode) Color.White.copy(alpha = 0.7f) else Color(0xFF3E2723)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Performance Message
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDarkMode) Color(0xFF0D1B2A).copy(alpha = 0.6f) else Color(0xFF1A5276).copy(alpha = 0.8f)
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = performanceMessage,
                    modifier = Modifier.padding(20.dp),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = onMainMenu,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .clip(RoundedCornerShape(28.dp)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isDarkMode) Color(0xFF415A77) else Color(0xFF1A5276)
                    )
                ) {
                    Text("MENU", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onPlayAgain,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .clip(RoundedCornerShape(28.dp)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD4845A)
                    )
                ) {
                    Text("PLAY AGAIN", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}