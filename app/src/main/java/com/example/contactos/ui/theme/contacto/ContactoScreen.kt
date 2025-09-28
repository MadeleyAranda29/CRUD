package com.example.contactos.ui.theme.contacto


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactoScreen(viewModel: ContactoViewModel) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        ContactoHeader()
        Spacer(modifier = Modifier.height(8.dp))
        ContactoNuevoButton(viewModel)
        Spacer(modifier = Modifier.height(8.dp))
        Box(modifier = Modifier.weight(1f)) {
            ContactoBodyTabla(state, viewModel)
        }
        Spacer(modifier = Modifier.height(8.dp))
        ContactoFooter()
    }

    if (state.showDialog) {
        ContactoDialog(viewModel, state)
    }

    LaunchedEffect(Unit) { viewModel.cargarContactos() }
}
