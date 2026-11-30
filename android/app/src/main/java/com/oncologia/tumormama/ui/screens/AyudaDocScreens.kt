package com.oncologia.tumormama.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DocumentacionScreen() {
    Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            InfoCard(
                "1. Inicio de SesiÃ³n y Seguridad",
                "Ingrese con su usuario, contraseÃ±a y rol registrado en el dispositivo (Administrador o Usuario). Los datos y la sesiÃ³n se guardan localmente en el celular, protegidos por EncryptedSharedPreferences. Tras 5 minutos de inactividad, la aplicaciÃ³n bloquea el acceso automÃ¡ticamente."
            )
            InfoCard(
                "2. GestiÃ³n de Pacientes",
                "Todos los usuarios autenticados pueden consultar la cohorte, inspeccionar fichas clÃ­nicas, exportar a PDF y crear nuevos registros mediante el asistente de 6 secciones. Solo el rol Administrador puede editar expedientes existentes o eliminar registros."
            )
            InfoCard(
                "3. Modelo de Riesgo de Recidiva (NPI + HR)",
                "Calcula el Ãndice PronÃ³stico de Nottingham (NPI = 0,2 Ã— tamaÃ±o en cm + estadio ganglionar + grado histolÃ³gico) interpolando el riesgo base a 10 aÃ±os y aplicando Hazard Ratios por subtipo molecular, Ki-67 > 30%, invasiÃ³n linfovascular, extensiÃ³n extracapsular, mÃ¡rgenes y edad joven, con multiplicador limitado a 3,0 y tope de 95%."
            )
            InfoCard(
                "4. AdministraciÃ³n de Usuarios",
                "Disponible Ãºnicamente para Administradores. Garantiza integridad de cuentas impidiendo eliminar o degradar al usuario en sesiÃ³n y asegurando al menos un Administrador y un Usuario activos."
            )
        }
    }
}

@Composable
fun AyudaScreen() {
    Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            InfoCard(
                "Recomendaciones de Captura ClÃ­nica",
                "â€¢ Complete siempre los campos obligatorios (*) en Datos Generales y ClÃ­nica e Imagen.\nâ€¢ Para ganglios infiltrados, deje el campo vacÃ­o si el dato es desconocido; registre 0 Ãºnicamente cuando se confirmÃ³ ausencia de infiltraciÃ³n.\nâ€¢ Si falta pt_tamano_mm, el algoritmo de riesgo usarÃ¡ el tamaÃ±o derivado del ultrasonido mostrando una advertencia."
            )
            InfoCard(
                "Columnas Generadas AutomÃ¡ticamente",
                "Los campos imc, edad_cat, tamano_t, estadio_t, pt_estadio y fecha_registro se calculan localmente en solo lectura y se guardan en la base de datos SQLite del celular."
            )
            InfoCard(
                "Aviso ClÃ­nico",
                "EstimaciÃ³n de apoyo e investigaciÃ³n; no sustituye el juicio clÃ­nico ni la decisiÃ³n del ComitÃ© Multidisciplinar de Tumores."
            )
        }
    }
}

@Composable
private fun InfoCard(titulo: String, cuerpo: String) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(titulo, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.secondary)
            Text(cuerpo, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

