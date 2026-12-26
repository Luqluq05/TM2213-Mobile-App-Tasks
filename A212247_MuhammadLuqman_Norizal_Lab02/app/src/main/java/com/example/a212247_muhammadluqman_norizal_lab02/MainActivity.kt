package com.example.a212247_muhammadluqman_norizal_lab02

import android.graphics.drawable.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material.icons.filled.Tab
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HomeScreen()
        }
    }
}

// Main home screen
@Composable
fun HomeScreen() {

    val backgroundColor = Color(0xFFF1F4EF)
    val darkText = Color(0xFF24332E)
    val greyText = Color(0xFF78877F)
    val green = Color(0xFF52796F)

    var nameInput by remember { mutableStateOf("") }
    var displayedName by remember { mutableStateOf("Luqman") }

    //Box to cover the whole screen
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 24.dp,
                    end = 24.dp,
                    top = 24.dp,
                    bottom = 90.dp
                )
        ) {

            // Date and profile section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "TUESDAY, OCTOBER 13",
                    fontSize = 12.sp,
                    color = greyText,
                    letterSpacing = 1.5.sp,
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search",
                            tint = darkText,
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(green),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "L",
                            fontSize = 20.sp,
                            color = Color.White
                        )
                    }
                }
            }

            /*Text(
                text = "Good morning, Luqman",
                fontSize = 27.sp,
                color = darkText,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(top = 12.dp)
            )*/
            //Code modifications (additional code) starts from here...
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Good morning, $displayedName!",
                    fontSize = 24.sp,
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
                    colors = buttonColors(
                        containerColor = green,
                        contentColor = Color.White
                    )
                ) {
                    Text("Update Greeting")
                }

                Text(
                    text = "Matric No: A212247",
                    fontSize = 12.sp,
                    color = greyText
                )
            } //modifications until here

            // Caught-up message
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 42.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "🎉",
                    fontSize = 54.sp
                )

                Text(
                    text = "You're all caught up",
                    fontSize = 23.sp,
                    color = darkText,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 12.dp)
                )

                Text(
                    text = "Nothing due today. Add something to\n" +
                            "your planner or enjoy the free time.",
                    fontSize = 16.sp,
                    color = greyText,
                    textAlign = TextAlign.Center,
                    lineHeight = 23.sp,
                    modifier = Modifier.padding(top = 10.dp)
                )
            }

            // Add task and Add class cards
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

                    )

                QuickAction(
                    icon = Icons.Filled.Tab,
                    title = "Add class",
                    iconBackground = Color(0xFFE4F8F5),
                    iconColor = Color(0xFF35BEB5),
                    modifier = Modifier.weight(1f)
                )
            }

            // Scan timetable banner
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp)
                    .height(84.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(green)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xFFCAD2C5)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.DocumentScanner,
                        contentDescription = "Scan timetable",
                        tint = Color.Black,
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
                        fontSize = 16.sp,
                        color = Color.White
                    )

                    Text(
                        text = "Set up your whole week in seconds",
                        fontSize = 12.sp,
                        color = Color(0xFFD6E8FA)
                    )
                }

                Text(
                    text = "›",
                    fontSize = 32.sp,
                    color = Color.White
                )
            }

            // Focus session banner
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .height(78.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(Color.White)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "🍅",
                    fontSize = 25.sp
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp)
                ) {
                    Text(
                        text = "Got some free time?",
                        fontSize = 16.sp,
                        color = darkText,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = "Start a focus session and stay productive",
                        fontSize = 12.sp,
                        color = greyText
                    )
                }

                Text(
                    text = "›",
                    fontSize = 30.sp,
                    color = greyText
                )
            }

            // Remaining empty space
            Box(modifier = Modifier.weight(1f))
        }


        // Bottom navigation bar
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(
                    start = 32.dp,
                    end = 32.dp,
                    bottom = 24.dp
                )
                .height(76.dp)
                .clip(RoundedCornerShape(40.dp))
                .background(Color.White),

            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Home icon
            Icon(
                imageVector = Icons.Filled.Home,
                contentDescription = "Home",
                tint = green,
                modifier = Modifier.size(25.dp)
            )

            // Calendar icon
            Icon(
                imageVector = Icons.Filled.CalendarMonth,
                contentDescription = "Calendar",
                tint = greyText,
                modifier = Modifier.size(25.dp)
            )


            // Plus button
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(color = green,
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+",
                    fontSize = 38.sp,
                    color = Color.White
                )
            }

            // Apps grid icon
            Icon(
                imageVector = Icons.Filled.Apps,
                contentDescription = "Apps",
                tint = greyText,
                modifier = Modifier.size(25.dp)
            )

            // Chat icon
            Icon(
                imageVector = Icons.Filled.Chat,
                contentDescription = "Chat",
                tint = greyText,
                modifier = Modifier.size(25.dp)
            )
        }

    }
}

// Reusable card for Add task and Add class
@Composable
fun QuickAction(
    icon: ImageVector,
    title: String,
    iconBackground: Color,
    iconColor: Color,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .height(126.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {

        Column(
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
                fontSize = 16.sp,
                color = Color(0xFF28313D),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    HomeScreen()
}