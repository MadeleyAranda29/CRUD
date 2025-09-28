package com.example.contactos.ui.theme.contacto

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactos.data.local.Contacto
import com.example.contactos.data.repository.ContactoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ContactoViewModel(private val repo: ContactoRepository) : ViewModel() {
    private val _state = MutableStateFlow(ContactoState())
    val state: StateFlow<ContactoState> = _state

    fun cargarContactos() {
        viewModelScope.launch {
            _state.value = _state.value.copy(lista = repo.listar())
        }
    }

    fun abrirDialog(contacto: Contacto? = null) {
        _state.value = _state.value.copy(showDialog = true, contactoActual = contacto)
    }

    fun cerrarDialog() {
        _state.value = _state.value.copy(showDialog = false, contactoActual = null)
    }

    fun guardarContacto(
        nombre: String,
        telefono: String,
        email: String,
        empresa: String,
        fotoUri: String?
    ) {
        viewModelScope.launch {
            // 1) Captura si estás editando o creando
            val editing = _state.value.contactoActual

            // 2) Cierra el diálogo INMEDIATAMENTE (evita recomposiciones raras)
            _state.value = _state.value.copy(showDialog = false, contactoActual = null)

            // 3) Construye el contacto y guarda
            val contacto = editing?.copy(
                nombre = nombre,
                telefono = telefono,
                email = email,
                empresa = empresa,
                fotoUri = fotoUri
            ) ?: Contacto(
                nombre = nombre,
                telefono = telefono,
                email = email,
                empresa = empresa,
                fotoUri = fotoUri
            )

            if (editing == null) repo.insertar(contacto) else repo.actualizar(contacto)

            // 4) Refresca la lista
            cargarContactos()
        }
    }

    fun eliminarContacto(c: Contacto) {
        viewModelScope.launch {
            repo.eliminar(c)
            cargarContactos()
        }
    }
}
