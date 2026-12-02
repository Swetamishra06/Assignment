package com.example.assignment

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.assignment.view.CrashlyticsScreen
import com.example.assignment.viewmodel.CrashlyticsViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: CrashlyticsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                CrashlyticsScreen(
                    onFatalClick = {
                        Toast.makeText(this, "Fatal Crash Triggered", Toast.LENGTH_SHORT).show()
                        viewModel.triggerFatalCrash()
                    },
                    onNonFatalClick = {
                        Toast.makeText(this, "Non-Fatal Error Recorded", Toast.LENGTH_SHORT).show()
                        viewModel.triggerNonFatalCrash()
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}
