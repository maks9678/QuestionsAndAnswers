package org.example.project.data.datasource

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import org.example.project.domain.model.QuestionProgress
import kotlin.collections.plus

interface ProgressDataSource {
    fun observeAllProgress(): Flow<List<QuestionProgress>>
    suspend fun recordAnswer(questionId: Int, isCorrect: Boolean)
}

class InMemoryProgressDataSource : ProgressDataSource {
    private val _progressMap = MutableStateFlow<Map<Int, QuestionProgress>>(emptyMap())

    override fun observeAllProgress(): Flow<List<QuestionProgress>> {
        return _progressMap.map { it.values.toList() }
    }

    override suspend fun recordAnswer(questionId: Int, isCorrect: Boolean) {
        _progressMap.update { currentMap ->
            val old = currentMap[questionId] ?: QuestionProgress(
                idQuestion = questionId,
                counterTrue = 0,
                counterFalse = 0,
                isStudied = false
            )
            val newTrue = if (isCorrect) old.counterTrue + 1 else old.counterTrue
            val newFalse = if (!isCorrect) old.counterFalse + 1 else old.counterFalse

            val updated = old.copy(
                counterTrue = newTrue,
                counterFalse = newFalse,
                isStudied = newTrue >= 2
            )
            currentMap + (questionId to updated)
        }
    }
}

