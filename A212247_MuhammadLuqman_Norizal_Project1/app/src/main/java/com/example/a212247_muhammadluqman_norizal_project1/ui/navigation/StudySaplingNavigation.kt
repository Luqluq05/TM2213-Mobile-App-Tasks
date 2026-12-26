package com.example.a212247_muhammadluqman_norizal_project1.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a212247_muhammadluqman_norizal_project1.StudyViewModel
import com.example.a212247_muhammadluqman_norizal_project1.ui.screens.AddTaskScreen
import com.example.a212247_muhammadluqman_norizal_project1.ui.screens.ClassesScreen
import com.example.a212247_muhammadluqman_norizal_project1.ui.screens.HomeScreen
import com.example.a212247_muhammadluqman_norizal_project1.ui.screens.ProgressScreen
import com.example.a212247_muhammadluqman_norizal_project1.ui.screens.TaskDetailsScreen
import com.example.a212247_muhammadluqman_norizal_project1.ui.screens.TasksScreen

// The 6 screens (routes) of StudySapling.
object StudySaplingRoutes {
    const val HOME = "home"                    // 1. Home menu / dashboard
    const val TASKS = "tasks"                  // 2. Summary list of all tasks
    const val ADD_TASK = "add_task"            // 3. Form input
    const val TASK_DETAILS = "task_details"    // 4. Item detail
    const val CLASSES = "classes"              // 5. Timetable (form + list)
    const val PROGRESS = "progress"            // 6. Calculation / processing (sapling growth)
}

@Composable
fun StudySaplingNavigation(
    navController: NavHostController = rememberNavController(),
    studyViewModel: StudyViewModel = viewModel()
) {
    // Used by the bottom bar: jump to a main screen without piling up the back stack.
    val onNavigate: (String) -> Unit = { route ->
        if (route == StudySaplingRoutes.ADD_TASK) {
            navController.navigate(route)
        } else {
            navController.navigate(route) {
                popUpTo(StudySaplingRoutes.HOME)
                launchSingleTop = true
            }
        }
    }

    // One ViewModel instance is shared by all destinations in this NavHost.
    NavHost(
        navController = navController,
        startDestination = StudySaplingRoutes.HOME,
        // Smooth transitions between screens.
        enterTransition = { slideInHorizontally(tween(300)) { it / 4 } + fadeIn(tween(300)) },
        exitTransition = { fadeOut(tween(200)) },
        popEnterTransition = { fadeIn(tween(300)) },
        popExitTransition = { slideOutHorizontally(tween(300)) { it / 4 } + fadeOut(tween(300)) }
    ) {
        composable(StudySaplingRoutes.HOME) {
            HomeScreen(
                studyViewModel = studyViewModel,
                onNavigate = onNavigate,
                onViewTask = { id ->
                    studyViewModel.selectTask(id)
                    navController.navigate(StudySaplingRoutes.TASK_DETAILS)
                }
            )
        }

        composable(StudySaplingRoutes.TASKS) {
            TasksScreen(
                studyViewModel = studyViewModel,
                onNavigate = onNavigate,
                onViewTask = { id ->
                    studyViewModel.selectTask(id)
                    navController.navigate(StudySaplingRoutes.TASK_DETAILS)
                }
            )
        }

        composable(StudySaplingRoutes.ADD_TASK) {
            AddTaskScreen(
                studyViewModel = studyViewModel,
                onBack = { navController.popBackStack() },
                onTaskSaved = {
                    navController.navigate(StudySaplingRoutes.TASK_DETAILS) {
                        popUpTo(StudySaplingRoutes.ADD_TASK) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(StudySaplingRoutes.TASK_DETAILS) {
            TaskDetailsScreen(
                studyViewModel = studyViewModel,
                onBack = { navController.popBackStack() },
                onAddAnotherTask = { navController.navigate(StudySaplingRoutes.ADD_TASK) }
            )
        }

        composable(StudySaplingRoutes.CLASSES) {
            ClassesScreen(
                studyViewModel = studyViewModel,
                onNavigate = onNavigate
            )
        }

        composable(StudySaplingRoutes.PROGRESS) {
            ProgressScreen(
                studyViewModel = studyViewModel,
                onNavigate = onNavigate
            )
        }
    }
}
