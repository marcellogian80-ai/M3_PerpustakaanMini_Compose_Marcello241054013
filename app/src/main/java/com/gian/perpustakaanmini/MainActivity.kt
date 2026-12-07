package com.gian.perpustakaanmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.gian.perpustakaanmini.data.sampleBooks
import com.gian.perpustakaanmini.ui.theme.PerpustakaanMiniTheme
import com.gian.perpustakaanmini.ui.theme.StateDemoScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PerpustakaanMiniTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        // Mengirim sampleBooks ke StateDemoScreen
                        StateDemoScreen(books = sampleBooks)
                    }
                }
            }
        }
    }
}
