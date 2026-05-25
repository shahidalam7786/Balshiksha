package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GameProgressDao {
    @Query("SELECT * FROM game_progress ORDER BY timestamp DESC")
    fun getAllProgress(): Flow<List<GameProgress>>

    @Query("SELECT SUM(starsEarned) FROM game_progress")
    fun getTotalStarsFlow(): Flow<Int?>

    @Query("SELECT COUNT(*) FROM game_progress WHERE gameType = :gameType AND progressKey = :progressKey")
    suspend fun checkProgressExists(gameType: String, progressKey: String): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: GameProgress)

    @Query("DELETE FROM game_progress")
    suspend fun clearAllProgress()
}
