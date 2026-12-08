package com.example.proyectoandroidstudio.ui.navegacion

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.proyectoandroidstudio.ui.componentes.BarraInferior
import com.example.proyectoandroidstudio.ui.componentes.BarraSuperior
import com.example.proyectoandroidstudio.ui.componentes.ConfirmarEliminarMascotaDialog
import com.example.proyectoandroidstudio.ui.componentes.ContenidoMenuLateral
import com.example.proyectoandroidstudio.ui.pantallas.DetalleMascota
import com.example.proyectoandroidstudio.ui.componentes.FormularioMascotaDialog
import com.example.proyectoandroidstudio.ui.viewmodel.MascotasViewModel
import com.example.proyectoandroidstudio.ui.pantallas.PantallaInicio
import com.example.proyectoandroidstudio.ui.pantallas.PantallaLogin
import com.example.proyectoandroidstudio.ui.pantallas.PantallaMisMascotas
import com.example.proyectoandroidstudio.ui.pantallas.PantallaRecuperarClave
import com.example.proyectoandroidstudio.ui.pantallas.PantallaRegistro
import com.example.proyectoandroidstudio.ui.theme.FondoTarjetaAmiko
import com.example.proyectoandroidstudio.ui.theme.VerdeAmiko
import com.example.proyectoandroidstudio.ui.theme.colores
import com.example.proyectoandroidstudio.ui.theme.coloresOscuros
import kotlinx.coroutines.launch

