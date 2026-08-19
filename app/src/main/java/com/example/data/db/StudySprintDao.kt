package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.StudySprintLog
import kotlinx.coroutines.flow.Flow

@Dao
interface StudySprintDao {
    @Query("SELECT * FROM study_sprints ORDER BY timestamp DESC")
    fun getAllSprints(): Flow<List<StudySprintLog>>

    @Query("SELECT * FROM study_sprints WHERE date = :date ORDER BY timestamp DESC")
    fun getSprintsForDate(date: String): Flow<List<StudySprintLog>>

    @Query("SELECT * FROM study_sprints WHERE subject = :subject ORDER BY timestamp DESC")
    fun getSprintsForSubject(subject: String): Flow<List<StudySprintLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSprint(sprint: StudySprintLog)

    @Query("DELETE FROM study_sprints WHERE id = :id")
    suspend fun deleteSprint(id: Long)
}
