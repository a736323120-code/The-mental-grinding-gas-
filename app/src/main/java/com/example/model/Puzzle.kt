package com.example.model

enum class Difficulty(val titleAr: String, val levelMultiplier: Int, val coinReward: Int) {
    EASY("سهل", 1, 10),
    MEDIUM("متوسط", 2, 25),
    HARD("صعب", 3, 50),
    EXPERT("خبير", 5, 100)
}

enum class PuzzleType(val titleAr: String) {
    MATH("رياضيات وحساب"),
    LOGIC("منطق وتفكير جانبي"),
    WORD("كلمات ولغويات"),
    PATTERN("أنماط بصرية وذاكرة")
}

data class Puzzle(
    val id: Int,
    val title: String,
    val type: PuzzleType,
    val difficulty: Difficulty,
    val question: String,
    val options: List<String> = emptyList(), // For multiple choice, empty if text input or interactive
    val correctAnswer: String,
    val hints: List<String>, // Progressive hints (Hint 1, Hint 2, Hint 3)
    val explanation: String,
    val imageUrl: String? = null
)

data class UserProgress(
    val completedLevels: Set<Int> = emptySet(),
    val levelStars: Map<Int, Int> = emptyMap(), // levelId -> stars (1-3)
    val coins: Int = 100,
    val score: Int = 0,
    val currentStreak: Int = 0,
    val lastDailyDate: String = ""
)
