package com.example.a212247_muhammadluqman_norizal_lab05.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a212247_muhammadluqman_norizal_lab05.StudyViewModel
import com.example.a212247_muhammadluqman_norizal_lab05.ui.screens.AddTaskScreen
import com.example.a212247_muhammadluqman_norizal_lab05.ui.screens.HomeScreen
import com.example.a212247_muhammadluqman_norizal_lab05.ui.screens.TaskDetailsScreen

private object StudySaplingRoutes {
    const val HOME = "home"
    const val ADD_TASK = "add_task"
    const val TASK_DETAILS = "task_details"
}

@Composable
fun StudySaplingNavigation(
    navController: NavHostController = rememberNavController(),
    studyViewModel: StudyViewModel = viewModel()
) {
    // One ViewModel instance is shared by all destinations in this NavHost.
    NavHost(
        navController = navController,
        startDestination = StudySaplingRoutes.HOME
    ) {
        composable(StudySaplingRoutes.HOME) {
            HomeScreen(
                studyViewModel = studyViewModel,
                onAddTask = { navController.navigate(StudySaplingRoutes.ADD_TASK) },
                onViewTask = { navController.navigate(StudySaplingRoutes.TASK_DETAILS) }
            )
        }

        composable(StudySaplingRoutes.ADD_TASK) {
            AddTaskScreen(
                studyViewModel = studyViewModel,
                onBack = { navController.popBackStack() },
                onTaskSaved = {
                    navController.navigate(StudySaplingRoutes.TASK_DETAILS) {
                        popUpTo(StudySaplingRoutes.ADD_TASK) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(StudySaplingRoutes.TASK_DETAILS) {
            TaskDetailsScreen(
                studyViewModel = studyViewModel,
                onBack = { navController.popBackStack() },
                onAddAnotherTask = {
                    navController.navigate(StudySaplingRoutes.ADD_TASK)
                },
                onTaskDeleted = {
                    navController.popBackStack(StudySaplingRoutes.HOME, inclusive = false)
                }
            )
        }
    }
}
