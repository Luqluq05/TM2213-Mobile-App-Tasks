package com.example.a212247_muhammadluqman_norizal_project1.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a212247_muhammadluqman_norizal_project1.data.StudyTask

// A task row used on the Home and Tasks screens.
// If onToggleDone is given, a checkbox is shown so the task can be ticked off.
@Composable
fun TaskCard(
    task: StudyTask,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onToggleDone: (() -> Unit)? = null
) {
    val colors = MaterialTheme.colorScheme
    Card(
        modifier = modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLowest),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onToggleDone != null) {
                Checkbox(checked = task.isDone, onCheckedChange = { onToggleDone() })
            }
            Column(modifier = Modifier.weight(1f).padding(start = if (onToggleDone != null) 4.dp else 0.dp)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (task.isDone) colors.onSurfaceVariant else colors.onSurface,
                    textDecoration = if (task.isDone) TextDecoration.LineThrough else null
                )
                Text(
                    text = "Due: ${task.dueDate}",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            PriorityTag(task.priority)
        }
    }
}

// Small coloured label: High = red, Medium = green, Low = teal.
@Composable
fun PriorityTag(priority: String) {
    val colors = MaterialTheme.colorScheme
    val background = when (priority) {
        "High" -> colors.errorContainer
        "Medium" -> colors.secondaryContainer
        else -> colors.primaryContainer
    }
    val content = when (priority) {
        "High" -> colors.onErrorContainer
        "Medium" -> colors.onSecondaryContainer
        else -> colors.onPrimaryContainer
    }
    Surface(shape = RoundedCornerShape(12.dp), color = background) {
        Text(
            text = priority,
            style = MaterialTheme.typography.labelMedium,
            color = content,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

// Shown when a list has nothing in it yet.
@Composable
fun EmptyState(emoji: String, title: String, message: String, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = modifier.fillMaxWidth().padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = emoji, fontSize = 48.sp)
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = colors.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 12.dp)
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
