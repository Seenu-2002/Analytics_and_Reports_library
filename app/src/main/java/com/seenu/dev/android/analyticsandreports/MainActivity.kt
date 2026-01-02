package com.seenu.dev.android.analyticsandreports

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.seenu.dev.android.analytics_compose.ChartScreen
import com.seenu.dev.android.analyticsandreports.screens.NotesListScreen
import com.seenu.dev.android.analyticsandreports.ui.theme.AnalyticsAndReportsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnalyticsAndReportsTheme {
                Navigation()
            }
        }
    }
}

@Composable
fun Navigation() {
    val navController = androidx.navigation.compose.rememberNavController()
    var route by remember {
        mutableStateOf("notes_list")
    }

    LaunchedEffect(route) {
        navController.navigate(route)
    }

    Scaffold(modifier = Modifier.fillMaxSize(), bottomBar = {
        BottomAppBar(modifier = Modifier.fillMaxWidth()) {
            NavigationBarItem(route == "notes_list", onClick = {
                route = "notes_list"
            }, label = {
                Text(text = "Notes")
            }, icon = {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.List,
                    contentDescription = ""
                )
            })
            NavigationBarItem(route == "charts", onClick = {
                route = "charts"
            }, label = {
                Text(text = "Charts")
            }, icon = {
                Icon(
                    imageVector = Icons.Default.BarChart,
                    contentDescription = ""
                )
            })
        }
    }) {
        NavHost(
            navController = navController,
            startDestination = route,
            modifier = Modifier.fillMaxSize()
        ) {
            composable("notes_list") {
                NotesListScreen()
            }
            composable("charts") {
                ChartScreen()
            }
        }
    }
}