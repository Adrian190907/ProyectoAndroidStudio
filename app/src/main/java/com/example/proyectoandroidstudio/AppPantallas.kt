package com.example.proyectoandroidstudio

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.proyectoandroidstudio.ui.theme.colores

@Composable
fun App(viewModel: MascotasViewModel = viewModel()) {
    val navController = rememberNavController()
    val uiState = viewModel.uiState
    val editar = uiState.mascotaParaEditar
    val eliminar = uiState.mascotaParaEliminar

    val destinoInicial = remember {
        if (uiState.usuarioActual != null)
            Rutas.PRINCIPAL
        else
            Rutas.AUTH
    }

    val entradaActual = navController.currentBackStackEntryAsState().value

    MaterialTheme(colorScheme = colores) {
        NavHost(
            navController = navController,
            startDestination = destinoInicial
        ) {
            navigation(
                route = Rutas.AUTH,
                startDestination = Rutas.LOGIN
            ) {
                composable(Rutas.LOGIN) {
                    PantallaLogin(
                        cargando = uiState.cargando,
                        error = uiState.errorAuth,
                        onEntrar = { email, clave -> viewModel.iniciarSesion(email, clave) },
                        onIrARegistro = { navController.navigate(Rutas.REGISTRO) },
                        onIrARecuperar = { navController.navigate(Rutas.RECUPERAR_CLAVE) }
                    )
                }

                composable(Rutas.REGISTRO) {
                    PantallaRegistro(
                        cargando = uiState.cargando,
                        error = uiState.errorAuth,
                        onRegistrar = { email, clave, repetirClave -> viewModel.registrar(email, clave, repetirClave) },
                        onVolver = { navController.popBackStack() },
                        onIrARecuperar = {
                            navController.navigate(Rutas.RECUPERAR_CLAVE) { popUpTo(Rutas.REGISTRO) { inclusive = true } }
                        }
                    )
                }

                composable(Rutas.RECUPERAR_CLAVE) {
                    PantallaRecuperarClave(
                        cargando = uiState.cargando,
                        error = uiState.errorAuth,
                        mensaje = uiState.mensajeAuth,
                        onEnviar = { email -> viewModel.recuperarClave(email) },
                        onVolver = { navController.popBackStack() },
                        onIrARegistro = {
                            navController.navigate(Rutas.REGISTRO) {
                                popUpTo(Rutas.RECUPERAR_CLAVE) { inclusive = true }
                            }
                        }
                    )
                }
            }

            navigation(
                route = Rutas.PRINCIPAL,
                startDestination = Rutas.MIS_MASCOTAS
            ) {
                composable(Rutas.MIS_MASCOTAS) {
                    PantallaMisMascotas(
                        mascotas = uiState.mascotas,
                        onMascota = { mascota -> navController.navigate(Rutas.detalle(mascota.id)) },
                        onAniadirMascota = { viewModel.aniadirMascota() },
                        onCerrarSesion = { viewModel.cerrarSesion() }
                    )
                }

                composable(
                    route = Rutas.DETALLE,
                    arguments = listOf( navArgument("idMascota") { type = NavType.StringType } )
                ) { backStackEntry ->

                    val idMascota = backStackEntry.arguments?.getString("idMascota")

                    val seleccionada = uiState.mascotas.find { it.id == idMascota }

                    if (seleccionada != null) {
                        DetalleMascota(
                            mascotas = uiState.mascotas,
                            idMascota = seleccionada.id,
                            onVolver = { navController.popBackStack() },
                            onEditar = { viewModel.editarMascota(seleccionada) },
                            onEliminar = { viewModel.eliminarMascota(seleccionada) }
                        )
                    }
                }
            }
        }

        LaunchedEffect(uiState.usuarioActual, entradaActual) {
            val enAcceso = entradaActual?.destination?.hierarchy?.any { it.route == Rutas.AUTH } == true

            val enPrincipal = entradaActual?.destination?.hierarchy?.any { it.route == Rutas.PRINCIPAL } == true

            if (uiState.usuarioActual != null && enAcceso) {
                navController.navigate(Rutas.PRINCIPAL) {
                    popUpTo(Rutas.AUTH) { inclusive = true }
                    launchSingleTop = true
                }
            } else if (uiState.usuarioActual == null && enPrincipal) {
                navController.navigate(Rutas.AUTH) {
                    popUpTo(Rutas.PRINCIPAL) { inclusive = true }
                    launchSingleTop = true
                }
            }
        }

        LaunchedEffect(entradaActual?.destination?.route) {
            viewModel.limpiarMensajesAuth()
        }

        if (uiState.mostrarFormulario || editar != null) {
            FormularioMascotaDialog(
                mascotaInicial = editar,
                onCancelar = { viewModel.cancelarFormulario() },
                onGuardar = { nombre, especie, raza, edad, peso, vacunado, fechaNacimiento, sexo, veterinario, clinica, direccion, descripcion ->
                    viewModel.guardarMascota(nombre, especie, raza, edad, peso, vacunado, fechaNacimiento, sexo, veterinario, clinica, direccion, descripcion)
                }
            )
        }

        if (eliminar != null) {
            ConfirmarEliminarMascotaDialog(
                mascota = eliminar,
                onCancelar = { viewModel.cancelarEliminar() },
                onConfirmar = { viewModel.confirmarEliminar()
                    navController.popBackStack()
                }
            )
        }
    }
}
