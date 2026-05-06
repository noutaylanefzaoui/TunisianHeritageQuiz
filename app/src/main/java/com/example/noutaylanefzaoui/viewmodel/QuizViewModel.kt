package com.example.noutaylanefzaoui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noutaylanefzaoui.data.Difficulty
import com.example.noutaylanefzaoui.data.Question
import com.example.noutaylanefzaoui.data.QuestionCategory
import com.example.noutaylanefzaoui.data.QuestionDataSource
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizUiState(
    val isLoading: Boolean = true,
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isAnswerRevealed: Boolean = false,
    val showExplanation: Boolean = false,
    val timeRemaining: Int = 15,
    val isTimerEnabled: Boolean = true,
    val quizCompleted: Boolean = false,
    val finalPercentage: Int = 0,
    val selectedDifficulty: Difficulty? = null,
    val selectedCategory: QuestionCategory? = null,
    val totalQuestionsAnswered: Int = 0,
    val isDarkMode: Boolean? = null,
    val isSoundEnabled: Boolean = true,
    val isHapticEnabled: Boolean = true,
    val isGlobalTimerEnabled: Boolean = true
)

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    private var timerJob: kotlinx.coroutines.Job? = null

    fun startQuiz(category: QuestionCategory, difficulty: Difficulty?, enableTimer: Boolean) {
        viewModelScope.launch {
            val questions = QuestionDataSource.getQuestions(category, difficulty)

            _uiState.update {
                it.copy(
                    isLoading = false,
                    questions = questions,
                    currentQuestionIndex = 0,
                    score = 0,
                    selectedOptionIndex = null,
                    isAnswerRevealed = false,
                    showExplanation = false,
                    timeRemaining = 15,
                    isTimerEnabled = enableTimer,
                    quizCompleted = false,
                    finalPercentage = 0,
                    selectedDifficulty = difficulty,
                    selectedCategory = category,
                    totalQuestionsAnswered = 0
                )
            }

            if (enableTimer) startTimer()
        }
    }

    fun toggleDarkMode() {
        _uiState.update { 
            val current = it.isDarkMode ?: false
            it.copy(isDarkMode = !current)
        }
    }

    fun toggleSound() {
        _uiState.update { it.copy(isSoundEnabled = !it.isSoundEnabled) }
    }

    fun toggleHaptics() {
        _uiState.update { it.copy(isHapticEnabled = !it.isHapticEnabled) }
    }

    fun toggleGlobalTimer() {
        _uiState.update { it.copy(isGlobalTimerEnabled = !it.isGlobalTimerEnabled) }
    }

    private fun startTimer() {
        stopTimer()
        timerJob = viewModelScope.launch {
            while (_uiState.value.timeRemaining > 0 &&
                !_uiState.value.isAnswerRevealed &&
                !_uiState.value.quizCompleted) {
                delay(1000L)
                _uiState.update { state ->
                    if (!state.isAnswerRevealed && !state.quizCompleted && state.timeRemaining > 0) {
                        state.copy(timeRemaining = state.timeRemaining - 1)
                    } else state
                }
            }

            if (_uiState.value.timeRemaining == 0 &&
                !_uiState.value.isAnswerRevealed &&
                !_uiState.value.quizCompleted) {
                handleTimeOut()
            }
        }
    }

    private fun handleTimeOut() {
        _uiState.update { it.copy(isAnswerRevealed = true, showExplanation = true) }
        viewModelScope.launch {
            delay(2000L)
            nextQuestion()
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    fun selectOption(index: Int) {
        if (_uiState.value.isAnswerRevealed) return
        _uiState.update { it.copy(selectedOptionIndex = index) }
    }

    fun submitAnswer() {
        val currentState = _uiState.value
        val selectedIndex = currentState.selectedOptionIndex ?: return
        if (currentState.isAnswerRevealed) return
        
        stopTimer()

        val currentQuestion = currentState.questions[currentState.currentQuestionIndex]
        val isCorrect = selectedIndex == currentQuestion.correctAnswerIndex
        val newScore = if (isCorrect) currentState.score + 10 else currentState.score

        _uiState.update {
            it.copy(
                isAnswerRevealed = true,
                showExplanation = true,
                score = newScore,
                totalQuestionsAnswered = it.totalQuestionsAnswered + 1
            )
        }

        viewModelScope.launch {
            delay(2500L)
            nextQuestion()
        }
    }

    private fun nextQuestion() {
        val currentState = _uiState.value
        val nextIndex = currentState.currentQuestionIndex + 1

        if (nextIndex < currentState.questions.size) {
            _uiState.update {
                it.copy(
                    currentQuestionIndex = nextIndex,
                    selectedOptionIndex = null,
                    isAnswerRevealed = false,
                    showExplanation = false,
                    timeRemaining = 15
                )
            }
            if (currentState.isTimerEnabled) startTimer()
        } else {
            val maxScore = currentState.questions.size * 10
            val finalPercentage = if (maxScore > 0) (currentState.score * 100) / maxScore else 0
            _uiState.update { it.copy(quizCompleted = true, finalPercentage = finalPercentage) }
            stopTimer()
        }
    }

    fun getCurrentQuestion(): Question? {
        val state = _uiState.value
        return if (state.currentQuestionIndex < state.questions.size) {
            state.questions[state.currentQuestionIndex]
        } else null
    }

    fun isSelectedAnswerCorrect(): Boolean {
        val selectedIndex = _uiState.value.selectedOptionIndex ?: return false
        val currentQuestion = getCurrentQuestion() ?: return false
        return selectedIndex == currentQuestion.correctAnswerIndex
    }

    fun resetQuiz() {
        stopTimer()
        _uiState.value = QuizUiState(isDarkMode = _uiState.value.isDarkMode)
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }
}