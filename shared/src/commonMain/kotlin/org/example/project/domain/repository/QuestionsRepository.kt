package org.example.project.domain.repository

import kotlinx.coroutines.flow.Flow
import org.example.project.domain.model.Question
import org.example.project.domain.model.QuestionProgress

interface QuestionsRepository {
    suspend fun getQuestions(): List<Question>
    fun flowForProgress(): Flow<List<QuestionProgress>>
    fun observeProgressById(questionId: Int): Flow<QuestionProgress?>

    suspend fun recordAnswer(questionId: Int, isCorrect: Boolean)
}