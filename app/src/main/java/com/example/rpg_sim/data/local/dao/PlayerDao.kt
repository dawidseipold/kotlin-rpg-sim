package com.example.rpg_sim.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.rpg_sim.data.local.entity.PlayerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayerDao {
    @Query("SELECT * FROM players WHERE id = :id LIMIT 1")
    suspend fun get(id: String = "local"): PlayerEntity?

    @Query("SELECT * FROM players WHERE id = :id LIMIT 1")
    fun observe(id: String = "local"): Flow<PlayerEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: PlayerEntity)

    @Query("DELETE FROM players")
    suspend fun deleteAll()
}