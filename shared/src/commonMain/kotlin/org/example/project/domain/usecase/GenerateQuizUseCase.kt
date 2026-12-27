package org.example.project.domain.usecase

import kotlinx.coroutines.flow.first
import org.example.project.domain.model.AnswerOption
import org.example.project.domain.model.QuizConfig
import org.example.project.domain.model.QuizQuestion
import org.example.project.domain.repository.QuestionsRepository

class GenerateQuizUseCase(
    private val repository: QuestionsRepository
) {

    suspend operator fun invoke(config: QuizConfig): List<QuizQuestion> {
        val allQuestions = repository.getQuestions()
        val afterErrorFilter = if (config.isOnlyError) {
            val errorIds =
                repository.flowForProgress().first()
                    .filter { it.counterFalse > 0 || !it.isStudied }
                    .map { it.idQuestion }
                    .toSet()
            allQuestions.filter { it.id in errorIds }
        } else {
            allQuestions
        }
        val filteredByBlock = if (config.listBlock.isEmpty()) afterErrorFilter
        else {
            afterErrorFilter
                .filter { it.block in config.listBlock }

        }
        val selectedQuestions = filteredByBlock.shuffled().take(config.quantityQuestion)

        return selectedQuestions.map { targetQuestion ->
            val wrongCount = (config.quantityVariantAnswer - 1).coerceAtLeast(1)
            val sameBlock =
                allQuestions.filter { it.block == targetQuestion.block && it.id != targetQuestion.id }
                    .shuffled()
            val donors =
                (sameBlock + allQuestions.filter { it.id != targetQuestion.id && it !in sameBlock }
                    .shuffled())
                    .take(wrongCount)
            val correctOption = AnswerOption(
                id = targetQuestion.id,
                textAnswer = formatOptionText(targetQuestion.answerKotlin),
                isCorrect = true,
            )
            val wrongOptions = donors.map { donor ->
                AnswerOption(
                    id = donor.id,
                    textAnswer = formatOptionText(donor.answerKotlin),
                    isCorrect = false,
                )
            }
            val allOptions = (wrongOptions + correctOption).shuffled()
            QuizQuestion(
                question = targetQuestion,
                listOptionsAnswer = allOptions
            )
        }
    }

    private fun formatOptionText(raw: String): String {
        return if (raw.length > 220) raw.take(220).trimEnd() + "..." else raw
    }
}