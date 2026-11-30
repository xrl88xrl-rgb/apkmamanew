package com.oncologia.tumormama.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.oncologia.tumormama.data.local.dao.PacienteDao
import com.oncologia.tumormama.data.local.dao.UsuarioDao
import com.oncologia.tumormama.data.local.entity.PacienteEntity
import com.oncologia.tumormama.data.local.entity.UsuarioEntity

@Database(
    entities = [UsuarioEntity::class, PacienteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TumorMamaDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun pacienteDao(): PacienteDao
}
