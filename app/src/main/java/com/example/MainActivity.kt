package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.PuzzleViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val viewModel: PuzzleViewModel = viewModel()
                val currentScreen by viewModel.currentScreen.collectAsState()
                val userProgress by viewModel.userProgress.collectAsState()
                val selectedPuzzle by viewModel.selectedPuzzle.collectAsState()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (currentScreen) {
                            AppScreen.HOME -> HomeScreen(viewModel = viewModel, userProgress = userProgress)
                            AppScreen.LEVEL_SELECT -> LevelSelectScreen(viewModel = viewModel, userProgress = userProgress)
                            AppScreen.GAME -> {
                                selectedPuzzle?.let { puzzle ->
                                    GameScreen(viewModel = viewModel, puzzle = puzzle)
                                } ?: HomeScreen(viewModel = viewModel, userProgress = userProgress)
                            }
                            AppScreen.STATS -> StatsScreen(viewModel = viewModel, userProgress = userProgress)
                            AppScreen.DAILY_CHALLENGE -> DailyChallengeScreen(viewModel = viewModel)
                            AppScreen.ASMR_RELAX -> AsmrRelaxScreen(viewModel = viewModel)
                        }
                    }
                }
            }
        }
    }
}
