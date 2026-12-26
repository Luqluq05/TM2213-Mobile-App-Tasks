package com.example.a212247_muhammadluqman_norizal_project2.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.FormatListBulleted
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.a212247_muhammadluqman_norizal_project2.ui.navigation.StudySaplingRoutes

// Floating bottom bar shared by Home, Tasks, Classes and Progress.
// 5 evenly spaced icons. Adding a task now uses the floating button (AddTaskFab).
@Composable
fun StudyBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Surface(
        modifier = Modifier
            .navigationBarsPadding()
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 4.dp, bottom = 12.dp)
            .height(72.dp),
        shape = RoundedCornerShape(40.dp),
        color = colors.surfaceContainerLowest,
        shadowElevation = 8.dp
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BarIcon(Icons.Filled.Home, "Home", currentRoute == StudySaplingRoutes.HOME) {
                onNavigate(StudySaplingRoutes.HOME)
            }
            BarIcon(Icons.Filled.FormatListBulleted, "Tasks", currentRoute == StudySaplingRoutes.TASKS) {
                onNavigate(StudySaplingRoutes.TASKS)
            }
            BarIcon(Icons.Filled.CalendarMonth, "Classes", currentRoute == StudySaplingRoutes.CLASSES) {
                onNavigate(StudySaplingRoutes.CLASSES)
            }
            BarIcon(Icons.AutoMirrored.Filled.MenuBook, "Books", currentRoute == StudySaplingRoutes.BOOKSHELF) {
                onNavigate(StudySaplingRoutes.BOOKSHELF)
            }
            BarIcon(Icons.Filled.Spa, "Progress", currentRoute == StudySaplingRoutes.PROGRESS) {
                onNavigate(StudySaplingRoutes.PROGRESS)
            }
        }
    }
}

@Composable
private fun BarIcon(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Icon(
        imageVector = icon,
        contentDescription = label,
        tint = if (selected) colors.primary else colors.onSurfaceVariant,
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .clickable { onClick() }
            .padding(11.dp)
    )
}

// Floating "+" button that opens the Add Task form.
// Used in the Scaffold's floatingActionButton slot on Home and Tasks.
@Composable
fun AddTaskFab(onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    FloatingActionButton(
        onClick = onClick,
        shape = CircleShape,
        containerColor = colors.primary,
        contentColor = colors.onPrimary
    ) {
        Icon(Icons.Filled.Add, contentDescription = "Add task")
    }
}
