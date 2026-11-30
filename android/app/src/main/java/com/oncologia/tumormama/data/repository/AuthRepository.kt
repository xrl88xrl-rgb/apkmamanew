package com.oncologia.tumormama.data.repository

import com.oncologia.tumormama.data.local.PasswordHasher
import com.oncologia.tumormama.data.local.SessionManager
import com.oncologia.tumormama.data.local.SesionUsuario
import com.oncologia.tumormama.data.local.dao.UsuarioDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val usuarioDao: UsuarioDao,
    private val sessionManager: SessionManager
) {
    val sesion: StateFlow<SesionUsuario> = sessionManager.sesion

    suspend fun login(usuario: String, password: String, rol: String): Result<SesionUsuario> = withContext(Dispatchers.IO) {
        runCatching {
            val entity = usuarioDao.obtenerPorUsuario(usuario.trim())
                ?: throw IllegalStateException("Usuario, contraseña o rol incorrectos.")
            if (!PasswordHasher.verify(password, entity.passwordHash) || !entity.rol.equals(rol, ignoreCase = true)) {
                throw IllegalStateException("Usuario, contraseña o rol incorrectos.")
            }
            sessionManager.guardarSesion(
                usuario = entity.usuario,
                nombre = entity.nombre,
                rol = entity.rol
            )
            sessionManager.sesion.value
        }
    }

    suspend fun logout() {
        sessionManager.cerrarSesion()
    }
}
