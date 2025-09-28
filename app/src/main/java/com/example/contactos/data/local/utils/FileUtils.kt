package com.example.contactos.data.local.utils

import android.content.Context
import android.net.Uri
import java.io.File

object FileUtils {
    fun copiarImagen(context: Context, uri: Uri): String {
        val inputStream = context.contentResolver.openInputStream(uri)
        val file = File(context.filesDir, "contacto_${System.currentTimeMillis()}.jpg")
        inputStream?.use { input ->
            file.outputStream().use { output -> input.copyTo(output) }
        }
        return file.absolutePath // Retorna la ruta absoluta
    }
}