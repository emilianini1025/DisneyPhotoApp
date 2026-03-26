package com.mexiti.catphotoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.mexiti.catphotoapp.ui.DisneyApp
import com.mexiti.catphotoapp.ui.theme.DisneyPhotoAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DisneyPhotoAppTheme {
                DisneyApp()
            }
        }
    }
}
