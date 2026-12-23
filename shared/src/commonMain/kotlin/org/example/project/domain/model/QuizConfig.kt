package org.example.project.domain.model

data class QuizConfig(
    val listBlock: Set<BlockQualifier>,
    val quantityQuestion: Int,
    val quantityVariantAnswer: Int,
    val isOnlyError: Boolean,

    )

enum class BlockQualifier {

}
