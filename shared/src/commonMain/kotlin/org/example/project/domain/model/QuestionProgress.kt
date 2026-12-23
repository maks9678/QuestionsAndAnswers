package org.example.project.domain.model

data class QuestionProgress(
    val idQuestion: Int,
    val counterTrue: Int,
    val counterFalse: Int,
    val isStudied: Boolean,
)
