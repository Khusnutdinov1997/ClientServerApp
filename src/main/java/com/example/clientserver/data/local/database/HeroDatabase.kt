package com.example.clientserver.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.clientserver.data.local.DatabaseConverter
import com.example.clientserver.data.local.dao.HeroDao
import com.example.clientserver.data.local.dao.HeroRemoteKeyDao
import com.example.clientserver.domain.model.Hero
import com.example.clientserver.domain.model.HeroRemoteKey

@Database(
    [
        Hero::class,
        HeroRemoteKey::class
    ],
    version = 1
)
@TypeConverters(DatabaseConverter::class)
abstract class HeroDatabase: RoomDatabase() {
    abstract fun heroDao(): HeroDao
    abstract fun heroRemoteKeyDao(): HeroRemoteKeyDao
}