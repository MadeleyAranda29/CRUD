package com.example.contactos.ui.theme.contacto

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ContactoBody(state: ContactoState, viewModel: ContactoViewModel) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(state.lista) { contacto ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(contacto.nombre, style = MaterialTheme.typography.titleMedium)
                        Text(contacto.telefono, style = MaterialTheme.typography.bodyMedium)
                        if (contacto.email.isNotEmpty()) Text(contacto.email, style = MaterialTheme.typography.bodySmall)
                        if (contacto.empresa.isNotEmpty()) Text(contacto.empresa, style = MaterialTheme.typography.bodySmall)
                    }
                    Row {
                        IconButton(onClick = { viewModel.abrirDialog(contacto) }) {
                            Icon(Icons.Default.Edit, contentDescription = "Editar")
                        }
                        IconButton(onClick = { viewModel.eliminarContacto(contacto) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                        }
                    }
                }
            }
        }
    }
}

