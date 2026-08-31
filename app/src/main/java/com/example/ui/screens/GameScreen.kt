package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.view.HapticFeedbackConstants
import androidx.compose.ui.platform.LocalView
import com.example.model.Puzzle
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.PuzzleViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    viewModel: PuzzleViewModel,
    puzzle: Puzzle
) {
    val view = LocalView.current
    var selectedOption by remember(puzzle) { mutableStateOf<String?>(null) }
    var textInputAnswer by remember(puzzle) { mutableStateOf("") }
    var showResultDialog by remember { mutableStateOf(false) }
    var isAnswerCorrect by remember { mutableStateOf(false) }
    var showHintDialog by remember { mutableStateOf(false) }

    val currentHintIndex by viewModel.currentHintIndex.collectAsState()
    val userProgress by viewModel.userProgress.collectAsState()

    val isSubmitEnabled = if (puzzle.options.isNotEmpty()) {
        selectedOption != null
    } else {
        textInputAnswer.isNotBlank()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(puzzle.title, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.navigateTo(AppScreen.LEVEL_SELECT) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showHintDialog = true }) {
                        Badge {
                            Icon(Icons.Default.Lightbulb, contentDescription = "Hint", tint = Color(0xFFF59E0B))
                        }
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = puzzle.difficulty.titleAr,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Text(
                                text = puzzle.type.titleAr,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = puzzle.question,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                lineHeight = 32.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    if (puzzle.options.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            puzzle.options.forEach { option ->
                                val isSelected = selectedOption == option
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { 
                                            selectedOption = option 
                                            view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                                        },
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (isSelected)
                                            MaterialTheme.colorScheme.primary
                                        else
                                            MaterialTheme.colorScheme.surface
                                    )
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(18.dp),
                                        contentAlignment = Alignment.CenterStart
                                    ) {
                                        Text(
                                            text = option,
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        OutlinedTextField(
                            value = textInputAnswer,
                            onValueChange = { textInputAnswer = it },
                            label = { Text("اكتب إجابتك هنا...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            singleLine = true
                        )
                    }
                }

                Button(
                    onClick = {
                        val answer = if (puzzle.options.isNotEmpty()) selectedOption ?: "" else textInputAnswer
                        if (answer.isNotBlank()) {
                            isAnswerCorrect = viewModel.submitAnswer(answer)
                            if (isAnswerCorrect) {
                                view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
                            } else {
                                view.performHapticFeedback(HapticFeedbackConstants.REJECT)
                            }
                            showResultDialog = true
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    enabled = isSubmitEnabled
                ) {
                    Text(text = "تحقق من الإجابة", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    if (showHintDialog) {
        AlertDialog(
            onDismissRequest = { showHintDialog = false },
            icon = { Icon(Icons.Default.Lightbulb, contentDescription = "Hint", tint = Color(0xFFF59E0B), modifier = Modifier.size(36.dp)) },
            title = { Text("نظام التلميحات الذكي 🤖", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (currentHintIndex == 0) {
                        Text("هل تحتاج إلى مساعدة في حل هذا اللغز؟ تكلفة التلميح الأول 15 عملة ذهبية.")
                        Text("رصيدك الحالي: ${userProgress.coins} عملة", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    } else {
                        repeat(currentHintIndex) { idx ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "تلميح ${idx + 1}: ${puzzle.hints[idx]}",
                                    modifier = Modifier.padding(12.dp),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                        if (currentHintIndex < puzzle.hints.size) {
                            Text("هل تريد فتح التلميح التالي؟ (15 عملة)")
                        } else {
                            Text("لقد استنفدت جميع التلميحات المتاحة لهذا اللغز!", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            },
            confirmButton = {
                if (currentHintIndex < puzzle.hints.size) {
                    Button(onClick = {
                        viewModel.useHint()
                    }) {
                        Text(if (currentHintIndex == 0) "فتح التلميح (15 🪙)" else "التلميح التالي (15 🪙)")
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { showHintDialog = false }) {
                    Text("إغلاق")
                }
            }
        )
    }

    if (showResultDialog) {
        AlertDialog(
            onDismissRequest = {
                showResultDialog = false
                if (isAnswerCorrect) {
                    viewModel.navigateTo(AppScreen.LEVEL_SELECT)
                }
            },
            icon = {
                Icon(
                    imageVector = if (isAnswerCorrect) Icons.Default.CheckCircle else Icons.Default.Cancel,
                    contentDescription = "Result",
                    tint = if (isAnswerCorrect) Color(0xFF10B981) else Color(0xFFEF4444),
                    modifier = Modifier.size(48.dp)
                )
            },
            title = {
                Text(
                    text = if (isAnswerCorrect) "إجابة صحيحة! أحسنت 🌟" else "إجابة خاطئة، حاول مرة أخرى ❌",
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (isAnswerCorrect) {
                        Text(
                            text = "لقد ربحت نقاط وعملات ذهبية بنجاح!",
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(text = "التوضيح العلمي أو المنطقي:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelLarge)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = puzzle.explanation, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    showResultDialog = false
                    if (isAnswerCorrect) {
                        viewModel.navigateTo(AppScreen.LEVEL_SELECT)
                    }
                }) {
                    Text(if (isAnswerCorrect) "تابع المستويات" else "حاول مجدداً")
                }
            }
        )
    }
}
