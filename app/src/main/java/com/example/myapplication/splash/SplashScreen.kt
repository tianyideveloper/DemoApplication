package com.example.myapplication.splash

import android.content.Context.MODE_PRIVATE
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun SplashScreen(onClick: ()-> Unit) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        val sp = context.getSharedPreferences("setting", MODE_PRIVATE)
        sp.edit().putBoolean("splash_show", false).commit()

    }
    Column(modifier = Modifier.safeContentPadding(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Welcome", style = MaterialTheme.typography.titleLarge)
        Button(onClick) {
            Text(text="Go to Search")
        }
    }
}