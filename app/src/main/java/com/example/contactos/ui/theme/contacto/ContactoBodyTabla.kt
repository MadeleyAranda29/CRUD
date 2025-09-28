package com.example.contactos.ui.theme.contacto

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import java.io.File

@Composable
fun ContactoBodyTabla(state: ContactoState, viewModel: ContactoViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // ENCABEZADO DE LA TABLA
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Foto", style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(0.6f))
            Text("Nombre", style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
            Text("Teléfono", style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
            Text("Email", style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
            Text("Acciones", style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(0.8f))
        }

        Divider()

        // FILAS DE CONTACTOS
        LazyColumn {
            items(state.lista) { contacto ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // FOTO DE PERFIL
                    if (!contacto.fotoUri.isNullOrEmpty()) {
                        Image(
                            painter = rememberAsyncImagePainter(File(contacto.fotoUri)),
                            contentDescription = "Foto perfil",
                            modifier = Modifier
                                .size(40.dp)
                                .weight(0.6f)
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Sin foto",
                            modifier = Modifier
                                .size(40.dp)
                                .weight(0.6f)
                        )
                    }

                    // DATOS
                    Text(contacto.nombre, modifier = Modifier.weight(1f))
                    Text(contacto.telefono, modifier = Modifier.weight(1f))
                    Text(contacto.email, modifier = Modifier.weight(1f))

                    // ACCIONES
                    Row(
                        modifier = Modifier.weight(0.8f),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        IconButton(onClick = { viewModel.abrirDialog(contacto) }) {
                            Icon(Icons.Default.Edit, contentDescription = "Editar")
                        }
                        IconButton(onClick = { viewModel.eliminarContacto(contacto) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                        }
                    }
                }
                Divider()
            }
        }
    }
}
