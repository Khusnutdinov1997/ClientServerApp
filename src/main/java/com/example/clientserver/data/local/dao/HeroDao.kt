package com.example.clientserver.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.clientserver.domain.model.Hero

@Dao
interface HeroDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addHeroes(heroes: List<Hero>)

    @Query("DELETE FROM hero_table")
    suspend fun deleteHeroes()

    @Query("SELECT * FROM  hero_table where id= :id")
    suspend fun getSelectedHero(id: Int): Hero

    @Query("SELECT * FROM hero_table ORDER BY id ASC ")
    fun getAllHeroes(): PagingSource<Int, Hero>
}