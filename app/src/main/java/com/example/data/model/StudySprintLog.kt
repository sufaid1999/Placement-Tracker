package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_sprints")
data class StudySprintLog(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: String, // YYYY-MM-DD
    val timestamp: Long = System.currentTimeMillis(),
    val subject: String,
    val topic: String = "",
    val durationMinutes: Int,
    val dsaProblemsSolved: Int = 0,
    val notes: String = "",
    val difficulty: String = "Medium" // Easy, Medium, Hard
)
