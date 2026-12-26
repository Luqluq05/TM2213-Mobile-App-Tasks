package com.example.a212247_muhammadluqman_norizal_project2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.StudyBottomBar
import com.example.a212247_muhammadluqman_norizal_project2.ui.navigation.StudySaplingRoutes

// SCREEN 6: Processing / calculation. Turns the task list into a completion rate
// and decides which growth stage the sapling is in.
@Composable
fun ProgressScreen(
    studyViewModel: StudyViewModel,
    onNavigate: (String) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val stage = studyViewModel.saplingStage
    val total = studyViewModel.tasks.size
    val done = studyViewModel.completedCount
    val fraction = if (total == 0) 0f else done.toFloat() / total

    Scaffold(
        containerColor = colors.background,
        bottomBar = { StudyBottomBar(StudySaplingRoutes.PROGRESS, onNavigate) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Your progress",
                style = MaterialTheme.typography.headlineMedium,
                color = colors.onBackground,
                modifier = Modifier.fillMaxWidth()
            )

            Text(text = stage.emoji, fontSize = 80.sp, modifier = Modifier.padding(top = 24.dp))
            Text(
                text = stage.name,
                style = MaterialTheme.typography.headlineMedium,
                color = colors.primary
            )
            Text(
                text = stage.nextAt
                    ?.let { "Finish ${it - done} more task(s) to grow to the next stage" }
                    ?: "Your sapling is fully grown. Great work!",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 6.dp)
            )

            // Completion bar
            Text(
                text = "${studyViewModel.completionPercent}% of tasks completed",
                style = MaterialTheme.typography.titleMedium,
                color = colors.onBackground,
                modifier = Modifier.fillMaxWidth().padding(top = 28.dp, bottom = 8.dp)
            )
            LinearProgressIndicator(
                progress = { fraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(6.dp))
            )

            // Numbers
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatBox("Total", total.toString(), Modifier.weight(1f))
                StatBox("Done", done.toString(), Modifier.weight(1f))
                StatBox("Pending", studyViewModel.pendingTasks.size.toString(), Modifier.weight(1f))
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatBox("High priority left", studyViewModel.highPriorityPending.toString(), Modifier.weight(1f))
                StatBox("Classes", studyViewModel.classes.size.toString(), Modifier.weight(1f))
            }

            // SDG 4 message
//            Card(
//                modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
//                shape = RoundedCornerShape(22.dp),
//                colors = CardDefaults.cardColors(containerColor = colors.primaryContainer)
//            ) {
//                Column(modifier = Modifier.padding(20.dp)) {
//                    Text(
//                        text = "SDG 4 · Quality Education",
//                        style = MaterialTheme.typography.titleMedium,
//                        color = colors.onPrimaryContainer
//                    )
//                    Text(
//                        text = "Planning your work and finishing tasks on time builds the study habits " +
//                            "that lead to better learning. Keep growing your sapling!",
//                        style = MaterialTheme.typography.bodyMedium,
//                        color = colors.onPrimaryContainer,
//                        modifier = Modifier.padding(top = 6.dp)
//                    )
//                }
//            }
        }
    }
}

@Composable
private fun StatBox(label: String, value: String, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLowest),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.headlineSmall, color = colors.primary)
            Text(
                label,
                style = MaterialTheme.typography.labelMedium,
                color = colors.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
