package com.example.a212247_muhammadluqman_norizal_project2.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.EmptyState
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.StudyBottomBar
import com.example.a212247_muhammadluqman_norizal_project2.ui.navigation.StudySaplingRoutes

private val weekDays = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")

// SCREEN 5: Timetable. A small form at the top, and the saved classes listed below.
@Composable
fun ClassesScreen(
    studyViewModel: StudyViewModel,
    onNavigate: (String) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    var subject by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var room by remember { mutableStateOf("") }
    var day by remember { mutableStateOf("Mon") }
    var errorMessage by remember { mutableStateOf("") }

    // Show the classes in weekday order.
    val sortedClasses = studyViewModel.classes.sortedBy { weekDays.indexOf(it.day) }

    Scaffold(
        containerColor = colors.background,
        bottomBar = { StudyBottomBar(StudySaplingRoutes.CLASSES, onNavigate) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "My classes",
                style = MaterialTheme.typography.headlineMedium,
                color = colors.onBackground
            )
            Text(
                text = "Build your weekly timetable.",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 6.dp, bottom = 16.dp)
            )

            OutlinedTextField(
                value = subject,
                onValueChange = { subject = it },
                label = { Text("Subject") },
                placeholder = { Text("e.g. Mobile Programming") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()).padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                weekDays.forEach { option ->
                    Button(
                        onClick = { day = option },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (day == option) colors.primary else colors.surfaceVariant,
                            contentColor = if (day == option) colors.onPrimary else colors.onSurfaceVariant
                        )
                    ) {
                        Text(option)
                    }
                }
            }

            OutlinedTextField(
                value = time,
                onValueChange = { time = it },
                label = { Text("Time") },
                placeholder = { Text("e.g. 10:00 AM - 12:00 PM") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            )
            OutlinedTextField(
                value = room,
                onValueChange = { room = it },
                label = { Text("Room (optional)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            )

            if (errorMessage.isNotBlank()) {
                Text(
                    text = errorMessage,
                    color = colors.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            Button(
                onClick = {
                    if (subject.isBlank() || time.isBlank()) {
                        errorMessage = "Please enter a subject and a time."
                    } else {
                        studyViewModel.addClass(subject.trim(), day, time.trim(), room.trim())
                        subject = ""
                        time = ""
                        room = ""
                        errorMessage = ""
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.primary,
                    contentColor = colors.onPrimary
                )
            ) {
                Text("Add class")
            }

            Text(
                text = "Timetable",
                style = MaterialTheme.typography.titleLarge,
                color = colors.onBackground,
                modifier = Modifier.padding(top = 28.dp, bottom = 12.dp)
            )
            if (sortedClasses.isEmpty()) {
                EmptyState(
                    emoji = "🗓️",
                    title = "No classes yet",
                    message = "Add your first class above."
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    sortedClasses.forEach { item ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLowest),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        item.subject,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = colors.onSurface
                                    )
                                    Text(
                                        text = "${item.day} • ${item.time}" +
                                            if (item.room.isNotBlank()) " • ${item.room}" else "",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = colors.onSurfaceVariant,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                }
                                IconButton(onClick = { studyViewModel.deleteClass(item.id) }) {
                                    Icon(
                                        Icons.Filled.Delete,
                                        contentDescription = "Delete class",
                                        tint = colors.error
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
