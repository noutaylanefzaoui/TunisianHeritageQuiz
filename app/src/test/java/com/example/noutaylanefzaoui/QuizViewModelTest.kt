package com.example.noutaylanefzaoui

import com.example.noutaylanefzaoui.data.Difficulty
import com.example.noutaylanefzaoui.data.QuestionCategory
import com.example.noutaylanefzaoui.viewmodel.QuizViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class QuizViewModelTest {

    private lateinit var viewModel: QuizViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = QuizViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is correct`() {
        val uiState = viewModel.uiState.value
        assertEquals(0, uiState.score)
        assertEquals(0, uiState.currentQuestionIndex)
        assertEquals(null, uiState.isDarkMode)
        assertEquals(true, uiState.isSoundEnabled)
        assertEquals(true, uiState.isHapticEnabled)
        assertEquals(true, uiState.isGlobalTimerEnabled)
    }

    @Test
    fun `selecting category and difficulty updates questions`() {
        viewModel.startQuiz(QuestionCategory.PUNIC, Difficulty.EASY, true)
        val uiState = viewModel.uiState.value
        
        assertTrue(uiState.questions.isNotEmpty())
        assertEquals(QuestionCategory.PUNIC, uiState.questions[0].category)
    }

    @Test
    fun `selecting option updates selection state`() {
        viewModel.startQuiz(QuestionCategory.PUNIC, Difficulty.EASY, false)
        viewModel.selectOption(0)
        
        val uiState = viewModel.uiState.value
        assertEquals(0, uiState.selectedOptionIndex)
    }

    @Test
    fun `submitting correct answer increases score`() {
        viewModel.startQuiz(QuestionCategory.PUNIC, Difficulty.EASY, false)
        
        val correctIndex = viewModel.getCurrentQuestion()?.correctAnswerIndex ?: 0
        viewModel.selectOption(correctIndex)
        viewModel.submitAnswer()
        
        val uiState = viewModel.uiState.value
        assertTrue(uiState.score > 0)
        assertTrue(uiState.isAnswerRevealed)
    }

    @Test
    fun `toggling dark mode updates state`() {
        val initialDarkMode = viewModel.uiState.value.isDarkMode ?: false
        viewModel.toggleDarkMode()
        assertEquals(!initialDarkMode, viewModel.uiState.value.isDarkMode)
    }

    @Test
    fun `toggling settings updates state`() {
        viewModel.toggleSound()
        assertEquals(false, viewModel.uiState.value.isSoundEnabled)
        
        viewModel.toggleHaptics()
        assertEquals(false, viewModel.uiState.value.isHapticEnabled)
        
        viewModel.toggleGlobalTimer()
        assertEquals(false, viewModel.uiState.value.isGlobalTimerEnabled)
    }
}
