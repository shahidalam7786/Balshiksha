package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldStar
import com.example.ui.theme.KidError
import com.example.ui.theme.KidSoftBlue
import com.example.ui.theme.KidSoftGreen
import com.example.ui.theme.KidSoftOrange
import com.example.ui.theme.KidSoftPink
import com.example.ui.theme.KidSoftPurple
import com.example.ui.theme.KidSoftYellow
import com.example.ui.theme.KidSuccess
import com.example.ui.theme.SilverStar
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun MainGameApp(viewModel: GameViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val totalStars by viewModel.totalStars.collectAsState()
    val isSoundEnabled by viewModel.isSoundEnabled.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize().testTag("app_scaffold")
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = Color(0xFFF7F9FF)
        ) {
            when (currentScreen) {
                Screen.DASHBOARD -> DashboardScreen(
                    viewModel = viewModel,
                    totalStars = totalStars,
                    isSoundEnabled = isSoundEnabled
                )
                Screen.ALPHABET -> AlphabetScreen(
                    viewModel = viewModel,
                    totalStars = totalStars,
                    isSoundEnabled = isSoundEnabled
                )
                Screen.MATH -> MathScreen(
                    viewModel = viewModel,
                    totalStars = totalStars,
                    isSoundEnabled = isSoundEnabled
                )
                Screen.PUZZLE -> PuzzleScreen(
                    viewModel = viewModel,
                    totalStars = totalStars,
                    isSoundEnabled = isSoundEnabled
                )
                Screen.ACHIEVEMENTS -> AchievementsScreen(
                    viewModel = viewModel,
                    totalStars = totalStars,
                    isSoundEnabled = isSoundEnabled
                )
            }
        }
    }
}

// ==========================================
// 1. DASHBOARD COMPOSABLE (Geometric Balance Vibe)
// ==========================================
@Composable
fun DashboardGridItem(
    title: String,
    subtitle: String,
    icon: String,
    bgColor: Color,
    borderColor: Color,
    iconBgColor: Color,
    textPrimaryColor: Color,
    textSecondaryColor: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .border(2.dp, borderColor, RoundedCornerShape(24.dp))
            .testTag(testTag),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Rounded Icon Box with subtle shadow
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(iconBgColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = icon,
                    fontSize = 28.sp
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = textPrimaryColor,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )
            Text(
                text = subtitle,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = textSecondaryColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 1.dp)
            )
        }
    }
}

