package com.yourpackage.unigradepro.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Grade {
    A, B, C, D, E, F
}

@Entity(tableName = "courses")
data class Course(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val creditUnit: Int,
    val grade: Grade
)
