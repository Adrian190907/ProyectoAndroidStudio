package com.example.proyectoandroidstudio.ui.navegacion

import androidx.navigation.NavController
import androidx.navigation.NavDestination
import com.example.proyectoandroidstudio.R

data class Seccion(
    val ruta: String,
    val titulo: String,
    val icono: Int
)

val seccionesMenu = listOf(
    Seccion(Rutas.INICIO, "Inicio", R.drawable.outline_home_24),
    Seccion(Rutas.MIS_MASCOTAS, "Mis mascotas", R.drawable.baseline_pets_24)
)

fun NavDestination?.esSeccion(seccion: Seccion): Boolean = this?.route == seccion.ruta

fun NavDestination?.esNivelSuperior(): Boolean = seccionesMenu.any { this.esSeccion(it) }

fun NavController.irASeccion(ruta: String) {
    navigate(ruta) {
        popUpTo(Rutas.INICIO)
        launchSingleTop = true
    }
}