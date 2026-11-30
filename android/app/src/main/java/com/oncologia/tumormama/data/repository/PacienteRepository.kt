package com.oncologia.tumormama.data.repository

import com.oncologia.tumormama.data.local.dao.PacienteDao
import com.oncologia.tumormama.data.local.toDetalle
import com.oncologia.tumormama.data.local.toEntity
import com.oncologia.tumormama.data.local.toResumen
import com.oncologia.tumormama.domain.model.PacienteDetalle
import com.oncologia.tumormama.domain.model.PacienteFormulario
import com.oncologia.tumormama.domain.model.PacienteResumen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PacienteRepository @Inject constructor(
    private val pacienteDao: PacienteDao
) {
    suspend fun obtenerPacientes(): Result<List<PacienteResumen>> = withContext(Dispatchers.IO) {
        runCatching { pacienteDao.obtenerTodos().map { it.toResumen() } }
    }

    suspend fun obtenerDetalle(id: Int, forzarRecarga: Boolean = false): Result<PacienteDetalle> = withContext(Dispatchers.IO) {
        runCatching {
            pacienteDao.obtenerPorId(id)?.toDetalle()
                ?: throw IllegalStateException("Registro no encontrado.")
        }
    }

    suspend fun guardarPaciente(formulario: PacienteFormulario): Result<Int?> = withContext(Dispatchers.IO) {
        runCatching {
            val existing = formulario.id?.let { pacienteDao.obtenerPorId(it) }
            val entity = formulario.toEntity(existing)
            if (formulario.id == null || formulario.id == 0) {
                pacienteDao.insertar(entity.copy(id = 0)).toInt()
            } else {
                pacienteDao.actualizar(entity)
                formulario.id
            }
        }
    }

    suspend fun eliminarPaciente(id: Int): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val rows = pacienteDao.eliminarPorId(id)
            if (rows == 0) throw IllegalStateException("No se pudo eliminar el paciente.")
            "Paciente eliminado correctamente."
        }
    }

    suspend fun limpiarCache() { /* no-op: Room local */ }
}
