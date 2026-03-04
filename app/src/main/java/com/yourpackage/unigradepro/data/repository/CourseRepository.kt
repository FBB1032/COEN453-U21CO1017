package com.yourpackage.unigradepro.data.repository

import com.yourpackage.unigradepro.data.local.CourseDao
import com.yourpackage.unigradepro.data.model.Course
import kotlinx.coroutines.flow.Flow

class CourseRepository(private val dao: CourseDao) {

    val allCourses: Flow<List<Course>> = dao.getAllCourses()

    suspend fun getCourseById(id: Int): Course? = dao.getCourseById(id)

    suspend fun insertCourse(course: Course) = dao.insertCourse(course)

    suspend fun updateCourse(course: Course) = dao.updateCourse(course)

    suspend fun deleteCourse(course: Course) = dao.deleteCourse(course)
}
