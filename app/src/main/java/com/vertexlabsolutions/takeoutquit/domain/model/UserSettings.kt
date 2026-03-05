package com.vertexlabsolutions.takeoutquit.domain.model

data class UserSettings(
    val avgMealCost: Double = 25.0,
    val notificationsEnabled: Boolean = false
)
