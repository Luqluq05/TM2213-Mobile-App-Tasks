package com.example.a212247_muhammadluqman_norizal_project2.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel

// SCREEN 0: Login / Register with Firebase Authentication (email + password).
// One screen, two modes: isRegister = true shows the extra "Name" field.
@Composable
fun LoginScreen(
    studyViewModel: StudyViewModel,
    onLoggedIn: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    var isRegister by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    val context = LocalContext.current

    // When Firebase says login/register worked, go to Home.
    LaunchedEffect(studyViewModel.isLoggedIn) {
        if (studyViewModel.isLoggedIn) onLoggedIn()
    }

    Column(
        modifier = Modifier.fillMaxSize()
            .background(colors.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("🌱", fontSize = 64.sp, modifier = Modifier.padding(top = 48.dp))
        Text("StudySapling", style = MaterialTheme.typography.headlineMedium, color = colors.onBackground)
        Text(
            text = if (isRegister) "Create an account to start growing your sapling."
                   else "Welcome back! Log in to continue.",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        if (isRegister) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password (min 6 characters)") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),     // shows ••••••
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )
        if (isRegister) {
            // Typing the password twice catches typos before the account is created.
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = { Text("Confirm password") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                isError = confirmPassword.isNotEmpty() && confirmPassword != password,   // red outline
                supportingText = {
                    if (confirmPassword.isNotEmpty() && confirmPassword != password) Text("Passwords do not match")
                },
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            Text(
                text = "Forgot password?",
                color = colors.primary,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.align(Alignment.End).clickable {
                    studyViewModel.resetPassword(email.trim()) { message ->
                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                    }
                }
            )
        }

        if (studyViewModel.authError.isNotBlank()) {
            Text(studyViewModel.authError, color = colors.error, style = MaterialTheme.typography.bodySmall)
        }

        Button(
            onClick = {
                if (isRegister) studyViewModel.register(name.trim(), email.trim(), password, confirmPassword)
                else studyViewModel.login(email.trim(), password)
            },
            enabled = !studyViewModel.isAuthLoading,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colors.primary, contentColor = colors.onPrimary)
        ) {
            if (studyViewModel.isAuthLoading) {
                CircularProgressIndicator(modifier = Modifier.size(22.dp), color = colors.onPrimary, strokeWidth = 2.dp)
            } else {
                Text(if (isRegister) "Create account" else "Log in")
            }
        }

        Text(
            text = if (isRegister) "Already have an account? Log in" else "New here? Create an account",
            color = colors.primary,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.clickable { isRegister = !isRegister }.padding(8.dp)
        )
    }
}
