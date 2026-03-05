package com.vertexlabsolutions.takeoutquit.data.repository

import com.vertexlabsolutions.takeoutquit.data.local.LoggedDayDao
import com.vertexlabsolutions.takeoutquit.data.local.LoggedDayEntity
import com.vertexlabsolutions.takeoutquit.domain.model.LoggedDay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TakeoutRepository @Inject constructor(
    private val loggedDayDao: LoggedDayDao
) {
    private val dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE

    fun getAllLoggedDays(): Flow<List<LoggedDay>> {
        return loggedDayDao.getAllLoggedDays().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    fun getLoggedDaysBetween(startDate: LocalDate, endDate: LocalDate): Flow<List<LoggedDay>> {
        return loggedDayDao.getLoggedDaysBetween(
            startDate.format(dateFormatter),
            endDate.format(dateFormatter)
        ).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    suspend fun toggleDay(date: LocalDate, savedAmount: Double): Boolean {
        val dateString = date.format(dateFormatter)
        val existing = loggedDayDao.getLoggedDayByDate(dateString)

        return if (existing != null) {
            loggedDayDao.deleteLoggedDayByDate(dateString)
            false // Day was removed
        } else {
            val entity = LoggedDayEntity(
                date = dateString,
                savedAmount = savedAmount
            )
            loggedDayDao.insertLoggedDay(entity)
            true // Day was added
        }
    }

    suspend fun isDayLogged(date: LocalDate): Boolean {
        return loggedDayDao.getLoggedDayByDate(date.format(dateFormatter)) != null
    }

    fun getTotalDaysLogged(): Flow<Int> = loggedDayDao.getTotalDaysLogged()

    fun getTotalSaved(): Flow<Double> = loggedDayDao.getTotalSaved().map { it ?: 0.0 }

    suspend fun deleteAll() = loggedDayDao.deleteAll()

    private fun LoggedDayEntity.toDomain(): LoggedDay {
        return LoggedDay(
            id = id,
            date = LocalDate.parse(date, dateFormatter),
            savedAmount = savedAmount,
            createdAt = createdAt
        )
    }
}
