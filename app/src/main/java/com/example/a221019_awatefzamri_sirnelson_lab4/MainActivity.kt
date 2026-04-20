package com.example.a221019_awatefzamri_sirnelson_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ui.HomeScreen
import ui.InputScreen
import ui.SummaryScreen
import viewmodel.ActionViewModel
import com.example.a221019_awatefzamri_sirnelson_lab4.ui.theme.A221019_AWATEFZAMRI_SirNELSON_LAB4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            A221019_AWATEFZAMRI_SirNELSON_LAB4Theme {
                val navController = rememberNavController()
                val actionViewModel: ActionViewModel = viewModel()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreen(navController, actionViewModel)
                    }
                    composable("input") {
                        InputScreen(navController, actionViewModel)
                    }
                    composable("summary") {
                        SummaryScreen(navController, actionViewModel)
                    }
                }
            }
        }
    }
}