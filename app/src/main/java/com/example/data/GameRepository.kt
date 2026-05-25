package com.example.data

import kotlinx.coroutines.flow.Flow

class GameRepository(private val dao: GameProgressDao) {
    val allProgress: Flow<List<GameProgress>> = dao.getAllProgress()
    val totalStars: Flow<Int?> = dao.getTotalStarsFlow()

    suspend fun recordCompletion(gameType: String, progressKey: String, stars: Int) {
        val entry = GameProgress(
            gameType = gameType,
            progressKey = progressKey,
            starsEarned = stars
        )
        dao.insertProgress(entry)
    }

    suspend fun hasCompleted(gameType: String, progressKey: String): Boolean {
        return dao.checkProgressExists(gameType, progressKey) > 0
    }

    suspend fun resetAll() {
        dao.clearAllProgress()
    }
}
