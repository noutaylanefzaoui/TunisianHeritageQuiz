package com.example.noutaylanefzaoui.data

data class Question(
    val questionText: String,
    val imageResourceId: Int,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val difficulty: Difficulty,
    val explanation: String,
    val category: QuestionCategory
)

enum class Difficulty {
    EASY,
    MEDIUM,
    HARD
}

enum class QuestionCategory(
    val displayName: String,
    val icon: String,
    val description: String
) {
    ROMAN(
        displayName = "Roman Heritage",
        icon = "🏛️",
        description = "Amphitheaters, temples, and Roman architecture"
    ),
    ISLAMIC(
        displayName = "Islamic Heritage",
        icon = "🕌",
        description = "Mosques, madrasas, and Islamic architecture"
    ),
    PUNIC(
        displayName = "Punic & Pre-Roman",
        icon = "🏺",
        description = "Carthage, Hannibal, and Phoenician heritage"
    ),
    MODERN(
        displayName = "Modern Heritage",
        icon = "🏢",
        description = "20th century monuments and architecture"
    ),
    NATURAL(
        displayName = "Natural & Mixed Sites",
        icon = "🌿",
        description = "National parks and UNESCO natural sites"
    ),
    CITIES(
        displayName = "Historic Cities",
        icon = "🌆",
        description = "Medinas and historic urban centers"
    )
}