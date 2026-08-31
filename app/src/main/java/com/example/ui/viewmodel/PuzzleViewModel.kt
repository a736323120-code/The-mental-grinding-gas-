package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.PuzzleRepository
import com.example.model.Difficulty
import com.example.model.Puzzle
import com.example.model.PuzzleType
import com.example.model.UserProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class AppScreen {
    HOME,
    LEVEL_SELECT,
    GAME,
    STATS,
    DAILY_CHALLENGE,
    ASMR_RELAX
}

class PuzzleViewModel : ViewModel() {
    private val _currentScreen = MutableStateFlow(AppScreen.HOME)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _userProgress = MutableStateFlow(UserProgress())
    val userProgress: StateFlow<UserProgress> = _userProgress.asStateFlow()

    private val _selectedPuzzle = MutableStateFlow<Puzzle?>(null)
    val selectedPuzzle: StateFlow<Puzzle?> = _selectedPuzzle.asStateFlow()

    private val _currentHintIndex = MutableStateFlow(0)
    val currentHintIndex: StateFlow<Int> = _currentHintIndex.asStateFlow()

    private val _selectedCategoryFilter = MutableStateFlow<PuzzleType?>(null)
    val selectedCategoryFilter: StateFlow<PuzzleType?> = _selectedCategoryFilter.asStateFlow()

    private val _selectedDifficultyFilter = MutableStateFlow<Difficulty?>(null)
    val selectedDifficultyFilter: StateFlow<Difficulty?> = _selectedDifficultyFilter.asStateFlow()

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun selectPuzzle(puzzle: Puzzle) {
        _selectedPuzzle.value = puzzle
        _currentHintIndex.value = 0
        _currentScreen.value = AppScreen.GAME
    }

    fun getFilteredPuzzles(): List<Puzzle> {
        return PuzzleRepository.puzzles.filter { puzzle ->
            val catMatch = _selectedCategoryFilter.value == null || puzzle.type == _selectedCategoryFilter.value
            val diffMatch = _selectedDifficultyFilter.value == null || puzzle.difficulty == _selectedDifficultyFilter.value
            catMatch && diffMatch
        }
    }

    fun setCategoryFilter(type: PuzzleType?) {
        _selectedCategoryFilter.value = type
    }

    fun setDifficultyFilter(diff: Difficulty?) {
        _selectedDifficultyFilter.value = diff
    }

    fun useHint(): Boolean {
        val puzzle = _selectedPuzzle.value ?: return false
        val currentIdx = _currentHintIndex.value
        if (currentIdx < puzzle.hints.size) {
            val cost = 15
            if (_userProgress.value.coins >= cost) {
                _userProgress.update { it.copy(coins = it.coins - cost) }
                _currentHintIndex.value = currentIdx + 1
                return true
            }
        }
        return false
    }

    fun submitAnswer(userAnswer: String): Boolean {
        val puzzle = _selectedPuzzle.value ?: return false
        val isCorrect = userAnswer.trim().equals(puzzle.correctAnswer.trim(), ignoreCase = true)

        if (isCorrect) {
            val rewardCoins = puzzle.difficulty.coinReward
            val rewardScore = puzzle.difficulty.coinReward * 10
            // Calculate stars based on hints used (0 hints = 3 stars, 1 hint = 2 stars, 2+ hints = 1 star)
            val hintsUsed = _currentHintIndex.value
            val stars = when {
                hintsUsed == 0 -> 3
                hintsUsed == 1 -> 2
                else -> 1
            }

            _userProgress.update { current ->
                val completed = current.completedLevels + puzzle.id
                val existingStars = current.levelStars[puzzle.id] ?: 0
                val bestStars = maxOf(existingStars, stars)
                val newStarsMap = current.levelStars + (puzzle.id to bestStars)

                current.copy(
                    completedLevels = completed,
                    levelStars = newStarsMap,
                    coins = current.coins + rewardCoins,
                    score = current.score + rewardScore,
                    currentStreak = current.currentStreak + 1
                )
            }
        }
        return isCorrect
    }

    fun resetProgress() {
        _userProgress.value = UserProgress()
    }
}
