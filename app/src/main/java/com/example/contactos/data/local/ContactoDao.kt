package com.example.contactos.data.local

import androidx.room.*

@Dao
interface ContactoDao {
    @Insert
    suspend fun insertar(contacto: Contacto)

    @Update
    suspend fun actualizar(contacto: Contacto)

    @Delete
    suspend fun eliminar(contacto: Contacto)

    @Query("SELECT * FROM contactos")
    suspend fun listar(): List<Contacto>
}
