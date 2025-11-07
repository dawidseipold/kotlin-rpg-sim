package com.example.rpg_sim.di

import android.content.Context
import androidx.room.Room
import com.example.rpg_sim.data.local.dao.PlayerDao
import com.example.rpg_sim.data.local.db.AppDatabase
import com.example.rpg_sim.data.repo.PlayerRepository
import com.example.rpg_sim.data.repo.PlayerRepositoryImpl
import com.example.rpg_sim.domain.usecase.CreatePlayerUseCase
import com.example.rpg_sim.domain.usecase.GetPlayerUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDb(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, "game.db").build()

    @Provides fun providePlayerDao(db: AppDatabase): PlayerDao = db.playerDao()

    @Provides
    @Singleton
    fun providePlayerRepo(dao: PlayerDao): PlayerRepository = PlayerRepositoryImpl(dao)

    @Provides fun provideGetPlayer(repo: PlayerRepository) = GetPlayerUseCase(repo)
    @Provides fun provideCreatePlayer(repo: PlayerRepository) = CreatePlayerUseCase(repo)
}