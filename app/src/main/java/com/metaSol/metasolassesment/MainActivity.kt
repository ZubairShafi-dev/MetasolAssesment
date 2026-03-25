package com.metaSol.metasolassesment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.metaSol.metasolassesment.ui.dashboard.DashboardScreen
import com.metaSol.metasolassesment.ui.dashboard.DashboardViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: DashboardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Using a basic Material3 theme for the assessment
            androidx.compose.material3.MaterialTheme {
                DashboardScreen(viewModel = viewModel)
            }
        }
    }
}