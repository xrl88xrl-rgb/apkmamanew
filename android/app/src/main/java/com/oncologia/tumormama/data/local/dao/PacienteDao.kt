package com.oncologia.tumormama.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.oncologia.tumormama.data.local.entity.PacienteEntity

@Dao
interface PacienteDao {
    @Query("SELECT * FROM pacientes ORDER BY fecha_registro DESC, id DESC")
    suspend fun obtenerTodos(): List<PacienteEntity>

    @Query("SELECT * FROM pacientes WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): PacienteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(paciente: PacienteEntity): Long

    @Update
    suspend fun actualizar(paciente: PacienteEntity)

    @Query("DELETE FROM pacientes WHERE id = :id")
    suspend fun eliminarPorId(id: Int): Int

    @Query("SELECT COUNT(*) FROM pacientes")
    suspend fun contar(): Int
}
