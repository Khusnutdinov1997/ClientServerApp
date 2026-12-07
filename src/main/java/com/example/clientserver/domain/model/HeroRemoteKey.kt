package com.example.clientserver.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.clientserver.utils.Constants.HERO_REMOTE_KEY_TABLE

@Entity(tableName = HERO_REMOTE_KEY_TABLE)
data class HeroRemoteKey(
    val prevPage: Int?,
    val nextPage: Int?,
    @PrimaryKey(autoGenerate = false) val id: Int
)
