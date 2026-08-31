package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.view.HapticFeedbackConstants
import androidx.compose.ui.platform.LocalView
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.PuzzleViewModel
import kotlinx.coroutines.delay
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AsmrRelaxScreen(viewModel: PuzzleViewModel) {
    val view = LocalView.current
    var selectedTab by remember { mutableStateOf(0) } // 0: Numbers, 1: Colors, 2: Letters, 3: Shapes
    var score by remember { mutableStateOf(0) }
    var feedbackMessage by remember { mutableStateOf("اضغط على العناصر بتركيز وهدوء لتجربة ASMR الحسي 🎧") }
    var isAsmrActive by remember { mutableStateOf(true) }

    // Numbers tab state
    var numberSequence by remember { mutableStateOf(listOf(3, 1, 4, 2, 5).shuffled()) }
    var expectedNumber by remember { mutableStateOf(1) }

    // Colors tab state
    var colorTarget by remember { mutableStateOf(Color(0xFF6366F1)) }
    var colorOptions by remember { 
        mutableStateOf(listOf(Color(0xFF6366F1), Color(0xFFEF4444), Color(0xFF10B981), Color(0xFFF59E0B)).shuffled()) 
    }

    // Letters tab state
    var currentLetterTarget by remember { mutableStateOf('أ') }
    val arabicLetters = listOf('أ', 'ب', 'ت', 'ث', 'ج', 'ح', 'خ', 'د', 'ر', 'ز', 'س', 'ش')
    var letterOptions by remember { mutableStateOf(arabicLetters.take(4).shuffled()) }

    // Shapes tab state
    var shapeTarget by remember { mutableStateOf("دائرة") }
    val shapesList = listOf("دائرة", "مربع", "مثلث", "نجمة", "مخمس")
    var shapeOptions by remember { mutableStateOf(shapesList.take(4).shuffled()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("استرخاء وتحدي ASMR الذهني 🍃", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.navigateTo(AppScreen.HOME) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { isAsmrActive = !isAsmrActive }) {
                        Icon(
                            imageVector = if (isAsmrActive) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                            contentDescription = "Toggle ASMR Sound",
                            tint = if (isAsmrActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                        )
                    )
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Stats Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.Spa, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Text(text = "نقاط الاسترخاء: $score", fontWeight = FontWeight.Bold)
                    }
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (isAsmrActive) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = if (isAsmrActive) "ASMR مفعّل ✨" else "صامت 🔕",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Category Tabs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TabButton(title = "الأرقام 🔢", isSelected = selectedTab == 0) { 
                    if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                    selectedTab = 0 
                }
                TabButton(title = "الألوان 🎨", isSelected = selectedTab == 1) { 
                    if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                    selectedTab = 1 
                }
                TabButton(title = "الحروف 🔤", isSelected = selectedTab == 2) { 
                    if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                    selectedTab = 2 
                }
                TabButton(title = "الأشكال 🔷", isSelected = selectedTab == 3) { 
                    if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                    selectedTab = 3 
                }
            }

            // Feedback Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = feedbackMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Interactive ASMR Area based on selectedTab
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                when (selectedTab) {
                    0 -> NumbersAsmrPuzzle(
                        sequence = numberSequence,
                        expected = expectedNumber,
                        onNumberClicked = { num ->
                            if (num == expectedNumber) {
                                if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
                                score += 10
                                feedbackMessage = "رائع! إيقاع هادئ وصحيح ($num) ✨"
                                if (expectedNumber == 5) {
                                    feedbackMessage = "أحسنت! أكملت تسلسل الأرقام بهدوء تام 🌟"
                                    expectedNumber = 1
                                    numberSequence = listOf(3, 1, 4, 2, 5).shuffled()
                                } else {
                                    expectedNumber++
                                }
                            } else {
                                if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.REJECT)
                                feedbackMessage = "حاول مرة أخرى بالترتيب التصاعدي الهادئ (ابدأ بـ $expectedNumber)"
                            }
                        }
                    )
                    1 -> ColorsAsmrPuzzle(
                        targetColor = colorTarget,
                        options = colorOptions,
                        onColorClicked = { col ->
                            if (col == colorTarget) {
                                if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
                                score += 15
                                feedbackMessage = "تناغم لوني مريح وجميل! 🎨✨"
                                colorTarget = listOf(Color(0xFF6366F1), Color(0xFFEF4444), Color(0xFF10B981), Color(0xFFF59E0B)).random()
                                colorOptions = colorOptions.shuffled()
                            } else {
                                if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.REJECT)
                                feedbackMessage = "ابحث عن اللون المتناغم المطابق تماماً..."
                            }
                        }
                    )
                    2 -> LettersAsmrPuzzle(
                        targetLetter = currentLetterTarget,
                        options = letterOptions,
                        onLetterClicked = { let ->
                            if (let == currentLetterTarget) {
                                if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
                                score += 10
                                feedbackMessage = "نطق وحرف سلس ومريح ($let) 🔤🌿"
                                currentLetterTarget = arabicLetters.random()
                                letterOptions = (arabicLetters.shuffled().take(3) + currentLetterTarget).shuffled()
                            } else {
                                if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.REJECT)
                                feedbackMessage = "ابحث عن الحرف المطلوب بهدوء..."
                            }
                        }
                    )
                    3 -> ShapesAsmrPuzzle(
                        targetShape = shapeTarget,
                        options = shapeOptions,
                        onShapeClicked = { shp ->
                            if (shp == shapeTarget) {
                                if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.CONFIRM)
                                score += 15
                                feedbackMessage = "تطابق هندسي مرضي وناعم ($shp) 🔷✨"
                                shapeTarget = shapesList.random()
                                shapeOptions = shapesList.shuffled()
                            } else {
                                if (isAsmrActive) view.performHapticFeedback(HapticFeedbackConstants.REJECT)
                                feedbackMessage = "ركز في شكل الهندسة الناعم..."
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TabButton(title: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() },
        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun NumbersAsmrPuzzle(sequence: List<Int>, expected: Int, onNumberClicked: (Int) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "اضغط على الأرقام بالترتيب التصاعدي (المطلوب: $expected)",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            sequence.forEach { num ->
                var clicked by remember { mutableStateOf(false) }
                val scale by animateFloatAsState(targetValue = if (clicked) 1.15f else 1f, label = "scale")

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .scale(scale)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            if (num < expected) MaterialTheme.colorScheme.surfaceVariant
                            else MaterialTheme.colorScheme.primaryContainer
                        )
                        .clickable {
                            clicked = !clicked
                            onNumberClicked(num)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$num",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

@Composable
fun ColorsAsmrPuzzle(targetColor: Color, options: List<Color>, onColorClicked: (Color) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "اختر اللون المطابق تماماً للنموذج الهادئ",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        // Target color circle
        Box(
            modifier = Modifier
                .size(90.dp)
                .clip(CircleShape)
                .background(targetColor),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.3f))
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            options.forEach { color ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clip(CircleShape)
                        .background(color)
                        .clickable { onColorClicked(color) },
                    contentAlignment = Alignment.Center
                ) {
                    if (color == targetColor) {
                        // Subtle hint glow
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.4f))
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LettersAsmrPuzzle(targetLetter: Char, options: List<Char>, onLetterClicked: (Char) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "اختر الحرف المطلوب بسلاسة هادئة",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.tertiaryContainer,
            modifier = Modifier.size(100.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "$targetLetter",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            options.forEach { let ->
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onLetterClicked(let) },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "$let",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShapesAsmrPuzzle(targetShape: String, options: List<String>, onShapeClicked: (String) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "مطابقة الأشكال الهندسية بانسجام ASMR",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "الشكل المطلوب: $targetShape 🔷",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            options.forEach { shp ->
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onShapeClicked(shp) },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = shp,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }
    }
}
