package com.example.a212247_muhammadluqman_norizal_project2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.EmptyState
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.AddTaskFab
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.StudyBottomBar
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.TaskCard
import com.example.a212247_muhammadluqman_norizal_project2.ui.navigation.StudySaplingRoutes

// SCREEN 2: Summary list of every task added on the Add Task screen.
@Composable
fun TasksScreen(
    studyViewModel: StudyViewModel,
    onNavigate: (String) -> Unit,
    onViewTask: (Int) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    var filter by remember { mutableStateOf("All") }

    val shownTasks = when (filter) {
        "Pending" -> studyViewModel.tasks.filter { !it.isDone }
        "Done" -> studyViewModel.tasks.filter { it.isDone }
        else -> studyViewModel.tasks
    }

    Scaffold(
        containerColor = colors.background,
        bottomBar = { StudyBottomBar(StudySaplingRoutes.TASKS, onNavigate) },
        floatingActionButton = { AddTaskFab { onNavigate(StudySaplingRoutes.ADD_TASK) } }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "My tasks",
                style = MaterialTheme.typography.headlineMedium,
                color = colors.onBackground
            )
            Text(
                text = "${studyViewModel.completedCount} of ${studyViewModel.tasks.size} completed",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 6.dp, bottom = 16.dp)
            )

            // Filter buttons
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Pending", "Done").forEach { option ->
                    Button(
                        onClick = { filter = option },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (filter == option) colors.primary else colors.surfaceVariant,
                            contentColor = if (filter == option) colors.onPrimary else colors.onSurfaceVariant
                        )
                    ) {
                        Text(option)
                    }
                }
            }

            Column(
                modifier = Modifier.padding(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (shownTasks.isEmpty()) {
                    EmptyState(
                        emoji = "📝",
                        title = "No tasks here",
                        message = "Tap the + button to add your first task."
                    )
                } else {
                    shownTasks.forEach { task ->
                        TaskCard(
                            task = task,
                            onClick = { onViewTask(task.id) },
                            onToggleDone = { studyViewModel.toggleDone(task.id) }
                        )
                    }
                }
            }
        }
    }
}