@Composable
fun DashboardScreen(
    viewModel: GameViewModel,
    totalStars: Int,
    isSoundEnabled: Boolean
) {
    var showResetDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("dashboard_column"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // App Title Top-Bar (Top bar: MD3 Style)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(20.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Small Avatar block "K"
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFF2563EB)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "K",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "KiddyQuest",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF0F172A),
                            lineHeight = 20.sp
                        )
                        Text(
                            text = "Hi, Explorer! 👋",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF64748B)
                        )
                    }
                }
                
                // Sound setting button integration
                IconButton(
                    onClick = {
                        viewModel.toggleSound()
                        viewModel.speak(if (!isSoundEnabled) "Sound Enabled" else "Sound Disabled")
                    },
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFF1F5F9))
                        .testTag("sound_toggle_btn")
                ) {
                    Text(
                        text = if (isSoundEnabled) "🔊" else "🔇",
                        fontSize = 18.sp
                    )
                }
            }
        }

        // Hero Banner: Visual Goal
        item {
            val level = (totalStars / 10) + 1
            val progressInLevel = totalStars % 10
            val progressPercentage = progressInLevel / 10f
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFF6366F1), Color(0xFF4F46E5))
                        )
                    )
                    .clickable {
                        viewModel.speak("Sabaash! Aapne kamaye hain $totalStars sunehre sitaare! Level $level par pahunch gaye hain!")
                    }
                    .testTag("stars_display")
            ) {
                // Background Geometric Shapes
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 20.dp, y = (-20).dp)
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF818CF8).copy(alpha = 0.45f))
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-32).dp, y = 6.dp)
                        .size(38.dp)
                        .rotate(45f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFFACC15).copy(alpha = 0.9f))
                )
                
                // Text and progress
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Level $level",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                        Text(
                            text = "$totalStars Stars Collected",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE0E7FF),
                            modifier = Modifier.padding(top = 1.dp)
                        )
                    }
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(120.dp)
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFF312E81).copy(alpha = 0.4f))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(if (progressPercentage > 0f) progressPercentage else 0.05f)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(Color(0xFFFACC15))
                            )
                        }
                        
                        Text(
                            text = "⭐ ${progressInLevel}/10 to LevelUp",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE0E7FF)
                        )
                    }
                }
            }
        }

        // Title Guide
        item {
            Text(
                text = "Khel Chuniye aur Seekhiye! 🎮",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFF1E293B),
                modifier = Modifier.fillMaxWidth().padding(start = 2.dp),
                textAlign = TextAlign.Start
            )
        }

        // 2-Column Grid Row 1 (Alphabet & Math)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    DashboardGridItem(
                        title = "English",
                        subtitle = "ABC SOUNDS 🗣️",
                        icon = "🅰️",
                        bgColor = Color(0xFFECFDF5),
                        borderColor = Color(0xFFA7F3D0),
                        iconBgColor = Color(0xFF10B981),
                        textPrimaryColor = Color(0xFF064E3B),
                        textSecondaryColor = Color(0xFF047857),
                        testTag = "alphabet_game_card",
                        onClick = { viewModel.navigateTo(Screen.ALPHABET) }
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    DashboardGridItem(
                        title = "Math",
                        subtitle = "123 NUMBERS 🍎",
                        icon = "🧮",
                        bgColor = Color(0xFFFFF7ED),
                        borderColor = Color(0xFFFED7AA),
                        iconBgColor = Color(0xFFFB923C),
                        textPrimaryColor = Color(0xFF7C2D12),
                        textSecondaryColor = Color(0xFFC2410C),
                        testTag = "math_game_card",
                        onClick = { viewModel.navigateTo(Screen.MATH) }
                    )
                }
            }
        }

        // 2-Column Grid Row 2 (Puzzle & Awards)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    DashboardGridItem(
                        title = "Puzzles",
                        subtitle = "SHAPE CONNECT 🔺",
                        icon = "🧩",
                        bgColor = Color(0xFFFAF5FF),
                        borderColor = Color(0xFFE9D5FF),
                        iconBgColor = Color(0xFFA855F7),
                        textPrimaryColor = Color(0xFF581C87),
                        textSecondaryColor = Color(0xFF7E22CE),
                        testTag = "puzzle_game_card",
                        onClick = { viewModel.navigateTo(Screen.PUZZLE) }
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    DashboardGridItem(
                        title = "Awards",
                        subtitle = "MERA SCORE 👑",
                        icon = "🏆",
                        bgColor = Color(0xFFFEFCE8),
                        borderColor = Color(0xFFFEF08A),
                        iconBgColor = Color(0xFFEAB308),
                        textPrimaryColor = Color(0xFF713F12),
                        textSecondaryColor = Color(0xFF854D0E),
                        testTag = "achievements_card",
                        onClick = { viewModel.navigateTo(Screen.ACHIEVEMENTS) }
                    )
                }
            }
        }

        // Streak Progress bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(20.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFFEF9C3)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🔥", fontSize = 20.sp)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "DAILY STREAK",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF64748B)
                    )
                    Text(
                        text = "5 Days Learning! ⚡",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF1E293B)
                    )
                }
                Text(
                    text = "✨",
                    fontSize = 18.sp
                )
            }
        }

        // Erase progress button shaped elegantly
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { showResetDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF1F2)),
                border = BorderStroke(1.dp, Color(0xFFFECDD3)),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("reset_progress_btn")
            ) {
                Icon(Icons.Default.Refresh, contentDescription = "Reset Progress", tint = Color(0xFFBE123C))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Erase Progress & Reset (शुरू से शुरू करें)",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFBE123C),
                    fontSize = 13.sp
                )
            }
        }
    }

    if (showResetDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Progress? 🤔", fontWeight = FontWeight.Bold, color = KidError) },
            text = { Text("Are you sure you want to erase all your hard-earned stars and starts again?", fontWeight = FontWeight.Medium) },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.resetProgress()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = KidError)
                ) {
                    Text("Eraser All (मिटाएं)")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showResetDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = KidSoftBlue)
                ) {
                    Text("Keep Stars (रखें)")
                }
            }
        )
    }
}



