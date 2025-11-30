package com.example.proyecto.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.proyecto.model.Usuario

@Database(
    entities = [Usuario::class],
    version = 2,
    exportSchema = false
)

abstract class UsuarioDatabase : RoomDatabase() {
    abstract  fun usuarioDao(): UsuarioDao
}