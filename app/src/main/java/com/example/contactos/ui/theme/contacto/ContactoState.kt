package com.example.contactos.ui.theme.contacto

import com.example.contactos.data.local.Contacto

data class ContactoState(
    val lista: List<Contacto> = emptyList(),
    val showDialog: Boolean = false,
    val contactoActual: Contacto? = null
)
