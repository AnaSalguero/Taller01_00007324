package com.pdm0126.taller1_00007324

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.pdm0126.taller1_00007324.ui.theme.AndroidPediaBySalgueroTheme
import com.pdm0126.taller1_00007324.androidPedia
import androidx.compose.material3.Scaffold

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidPediaBySalgueroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    androidPedia(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

