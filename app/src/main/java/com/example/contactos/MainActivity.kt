package com.example.contactos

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
import com.example.contactos.data.local.ContactoDatabase
import com.example.contactos.data.repository.ContactoRepository
import com.example.contactos.ui.theme.ContactosTheme
import com.example.contactos.ui.theme.contacto.ContactoScreen
import com.example.contactos.ui.theme.contacto.ContactoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = ContactoDatabase.getDatabase(this)
        val repo = ContactoRepository(db.contactoDao())
        val viewModel = ContactoViewModel(repo)

        setContent {
            ContactoScreen(viewModel)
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
    ContactosTheme {
        Greeting("Android")
    }
}