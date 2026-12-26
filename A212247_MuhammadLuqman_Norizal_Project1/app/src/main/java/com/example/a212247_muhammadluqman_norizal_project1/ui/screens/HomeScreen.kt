package com.example.a212247_muhammadluqman_norizal_project1.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a212247_muhammadluqman_norizal_project1.StudyViewModel
import com.example.a212247_muhammadluqman_norizal_project1.ui.components.EmptyState
import com.example.a212247_muhammadluqman_norizal_project1.ui.components.StudyBottomBar
import com.example.a212247_muhammadluqman_norizal_project1.ui.components.TaskCard
import com.example.a212247_muhammadluqman_norizal_project1.ui.navigation.StudySaplingRoutes
import java.util.Calendar

// SCREEN 1: Home menu. Reads tasks + sapling stage from the shared ViewModel.
@Composable
fun HomeScreen(
    studyViewModel: StudyViewModel,
    onNavigate: (String) -> Unit,
    onViewTask: (Int) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    var nameInput by remember { mutableStateOf("") }
    val stage = studyViewModel.saplingStage
    val upNext = studyViewModel.pendingTasks.take(3)

    Scaffold(
        containerColor = colors.background,
        bottomBar = { StudyBottomBar(StudySaplingRoutes.HOME, onNavigate) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            // Header: app name + avatar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "STUDYSAPLING",
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.onSurfaceVariant,
                        letterSpacing = 1.5.sp
                    )
                    Text(
                        text = "SDG 4 · Quality Education",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.primary
                    )
                }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(colors.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = studyViewModel.userName.firstOrNull()?.uppercase() ?: "L",
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.onPrimary
                    )
                }
            }

            // Greeting + name input (name is stored in the ViewModel)
            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${greetingForNow()}, ${studyViewModel.userName}!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = colors.onBackground,
                    fontWeight = FontWeight.Medium
                )
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    label = { Text("Enter your name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = {
                        if (nameInput.isNotBlank()) studyViewModel.updateUserName(nameInput.trim())
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.primary,
                        contentColor = colors.onPrimary
                    )
                ) {
                    Text("Update Greeting")
                }
                Text(
                    text = "Matric No: A212247",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.onSurfaceVariant
                )
            }

            // Sapling card -> Progress screen
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
                    .clickable { onNavigate(StudySaplingRoutes.PROGRESS) },
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = colors.primary)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = stage.emoji, fontSize = 44.sp)
                    Column(modifier = Modifier.weight(1f).padding(start = 16.dp)) {
                        Text(
                            text = "Your sapling: ${stage.name}",
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.onPrimary
                        )
                        Text(
                            text = "${studyViewModel.completedCount} of ${studyViewModel.tasks.size} tasks done",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onPrimary.copy(alpha = 0.85f),
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                    Text("›", fontSize = 32.sp, color = colors.onPrimary)
                }
            }

            // Up next: first 3 unfinished tasks
            Text(
                text = "Up next",
                style = MaterialTheme.typography.titleLarge,
                color = colors.onBackground,
                modifier = Modifier.padding(top = 28.dp, bottom = 12.dp)
            )
            if (upNext.isEmpty()) {
                EmptyState(
                    emoji = "🎉",
                    title = "You're all caught up",
                    message = "Nothing due. Add a task to your planner\nor enjoy the free time."
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    upNext.forEach { task ->
                        TaskCard(task = task, onClick = { onViewTask(task.id) })
                    }
                }
            }

            // Quick actions
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickAction(
                    icon = Icons.Filled.PendingActions,
                    title = "Add task",
                    iconBackground = Color(0xFFFFF5E5),
                    iconColor = Color(0xFFC5A64B),
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(StudySaplingRoutes.ADD_TASK) }
                )
                QuickAction(
                    icon = Icons.Filled.CalendarMonth,
                    title = "My classes",
                    iconBackground = Color(0xFFE4F8F5),
                    iconColor = Color(0xFF35BEB5),
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigate(StudySaplingRoutes.CLASSES) }
                )
            }

            // Why this app matters (SDG 4)
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLowest),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().height(78.dp).padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("📚", fontSize = 25.sp)
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text(
                            "Study a little every day",
                            style = MaterialTheme.typography.titleSmall,
                            color = colors.onSurface
                        )
                        Text(
                            "Small habits support quality education for all",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

// Greeting depends on the phone's clock.
private fun greetingForNow(): String {
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when {
        hour < 12 -> "Good morning"
        hour < 18 -> "Good afternoon"
        else -> "Good evening"
    }
}

@Composable
private fun QuickAction(
    icon: ImageVector,
    title: String,
    iconBackground: Color,
    iconColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Card(
        modifier = modifier.animateContentSize().clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLowest),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).background(iconBackground),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = title, tint = iconColor, modifier = Modifier.size(24.dp))
            }
            Text(
                title,
                style = MaterialTheme.typography.titleSmall,
                color = colors.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
