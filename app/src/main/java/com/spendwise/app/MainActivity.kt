package com.spendwise.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.spendwise.app.navigation.SpendWiseNavGraph
import com.spendwise.app.ui.theme.SpendWiseTheme
import com.spendwise.app.ui.theme.StoneBase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpendWiseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = StoneBase
                ) {
                    val navController = rememberNavController()
                    SpendWiseNavGraph(navController = navController)
                }
            }
        }
    }
}
