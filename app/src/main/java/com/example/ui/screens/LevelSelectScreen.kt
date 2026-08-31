package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.Difficulty
import com.example.model.PuzzleType
import com.example.model.UserProgress
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.PuzzleViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LevelSelectScreen(
    viewModel: PuzzleViewModel,
    userProgress: UserProgress
) {
    val selectedCategory by viewModel.selectedCategoryFilter.collectAsState()
    val selectedDifficulty by viewModel.selectedDifficultyFilter.collectAsState()
    val puzzles = viewModel.getFilteredPuzzles()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("اختر لغز التحدي", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.navigateTo(AppScreen.HOME) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Difficulty Filter Row
            ScrollableTabRow(
                selectedTabIndex = when (selectedDifficulty) {
                    null -> 0
                    Difficulty.EASY -> 1
                    Difficulty.MEDIUM -> 2
                    Difficulty.HARD -> 3
                    Difficulty.EXPERT -> 4
                },
                edgePadding = 0.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Tab(
                    selected = selectedDifficulty == null,
                    onClick = { viewModel.setDifficultyFilter(null) },
                    text = { Text("الكل") }
                )
                Tab(
                    selected = selectedDifficulty == Difficulty.EASY,
                    onClick = { viewModel.setDifficultyFilter(Difficulty.EASY) },
                    text = { Text("سهل") }
                )
                Tab(
                    selected = selectedDifficulty == Difficulty.MEDIUM,
                    onClick = { viewModel.setDifficultyFilter(Difficulty.MEDIUM) },
                    text = { Text("متوسط") }
                )
                Tab(
                    selected = selectedDifficulty == Difficulty.HARD,
                    onClick = { viewModel.setDifficultyFilter(Difficulty.HARD) },
                    text = { Text("صعب") }
                )
                Tab(
                    selected = selectedDifficulty == Difficulty.EXPERT,
                    onClick = { viewModel.setDifficultyFilter(Difficulty.EXPERT) },
                    text = { Text("خبير") }
                )
            }

            // Puzzles List
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(puzzles) { puzzle ->
                    val isCompleted = userProgress.completedLevels.contains(puzzle.id)
                    val stars = userProgress.levelStars[puzzle.id] ?: 0

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.selectPuzzle(puzzle) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isCompleted)
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                            else
                                MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(
                                            when (puzzle.difficulty) {
                                                Difficulty.EASY -> Color(0xFF10B981).copy(alpha = 0.2f)
                                                Difficulty.MEDIUM -> Color(0xFF3B82F6).copy(alpha = 0.2f)
                                                Difficulty.HARD -> Color(0xFFF59E0B).copy(alpha = 0.2f)
                                                Difficulty.EXPERT -> Color(0xFFEF4444).copy(alpha = 0.2f)
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${puzzle.id}",
                                        fontWeight = FontWeight.Bold,
                                        color = when (puzzle.difficulty) {
                                            Difficulty.EASY -> Color(0xFF059669)
                                            Difficulty.MEDIUM -> Color(0xFF2563EB)
                                            Difficulty.HARD -> Color(0xFFD97706)
                                            Difficulty.EXPERT -> Color(0xFFDC2626)
                                        }
                                    )
                                }

                                Column {
                                    Text(
                                        text = puzzle.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                                        ) {
                                            Text(
                                                text = puzzle.difficulty.titleAr,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                                style = MaterialTheme.typography.labelSmall
                                            )
                                        }
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                                        ) {
                                            Text(
                                                text = puzzle.type.titleAr,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                                style = MaterialTheme.typography.labelSmall
                                            )
                                        }
                                    }
                                }
                            }

                            // Stars indicator
                            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                repeat(3) { index ->
                                    Icon(
                                        imageVector = if (index < stars) Icons.Default.Star else Icons.Default.StarBorder,
                                        contentDescription = "Star",
                                        tint = if (index < stars) Color(0xFFF59E0B) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
