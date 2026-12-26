package com.example.a212247_muhammadluqman_norizal_project2.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.AddTaskScreen
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.BookshelfScreen
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.ScanBookScreen
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.ClassesScreen
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.CommunityShelfScreen
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.HomeScreen
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.LoginScreen
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.ProgressScreen
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.TaskDetailsScreen
import com.example.a212247_muhammadluqman_norizal_project2.ui.screens.TasksScreen

// The 9 screens (routes) of StudySapling.
object StudySaplingRoutes {
    const val LOGIN = "login"                  // 0. Login / Register (Firebase Authentication)
    const val HOME = "home"                    // 1. Home menu / dashboard
    const val TASKS = "tasks"                  // 2. Summary list of all tasks
    const val ADD_TASK = "add_task"            // 3. Form input
    const val TASK_DETAILS = "task_details"    // 4. Item detail
    const val EDIT_TASK = "edit_task"          // Same form as Add Task, pre-filled (edit/update)
    const val CLASSES = "classes"              // 5. Timetable (form + list)
    const val PROGRESS = "progress"            // 6. Calculation / processing (sapling growth)
    const val SCAN_BOOK = "scan_book"          // 7. Camera sensor + Web API (Project 2)
    const val BOOKSHELF = "bookshelf"          // 8. Saved books from Room (Project 2)
    const val COMMUNITY = "community"          // 9. Shared books from Firebase Firestore (Project 2)
}

@Composable
fun StudySaplingNavigation(
    navController: NavHostController = rememberNavController(),
    studyViewModel: StudyViewModel = viewModel()
) {
    // Used by the bottom bar: jump to a main screen without piling up the back stack.
    val onNavigate: (String) -> Unit = { route ->
        if (route == StudySaplingRoutes.ADD_TASK || route == StudySaplingRoutes.SCAN_BOOK) {
            navController.navigate(route)
        } else {
            navController.navigate(route) {
                popUpTo(StudySaplingRoutes.HOME)
                launchSingleTop = true
            }
        }
    }

    // Already logged in (Firebase remembers you) -> start at Home, otherwise Login.
    // remember{} = decide only once, when the app opens.
    val startRoute = remember {
        if (studyViewModel.isLoggedIn) StudySaplingRoutes.HOME else StudySaplingRoutes.LOGIN
    }

    // One ViewModel instance is shared by all destinations in this NavHost.
    NavHost(
        navController = navController,
        startDestination = startRoute,
        // Smooth transitions between screens.
        enterTransition = { slideInHorizontally(tween(300)) { it / 4 } + fadeIn(tween(300)) },
        exitTransition = { fadeOut(tween(200)) },
        popEnterTransition = { fadeIn(tween(300)) },
        popExitTransition = { slideOutHorizontally(tween(300)) { it / 4 } + fadeOut(tween(300)) }
    ) {
        composable(StudySaplingRoutes.LOGIN) {
            LoginScreen(
                studyViewModel = studyViewModel,
                onLoggedIn = {
                    navController.navigate(StudySaplingRoutes.HOME) {
                        popUpTo(StudySaplingRoutes.LOGIN) { inclusive = true }   // Back won't return to Login
                    }
                }
            )
        }

        composable(StudySaplingRoutes.HOME) {
            HomeScreen(
                studyViewModel = studyViewModel,
                onNavigate = onNavigate,
                onViewTask = { id ->
                    studyViewModel.selectTask(id)
                    navController.navigate(StudySaplingRoutes.TASK_DETAILS)
                },
                onLogout = {
                    studyViewModel.logout()
                    navController.navigate(StudySaplingRoutes.LOGIN) {
                        popUpTo(0) { inclusive = true }    // clear every screen from the back stack
                    }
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
                onAddAnotherTask = { navController.navigate(StudySaplingRoutes.ADD_TASK) },
                onEditTask = { navController.navigate(StudySaplingRoutes.EDIT_TASK) }
            )
        }

        composable(StudySaplingRoutes.EDIT_TASK) {
            AddTaskScreen(
                studyViewModel = studyViewModel,
                onBack = { navController.popBackStack() },
                onTaskSaved = { navController.popBackStack() },   // back to Task Details
                isEditing = true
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


        composable(StudySaplingRoutes.BOOKSHELF) {
            BookshelfScreen(
                studyViewModel = studyViewModel,
                onNavigate = onNavigate,
                onScanBook = { navController.navigate(StudySaplingRoutes.SCAN_BOOK) },
                onOpenCommunity = { navController.navigate(StudySaplingRoutes.COMMUNITY) }
            )
        }

        composable(StudySaplingRoutes.COMMUNITY) {
            CommunityShelfScreen(
                studyViewModel = studyViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(StudySaplingRoutes.SCAN_BOOK) {
            ScanBookScreen(
                studyViewModel = studyViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
