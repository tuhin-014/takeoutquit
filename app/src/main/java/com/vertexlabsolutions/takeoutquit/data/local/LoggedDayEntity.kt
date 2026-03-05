package com.vertexlabsolutions.takeoutquit.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "logged_days")
data class LoggedDayEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: String, // ISO date format: yyyy-MM-dd
    val savedAmount: Double,
    val createdAt: Long = System.currentTimeMillis()
)
