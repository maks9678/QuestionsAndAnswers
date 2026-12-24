package org.example.project.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.example.project.data.datasource.LocalJsonDataSource
import org.example.project.data.datasource.ProgressDataSource
import org.example.project.data.mapper.toDomain
import org.example.project.domain.model.Question
import org.example.project.domain.model.QuestionProgress
import org.example.project.domain.repository.QuestionsRepository

class QuestionRepositoryImpl(
    private val localJsonDataSource: LocalJsonDataSource,
    private val progressDataSource: ProgressDataSource,
) : QuestionsRepository {
    private var cachedQuestion: List<Question>? = null
    private val mutex = Mutex()

    override suspend fun getQuestions(): List<Question> = mutex.withLock {
        cachedQuestion ?: localJsonDataSource.loadQuestions()
            .map { it.toDomain() }
            .also { cachedQuestion = it }
    }

    override fun flowForProgress(): Flow<List<QuestionProgress>> {
        return progressDataSource.observeAllProgress()
    }

    override fun observeProgressById(questionId: Int): Flow<QuestionProgress?> {
        return progressDataSource.observeAllProgress()
            .map { list -> list.find { it.idQuestion == questionId } }
    }

    override suspend fun recordAnswer(questionId: Int, isCorrect: Boolean) {
        progressDataSource.recordAnswer(questionId, isCorrect)
    }


}