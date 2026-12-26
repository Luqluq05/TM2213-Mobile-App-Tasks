package com.example.a212247_muhammadluqman_norizal_project2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel

// SCREEN 4: Detail of the task chosen in the ViewModel (selectedTask).
@Composable
fun TaskDetailsScreen(
    studyViewModel: StudyViewModel,
    onBack: () -> Unit,
    onAddAnotherTask: () -> Unit,
    onEditTask: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val task = studyViewModel.selectedTask

    Column(
        modifier = Modifier.fillMaxSize()
            .background(colors.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            text = "‹  Back",
            color = colors.primary,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.clickable { onBack() }
        )
        Text(
            text = "Task details",
            style = MaterialTheme.typography.headlineMedium,
            color = colors.onBackground,
            modifier = Modifier.padding(top = 24.dp, bottom = 20.dp)
        )

        if (task == null) {
            Text(
                text = "No task selected.",
                style = MaterialTheme.typography.bodyLarge,
                color = colors.onSurfaceVariant
            )
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLowest),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(20.dp)) {
                    Text(
                        text = task.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = colors.primary
                    )
                    DetailRow("Description", task.description.ifBlank { "No description provided" })
                    DetailRow("Due date", task.dueDate)
                    DetailRow("Priority", task.priority)
                    DetailRow("Status", if (task.isDone) "Completed ✅" else "Pending")
                }
            }

            Button(
                onClick = { studyViewModel.toggleDone(task.id) },
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.primary,
                    contentColor = colors.onPrimary
                )
            ) {
                Text(if (task.isDone) "Mark as pending" else "Mark as done")
            }
            OutlinedButton(
                onClick = onEditTask,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ) {
                Text("Edit task")
            }
            OutlinedButton(
                onClick = {
                    studyViewModel.deleteTask(task.id)
                    onBack()
                },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ) {
                Text("Delete task", color = colors.error)
            }
        }

        OutlinedButton(
            onClick = onAddAnotherTask,
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
            Text("Add another task")
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    val colors = MaterialTheme.colorScheme
    Column(modifier = Modifier.padding(top = 18.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = colors.onSurfaceVariant)
        Text(
            value,
            style = MaterialTheme.typography.bodyLarge,
            color = colors.onSurface,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
