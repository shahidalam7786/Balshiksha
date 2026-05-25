package com.example.ui

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GameDatabase
import com.example.data.GameProgress
import com.example.data.GameRepository
import com.example.tts.PronunciationHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.random.Random

enum class Screen {
    DASHBOARD,
    ALPHABET,
    MATH,
    PUZZLE,
    ACHIEVEMENTS
}

data class AlphabetItem(
    val letter: Char,
    val word: String,
    val hindiWord: String,
    val emoji: String,
    val colorHex: Long
)

data class MathGameQuestion(
    val type: String,          // "COUNTING" or "ADDITION" or "SUBTRACTION"
    val emoji: String,
    val val1: Int,
    val val2: Int = 0,
    val total: Int,
    val questionText: String,
    val questionHindiText: String,
    val options: List<Int>
)

data class PuzzleShape(
    val id: String,
    val name: String,
    val nameHindi: String,
    val emoji: String,
    val colorVal: Long,
    var isMatched: Boolean = false
)

data class ShadowShape(
    val id: String,
    val emoji: String,
    val name: String
)

data class GameBadge(
    val id: String,
    val name: String,
    val description: String,
    val emoji: String,
    val isUnlocked: Boolean,
    val progressDesc: String,
    val tintColorHex: Long,
    val category: String
)

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: GameRepository
    private val _ttsHelper = PronunciationHelper(application)

    // Reactive progress state from Room
    val allProgress: StateFlow<List<GameProgress>>
    val totalStars: StateFlow<Int>
    val badges: StateFlow<List<GameBadge>>

    // Navigation and sound settings
    private val _currentScreen = MutableStateFlow(Screen.DASHBOARD)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val _isSoundEnabled = MutableStateFlow(true)
    val isSoundEnabled: StateFlow<Boolean> = _isSoundEnabled.asStateFlow()

    // 1. Alphabet game state
    val alphabetList = listOf(
        AlphabetItem('A', "Apple", "सेब", "🍎", 0xFFE74C3C),
        AlphabetItem('B', "Ball", "गेंद", "⚽", 0xFF3498DB),
        AlphabetItem('C', "Cat", "बिल्ली", "🐱", 0xFFF1C40F),
        AlphabetItem('D', "Dog", "कुत्ता", "🐶", 0xFFE67E22),
        AlphabetItem('E', "Elephant", "हाथी", "🐘", 0xFF9B59B6),
        AlphabetItem('F', "Fish", "मछली", "🐟", 0xFF1ABC9C),
        AlphabetItem('G', "Grapes", "अंगूर", "🍇", 0xFF2ECC71),
        AlphabetItem('H', "House", "घर", "🏠", 0xFF34495E),
        AlphabetItem('I', "Ice Cream", "कुल्फी", "🍦", 0xFFF1948A),
        AlphabetItem('J', "Jar", "जार", "🍯", 0xFFF5B041),
        AlphabetItem('K', "Kite", "पतंग", "🪁", 0xFF5DADE2),
        AlphabetItem('L', "Lion", "शेर", "🦁", 0xFFEB984E),
        AlphabetItem('M', "Monkey", "बंदर", "🐒", 0xFFAF7AC5),
        AlphabetItem('N', "Nest", "घोंसला", "🐦", 0xFF48C9B0),
        AlphabetItem('O', "Orange", "संतरा", "🍊", 0xFFF39C12),
        AlphabetItem('P', "Parrot", "तोता", "🦜", 0xFF52BE80),
        AlphabetItem('Q', "Queen", "रानी", "👑", 0xFFBB8FCE),
        AlphabetItem('R', "Rabbit", "खरगोश", "🐰", 0xFF85929E),
        AlphabetItem('S', "Sun", "सूरज", "☀️", 0xFFF4D03F),
        AlphabetItem('T', "Tiger", "बाघ", "🐯", 0xFFDC7633),
        AlphabetItem('U', "Umbrella", "छाता", "☂️", 0xFF5499C7),
        AlphabetItem('V', "Van", "गाड़ी", "🚐", 0xFF45B39D),
        AlphabetItem('W', "Watermelon", "तरबूज", "🍉", 0xFF58D68D),
        AlphabetItem('X', "Xylophone", "जलतरंग", "🎷", 0xFFA569BD),
        AlphabetItem('Y', "Yacht", "नाव", "⛵", 0xFFEC7063), // boat/yacht emoji replaced with clean sailing boat
        AlphabetItem('Z', "Zebra", "जेब्रा", "🦓", 0xFF566573)
    )
    
    private val _selectedLetter = MutableStateFlow<AlphabetItem?>(null)
    val selectedLetter: StateFlow<AlphabetItem?> = _selectedLetter.asStateFlow()

    // 2. Math game state
    private val _mathQuestion = MutableStateFlow<MathGameQuestion?>(null)
    val mathQuestion: StateFlow<MathGameQuestion?> = _mathQuestion.asStateFlow()

    private val _selectedMathAnswer = MutableStateFlow<Int?>(null)
    val selectedMathAnswer: StateFlow<Int?> = _selectedMathAnswer.asStateFlow()

    private val _mathResultCorrect = MutableStateFlow<Boolean?>(null) // true=correct, false=wrong, null=none
    val mathResultCorrect: StateFlow<Boolean?> = _mathResultCorrect.asStateFlow()

    private val _mathScore = MutableStateFlow(0)
    val mathScore: StateFlow<Int> = _mathScore.asStateFlow()

    // Math game types
    private val _mathModeType = MutableStateFlow("COUNTING") // "COUNTING" or "ADD_SUB"
    val mathModeType: StateFlow<String> = _mathModeType.asStateFlow()

    // 3. Shape Matching Puzzle state
    private val _puzzleShapes = MutableStateFlow<List<PuzzleShape>>(emptyList())
    val puzzleShapes: StateFlow<List<PuzzleShape>> = _puzzleShapes.asStateFlow()

    private val _shadowShapes = MutableStateFlow<List<ShadowShape>>(emptyList())
    val shadowShapes: StateFlow<List<ShadowShape>> = _shadowShapes.asStateFlow()

    private val _selectedLeftShapeId = MutableStateFlow<String?>(null)
    val selectedLeftShapeId: StateFlow<String?> = _selectedLeftShapeId.asStateFlow()

    private val _puzzleCompleted = MutableStateFlow(false)
    val puzzleCompleted: StateFlow<Boolean> = _puzzleCompleted.asStateFlow()

    private val _puzzleMatchStarsEarned = MutableStateFlow(0)
    val puzzleMatchStarsEarned: StateFlow<Int> = _puzzleMatchStarsEarned.asStateFlow()

    // 3. Puzzle Level state (1 = Easy, 2 = Expert)
    private val _puzzleLevel = MutableStateFlow(1)
    val puzzleLevel: StateFlow<Int> = _puzzleLevel.asStateFlow()

    init {
        val database = GameDatabase.getDatabase(application)
        repository = GameRepository(database.gameProgressDao())

        allProgress = repository.allProgress.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        totalStars = repository.totalStars.map { it ?: 0 }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

        badges = allProgress.map { progress ->
            val totalStrs = progress.sumOf { it.starsEarned }
            
            val alphabetCompletes = progress.filter { it.gameType == "ALPHABET" }.map { it.progressKey }.distinct()
            val alphabetCount = alphabetCompletes.size
            
            // Math counts
            val mathCompletes = progress.filter { it.gameType == "MATH" }
            val countingCount = mathCompletes.count { it.progressKey.startsWith("COUNTING") }
            val additionCount = mathCompletes.count { it.progressKey.startsWith("ADDITION") }
            val subtractionCount = mathCompletes.count { it.progressKey.startsWith("SUBTRACTION") }
            val totalMathSolved = countingCount + additionCount + subtractionCount
            
            // Puzzle counts
            val puzzleCount = progress.count { it.gameType == "PUZZLE" }
            
            listOf(
                GameBadge(
                    id = "ALPHABET_STARTER",
                    name = "Varnamala Shuru 🗺️",
                    description = "Explore 3 english alphabets!",
                    emoji = "📚",
                    isUnlocked = alphabetCount >= 3,
                    progressDesc = "$alphabetCount / 3 letters",
                    tintColorHex = 0xFFECFDF5,
                    category = "ALPHABET"
                ),
                GameBadge(
                    id = "ALPHABET_ACE",
                    name = "Mela Captain 🎖️",
                    description = "Explore 10 different letters!",
                    emoji = "🎖️",
                    isUnlocked = alphabetCount >= 10,
                    progressDesc = "$alphabetCount / 10 letters",
                    tintColorHex = 0xFFFAF5FF,
                    category = "ALPHABET"
                ),
                GameBadge(
                    id = "ALPHABET_MASTER",
                    name = "Angrezi King 👑",
                    description = "Learn pronounciation of all 26 letters!",
                    emoji = "🌟",
                    isUnlocked = alphabetCount >= 26,
                    progressDesc = "$alphabetCount / 26 letters",
                    tintColorHex = 0xFFFEF2F2,
                    category = "ALPHABET"
                ),
                GameBadge(
                    id = "COUNTING_CHAMP",
                    name = "Counting Champ 📈",
                    description = "Solve 3 Counting questions!",
                    emoji = "🍎",
                    isUnlocked = countingCount >= 3,
                    progressDesc = "$countingCount / 3 completed",
                    tintColorHex = 0xFFFFF7ED,
                    category = "MATH"
                ),
                GameBadge(
                    id = "ADDITION_HERO",
                    name = "Addition Hero ➕",
                    description = "Unlock and solve 3 addition puzzles!",
                    emoji = "⚡",
                    isUnlocked = additionCount >= 3,
                    progressDesc = "$additionCount / 3 completed",
                    tintColorHex = 0xFFEFF6FF,
                    category = "MATH"
                ),
                GameBadge(
                    id = "SUBTRACTION_MAESTRO",
                    name = "Subtraction Maestro ➖",
                    description = "Unlock and solve 3 subtraction questions!",
                    emoji = "🎩",
                    isUnlocked = subtractionCount >= 3,
                    progressDesc = "$subtractionCount / 3 completed",
                    tintColorHex = 0xFFFFF1F2,
                    category = "MATH"
                ),
                GameBadge(
                    id = "MATH_WIZARD",
                    name = "Ganit Guru 🧠",
                    description = "Solve 10 Math problems in total!",
                    emoji = "🔮",
                    isUnlocked = totalMathSolved >= 10,
                    progressDesc = "$totalMathSolved / 10 solved",
                    tintColorHex = 0xFFF0FDF4,
                    category = "MATH"
                ),
                GameBadge(
                    id = "PUZZLE_START",
                    name = "Aakar Connector 🔺",
                    description = "Complete 1 Shape Matching puzzle board!",
                    emoji = "🪁",
                    isUnlocked = puzzleCount >= 1,
                    progressDesc = "$puzzleCount / 1 completed",
                    tintColorHex = 0xFFECFEFF,
                    category = "PUZZLE"
                ),
                GameBadge(
                    id = "PUZZLE_EXPERT",
                    name = "Shadow Grandmaster 🧿",
                    description = "Complete 5 Shape Matching puzzle boards!",
                    emoji = "🧩",
                    isUnlocked = puzzleCount >= 5,
                    progressDesc = "$puzzleCount / 5 completed",
                    tintColorHex = 0xFFF5F3FF,
                    category = "PUZZLE"
                ),
                GameBadge(
                    id = "STAR_BRONZE",
                    name = "Sitare Collector 🥉",
                    description = "Earn 15 stars in your learning quest!",
                    emoji = "🥉",
                    isUnlocked = totalStrs >= 15,
                    progressDesc = "$totalStrs / 15 stars",
                    tintColorHex = 0xFFFFFBEB,
                    category = "STARS"
                ),
                GameBadge(
                    id = "STAR_SILVER",
                    name = "Super Explorer 🥈",
                    description = "Gather 35 stars to unlock locked content!",
                    emoji = "🥈",
                    isUnlocked = totalStrs >= 35,
                    progressDesc = "$totalStrs / 35 stars",
                    tintColorHex = 0xFFF1F5F9,
                    category = "STARS"
                ),
                GameBadge(
                    id = "STAR_GOLD",
                    name = "Supreme Legend 🥇",
                    description = "Collect 60 glittering golden stars!",
                    emoji = "🥇",
                    isUnlocked = totalStrs >= 60,
                    progressDesc = "$totalStrs / 60 stars",
                    tintColorHex = 0xFFFEF2F2,
                    category = "STARS"
                )
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        initNewMathQuestion()
        initNewPuzzle()
    }

    fun navigateTo(screen: Screen) {
        _currentScreen.value = screen
        speakScreenContext(screen)
    }

    fun toggleSound() {
        _isSoundEnabled.value = !_isSoundEnabled.value
    }

    fun speak(text: String) {
        if (_isSoundEnabled.value) {
            _ttsHelper.speak(text)
        }
    }

    private fun speakScreenContext(screen: Screen) {
        when(screen) {
            Screen.DASHBOARD -> speak("Welcome to Bal Shiksha! Let's play and learn!")
            Screen.ALPHABET -> speak("English Alphabets screen! Tap on any letter to learn how to pronounce!")
            Screen.MATH -> speak("Math Champ game! Let's play math puzzles!")
            Screen.PUZZLE -> speak("Shape Matching Puzzle! Connect the shapes with their shadow outlines!")
            Screen.ACHIEVEMENTS -> speak("Wow! Look at all your successes and stars earned!")
        }
    }

    // 1. ALPHABET ACTIONS
    fun selectLetter(item: AlphabetItem) {
        _selectedLetter.value = item
        // Speak pronounciation and sample
        speak("${item.letter}. ${item.letter} for ${item.word}!")
        
        viewModelScope.launch {
            repository.recordCompletion("ALPHABET", item.letter.toString(), 1)
        }
    }

    val alphabetEmojis = listOf("🍎", "⚽", "🐱", "🐶", "🐘", "🐟", "🍇", "🏠", "🍦", "🍭", "🪁", "🦁", "🐒", "🍒", "🍊", "🦜", "👑", "🐰", "☀️", "🐯", "☂️", "🚐", "🍉", "🎻", "⛵", "🦓")

    // 2. MATH ACTIONS
    fun setMathMode(mode: String) {
        _mathModeType.value = mode
        initNewMathQuestion()
    }

    fun initNewMathQuestion() {
        _selectedMathAnswer.value = null
        _mathResultCorrect.value = null

        val randomMode = _mathModeType.value
        val emojiList = listOf("🍓", "🍌", "🍎", "🎈", "🧸", "🐱", "🐰", "🐸", "🍬", "🍭", "🍩")
        val chosenEmoji = emojiList[Random.nextInt(emojiList.size)]

        val question = if (randomMode == "COUNTING") {
            val count = Random.nextInt(1, 8)
            val optionsList = generateOptions(count, 1..10)
            MathGameQuestion(
                type = "COUNTING",
                emoji = chosenEmoji,
                val1 = count,
                total = count,
                questionText = "Count the objects: How many do you see?",
                questionHindiText = "वस्तुओं को गिनें: आपको कितने दिख रहे हैं?",
                options = optionsList
            )
        } else {
            // ADD_SUB
            val typeAdd = Random.nextBoolean()
            if (typeAdd) {
                val v1 = Random.nextInt(1, 6)
                val v2 = Random.nextInt(1, 5)
                val sum = v1 + v2
                val optionsList = generateOptions(sum, 1..12)
                MathGameQuestion(
                    type = "ADDITION",
                    emoji = chosenEmoji,
                    val1 = v1,
                    val2 = v2,
                    total = sum,
                    questionText = "Add them up: Can you join these?",
                    questionHindiText = "जोड़ें: कुल मिलकर कितने होंगे?",
                    options = optionsList
                )
            } else {
                // subtraction
                val v1 = Random.nextInt(3, 9)
                val v2 = Random.nextInt(1, v1)
                val sub = v1 - v2
                val optionsList = generateOptions(sub, 1..10)
                MathGameQuestion(
                    type = "SUBTRACTION",
                    emoji = chosenEmoji,
                    val1 = v1,
                    val2 = v2,
                    total = sub,
                    questionText = "Take away: subtract them!",
                    questionHindiText = "घटाएं: इसमें से इसे निकालें तो कितने बचे?",
                    options = optionsList
                )
            }
        }

        _mathQuestion.value = question
    }

    private fun generateOptions(correctAnswer: Int, range: IntRange): List<Int> {
        val options = mutableSetOf<Int>()
        options.add(correctAnswer)
        while (options.size < 3) {
            val wrongAns = Random.nextInt(range.first, range.last + 1)
            options.add(wrongAns)
        }
        return options.toList().shuffled()
    }

    fun selectMathOption(ans: Int) {
        if (_mathResultCorrect.value != null) return // Already answered

        _selectedMathAnswer.value = ans
        val currentQ = _mathQuestion.value ?: return

        if (ans == currentQ.total) {
            _mathResultCorrect.value = true
            _mathScore.value += 1
            speakYesAwesome(currentQ)
            viewModelScope.launch {
                repository.recordCompletion("MATH", currentQ.type + "_" + System.currentTimeMillis(), 3)
            }
        } else {
            _mathResultCorrect.value = false
            speak("Uh oh! Try again! Let's count again Together!")
        }
    }

    private fun speakYesAwesome(q: MathGameQuestion) {
        val phrase = when(q.type) {
            "COUNTING" -> "Correct! You successfully counted ${q.total} objects! Excellent job!"
            "ADDITION" -> "Wow! ${q.val1} plus ${q.val2} is ${q.total}! You are a math star!"
            "SUBTRACTION" -> "Superb! ${q.val1} minus ${q.val2} is ${q.total}! Correct answer!"
            else -> "Perfect answer! Great job!"
        }
        speak(phrase)
    }


    // 3. PUZZLE ACTIONS
    fun setPuzzleLevel(level: Int) {
        _puzzleLevel.value = level
        initNewPuzzle()
    }

    fun initNewPuzzle() {
        _selectedLeftShapeId.value = null
        _puzzleCompleted.value = false
        _puzzleMatchStarsEarned.value = 0

        val masterShapes = if (_puzzleLevel.value == 1) {
            listOf(
                PuzzleShape("CIRCLE", "Circle", "गोला", "🔵", 0xFF3498DB),
                PuzzleShape("SQUARE", "Square", "चौकोर", "🟩", 0xFF2ECC71),
                PuzzleShape("TRIANGLE", "Triangle", "त्रिकोण", "🔺", 0xFFE67E22)
            )
        } else {
            listOf(
                PuzzleShape("HEART", "Heart", "दिल", "❤️", 0xFFE74C3C),
                PuzzleShape("STAR", "Star", "तारा", "⭐", 0xFFFAB005),
                PuzzleShape("TRIANGLE", "Triangle", "त्रिकोण", "🔺", 0xFFE67E22),
                PuzzleShape("CIRCLE", "Circle", "गोला", "🔵", 0xFF3498DB),
                PuzzleShape("SQUARE", "Square", "चौकोर", "🟩", 0xFF2ECC71)
            )
        }

        // Randomize the items for left
        val randomizedLeft = masterShapes.shuffled().map { it.copy() }

        // Create shadows for the right with distinct layout order
        val shadows = masterShapes.shuffled().map {
            ShadowShape(it.id, "🔳", it.name) // Hollow/Shadow representations
        }

        _puzzleShapes.value = randomizedLeft
        _shadowShapes.value = shadows
    }

    fun selectLeftShape(id: String) {
        val isAlreadyMatched = _puzzleShapes.value.find { it.id == id }?.isMatched ?: false
        if (isAlreadyMatched) return

        _selectedLeftShapeId.value = id
        val shapeName = _puzzleShapes.value.find { it.id == id }?.name ?: ""
        speak("Shape matched $shapeName! Now select where it fits!")
    }

    fun matchWithShadow(shadowId: String) {
        val leftId = _selectedLeftShapeId.value ?: return

        if (leftId == shadowId) {
            // Match found!
            val updated = _puzzleShapes.value.map {
                if (it.id == leftId) it.copy(isMatched = true) else it
            }
            _puzzleShapes.value = updated
            _selectedLeftShapeId.value = null

            val shapeName = updated.find { it.id == leftId }?.name ?: ""
            speak("Correct! $shapeName matched smoothly!")

            // Check if all matched
            if (updated.all { it.isMatched }) {
                _puzzleCompleted.value = true
                val earned = if (_puzzleLevel.value == 1) 3 else 5
                _puzzleMatchStarsEarned.value = earned
                speak("Unbelievable! You completed the ${if (_puzzleLevel.value == 1) "Easy" else "Expert"} Shape Matching Puzzle perfectly! Take $earned shining stars!")
                viewModelScope.launch {
                    repository.recordCompletion("PUZZLE", "SHAPE_LEVEL_${_puzzleLevel.value}_" + System.currentTimeMillis(), earned)
                }
            }
        } else {
            // Wrong match
            speak("Oh! That shape does not fit there. Try another shadow outline!")
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAll()
            _mathScore.value = 0
            _puzzleLevel.value = 1
            speak("All progress has been reset successfully. Start your beautiful learning adventure again!")
        }
    }

    override fun onCleared() {
        super.onCleared()
        _ttsHelper.shutdown()
    }
}
