package com.example.contactos.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contactos")
data class Contacto(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val telefono: String,
    val email: String = "",
    val empresa: String = "",
    val fotoUri: String? = null   // ruta/URI de la foto
)
