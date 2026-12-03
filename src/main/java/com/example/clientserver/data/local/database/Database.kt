package com.example.clientserver.data.local.database

import androidx.room.Database
import com.example.clientserver.data.local.dao.HeroDao
import com.example.clientserver.domain.model.Hero

@Database(
    [Hero::class],
    version = 1
)
abstract class Database {
    abstract fun heroDao(): HeroDao
}