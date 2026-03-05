package com.vertexlabsolutions.takeoutquit.domain.model

import java.time.LocalDate

data class LoggedDay(
    val id: Long = 0,
    val date: LocalDate,
    val savedAmount: Double,
    val createdAt: Long = System.currentTimeMillis()
)
