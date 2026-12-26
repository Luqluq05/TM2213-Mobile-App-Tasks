package com.example.a212247_muhammadluqman_norizal_project2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.a212247_muhammadluqman_norizal_project2.ui.navigation.StudySaplingNavigation
import com.example.a212247_muhammadluqman_norizal_project2.ui.theme.StudySaplingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudySaplingTheme {
                StudySaplingNavigation()
            }
        }
    }
}