@Composable
fun App(viewModel: MascotasViewModel = viewModel()) {
    val navController = rememberNavController()

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val scope = rememberCoroutineScope()

    val uiState = viewModel.uiState

    val editar = uiState.mascotaParaEditar

    val eliminar = uiState.mascotaParaEliminar

    val destinoInicial = remember {

        if (uiState.usuarioActual != null) {
            Rutas.PRINCIPAL
        } else {
            Rutas.AUTH
        }
    }

    val entradaActual = navController.currentBackStackEntryAsState().value

    val destino = entradaActual?.destination

    val enAcceso = destino?.hierarchy?.any { it.route == Rutas.AUTH } == true

    val enPrincipal = destino?.hierarchy?.any { it.route == Rutas.PRINCIPAL } == true

    val esNivelSuperior = destino.esNivelSuperior()

    val esDetalle = destino?.route == Rutas.DETALLE

    val idMascotaActual = entradaActual?.arguments?.getString("idMascota")

    val seleccionada = uiState.mascotas.find { it.id == idMascotaActual }

    val esInicio = destino?.route == Rutas.INICIO

    val titulo = when (destino?.route) {
        Rutas.INICIO -> "Inicio"
        Rutas.MIS_MASCOTAS -> "Mis mascotas"
        Rutas.DETALLE -> "Mi mascota"
        else -> "Amiko"
    }

    fun cerrarSesion() {
        scope.launch {
            drawerState.close()
            viewModel.cerrarSesion()
        }
    }

    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) {
            coloresOscuros
        } else {
            colores
        }
    ) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = enPrincipal && esNivelSuperior && !esInicio,

            drawerContent = {
                ContenidoMenuLateral(
                    email = uiState.usuarioActual?.email ?: "",
                    destino = destino,

                    onSeccionClick = { seccion ->
                        scope.launch {
                            drawerState.close()
                            navController.irASeccion(seccion.ruta)
                        }
                    },

                    onCerrarSesion = { cerrarSesion() }
                )
            }
        ) {
            Scaffold(
                containerColor = if (esInicio) {
                    VerdeAmiko
                } else {
                    MaterialTheme.colorScheme.background
                },

                topBar = {
                    if (enPrincipal && !esInicio) {
                        BarraSuperior(
                            titulo = titulo,
                            esNivelSuperior = esNivelSuperior,
                            esDetalle = esDetalle,

                            onAbrirMenu = {
                                scope.launch {
                                    drawerState.open()
                                }
                            },

                            onVolver = {
                                navController.navigateUp()
                            },

                            onInicio = {
                                navController.irASeccion(Rutas.INICIO)
                            },

                            onMisMascotas = {
                                navController.irASeccion(Rutas.MIS_MASCOTAS)
                            },

                            onEditar = {
                                if (seleccionada != null) {
                                    viewModel.editarMascota(seleccionada)
                                }
                            },

                            onEliminar = {
                                if (seleccionada != null) {
                                    viewModel.eliminarMascota(seleccionada)
                                }
                            },

                            onCerrarSesion = { cerrarSesion() }
                        )
                    }
                },

                bottomBar = {
                    if (enPrincipal && esNivelSuperior && !esInicio) {
                        BarraInferior(
                            destino = destino,
                            onSeccionClick = { seccion ->
                                navController.irASeccion(seccion.ruta)
                            }
                        )
                    }
                },

                floatingActionButton = {
                    if (enPrincipal && destino?.route == Rutas.MIS_MASCOTAS) {
                        FloatingActionButton(
                            onClick = { viewModel.aniadirMascota() },
                            containerColor = VerdeAmiko,
                            contentColor = FondoTarjetaAmiko
                        ) {
                            Icon(
                                Icons.Default.Add,
                                contentDescription = "Añadir mascota"
                            )
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = destinoInicial,
                    modifier = Modifier.padding(innerPadding)
                ) {
                    navigation(
                        route = Rutas.AUTH,
                        startDestination = Rutas.LOGIN
                    ) {
                        composable(Rutas.LOGIN) {
                            PantallaLogin(
                                cargando = uiState.cargando,
                                error = uiState.errorAuth,

                                onEntrar = { email, clave ->
                                    viewModel.iniciarSesion(email, clave)
                                },

                                onIrARegistro = {
                                    navController.navigate(Rutas.REGISTRO)
                                },

                                onIrARecuperar = {
                                    navController.navigate(Rutas.RECUPERAR_CLAVE)
                                }
                            )
                        }

                        composable(Rutas.REGISTRO) {
                            PantallaRegistro(
                                cargando = uiState.cargando,
                                error = uiState.errorAuth,

                                onRegistrar = { email, clave, repetirClave ->
                                    viewModel.registrar(
                                        email,
                                        clave,
                                        repetirClave
                                    )
                                },

                                onVolver = {
                                    navController.popBackStack()
                                },

                                onIrARecuperar = {
                                    navController.navigate(Rutas.RECUPERAR_CLAVE) {
                                        popUpTo(Rutas.REGISTRO) {
                                            inclusive = true
                                        }
                                    }
                                }
                            )
                        }

                        composable(Rutas.RECUPERAR_CLAVE) {
                            PantallaRecuperarClave(
                                cargando = uiState.cargando,
                                error = uiState.errorAuth,
                                mensaje = uiState.mensajeAuth,

                                onEnviar = { email ->
                                    viewModel.recuperarClave(email)
                                },

                                onVolver = {
                                    navController.popBackStack()
                                },

                                onIrARegistro = {
                                    navController.navigate(Rutas.REGISTRO) {
                                        popUpTo(Rutas.RECUPERAR_CLAVE) {
                                            inclusive = true
                                        }
                                    }
                                }
                            )
                        }
                    }

                    navigation(
                        route = Rutas.PRINCIPAL,
                        startDestination = Rutas.INICIO
                    ) {
                        composable(Rutas.INICIO) {
                            PantallaInicio(
                                onMisMascotas = { navController.irASeccion(Rutas.MIS_MASCOTAS) }
                            )
                        }

                        composable(Rutas.MIS_MASCOTAS) {
                            PantallaMisMascotas(
                                mascotas = uiState.mascotas,

                                onMascota = { mascota ->
                                    navController.navigate(
                                        Rutas.detalle(mascota.id)
                                    )
                                }
                            )
                        }

                        composable(
                            route = Rutas.DETALLE,
                            arguments = listOf(
                                navArgument("idMascota") {
                                    type = NavType.StringType
                                }
                            )
                        ) { backStackEntry ->
                            val idMascota =
                                backStackEntry.arguments
                                    ?.getString("idMascota") ?: ""

                            DetalleMascota(
                                mascotas = uiState.mascotas,
                                idMascota = idMascota,
                                onVolver = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }

            BackHandler(
                enabled = enPrincipal && drawerState.isOpen
            ) {
                scope.launch {
                    drawerState.close()
                }
            }
        }

        LaunchedEffect(uiState.usuarioActual, entradaActual) {
            if (uiState.usuarioActual != null && enAcceso) {
                navController.navigate(Rutas.PRINCIPAL) {
                    popUpTo(Rutas.AUTH) {
                        inclusive = true
                    }

                    launchSingleTop = true
                }
            } else if (uiState.usuarioActual == null && enPrincipal) {
                navController.navigate(Rutas.AUTH) {
                    popUpTo(Rutas.PRINCIPAL) {
                        inclusive = true
                    }

                    launchSingleTop = true
                }
            }
        }

        LaunchedEffect(destino?.route) {
            viewModel.limpiarMensajesAuth()
        }

        if (enPrincipal && (uiState.mostrarFormulario || editar != null)) {
            FormularioMascotaDialog(
                mascotaInicial = editar,

                onCancelar = {
                    viewModel.cancelarFormulario()
                },

                onGuardar = { nombre, especie, raza, edad, peso, vacunado, fechaNacimiento, sexo, veterinario, clinica, direccion, descripcion ->
                    viewModel.guardarMascota(
                        nombre,
                        especie,
                        raza,
                        edad,
                        peso,
                        vacunado,
                        fechaNacimiento,
                        sexo,
                        veterinario,
                        clinica,
                        direccion,
                        descripcion
                    )
                }
            )
        }

        if (enPrincipal && eliminar != null) {
            ConfirmarEliminarMascotaDialog(
                mascota = eliminar,

                onCancelar = {
                    viewModel.cancelarEliminar()
                },

                onConfirmar = {
                    viewModel.confirmarEliminar()
                    navController.popBackStack()
                }
            )
        }
    }
}
