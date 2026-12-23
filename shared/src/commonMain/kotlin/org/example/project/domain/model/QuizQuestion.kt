package org.example.project.domain.model

data class QuizQuestion(
    val question: Question,
    val listOptionsAnswer: List<AnswerOption>,
)
