package com.example.contactos.data.local


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Contacto::class], version = 1)
abstract class ContactoDatabase : RoomDatabase() {
    abstract fun contactoDao(): ContactoDao

    companion object {
        @Volatile private var INSTANCE: ContactoDatabase? = null

        fun getDatabase(context: Context): ContactoDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    ContactoDatabase::class.java,
                    "contactos_db"
                ).build().also { INSTANCE = it }
            }
    }
}
