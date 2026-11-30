package com.oncologia.tumormama.data.local

import com.oncologia.tumormama.data.local.dao.PacienteDao
import com.oncologia.tumormama.data.local.dao.UsuarioDao
import com.oncologia.tumormama.data.local.entity.UsuarioEntity
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalSeedInitializer @Inject constructor(
    private val usuarioDao: UsuarioDao,
    private val pacienteDao: PacienteDao
) {
    suspend fun seedIfNeeded() {
        if (usuarioDao.contar() == 0) {
            val now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            usuarioDao.insertarTodos(
                listOf(
                    UsuarioEntity(
                        usuario = "admin",
                        nombre = "Dra. Elena Salcedo (Jefa Oncología)",
                        rol = "Administrador",
                        passwordHash = PasswordHasher.hash("admin123"),
                        creado = now
                    ),
                    UsuarioEntity(
                        usuario = "dr_ortega",
                        nombre = "Dr. Carlos Ortega",
                        rol = "Usuario",
                        passwordHash = PasswordHasher.hash("clinica123"),
                        creado = now
                    ),
                    UsuarioEntity(
                        usuario = "dr_menendez",
                        nombre = "Dr. Raúl Menéndez",
                        rol = "Usuario",
                        passwordHash = PasswordHasher.hash("onco2024"),
                        creado = now
                    )
                )
            )
        }
        // Pacientes: sin seed masivo para evitar inflar APK/BD; se crean localmente desde la app.
        // pacienteDao.contar() disponible para futuras migraciones.
    }
}
