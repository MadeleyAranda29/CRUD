package com.example.contactos.data.repository

import com.example.contactos.data.local.Contacto
import com.example.contactos.data.local.ContactoDao

class ContactoRepository(private val dao: ContactoDao) {
    suspend fun insertar(c: Contacto) = dao.insertar(c)
    suspend fun actualizar(c: Contacto) = dao.actualizar(c)
    suspend fun eliminar(c: Contacto) = dao.eliminar(c)
    suspend fun listar(): List<Contacto> = dao.listar()
}
