package com.example.a212247_muhammadluqman_norizal_lab03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tab
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.TextField
import com.example.a212247_muhammadluqman_norizal_lab03.ui.theme.StudySaplingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudySaplingTheme {
                HomeScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    val colors = MaterialTheme.colorScheme
    val backgroundColor = colors.background
    val darkText = colors.onBackground
    val greyText = colors.onSurfaceVariant
    val green = colors.primary

    var nameInput by remember { mutableStateOf("") }
    var displayedName by remember { mutableStateOf("Luqman") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 124.dp)
        ) {
            // Date and profile section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "TUESDAY, OCTOBER 13",
                    style = MaterialTheme.typography.labelMedium,
                    color = greyText,
                    letterSpacing = 1.5.sp
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(48.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = colors.surface
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Search",
                                tint = darkText,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(green),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = displayedName.firstOrNull()?.uppercase() ?: "L",
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.onPrimary
                        )
                    }
                }
            }

            // Greeting and name input
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Good morning, $displayedName!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = darkText,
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
                        if (nameInput.isNotBlank()) {
                            displayedName = nameInput.trim()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = green,
                        contentColor = colors.onPrimary
                    )
                ) {
                    Text("Update Greeting")
                }

                Text(
                    text = "Matric No: A212247",
                    style = MaterialTheme.typography.labelMedium,
                    color = greyText
                )
            }

            // Empty-state message
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 36.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🎉",
                    fontSize = 48.sp
                )

                Text(
                    text = "You're all caught up",
                    style = MaterialTheme.typography.headlineSmall,
                    color = darkText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 12.dp)
                )

                Text(
                    text = "Nothing due today. Add something to\nyour planner or enjoy the free time.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = greyText,
                    textAlign = TextAlign.Center,
                    lineHeight = 23.sp,
                    modifier = Modifier.padding(top = 10.dp)
                )
            }

            // Quick action cards
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickAction(
                    icon = Icons.Filled.PendingActions,
                    title = "Add task",
                    iconBackground = Color(0xFFFFF5E5),
                    iconColor = Color(0xFFC5A64B),
                    modifier = Modifier.weight(1f),
                    expandable = true
                )

                QuickAction(
                    icon = Icons.Filled.Tab,
                    title = "Add class",
                    iconBackground = Color(0xFFE4F8F5),
                    iconColor = Color(0xFF35BEB5),
                    modifier = Modifier.weight(1f),
                    expandable = true
                )
            }

            // Timetable card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = green),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(84.dp)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(colors.secondary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DocumentScanner,
                            contentDescription = "Scan timetable",
                            tint = colors.onSecondary,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp)
                    ) {
                        Text(
                            text = "Scan your timetable",
                            style = MaterialTheme.typography.titleSmall,
                            color = colors.onPrimary
                        )
                        Text(
                            text = "Set up your whole week in seconds",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onPrimary.copy(alpha = 0.82f)
                        )
                    }

                    Text(
                        text = "›",
                        fontSize = 32.sp,
                        color = colors.onPrimary
                    )
                }
            }

            // Focus session (Tomato) card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(78.dp)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "🍅", fontSize = 25.sp)
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp)
                    ) {
                        Text(
                            text = "Got some free time?",
                            style = MaterialTheme.typography.titleSmall,
                            color = darkText
                        )
                        Text(
                            text = "Start a focus session and stay productive",
                            style = MaterialTheme.typography.bodySmall,
                            color = greyText
                        )
                    }
                    Text(text = "›", fontSize = 30.sp, color = greyText)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // Bottom navigation bar
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, bottom = 12.dp)
                .height(72.dp)
                .clip(RoundedCornerShape(40.dp))
                .background(colors.surface),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Home,
                contentDescription = "Home",
                tint = green,
                modifier = Modifier.size(25.dp)
            )
            Icon(
                imageVector = Icons.Filled.CalendarMonth,
                contentDescription = "Calendar",
                tint = greyText,
                modifier = Modifier.size(25.dp)
            )
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(green),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "+", fontSize = 36.sp, color = colors.onPrimary)
            }
            Icon(
                imageVector = Icons.Filled.Apps,
                contentDescription = "Apps",
                tint = greyText,
                modifier = Modifier.size(25.dp)
            )
            Icon(
                imageVector = Icons.Filled.Chat,
                contentDescription = "Chat",
                tint = greyText,
                modifier = Modifier.size(25.dp)
            )
        }
    }
}

@Composable
fun QuickAction(
    icon: ImageVector,
    title: String,
    iconBackground: Color,
    iconColor: Color,
    modifier: Modifier = Modifier,
    expandable: Boolean
) {
    var expanded by remember { mutableStateOf(false) }
    val colors = MaterialTheme.colorScheme

    Card(
        modifier = modifier
            .animateContentSize()
            .clickable { if (expandable) expanded = !expanded },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(iconBackground),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconColor,
                    modifier = Modifier.size(24.dp)
                )
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = colors.onSurface,
                modifier = Modifier.padding(top = 8.dp)
            )

            if (expanded && expandable) {
                Text(
                    text = "Plan your next task and keep track of its deadline.",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 10.dp)
                )
                Text(
                    text = "Tap again to collapse",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.primary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    StudySaplingTheme {
        HomeScreen()
    }
}
