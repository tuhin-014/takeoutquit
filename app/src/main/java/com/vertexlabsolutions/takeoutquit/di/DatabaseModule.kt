package com.vertexlabsolutions.takeoutquit.di

import android.content.Context
import androidx.room.Room
import com.vertexlabsolutions.takeoutquit.data.local.AppDatabase
import com.vertexlabsolutions.takeoutquit.data.local.LoggedDayDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideLoggedDayDao(database: AppDatabase): LoggedDayDao {
        return database.loggedDayDao()
    }
}
