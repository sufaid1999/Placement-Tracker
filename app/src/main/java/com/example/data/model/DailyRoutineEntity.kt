package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity representing one calendar day of routines and study progress.
 */
@Entity(tableName = "daily_routines")
data class DailyRoutineEntity(
    @PrimaryKey
    val date: String, // Format: YYYY-MM-DD
    val wakeUp430: Boolean = false, // 4:30 AM Wake Up (★★★)
    val study1Dsa: Boolean = false, // 04:30 - 05:30 Study 1 (DSA)
    val study2SpringBoot: Boolean = false, // 05:30 - 06:30 Study 2 (Spring Boot/Java)
    val freshReady: Boolean = false, // 06:30 - 07:30 Fresh/Ready
    val collegeDeepStudy: Boolean = false, // 07:30 - 14:00 College/Deep Study
    val lunchFree: Boolean = false, // 14:00 - 15:30 Lunch + Free
    val powerSleep: Boolean = false, // 15:30 - 18:00 Power Sleep
    val marketDbmsWater: Boolean = false, // 18:00 - 19:30 Market + Study (DBMS) + Water
    val dinner: Boolean = false, // 20:00 - 22:30 Dinner
    val funGame: Boolean = false, // 22:30 - 00:30 Fun (Game)
    val nightSleep: Boolean = false, // 00:30 - 04:30 Night Sleep
    val waterGlasses: Int = 0, // Out of 8 glasses (~2.5L-3L)
    val dsaProblemsSolved: Int = 0,
    val notes: String = "",
    val subjectsStudied: String = "" // Comma separated list
) {
    /**
     * Calculates the daily score percentage based on schedule completion.
     * 4:30 AM wake up is weighted higher (3 stars) in importance.
     */
    fun calculateScorePercent(): Int {
        var totalPoints = 0
        var maxPoints = 0

        // 4:30 AM Wake Up is 3-star status (weighted x3)
        maxPoints += 3
        if (wakeUp430) totalPoints += 3

        // Routine slots (1 point each)
        val slots = listOf(
            study1Dsa,
            study2SpringBoot,
            freshReady,
            collegeDeepStudy,
            lunchFree,
            powerSleep,
            marketDbmsWater,
            dinner,
            funGame,
            nightSleep
        )

        maxPoints += slots.size
        totalPoints += slots.count { it }

        return if (maxPoints > 0) ((totalPoints.toFloat() / maxPoints) * 100).toInt() else 0
    }
}
