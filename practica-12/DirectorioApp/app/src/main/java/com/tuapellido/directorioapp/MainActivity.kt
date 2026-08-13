package com.tuapellido.directorioapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.tuapellido.directorioapp.ui.navigation.AppNavigation
import com.tuapellido.directorioapp.ui.theme.DirectorioAppTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)


        setContent {

            DirectorioAppTheme {

                AppNavigation()
            }
        }
    }
}