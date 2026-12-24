package org.example.project.domain.model


data class QuizConfig(
    val listBlock: Set<BlockQualifier>,
    val quantityQuestion: Int,
    val quantityVariantAnswer: Int,
    val isOnlyError: Boolean,

    )

enum class BlockQualifier(name: String) {
    KOTLIN("Блок 1. Kotlin и как это работает в Java"),
    ANDROID("Блок 2. Основные компоненты Android, Жизненный цикл и Context"),
    COROUTINES("Блок 3. Многопоточность, Корутины и Flow"),
    UI("Блок 4. UI-слой: База View System и подробный Jetpack Compose"),
    ARCHITECTURE("Блок 5. Архитектура, SOLID, Паттерны и Dependency Injection"),
    DATABASE("Блок 6. Сеть, Базы данных, Хранение данных и Фоновая работа"),
    MEMORY("Блок 7. Память, Производительность, Тестирование и Инструменты"),
    OTHER("неизвестный блок"),
}


