package org.example.project.data.datasource

import kotlinx.serialization.json.Json
import org.example.project.data.dto.QuestionDto
import questionsandanswers.shared.generated.resources.Res

class LocalJsonDataSource {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun loadQuestions():List<QuestionDto>{
        val bytes = Res.readBytes("files/questions.json")
        val jsonString = bytes.decodeToString()
        return json.decodeFromString(jsonString)
    }
}