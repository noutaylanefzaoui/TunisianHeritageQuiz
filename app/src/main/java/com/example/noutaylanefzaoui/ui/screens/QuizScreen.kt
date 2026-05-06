package com.example.noutaylanefzaoui.ui.screens

import android.view.SoundEffectConstants
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.noutaylanefzaoui.viewmodel.QuizViewModel
import com.example.noutaylanefzaoui.ui.utils.rememberWindowSizeClass

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    quizViewModel: QuizViewModel,
    onQuizComplete: (Int, Int, Int) -> Unit,
    onBackPressed: () -> Unit
) {
    val uiState by quizViewModel.uiState.collectAsStateWithLifecycle()
    val currentQuestion = quizViewModel.getCurrentQuestion()
    val windowSizeClass = rememberWindowSizeClass()
    val haptic = LocalHapticFeedback.current
    val view = LocalView.current
    val isDarkMode = uiState.isDarkMode ?: androidx.compose.foundation.isSystemInDarkTheme()

    // Adaptive values based on screen size
    val contentPadding = if (windowSizeClass.isCompact) 16.dp else 24.dp
    val questionFontSize = if (windowSizeClass.isCompact) 24.sp else 32.sp
    val optionButtonHeight = if (windowSizeClass.isCompact) 56.dp else 64.dp
    val imageHeight = if (windowSizeClass.isCompact) 200.dp else 280.dp

    // Watch for quiz completion
    LaunchedEffect(uiState.quizCompleted) {
        if (uiState.quizCompleted) {
            onQuizComplete(
                uiState.finalPercentage,
                uiState.score,
                uiState.questions.size
            )
        }
    }

    // Haptic feedback when answer is revealed
    LaunchedEffect(uiState.isAnswerRevealed) {
        if (uiState.isAnswerRevealed && uiState.isHapticEnabled) {
            if (quizViewModel.isSelectedAnswerCorrect()) {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            } else {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Tunisian Heritage Quiz",
                        color = Color.White,
                        fontSize = if (windowSizeClass.isCompact) 18.sp else 22.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_menu_revert),
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = if (isDarkMode) Color(0xFF0D1B2A) else Color(0xFF1A5276)
                ),
                actions = {
                    if (uiState.isTimerEnabled && !uiState.isAnswerRevealed) {
                        Surface(
                            modifier = Modifier.padding(end = 16.dp),
                            shape = RoundedCornerShape(8.dp),
                            color = if (uiState.timeRemaining <= 5) Color.Red else Color(0xFFD4845A)
                        ) {
                            Text(
                                text = "${uiState.timeRemaining}s",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = if (windowSizeClass.isCompact) 14.sp else 16.sp
                            )
                        }
                    }
                }
            )
        },
        containerColor = if (isDarkMode) Color(0xFF1B263B) else Color(0xFF2A7FAA)
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(contentPadding),
            verticalArrangement = Arrangement.spacedBy(if (windowSizeClass.isCompact) 16.dp else 20.dp)
        ) {
            // Progress indicator and score
            item {
                LinearProgressIndicator(
                    progress = (uiState.currentQuestionIndex + 1).toFloat() / uiState.questions.size.toFloat(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (windowSizeClass.isCompact) 8.dp else 10.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = Color(0xFFD4845A),
                    trackColor = if (isDarkMode) Color(0xFF415A77) else MaterialTheme.colorScheme.surfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Question ${uiState.currentQuestionIndex + 1} / ${uiState.questions.size}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                    Text(
                        text = "Score: ${uiState.score}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Question image
            currentQuestion?.let { question ->
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(if (windowSizeClass.isCompact) 12.dp else 16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isDarkMode) Color(0xFF415A77) else Color(0xFFE8D5B7)
                        )
                    ) {
                        if (question.imageResourceId != android.R.drawable.ic_menu_gallery && question.imageResourceId != 0) {
                            androidx.compose.foundation.Image(
                                painter = painterResource(id = question.imageResourceId),
                                contentDescription = question.questionText,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(imageHeight)
                                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(imageHeight),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "🏛️",
                                        fontSize = if (windowSizeClass.isCompact) 48.sp else 64.sp
                                    )
                                    Text(
                                        text = question.category.displayName,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (isDarkMode) Color.White else Color(0xFF1A5276),
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }

                // Question text
                item {
                    Text(
                        text = question.questionText,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = Color.White,
                        fontSize = questionFontSize,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                // Options
                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(
                            if (windowSizeClass.isCompact) 12.dp else 16.dp
                        )
                    ) {
                        question.options.forEachIndexed { index, option ->
                            QuizOptionButton(
                                optionText = option,
                                isSelected = uiState.selectedOptionIndex == index,
                                isRevealed = uiState.isAnswerRevealed,
                                isCorrect = index == question.correctAnswerIndex,
                                onClick = {
                                    if (!uiState.isAnswerRevealed) {
                                        if (uiState.isSoundEnabled) view.playSoundEffect(SoundEffectConstants.CLICK)
                                        if (uiState.isHapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                        quizViewModel.selectOption(index)
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                buttonHeight = optionButtonHeight,
                                isCompact = windowSizeClass.isCompact,
                                isDarkMode = isDarkMode
                            )
                        }
                    }
                }

                // Submit Button
                item {
                    if (!uiState.isAnswerRevealed) {
                        Button(
                            onClick = {
                                if (uiState.isSoundEnabled) view.playSoundEffect(SoundEffectConstants.CLICK)
                                if (uiState.isHapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                quizViewModel.submitAnswer()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(optionButtonHeight)
                                .padding(top = 8.dp),
                            enabled = uiState.selectedOptionIndex != null,
                            shape = RoundedCornerShape(if (windowSizeClass.isCompact) 12.dp else 16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFD4845A),
                                contentColor = Color.White,
                                disabledContainerColor = Color(0xFFD4845A).copy(alpha = 0.4f)
                            )
                        ) {
                            Text(
                                text = "SUBMIT ANSWER",
                                fontWeight = FontWeight.Bold,
                                fontSize = if (windowSizeClass.isCompact) 18.sp else 20.sp
                            )
                        }
                    }
                }

                // Explanation after answer
                if (uiState.showExplanation) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = if (quizViewModel.isSelectedAnswerCorrect())
                                    Color(0xFF4CAF50).copy(alpha = 0.2f)
                                else
                                    Color(0xFFF44336).copy(alpha = 0.2f)
                            ),
                            shape = RoundedCornerShape(if (windowSizeClass.isCompact) 12.dp else 16.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(
                                    if (windowSizeClass.isCompact) 16.dp else 20.dp
                                )
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = if (quizViewModel.isSelectedAnswerCorrect()) "✓" else "✗",
                                        fontSize = if (windowSizeClass.isCompact) 24.sp else 32.sp,
                                        color = if (quizViewModel.isSelectedAnswerCorrect()) Color(0xFF4CAF50) else Color(0xFFF44336)
                                    )
                                    Text(
                                        text = if (quizViewModel.isSelectedAnswerCorrect()) "Correct!" else "Incorrect",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (quizViewModel.isSelectedAnswerCorrect()) Color(0xFF4CAF50) else Color(0xFFF44336)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = question.explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (isDarkMode) Color.White else Color(0xFF3E2723)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuizOptionButton(
    optionText: String,
    isSelected: Boolean,
    isRevealed: Boolean,
    isCorrect: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    buttonHeight: androidx.compose.ui.unit.Dp = 56.dp,
    isCompact: Boolean = true,
    isDarkMode: Boolean = false
) {
    val backgroundColor = when {
        isRevealed && isCorrect -> Color(0xFF4CAF50).copy(alpha = 0.3f)
        isRevealed && isSelected && !isCorrect -> Color(0xFFF44336).copy(alpha = 0.3f)
        isSelected -> Color(0xFFD4845A).copy(alpha = 0.5f)
        else -> if (isDarkMode) Color(0xFF415A77).copy(alpha = 0.8f) else Color(0xFFE8D5B7).copy(alpha = 0.8f)
    }

    val borderColor = when {
        isRevealed && isCorrect -> Color(0xFF4CAF50)
        isRevealed && isSelected && !isCorrect -> Color(0xFFF44336)
        isSelected -> Color(0xFFD4845A)
        else -> Color.Transparent
    }

    val textColor = when {
        isRevealed && isCorrect -> Color(0xFF4CAF50)
        isRevealed && isSelected && !isCorrect -> Color(0xFFF44336)
        isDarkMode -> Color.White
        else -> Color(0xFF1A5276)
    }

    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(buttonHeight),
        shape = RoundedCornerShape(if (isCompact) 12.dp else 16.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = backgroundColor
        ),
        border = ButtonDefaults.outlinedButtonBorder.copy(
            brush = androidx.compose.ui.graphics.SolidColor(borderColor),
            width = if (isSelected || (isRevealed && (isCorrect || isSelected))) 2.dp else 0.dp
        )
    ) {
        Text(
            text = optionText,
            style = MaterialTheme.typography.bodyLarge,
            color = textColor,
            fontWeight = if (isSelected || (isRevealed && isCorrect)) FontWeight.Bold else FontWeight.Normal,
            fontSize = if (isCompact) 14.sp else 16.sp,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}