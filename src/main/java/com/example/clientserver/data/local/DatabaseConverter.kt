package com.example.clientserver.data.local

import androidx.room.TypeConverter

class DatabaseConverter {

    private val separator: String = ","

    @TypeConverter
    fun converterListToString(list: List<String>): String {
        val stringBuilder = StringBuilder()
        for (item in list) {
            stringBuilder.append(item).append(separator)
        }
        stringBuilder.setLength(stringBuilder.length - separator.length)
        return stringBuilder.toString()
    }

    @TypeConverter
    fun converterStringToList(string: String): List<String> {
        return string.split(separator)
    }


}