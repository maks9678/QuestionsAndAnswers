package org.example.project.data.dto

import kotlinx.serialization.Serializable
import org.example.project.domain.model.BlockQualifier

@Serializable
data class QuestionDto(
    val id:Int,
    val block: String,
    val question:String,
    val kotlinAnswer: String,
    val javaAnswer:String,
)
