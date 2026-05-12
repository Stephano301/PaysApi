package com.sfcoders.paysapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sfcoders.paysapp.ui.Navigation
import com.sfcoders.paysapp.ui.theme.PaysAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PaysAppTheme {
                Navigation()
            }
        }
    }
}