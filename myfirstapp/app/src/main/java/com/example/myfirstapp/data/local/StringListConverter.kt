package com.example.myfirstapp.data.local

import androidx.room.TypeConverter

class StringListConverter {
    @TypeConverter
    fun fromList(value: List<String>?): String = value?.joinToString("\u001F") ?: ""

    @TypeConverter
    fun toList(value: String): List<String>? = value.takeIf { it.isNotEmpty() }?.split("\u001F")
}
