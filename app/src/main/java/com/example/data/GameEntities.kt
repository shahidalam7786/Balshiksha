package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_progress")
data class GameProgress(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val gameType: String,      // "ALPHABET", "MATH", "PUZZLE"
    val progressKey: String,   // Letter like "A", or "MATH_LVL_1", etc.
    val starsEarned: Int,
    val timestamp: Long = System.currentTimeMillis()
)
