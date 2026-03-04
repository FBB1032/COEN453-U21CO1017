package com.yourpackage.unigradepro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.yourpackage.unigradepro.core.navigation.NavGraph
import com.yourpackage.unigradepro.core.theme.UniGradeProTheme
import com.yourpackage.unigradepro.ui.viewmodel.CourseViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UniGradeProTheme {
                val navController = rememberNavController()
                val viewModel: CourseViewModel = viewModel()
                NavGraph(
                    navController = navController,
                    viewModel = viewModel
                )
            }
        }
    }
}
