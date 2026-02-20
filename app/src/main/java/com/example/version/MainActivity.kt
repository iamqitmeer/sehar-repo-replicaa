package com.example.version

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.version.ui.theme.VersionTheme
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Firebase initialization check
        try {
            if (FirebaseApp.getApps(this).isEmpty()) {
                Log.e("Firebase", "Firebase not initialized! Check google-services.json")
            } else {
                Log.d("Firebase", "Firebase initialized successfully")
                Log.d("Firebase", "Firebase App Name: ${FirebaseApp.getInstance().name}")
            }
        } catch (e: Exception) {
            Log.e("Firebase", "Firebase initialization error: ${e.message}", e)
        }
        
        enableEdgeToEdge()
        setContent {
            VersionTheme {
                val authViewModel: AuthViewModel = viewModel()
                var currentScreen by remember { mutableStateOf("login") }

                when (currentScreen) {
                    "login" -> {
                        LoginScreen(
                            authViewModel = authViewModel,
                            onLoginSuccess = {
                                currentScreen = "main"
                            },
                            onNavigateToRegister = {
                                currentScreen = "register"
                            }
                        )
                    }
                    "register" -> {
                        RegisterScreen(
                            authViewModel = authViewModel,
                            onRegistrationSuccess = {
                                currentScreen = "login"
                            },
                            onNavigateToLogin = {
                                currentScreen = "login"
                            }
                        )
                    }
                    "main" -> {
                        // Temporary main screen
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Welcome to SnapQuest!",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Button(
                                onClick = {
                                    authViewModel.logout()
                                    currentScreen = "login"
                                }
                            ) {
                                Text("Logout")
                            }
                        }
                    }
                }
            }
        }
    }
}