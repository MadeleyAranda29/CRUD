package com.example.contactos.ui.theme.contacto

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.contactos.data.local.utils.FileUtils
import java.io.File

@Composable
fun ContactoDialog(viewModel: ContactoViewModel, state: ContactoState) {
    val context = LocalContext.current

    var nombre by remember { mutableStateOf(state.contactoActual?.nombre ?: "") }
    var telefono by remember { mutableStateOf(state.contactoActual?.telefono ?: "") }
    var email by remember { mutableStateOf(state.contactoActual?.email ?: "") }
    var empresa by remember { mutableStateOf(state.contactoActual?.empresa ?: "") }
    var fotoUri by remember { mutableStateOf(state.contactoActual?.fotoUri ?: "") }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            // Copiamos al almacenamiento interno y guardamos la ruta
            fotoUri = FileUtils.copiarImagen(context, uri)
        }
    }

    AlertDialog(
        onDismissRequest = { viewModel.cerrarDialog() },
        title = {
            Text(if (state.contactoActual == null) "Nuevo Contacto" else "Editar Contacto")
        },
        text = {
            Column {
                if (fotoUri.isNotEmpty()) {
                    Image(
                        painter = rememberAsyncImagePainter(File(fotoUri)),
                        contentDescription = "Foto seleccionada",
                        modifier = Modifier
                            .size(80.dp)
                            .align(Alignment.CenterHorizontally)
                    )
                }
                Button(
                    onClick = { launcher.launch("image/*") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Text("Seleccionar Foto")
                }

                OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
                OutlinedTextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Teléfono") })
                OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
                OutlinedTextField(value = empresa, onValueChange = { empresa = it }, label = { Text("Empresa") })
            }
        },
        confirmButton = {
            Button(onClick = {
                viewModel.guardarContacto(
                    nombre,
                    telefono,
                    email,
                    empresa,
                    if (fotoUri.isNotEmpty()) fotoUri else null
                )
            }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = { viewModel.cerrarDialog() }) {
                Text("Cancelar")
            }
        }
    )
}

