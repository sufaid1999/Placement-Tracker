package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.DailyRoutineEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyRoutineDao {
    @Query("SELECT * FROM daily_routines ORDER BY date DESC")
    fun getAllRoutines(): Flow<List<DailyRoutineEntity>>

    @Query("SELECT * FROM daily_routines WHERE date = :date LIMIT 1")
    fun getRoutineByDate(date: String): Flow<DailyRoutineEntity?>

    @Query("SELECT * FROM daily_routines WHERE date = :date LIMIT 1")
    suspend fun getRoutineByDateDirect(date: String): DailyRoutineEntity?

    @Query("SELECT * FROM daily_routines WHERE date BETWEEN :startDate AND :endDate ORDER BY date ASC")
    fun getRoutinesBetween(startDate: String, endDate: String): Flow<List<DailyRoutineEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRoutine(routine: DailyRoutineEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(routines: List<DailyRoutineEntity>)

    @Update
    suspend fun updateRoutine(routine: DailyRoutineEntity)

    @Query("DELETE FROM daily_routines WHERE date = :date")
    suspend fun deleteRoutine(date: String)
}
