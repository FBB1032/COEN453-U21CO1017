package com.yourpackage.unigradepro.core.utils

import com.yourpackage.unigradepro.data.model.Course
import com.yourpackage.unigradepro.data.model.Grade

object GpaCalculator {

    fun gradeToPoint(grade: Grade): Double = when (grade) {
        Grade.A -> 5.0
        Grade.B -> 4.0
        Grade.C -> 3.0
        Grade.D -> 2.0
        Grade.E -> 1.0
        Grade.F -> 0.0
    }

    fun calculate(courses: List<Course>): Double {
        if (courses.isEmpty()) return 0.0
        val totalWeighted = courses.sumOf { gradeToPoint(it.grade) * it.creditUnit }
        val totalCredits = courses.sumOf { it.creditUnit }
        return if (totalCredits == 0) 0.0 else totalWeighted / totalCredits
    }

    fun formatGpa(gpa: Double): String = String.format("%.2f", gpa)

    fun gradeColor(grade: Grade): Long = when (grade) {
        Grade.A -> 0xFF4CAF50
        Grade.B -> 0xFF2196F3
        Grade.C -> 0xFFFF9800
        Grade.D -> 0xFFFF5722
        Grade.E -> 0xFFF44336
        Grade.F -> 0xFF9C27B0
    }

    fun classOfDegree(gpa: Double): String = when {
        gpa >= 4.50 -> "1st Class"
        gpa >= 3.50 -> "2nd Class Upper"
        gpa >= 2.40 -> "2nd Class Lower"
        gpa >= 1.50 -> "3rd Class"
        gpa > 0.0  -> "Pass"
        else       -> "N/A"
    }

    fun classShortLabel(gpa: Double): String = when {
        gpa >= 4.50 -> "1st"
        gpa >= 3.50 -> "2:1"
        gpa >= 2.40 -> "2:2"
        gpa >= 1.50 -> "3rd"
        gpa > 0.0  -> "Pass"
        else       -> "N/A"
    }
}
