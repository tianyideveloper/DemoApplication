package com.example.myapplication

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.detail.DetailRoute
import com.example.myapplication.detail.DetailScreen
import com.example.myapplication.search.SearchScreen
import com.example.myapplication.splash.SplashScreen
import com.tools.autoclicker.core.designsystem.theme.AppTheme

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val sp = getSharedPreferences("setting", MODE_PRIVATE)
        val splashShow = sp.getBoolean("splash_show", true)

        setContent{
            AppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = if (splashShow) "splash" else "search"){
                        composable("splash") {
                            SplashScreen {
                                navController.navigate("search") {
                                    popUpTo("splash") {
                                        inclusive = true
                                    }
                                }
                            }
                        }
                        composable("search"){
                            SearchScreen(){
                                navController.navigate(DetailRoute(it.name, it.abilities?.toTypedArray()))
                            }
                        }
                        composable<DetailRoute>{
                            DetailScreen(){
                                navController.popBackStack()
                            }
                        }
                    }
                }
            }
        }
    }
}