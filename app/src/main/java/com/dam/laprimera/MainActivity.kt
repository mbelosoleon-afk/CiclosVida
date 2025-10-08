package com.dam.laprimera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dam.laprimera.ui.theme.LaprimeraTheme
import android.util.Log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaprimeraTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        Log.d("Estado","Estoy en el onCreate")
        Log.e("Fallo","Error en onCreate")
    }
    override fun onStart() {
        super.onStart()
        // Imprimimos en la ventana del "Logcat"
        Log.d("Estado","Estoy en el onStart")
        Log.e("Fallo","Error en el onStart")
    }
    override fun onResume() {
        super.onResume()
        // Imprimimos en la ventana del "Logcat"
        Log.d("Estado","Estoy en el onResume")
        Log.e("Fallo","Error en el onResume")
    }
    override fun onPause() {
        super.onPause()
        Log.d("Estado","Estoy en el onPause")
        Log.e("Error","Error en el onResume")
    }
    override fun onStop() {
        super.onStop()
        Log.d("Estado","Estoy en el onStop")
        Log.e("Error","Error en el onStop")
    }
    override fun onDestroy() {
        super.onDestroy()
        Log.d("Estado","Estoy en el onDestroy")
        Log.e("Error","Error en el onDestroy")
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
    LaprimeraTheme {
        Greeting("Android")
    }
}