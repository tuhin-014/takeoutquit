package com.vertexlabsolutions.takeoutquit.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface LoggedDayDao {
    @Query("SELECT * FROM logged_days ORDER BY date DESC")
    fun getAllLoggedDays(): Flow<List<LoggedDayEntity>>

    @Query("SELECT * FROM logged_days WHERE date = :date")
    suspend fun getLoggedDayByDate(date: String): LoggedDayEntity?

    @Query("SELECT * FROM logged_days WHERE date BETWEEN :startDate AND :endDate ORDER BY date ASC")
    fun getLoggedDaysBetween(startDate: String, endDate: String): Flow<List<LoggedDayEntity>>

    @Query("SELECT COUNT(*) FROM logged_days")
    fun getTotalDaysLogged(): Flow<Int>

    @Query("SELECT SUM(savedAmount) FROM logged_days")
    fun getTotalSaved(): Flow<Double?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLoggedDay(day: LoggedDayEntity): Long

    @Delete
    suspend fun deleteLoggedDay(day: LoggedDayEntity)

    @Query("DELETE FROM logged_days WHERE date = :date")
    suspend fun deleteLoggedDayByDate(date: String)

    @Query("DELETE FROM logged_days")
    suspend fun deleteAll()
}
