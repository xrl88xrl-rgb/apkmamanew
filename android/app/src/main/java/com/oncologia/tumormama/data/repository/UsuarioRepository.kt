package com.oncologia.tumormama.data.repository

import com.oncologia.tumormama.data.local.PasswordHasher
import com.oncologia.tumormama.data.local.dao.UsuarioDao
import com.oncologia.tumormama.data.local.entity.UsuarioEntity
import com.oncologia.tumormama.data.local.toDto
import com.oncologia.tumormama.domain.model.UsuarioDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UsuarioRepository @Inject constructor(
    private val usuarioDao: UsuarioDao
) {
    suspend fun obtenerUsuarios(): Result<List<UsuarioDto>> = withContext(Dispatchers.IO) {
        runCatching { usuarioDao.obtenerTodos().map { it.toDto() } }
    }

    suspend fun guardarUsuario(
        id: Int?,
        usuario: String,
        nombre: String,
        password: String,
        password2: String,
        rol: String
    ): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            if (id == null) {
                val entity = UsuarioEntity(
                    usuario = usuario.trim(),
                    nombre = nombre.trim(),
                    rol = rol,
                    passwordHash = PasswordHasher.hash(password),
                    creado = now
                )
                usuarioDao.insertar(entity)
                "Usuario guardado correctamente."
            } else {
                val actual = usuarioDao.obtenerPorId(id)
                    ?: throw IllegalStateException("Usuario no encontrado.")
                val nuevoHash = if (password.isNotBlank()) PasswordHasher.hash(password) else actual.passwordHash
                usuarioDao.actualizar(
                    actual.copy(
                        usuario = usuario.trim(),
                        nombre = nombre.trim(),
                        rol = rol,
                        passwordHash = nuevoHash
                    )
                )
                "Usuario actualizado correctamente."
            }
        }.recoverCatching { err ->
            val msg = err.message.orEmpty()
            if (msg.contains("UNIQUE", ignoreCase = true)) {
                throw IllegalStateException("El nombre de usuario ya existe.")
            }
            throw err
        }
    }

    suspend fun eliminarUsuario(id: Int): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val rows = usuarioDao.eliminarPorId(id)
            if (rows == 0) throw IllegalStateException("No se pudo eliminar el usuario.")
            "Usuario eliminado."
        }
    }
}
