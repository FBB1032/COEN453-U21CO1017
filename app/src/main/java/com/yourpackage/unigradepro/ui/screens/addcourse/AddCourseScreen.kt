package com.yourpackage.unigradepro.ui.screens.addcourse

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.yourpackage.unigradepro.data.model.Course
import com.yourpackage.unigradepro.data.model.Grade
import com.yourpackage.unigradepro.ui.components.InputField
import com.yourpackage.unigradepro.ui.components.PrimaryButton
import com.yourpackage.unigradepro.ui.viewmodel.CourseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCourseScreen(
    viewModel: CourseViewModel,
    courseId: Int?,
    onNavigateBack: () -> Unit
) {
    val isEditMode = courseId != null

    var title by remember { mutableStateOf("") }
    var creditUnit by remember { mutableStateOf("") }
    var selectedGrade by remember { mutableStateOf(Grade.A) }
    var dropdownExpanded by remember { mutableStateOf(false) }
    var titleError by remember { mutableStateOf<String?>(null) }
    var creditError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(courseId) {
        if (courseId != null) {
            viewModel.getCourseById(courseId)?.let { course ->
                title = course.title
                creditUnit = course.creditUnit.toString()
                selectedGrade = course.grade
            }
        }
    }

    fun validate(): Boolean {
        titleError = if (title.isBlank()) "Course title is required" else null
        creditError = when {
            creditUnit.isBlank() -> "Credit unit is required"
            creditUnit.toIntOrNull() == null -> "Enter a valid number"
            creditUnit.toInt() < 1 -> "Minimum credit unit is 1"
            creditUnit.toInt() > 6 -> "Maximum credit unit is 6"
            else -> null
        }
        return titleError == null && creditError == null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isEditMode) "Edit Course" else "Add Course",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Navigate back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    InputField(
                        value = title,
                        onValueChange = {
                            title = it
                            if (titleError != null) titleError = null
                        },
                        label = "Course Title",
                        error = titleError,
                        modifier = Modifier.fillMaxWidth()
                    )

                    InputField(
                        value = creditUnit,
                        onValueChange = {
                            creditUnit = it
                            if (creditError != null) creditError = null
                        },
                        label = "Credit Unit (1–6)",
                        error = creditError,
                        keyboardType = KeyboardType.Number,
                        modifier = Modifier.fillMaxWidth()
                    )

                    ExposedDropdownMenuBox(
                        expanded = dropdownExpanded,
                        onExpandedChange = { dropdownExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = "${selectedGrade.name}  —  ${gradeDescription(selectedGrade)}",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Grade") },
                            trailingIcon = {
                                Icon(Icons.Default.KeyboardArrowDown, contentDescription = null)
                            },
                            shape = MaterialTheme.shapes.medium,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                        )
                        ExposedDropdownMenu(
                            expanded = dropdownExpanded,
                            onDismissRequest = { dropdownExpanded = false }
                        ) {
                            Grade.values().forEach { grade ->
                                DropdownMenuItem(
                                    text = { Text("${grade.name}  —  ${gradeDescription(grade)}") },
                                    onClick = {
                                        selectedGrade = grade
                                        dropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            PrimaryButton(
                text = if (isEditMode) "Update Course" else "Save Course",
                onClick = {
                    if (validate()) {
                        val course = Course(
                            id = if (isEditMode) courseId!! else 0,
                            title = title.trim(),
                            creditUnit = creditUnit.toInt(),
                            grade = selectedGrade
                        )
                        if (isEditMode) viewModel.updateCourse(course)
                        else viewModel.insertCourse(course)
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

private fun gradeDescription(grade: Grade): String = when (grade) {
    Grade.A -> "Excellent  5.0"
    Grade.B -> "Very Good  4.0"
    Grade.C -> "Good  3.0"
    Grade.D -> "Fair  2.0"
    Grade.E -> "Poor  1.0"
    Grade.F -> "Fail  0.0"
}
