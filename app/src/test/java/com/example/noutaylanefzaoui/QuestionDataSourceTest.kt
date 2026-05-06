package com.example.noutaylanefzaoui

import com.example.noutaylanefzaoui.data.QuestionCategory
import com.example.noutaylanefzaoui.data.QuestionDataSource
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestionDataSourceTest {

    @Test
    fun `getAllCategories returns all categories`() {
        val categories = QuestionDataSource.getAllCategories()
        assertTrue(categories.contains(QuestionCategory.PUNIC))
        assertTrue(categories.size >= 6)
    }

    @Test
    fun `getQuestions returns questions for a specific category`() {
        val questions = QuestionDataSource.getQuestions(QuestionCategory.PUNIC)
        assertFalse(questions.isEmpty())
        questions.forEach { 
            assertTrue(it.category == QuestionCategory.PUNIC)
        }
    }
}
