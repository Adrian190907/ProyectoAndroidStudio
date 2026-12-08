package com.example.proyectoandroidstudio.ui.navegacion

object Rutas {
    const val INICIO = "inicio"
    const val MIS_MASCOTAS = "mis_mascotas"
    const val DETALLE = "detalle/{idMascota}"
    const val AUTH = "auth"
    const val PRINCIPAL = "principal"
    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR_CLAVE = "recuperar_clave"

    fun detalle(idMascota: String) = "detalle/$idMascota"
}
