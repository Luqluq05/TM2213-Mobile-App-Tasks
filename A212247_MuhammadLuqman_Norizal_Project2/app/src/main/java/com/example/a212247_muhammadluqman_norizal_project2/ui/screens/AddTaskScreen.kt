package com.example.a212247_muhammadluqman_norizal_project2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel

// SCREEN 3: Form input. Used for BOTH adding and editing a task.
// isEditing = true -> the fields start filled with the selected task, and Save updates it.
@Composable
fun AddTaskScreen(
    studyViewModel: StudyViewModel,
    onBack: () -> Unit,
    onTaskSaved: () -> Unit,
    isEditing: Boolean = false
) {
    val colors = MaterialTheme.colorScheme
    val editTask = if (isEditing) studyViewModel.selectedTask else null
    var title by remember { mutableStateOf(editTask?.title ?: "") }
    var description by remember { mutableStateOf(editTask?.description ?: "") }
    var dueDate by remember { mutableStateOf(editTask?.dueDate ?: "") }
    var priority by remember { mutableStateOf(editTask?.priority ?: "Medium") }
    var errorMessage by remember { mutableStateOf("") }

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
            text = if (editTask != null) "Edit task" else "Add a new task",
            style = MaterialTheme.typography.headlineMedium,
            color = colors.onBackground,
            modifier = Modifier.padding(top = 24.dp)
        )
        Text(
            text = "Break your academic work into manageable steps.",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.onSurfaceVariant,
            modifier = Modifier.padding(top = 6.dp, bottom = 20.dp)
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Task title") },
            placeholder = { Text("e.g. Operating Systems assignment") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            placeholder = { Text("What do you need to complete?") },
            minLines = 3,
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
        )
        OutlinedTextField(
            value = dueDate,
            onValueChange = { dueDate = it },
            label = { Text("Due date") },
            placeholder = { Text("e.g. 20 November 2026") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
        )

        Text(
            text = "Priority",
            style = MaterialTheme.typography.titleMedium,
            color = colors.onBackground,
            modifier = Modifier.padding(top = 20.dp, bottom = 10.dp)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Low", "Medium", "High").forEach { option ->
                Button(
                    onClick = { priority = option },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (priority == option) colors.primary else colors.surfaceVariant,
                        contentColor = if (priority == option) colors.onPrimary else colors.onSurfaceVariant
                    )
                ) {
                    Text(option)
                }
            }
        }

        if (errorMessage.isNotBlank()) {
            Text(
                text = errorMessage,
                color = colors.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        Button(
            onClick = {
                if (title.isBlank() || dueDate.isBlank()) {
                    errorMessage = "Please enter at least a task title and due date."
                } else {
                    if (editTask != null) {
                        studyViewModel.updateTask(
                            id = editTask.id,
                            title = title.trim(),
                            description = description.trim(),
                            dueDate = dueDate.trim(),
                            priority = priority
                        )
                    } else {
                        studyViewModel.addTask(
                            title = title.trim(),
                            description = description.trim(),
                            dueDate = dueDate.trim(),
                            priority = priority
                        )
                    }
                    onTaskSaved()
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.primary,
                contentColor = colors.onPrimary
            )
        ) {
            Text(if (editTask != null) "Save Changes" else "Save Task")
        }
    }
}
