package com.example.noutaylanefzaoui.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.platform.LocalContext
import com.example.noutaylanefzaoui.data.QuestionCategory
import com.example.noutaylanefzaoui.data.QuestionDataSource
import com.example.noutaylanefzaoui.ui.utils.adaptiveCardHeight
import com.example.noutaylanefzaoui.ui.utils.adaptiveGridColumns
import com.example.noutaylanefzaoui.ui.utils.rememberWindowSizeClass
import com.example.noutaylanefzaoui.viewmodel.QuizViewModel

@Composable
fun CategorySelectScreen(
    quizViewModel: QuizViewModel,
    onCategorySelected: (QuestionCategory) -> Unit
) {
    val categories = QuestionDataSource.getAllCategories()
    val windowSizeClass = rememberWindowSizeClass()
    val gridColumns = adaptiveGridColumns()
    val cardHeight = adaptiveCardHeight()
    val uiState by quizViewModel.uiState.collectAsState()
    val isDarkMode = uiState.isDarkMode ?: androidx.compose.foundation.isSystemInDarkTheme()

    var showComingSoonDialog by remember { mutableStateOf<QuestionCategory?>(null) }

    if (showComingSoonDialog != null) {
        AlertDialog(
            onDismissRequest = { showComingSoonDialog = null },
            confirmButton = {
                TextButton(onClick = { showComingSoonDialog = null }) {
                    Text("OK", color = Color(0xFFD4845A))
                }
            },
            title = { Text(text = "Coming Soon") },
            text = { Text(text = "The ${showComingSoonDialog?.displayName} category is coming soon! Stay tuned for more Tunisian heritage questions.") },
            containerColor = if (isDarkMode) Color(0xFF415A77) else Color(0xFFFDF5E6),
            titleContentColor = if (isDarkMode) Color.White else Color(0xFF1A5276),
            textContentColor = if (isDarkMode) Color.White.copy(alpha = 0.8f) else Color(0xFF3E2723)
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Select Category",
                style = if (windowSizeClass.isExpanded)
                    MaterialTheme.typography.displaySmall
                else
                    MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(16.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(gridColumns),
                horizontalArrangement = Arrangement.spacedBy(
                    space = if (windowSizeClass.isCompact) 12.dp else 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(
                    space = if (windowSizeClass.isCompact) 12.dp else 16.dp
                ),
                modifier = Modifier.fillMaxSize()
            ) {
                items(categories) { category ->
                    AdaptiveCategoryCard(
                        category = category,
                        onClick = {
                            if (category == QuestionCategory.PUNIC) {
                                onCategorySelected(category)
                            } else {
                                showComingSoonDialog = category
                            }
                        },
                        cardHeight = cardHeight,
                        isCompact = windowSizeClass.isCompact,
                        isDarkMode = isDarkMode
                    )
                }
            }
        }
    }
}

@Composable
fun AdaptiveCategoryCard(
    category: QuestionCategory,
    onClick: () -> Unit,
    cardHeight: androidx.compose.ui.unit.Dp,
    isCompact: Boolean,
    isDarkMode: Boolean = false
) {
    val isAvailable = category == QuestionCategory.PUNIC

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = cardHeight)
            .clip(RoundedCornerShape(if (isCompact) 12.dp else 16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(if (isCompact) 12.dp else 16.dp),
        color = if (isDarkMode) Color(0xFF415A77).copy(alpha = 0.9f) else Color(0xFFE8D5B7).copy(alpha = 0.9f),
        shadowElevation = if (isCompact) 4.dp else 8.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(if (isCompact) 12.dp else 16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = category.icon,
                fontSize = if (isCompact) 32.sp else 40.sp
            )
            Text(
                text = category.displayName,
                style = if (isCompact)
                    MaterialTheme.typography.titleMedium
                else
                    MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = if (isDarkMode) Color.White else Color(0xFF1A5276),
                textAlign = TextAlign.Center
            )
            Text(
                text = category.description,
                style = if (isCompact)
                    MaterialTheme.typography.bodySmall
                else
                    MaterialTheme.typography.bodyMedium,
                color = if (isDarkMode) Color.White.copy(alpha = 0.7f) else Color(0xFF3E2723),
                textAlign = TextAlign.Center,
                maxLines = if (isCompact) 2 else 3
            )
            
            if (!isAvailable) {
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    color = Color(0xFFD4845A).copy(alpha = 0.2f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = "🔒 Coming Soon",
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFD4845A),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}