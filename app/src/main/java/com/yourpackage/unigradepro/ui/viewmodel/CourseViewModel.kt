package com.yourpackage.unigradepro.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.yourpackage.unigradepro.core.utils.GpaCalculator
import com.yourpackage.unigradepro.data.local.CourseDatabase
import com.yourpackage.unigradepro.data.model.Course
import com.yourpackage.unigradepro.data.repository.CourseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DashboardUiState(
    val courses: List<Course> = emptyList(),
    val gpa: Double = 0.0,
    val totalCredits: Int = 0
)

class CourseViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CourseRepository

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        val dao = CourseDatabase.getInstance(application).courseDao()
        repository = CourseRepository(dao)
        viewModelScope.launch {
            repository.allCourses.collect { courses ->
                _uiState.update {
                    it.copy(
                        courses = courses,
                        gpa = GpaCalculator.calculate(courses),
                        totalCredits = courses.sumOf { c -> c.creditUnit }
                    )
                }
            }
        }
    }

    fun insertCourse(course: Course) {
        viewModelScope.launch { repository.insertCourse(course) }
    }

    fun updateCourse(course: Course) {
        viewModelScope.launch { repository.updateCourse(course) }
    }

    fun deleteCourse(course: Course) {
        viewModelScope.launch { repository.deleteCourse(course) }
    }

    suspend fun getCourseById(id: Int): Course? = repository.getCourseById(id)
}
