package com.example.aplicacio_parla

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import com.example.aplicacio_parla.navigation.AppNavigation
import com.example.aplicacio_parla.ui.theme.AplicacioparlaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AplicacioparlaTheme {
                val arrel = remember {
                    carregarCategories(this@MainActivity)
                }

                val navController = rememberNavController()

                AppNavigation(
                    navController = navController,
                    arrel = arrel
                )
            }
        }
    }
}
