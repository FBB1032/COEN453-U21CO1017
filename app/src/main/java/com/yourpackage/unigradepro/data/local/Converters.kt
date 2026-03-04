package com.yourpackage.unigradepro.data.local

import androidx.room.TypeConverter
import com.yourpackage.unigradepro.data.model.Grade

class Converters {
    @TypeConverter
    fun fromGrade(grade: Grade): String = grade.name

    @TypeConverter
    fun toGrade(value: String): Grade = Grade.valueOf(value)
}
