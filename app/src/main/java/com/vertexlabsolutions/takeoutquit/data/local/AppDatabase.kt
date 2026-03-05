package com.vertexlabsolutions.takeoutquit.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [LoggedDayEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun loggedDayDao(): LoggedDayDao

    companion object {
        const val DATABASE_NAME = "takeoutquit_db"
    }
}
