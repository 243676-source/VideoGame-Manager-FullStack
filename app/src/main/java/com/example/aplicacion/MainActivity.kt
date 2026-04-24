package com.example.aplicacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aplicacion.presentation.screens.GamesListScreen
import com.example.aplicacion.presentation.viewmodels.GamesListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    val vm: GamesListViewModel = viewModel()
                    GamesListScreen(viewModel = vm)
                }
            }
        }
    }
}