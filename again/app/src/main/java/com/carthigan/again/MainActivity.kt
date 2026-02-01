package com.carthigan.again

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.carthigan.again.ui.screens.PhotoGalleryScreen
import com.carthigan.again.ui.theme.AgainTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgainTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    PhotoGalleryScreen()
                }
            }
        }
    }
}