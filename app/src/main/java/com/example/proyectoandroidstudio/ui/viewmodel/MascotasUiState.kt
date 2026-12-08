package com.example.proyectoandroidstudio.ui.viewmodel

import com.example.proyectoandroidstudio.repository.Mascotas
import com.google.firebase.auth.FirebaseUser

data class MascotasUiState(
    val mascotas: List<Mascotas> = emptyList(),
    val mostrarFormulario: Boolean = false,
    val mascotaParaEditar: Mascotas? = null,
    val mascotaParaEliminar: Mascotas? = null,
    val usuarioActual: FirebaseUser? = null,
    val cargando: Boolean = false,
    val errorAuth: String? = null,
    val mensajeAuth: String? = null
)