// ==========================================
// 2. ALPHABET EXPLORER COMPOSABLE
// ==========================================
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AlphabetScreen(
    viewModel: GameViewModel,
    totalStars: Int,
    isSoundEnabled: Boolean
) {
    val selectedLetter by viewModel.selectedLetter.collectAsState()
    val wordsScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        // Stylized Geometric Balance Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(20.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.navigateTo(Screen.DASHBOARD) },
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFEFF6FF))
                    .testTag("back_to_dashboard")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF2563EB),
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Angrezi Explorer 🗣️",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF0F172A)
                )
                Text(
                    text = "अंग्रेजी वर्णमाला",
                    fontSize = 10.sp,
                    color = Color(0xFF64748B),
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFFEFCE8))
                    .border(1.dp, Color(0xFFFEF08A), RoundedCornerShape(12.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Icon(Icons.Default.Star, contentDescription = "Stars", tint = GoldStar, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("$totalStars", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF854D0E))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Selected Letter Interactive Bubble Display
        AnimatedVisibility(
            visible = selectedLetter != null,
            enter = scaleIn() + fadeIn(),
            exit = scaleOut() + fadeOut()
        ) {
            selectedLetter?.let { letter ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(26.dp))
                        .testTag("alphabet_detail_card"),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = letter.letter.toString(),
                                fontSize = 84.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(letter.colorHex)
                            )
                            Spacer(modifier = Modifier.width(28.dp))
                            Text(
                                text = letter.emoji,
                                fontSize = 84.sp
                            )
                        }

                        Text(
                            text = "${letter.letter} for ${letter.word}!",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(letter.colorHex)
                        )

                        Text(
                            text = "(${letter.hindiWord})",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Spell Letter Runner buttons
                        Text(
                            text = "Spelling Seekhein (Spell out):",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                            modifier = Modifier.padding(bottom = 6.dp)
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.Center,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            letter.word.forEach { char ->
                                Box(
                                    modifier = Modifier
                                        .padding(4.dp)
                                        .size(42.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color(letter.colorHex).copy(alpha = 0.2f))
                                        .clickable {
                                            viewModel.speak(char.toString())
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = char.uppercaseChar().toString(),
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(letter.colorHex)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Speak Again Button
                        Button(
                            onClick = { viewModel.selectLetter(letter) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(letter.colorHex)),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("🗣️", fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Sunnah (Listen Pronunciation)", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                    }
                }
            }
        }

        // Lock Progression Tracks Info Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(
                Triple("A-I (Grade 1)", "Free", totalStars >= 0),
                Triple("J-R (Grade 2)", "15 ⭐", totalStars >= 15),
                Triple("S-Z (Grade 3)", "35 ⭐", totalStars >= 35)
            ).forEach { (track, label, unlocked) ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (unlocked) Color(0xFFECFDF5) else Color(0xFFF1F5F9))
                        .border(1.dp, if (unlocked) Color(0xFFA7F3D0) else Color(0xFFCBD5E1), RoundedCornerShape(12.dp))
                        .padding(vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = track,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = if (unlocked) Color(0xFF065F46) else Color(0xFF475569)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (unlocked) "Opened ✅" else "Lock 🔒 $label",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (unlocked) Color(0xFF047857) else Color(0xFF64748B)
                            )
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))

        // Alphabet Cards Core Grid
        Text(
            text = "Listen Pronunciation: Tap on Letter! 👇",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .testTag("alphabet_grid")
        ) {
            items(viewModel.alphabetList) { item ->
                val isSelected = selectedLetter?.letter == item.letter
                val isLocked = when (item.letter) {
                    in 'J'..'R' -> totalStars < 15
                    in 'S'..'Z' -> totalStars < 35
                    else -> false
                }
                val unlockStarsNeeded = when (item.letter) {
                    in 'J'..'R' -> 15
                    in 'S'..'Z' -> 35
                    else -> 0
                }
                val letterTrackName = when (item.letter) {
                    in 'J'..'R' -> "Adventurer Grade"
                    in 'S'..'Z' -> "Champion Grade"
                    else -> "Explorer Grade"
                }

                Box(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            if (isLocked) Color(0xFFF1F5F9)
                            else if (isSelected) Color(item.colorHex).copy(alpha = 0.35f)
                            else Color(item.colorHex).copy(alpha = 0.15f)
                        )
                        .border(
                            width = if (isLocked) 1.dp else if (isSelected) 3.dp else 1.dp,
                            color = if (isLocked) Color(0xFFCBD5E1) else if (isSelected) Color(item.colorHex) else Color(item.colorHex).copy(alpha = 0.5f),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .clickable {
                            if (isLocked) {
                                viewModel.speak("Oops! This is locked. Earn $unlockStarsNeeded stars to unlock the $letterTrackName letters!")
                            } else {
                                viewModel.selectLetter(item)
                            }
                        }
                        .testTag("letter_card_${item.letter}"),
                    contentAlignment = Alignment.Center
                ) {
                    if (isLocked) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "🔒",
                                fontSize = 24.sp
                            )
                            Text(
                                text = "${unlockStarsNeeded}⭐",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF64748B)
                            )
                        }
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = item.letter.toString(),
                                fontSize = 32.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(item.colorHex)
                            )
                            Text(
                                text = item.emoji,
                                fontSize = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}


// ==========================================
// 3. MATHS CHAMP COMPOSABLE (Count, Add, Subtract)
// ==========================================
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MathScreen(
    viewModel: GameViewModel,
    totalStars: Int,
    isSoundEnabled: Boolean
) {
    val question by viewModel.mathQuestion.collectAsState()
    val selectedAnswer by viewModel.selectedMathAnswer.collectAsState()
    val isResultCorrect by viewModel.mathResultCorrect.collectAsState()
    val score by viewModel.mathScore.collectAsState()
    val modeType by viewModel.mathModeType.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("math_game_screen")
    ) {
        // Stylized Geometric Balance Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(20.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.navigateTo(Screen.DASHBOARD) },
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFEFF6FF))
                    .testTag("math_back_btn")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF2563EB),
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Ganit Guru (Math) 🧠",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF0F172A)
                )
                Text(
                    text = "Count, Add & Subtract",
                    fontSize = 10.sp,
                    color = Color(0xFF64748B),
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFFEFCE8))
                    .border(1.dp, Color(0xFFFEF08A), RoundedCornerShape(12.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Icon(Icons.Default.Star, contentDescription = "Stars", tint = GoldStar, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("$totalStars", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF854D0E))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Mode Toggler Buttons: Counting vs Addition/Subtraction
        val isAddSubLocked = totalStars < 15
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (modeType == "COUNTING") KidSoftBlue else KidSoftBlue.copy(alpha = 0.15f))
                    .clickable { viewModel.setMathMode("COUNTING") }
                    .border(
                        2.dp,
                        if (modeType == "COUNTING") KidSoftBlue else Color.Transparent,
                        RoundedCornerShape(16.dp)
                    )
                    .testTag("mode_counting_tab"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Ginti Seekhein (Count) 🍇",
                    color = if (modeType == "COUNTING") Color.White else KidSoftBlue,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (isAddSubLocked) Color(0xFFF1F5F9)
                        else if (modeType == "ADD_SUB") KidSoftPurple
                        else KidSoftPurple.copy(alpha = 0.15f)
                    )
                    .clickable {
                        if (isAddSubLocked) {
                            viewModel.speak("Addition and Subtraction games are locked! Solve counting questions and earn 15 stars to unlock!")
                        } else {
                            viewModel.setMathMode("ADD_SUB")
                        }
                    }
                    .border(
                        2.dp,
                        if (isAddSubLocked) Color(0xFFCBD5E1)
                        else if (modeType == "ADD_SUB") KidSoftPurple
                        else Color.Transparent,
                        RoundedCornerShape(16.dp)
                    )
                    .testTag("mode_add_sub_tab"),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isAddSubLocked) "Hisab (Add / Sub) 🔒" else "Hisab (Add / Sub) ➕",
                        color = if (isAddSubLocked) Color(0xFF64748B) else if (modeType == "ADD_SUB") Color.White else KidSoftPurple,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    if (isAddSubLocked) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFFEFCE8))
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        ) {
                            Text("15⭐", fontSize = 10.sp, fontWeight = FontWeight.Black, color = Color(0xFF854D0E))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Question display bubble card
        question?.let { q ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(26.dp))
                    .testTag("math_question_card"),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Speech Instructions
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = q.questionText,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = q.questionHindiText,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = KidSoftBlue,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }

                    // Visual Representation Area (where fruits are count/arranged)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(vertical = 12.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(KidSoftBlue.copy(alpha = 0.05f))
                            .border(1.dp, KidSoftBlue.copy(alpha = 0.15f), RoundedCornerShape(20.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        when (q.type) {
                            "COUNTING" -> {
                                // Draw horizontal flows of fruits
                                FlowRow(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalArrangement = Arrangement.Center,
                                    modifier = Modifier.padding(12.dp)
                                ) {
                                    for (i in 1..q.val1) {
                                        Box(
                                            modifier = Modifier
                                                .padding(6.dp)
                                                .scale(1.1f)
                                                .clickable {
                                                    viewModel.speak("$i")
                                                }
                                        ) {
                                            Text(text = q.emoji, fontSize = 52.sp)
                                        }
                                    }
                                }
                            }
                            "ADDITION" -> {
                                // Group 1 + sign + Group 2
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center,
                                    modifier = Modifier.padding(10.dp)
                                ) {
                                    // Group 1
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        FlowRow(
                                            maxItemsInEachRow = 2,
                                            horizontalArrangement = Arrangement.Center,
                                            modifier = Modifier.widthIn(max = 100.dp)
                                        ) {
                                            for (i in 1..q.val1) {
                                                Text(text = q.emoji, fontSize = 34.sp, modifier = Modifier.padding(2.dp))
                                            }
                                        }
                                        Text(q.val1.toString(), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidSoftOrange)
                                    }

                                    Text(
                                        text = "➕",
                                        fontSize = 28.sp,
                                        modifier = Modifier.padding(horizontal = 12.dp)
                                    )

                                    // Group 2
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        FlowRow(
                                            maxItemsInEachRow = 2,
                                            horizontalArrangement = Arrangement.Center,
                                            modifier = Modifier.widthIn(max = 100.dp)
                                        ) {
                                            for (i in 1..q.val2) {
                                                Text(text = q.emoji, fontSize = 34.sp, modifier = Modifier.padding(2.dp))
                                            }
                                        }
                                        Text(q.val2.toString(), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidSoftOrange)
                                    }
                                }
                            }
                            "SUBTRACTION" -> {
                                // Left counts, right subtraction representation
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center,
                                    modifier = Modifier.padding(10.dp)
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        FlowRow(
                                            maxItemsInEachRow = 3,
                                            horizontalArrangement = Arrangement.Center,
                                            modifier = Modifier.widthIn(max = 120.dp)
                                        ) {
                                            for (i in 1..q.val1) {
                                                Text(text = q.emoji, fontSize = 34.sp, modifier = Modifier.padding(2.dp))
                                            }
                                        }
                                        Text(q.val1.toString(), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidSoftOrange)
                                    }

                                    Text(
                                        text = "➖",
                                        fontSize = 28.sp,
                                        modifier = Modifier.padding(horizontal = 12.dp)
                                    )

                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        FlowRow(
                                            maxItemsInEachRow = 2,
                                            horizontalArrangement = Arrangement.Center,
                                            modifier = Modifier.widthIn(max = 80.dp)
                                        ) {
                                            for (i in 1..q.val2) {
                                                Text(text = q.emoji, fontSize = 28.sp, modifier = Modifier.padding(2.dp))
                                            }
                                        }
                                        Text(q.val2.toString(), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidSoftPurple)
                                    }
                                }
                            }
                        }
                    }

                    // Answer Result/Overlay Feedback
                    if (isResultCorrect != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    if (isResultCorrect == true) KidSuccess.copy(alpha = 0.2f)
                                    else KidError.copy(alpha = 0.2f)
                                )
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = if (isResultCorrect == true) "SABAASH! Correct! 🌟 (शाबाश! सही उत्तर)" else "Uh oh! Try again! 💫 (फिर से गिने)",
                                fontWeight = FontWeight.ExtraBold,
                                color = if (isResultCorrect == true) KidSuccess else KidError,
                                fontSize = 16.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        Text(
                            text = "Select your response: 👇",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    // Shuffled Option Pool Cards
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        q.options.forEach { option ->
                            val isChosen = selectedAnswer == option
                            val outlineBorder = if (isChosen) {
                                if (isResultCorrect == true) BorderStroke(4.dp, KidSuccess)
                                else BorderStroke(4.dp, KidError)
                            } else {
                                BorderStroke(2.dp, KidSoftBlue.copy(alpha = 0.4f))
                            }

                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isChosen) {
                                            if (isResultCorrect == true) KidSuccess.copy(alpha = 0.2f)
                                            else KidError.copy(alpha = 0.2f)
                                        } else Color.White
                                    )
                                    .border(outlineBorder, CircleShape)
                                    .clickable { viewModel.selectMathOption(option) }
                                    .testTag("math_option_$option"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = option.toString(),
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isChosen) {
                                        if (isResultCorrect == true) KidSuccess else KidError
                                    } else KidSoftBlue
                                )
                            }
                        }
                    }

                    // Next button to trigger next calculations
                    Button(
                        onClick = { viewModel.initNewMathQuestion() },
                        enabled = isResultCorrect == true,
                        colors = ButtonDefaults.buttonColors(containerColor = KidSoftGreen),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("math_next_btn")
                    ) {
                        Text(
                            text = "Next Question ➡️ (अगला सवाल)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }

                }
            }
        }
    }
}


