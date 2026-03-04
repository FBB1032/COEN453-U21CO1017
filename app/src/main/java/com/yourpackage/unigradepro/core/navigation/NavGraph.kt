package com.yourpackage.unigradepro.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.yourpackage.unigradepro.ui.screens.addcourse.AddCourseScreen
import com.yourpackage.unigradepro.ui.screens.dashboard.DashboardScreen
import com.yourpackage.unigradepro.ui.screens.onboarding.OnboardingScreen
import com.yourpackage.unigradepro.ui.viewmodel.CourseViewModel

object Routes {
    const val ONBOARDING = "onboarding"
    const val DASHBOARD = "dashboard"
    const val ADD_COURSE = "add_course"
    const val EDIT_COURSE = "add_course/{courseId}"
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: CourseViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Routes.ONBOARDING
    ) {
        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onGetStarted = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(
                viewModel = viewModel,
                onAddCourse = { navController.navigate(Routes.ADD_COURSE) },
                onEditCourse = { courseId ->
                    navController.navigate("add_course/$courseId")
                }
            )
        }

        composable(Routes.ADD_COURSE) {
            AddCourseScreen(
                viewModel = viewModel,
                courseId = null,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.EDIT_COURSE,
            arguments = listOf(navArgument("courseId") { type = NavType.IntType })
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getInt("courseId")
            AddCourseScreen(
                viewModel = viewModel,
                courseId = courseId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
