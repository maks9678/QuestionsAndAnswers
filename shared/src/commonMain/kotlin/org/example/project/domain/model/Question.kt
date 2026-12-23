package org.example.project.domain.model

data class Question(
    val id: Int,
    val textQuestion: String,
    val block: BlockQualifier,
    val answerKotlin: String,
    val answerJava: String,
)
