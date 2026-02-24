package com.kotlin_app_first

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.kotlin_app_first.ui.theme.Kotlin_app_firstTheme
import com.kotlin_app_first.ui.theme.UserCard

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            Kotlin_app_firstTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding  : PaddingValues ->
                    UserCard(
                        name = "Pepa",
                        lastName = "Perez de Souza y mucho más",
                        age = 25,
                        modifier = Modifier.padding(innerPadding),
                        description = "A super qualified worker"

                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Kotlin_app_firstTheme {
        Greeting("Android")
    }
}