// ==========================================
// 4. SHAPE MATCHING PUZZLE COMPOSABLE
// ==========================================
@Composable
fun PuzzleScreen(
    viewModel: GameViewModel,
    totalStars: Int,
    isSoundEnabled: Boolean
) {
    val shapes by viewModel.puzzleShapes.collectAsState()
    val shadows by viewModel.shadowShapes.collectAsState()
    val selectedLeftShapeId by viewModel.selectedLeftShapeId.collectAsState()
    val isCompleted by viewModel.puzzleCompleted.collectAsState()
    val starsEarned by viewModel.puzzleMatchStarsEarned.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("puzzle_screen")
    ) {
        // Stylized Geometric Balance Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(20.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.navigateTo(Screen.DASHBOARD) },
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFEFF6FF))
                    .testTag("puzzle_back_btn")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF2563EB),
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Aakar Puzzle 🔺",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF0F172A)
                )
                Text(
                    text = "Shape Matching Game",
                    fontSize = 10.sp,
                    color = Color(0xFF64748B),
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFFEFCE8))
                    .border(1.dp, Color(0xFFFEF08A), RoundedCornerShape(12.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Icon(Icons.Default.Star, contentDescription = "Stars", tint = GoldStar, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("$totalStars", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF854D0E))
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Puzzle Difficulty/Level Toggler
        val puzzleLevel by viewModel.puzzleLevel.collectAsState()
        val isExpertLocked = totalStars < 20
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (puzzleLevel == 1) KidSoftBlue else KidSoftBlue.copy(alpha = 0.12f))
                    .clickable { viewModel.setPuzzleLevel(1) }
                    .border(
                        1.5.dp,
                        if (puzzleLevel == 1) KidSoftBlue else Color.Transparent,
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Aasan (Easy) 🟢",
                    color = if (puzzleLevel == 1) Color.White else KidSoftBlue,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (isExpertLocked) Color(0xFFF1F5F9)
                        else if (puzzleLevel == 2) KidSoftOrange
                        else KidSoftOrange.copy(alpha = 0.12f)
                    )
                    .clickable {
                        if (isExpertLocked) {
                            viewModel.speak("Expert Mode is locked! Solve basic puzzles or earn 20 stars to unlock Expert shape matching!")
                        } else {
                            viewModel.setPuzzleLevel(2)
                        }
                    }
                    .border(
                        1.5.dp,
                        if (isExpertLocked) Color(0xFFCBD5E1)
                        else if (puzzleLevel == 2) KidSoftOrange
                        else Color.Transparent,
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isExpertLocked) "Kathin (Expert) 🔒" else "Kathin (Expert) 🔥",
                        color = if (isExpertLocked) Color(0xFF64748B) else if (puzzleLevel == 2) Color.White else KidSoftOrange,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    if (isExpertLocked) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFFFEFCE8))
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        ) {
                            Text("20⭐", fontSize = 9.sp, fontWeight = FontWeight.Black, color = Color(0xFF854D0E))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Center Area with Game Instructions & Game Columns
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(26.dp)),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Instructive header bubble
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Match the Shapes to shadows! 🧩",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "आकार को उसके साये से मिलाएं!",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = KidSoftPurple,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                if (isCompleted) {
                    // Success full scale star display
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "🎉 PERFECT GAME! 🎉",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = KidSuccess,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Bahut Badhiya! Saare aakar mil gaye!",
                            fontSize = 15.sp,
                            color = KidSoftPurple,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 4.dp),
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            for (i in 1..5) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Success Gold Star",
                                    tint = GoldStar,
                                    modifier = Modifier.size(46.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Aapne kamaye +5 Sunehre Tare! ⭐",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = GoldStar
                        )
                    }
                } else {
                    // Interactive Splitted layout
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // COLUMN 1: Visual Bouncing Tap-to-Select Shapes
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            verticalArrangement = Arrangement.SpaceEvenly,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "Shapes (आकार)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                                modifier = Modifier.padding(bottom = 6.dp)
                            )

                            shapes.forEach { shape ->
                                val isSelected = selectedLeftShapeId == shape.id
                                val backgroundTint = when {
                                    shape.isMatched -> KidSuccess.copy(alpha = 0.15f)
                                    isSelected -> Color(shape.colorVal).copy(alpha = 0.35f)
                                    else -> Color(shape.colorVal).copy(alpha = 0.12f)
                                }
                                val borderStrokeColor = when {
                                    shape.isMatched -> KidSuccess
                                    isSelected -> KidSoftOrange
                                    else -> Color(shape.colorVal).copy(alpha = 0.6f)
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth(0.9f)
                                        .height(54.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(backgroundTint)
                                        .border(
                                            width = if (isSelected) 3.dp else 1.dp,
                                            color = borderStrokeColor,
                                            shape = RoundedCornerShape(16.dp)
                                        )
                                        .clickable(enabled = !shape.isMatched) {
                                            viewModel.selectLeftShape(shape.id)
                                        }
                                        .testTag("puzzle_left_shape_${shape.id}"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    Text(text = shape.emoji, fontSize = 24.sp)
                                    Text(
                                        text = shape.name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = if (shape.isMatched) KidSuccess else MaterialTheme.colorScheme.onSurface
                                    )
                                    if (shape.isMatched) {
                                        Icon(Icons.Default.Check, contentDescription = "Matched", tint = KidSuccess, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        // COLUMN 2: Target Shadow Outline Boxes
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            verticalArrangement = Arrangement.SpaceEvenly,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "Shadows (छाया)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                                modifier = Modifier.padding(bottom = 6.dp)
                            )

                            shadows.forEach { shadow ->
                                val correspondingLeftShape = shapes.find { it.id == shadow.id }
                                val isMatched = correspondingLeftShape?.isMatched == true
                                val hasLeftSelected = selectedLeftShapeId != null

                                val targetBg = if (isMatched) {
                                    Color(correspondingLeftShape.colorVal).copy(alpha = 0.25f)
                                } else {
                                    if (hasLeftSelected) KidSoftPurple.copy(alpha = 0.05f) else SilverStar.copy(alpha = 0.1f)
                                }

                                val borderClr = if (isMatched) {
                                    Color(correspondingLeftShape.colorVal)
                                } else {
                                    if (hasLeftSelected) KidSoftPurple.copy(alpha = 0.6f) else SilverStar.copy(alpha = 0.3f)
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth(0.9f)
                                        .height(54.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(targetBg)
                                        .border(
                                            width = if (hasLeftSelected && !isMatched) 2.dp else 1.dp,
                                            color = borderClr,
                                            shape = RoundedCornerShape(16.dp)
                                        )
                                        .clickable(enabled = !isMatched && hasLeftSelected) {
                                            viewModel.matchWithShadow(shadow.id)
                                        }
                                        .testTag("puzzle_right_shadow_${shadow.id}"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    if (isMatched && correspondingLeftShape != null) {
                                        Text(text = correspondingLeftShape.emoji, fontSize = 24.sp)
                                        Text(
                                            text = shadow.name,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = Color(correspondingLeftShape.colorVal)
                                        )
                                    } else {
                                        Text(text = "❓", fontSize = 22.sp)
                                        Text(
                                            text = "${shadow.name}?",
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 13.sp,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Interactive Control Actions inside Puzzle Card
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { viewModel.initNewPuzzle() },
                        colors = ButtonDefaults.buttonColors(containerColor = KidSoftBlue),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("puzzle_reset_btn")
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Mix Shapes")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Mix / Shuffle (बदलें)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}


// ==========================================
// 5. ACHIEVEMENTS SCREEN COMPOSABLE
// ==========================================
@Composable
fun AchievementsScreen(
    viewModel: GameViewModel,
    totalStars: Int,
    isSoundEnabled: Boolean
) {
    val progressList by viewModel.allProgress.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("achievements_screen")
    ) {
        // Stylized Geometric Balance Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(20.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.navigateTo(Screen.DASHBOARD) },
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFEFF6FF))
                    .testTag("achievements_back_btn")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF2563EB),
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Achievements 🏆",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF0F172A)
                )
                Text(
                    text = "My Learning Milestones",
                    fontSize = 10.sp,
                    color = Color(0xFF64748B),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Big Medal Banner card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFFFEF08A), RoundedCornerShape(26.dp)),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "👑", fontSize = 64.sp)
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "Super Khiladi Award!",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = KidSoftOrange
                    )
                    Text(
                        text = "Total Stars Earned: $totalStars ⭐",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground.copy(0.8f)
                    )
                    Text(
                        text = "Keep playing games to collect more stars!",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(0.5f),
                        lineHeight = 15.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Badges Section Title
        Text(
            text = "My Badges & Merits (मेरे मेडल) 🏅:",
            fontSize = 15.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF0F172A),
            modifier = Modifier.padding(bottom = 6.dp)
        )

        val badgeList by viewModel.badges.collectAsState()

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .testTag("badges_grid")
        ) {
            items(badgeList) { badge ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (badge.isUnlocked) Color(badge.tintColorHex) else Color(0xFFF1F5F9))
                        .border(
                            1.dp,
                            if (badge.isUnlocked) Color(badge.tintColorHex).copy(alpha = 0.8f) else Color(0xFFE2E8F0),
                            RoundedCornerShape(16.dp)
                        )
                        .clickable {
                            if (badge.isUnlocked) {
                                viewModel.speak("Congratulations! You unlocked the ${badge.name} badge for completing ${badge.description}!")
                            } else {
                                viewModel.speak("Learn and play more to unlock ${badge.name}! ${badge.description}")
                            }
                        }
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(if (badge.isUnlocked) Color.White.copy(alpha = 0.6f) else Color(0xFFCBD5E1).copy(alpha = 0.4f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (badge.isUnlocked) badge.emoji else "🔒",
                                fontSize = 18.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = badge.name,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = if (badge.isUnlocked) Color(0xFF0F172A) else Color(0xFF64748B),
                            maxLines = 1,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = badge.progressDesc,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (badge.isUnlocked) Color(0xFF2563EB) else Color(0xFF94A3B8),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Game History (सीखने की कहानी):",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground.copy(0.8f),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        if (progressList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(SilverStar.copy(alpha = 0.12f))
                    .border(1.dp, SilverStar.copy(alpha = 0.3f), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(text = "📭", fontSize = 54.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No games played yet! (कोई खेल नहीं खेला गया है)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(0.6f),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Go to the Home Screen and play your first game!",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(0.4f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .testTag("history_list"),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(progressList) { record ->
                    val (titleText, entryColor, typeIcon) = when(record.gameType) {
                        "ALPHABET" -> Triple("Learned pronunciation of letter '${record.progressKey}'", KidSoftOrange, "🅰️")
                        "MATH" -> Triple("Solved a mathematics puzzle correctly", KidSoftGreen , "🧮")
                        "PUZZLE" -> Triple("Matched shapes puzzle successfully", KidSoftPurple, "🧩")
                        else -> Triple("Completed learning activity", KidSoftBlue, "⭐")
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth().border(1.dp, entryColor.copy(alpha = 0.3f), RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                                .testTag("history_item_${record.id}"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(entryColor.copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = typeIcon, fontSize = 22.sp)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = titleText,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(GoldStar.copy(alpha = 0.15f))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "+${record.starsEarned}",
                                    fontWeight = FontWeight.ExtraBold,
                                    color = GoldStar,
                                    fontSize = 13.sp
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Icon(Icons.Default.Star, contentDescription = null, tint = GoldStar, modifier = Modifier.size(14.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
