package org.example.project.data.mapper

import org.example.project.data.dto.QuestionDto
import org.example.project.domain.model.BlockQualifier
import org.example.project.domain.model.Question

fun QuestionDto.toDomain(): Question {
    return Question(
        id = id,
        textQuestion = question,
        block = block.toBlockQuestion(),
        answerKotlin = kotlinAnswer,
        answerJava = javaAnswer,
    )
}
private fun String.toBlockQuestion(): BlockQualifier{
    val trimmed = this.trim()
    return when{
        trimmed.startsWith("Блок 1") -> BlockQualifier.KOTLIN
        trimmed.startsWith("Блок 2") -> BlockQualifier.ANDROID
        trimmed.startsWith("Блок 3") -> BlockQualifier.COROUTINES
        trimmed.startsWith("Блок 4") -> BlockQualifier.UI
        trimmed.startsWith("Блок 5") -> BlockQualifier.ARCHITECTURE
        trimmed.startsWith("Блок 6") -> BlockQualifier.DATABASE
        trimmed.startsWith("Блок 7") -> BlockQualifier.MEMORY
        else -> BlockQualifier.OTHER
    }
}

