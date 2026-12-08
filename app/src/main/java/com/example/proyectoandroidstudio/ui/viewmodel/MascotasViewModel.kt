package com.example.proyectoandroidstudio.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.proyectoandroidstudio.repository.AuthRepository
import com.example.proyectoandroidstudio.repository.Mascotas
import com.example.proyectoandroidstudio.repository.MascotasRepository
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import java.util.UUID

class MascotasViewModel : ViewModel() {
    var uiState by mutableStateOf(MascotasUiState())
        private set

    init {
        uiState = uiState.copy(
            mascotas = MascotasRepository.getMascotas(),
            usuarioActual = AuthRepository.obtenerUsuarioActual()
        )
    }

    fun aniadirMascota() { uiState = uiState.copy(mostrarFormulario = true) }

    fun editarMascota(mascota: Mascotas) { uiState = uiState.copy(mascotaParaEditar = mascota) }

    fun cancelarFormulario() { uiState = uiState.copy(mostrarFormulario = false, mascotaParaEditar = null) }

    fun guardarMascota(
        nombre: String,
        especie: String,
        raza: String,
        edad: Int,
        peso: Double?,
        vacunado: Boolean,
        fechaNacimiento: String,
        sexo: String,
        veterinario: String,
        clinica: String,
        direccion: String,
        descripcion: String
    ) {
        val editar = uiState.mascotaParaEditar
        val mascota = Mascotas(
            id = editar?.id ?: UUID.randomUUID().toString(),
            nombre = nombre,
            especie = especie,
            raza = raza,
            edad = edad,
            peso = peso,
            vacunado = vacunado,
            fechaNacimiento = fechaNacimiento.ifBlank { "Sin registrar" },
            sexo = sexo.ifBlank { "Sin registrar" },
            veterinario = veterinario.ifBlank { "Sin registrar" },
            clinica = clinica.ifBlank { "Sin registrar" },
            direccion = direccion.ifBlank { "Sin registrar" },
            descripcion = descripcion.ifBlank { "Sin descripción" }
        )

        if (editar == null)
            MascotasRepository.addMascota(mascota)
        else
            MascotasRepository.updateMascota(mascota)


        uiState = uiState.copy(
            mascotas = MascotasRepository.getMascotas(),
            mostrarFormulario = false,
            mascotaParaEditar = null
        )
    }

    fun eliminarMascota(mascota: Mascotas) { uiState = uiState.copy(mascotaParaEliminar = mascota) }

    fun cancelarEliminar() { uiState = uiState.copy(mascotaParaEliminar = null) }

    fun confirmarEliminar() {
        val mascota = uiState.mascotaParaEliminar ?: return
        MascotasRepository.deleteMascota(mascota.id)
        uiState = uiState.copy(mascotas = MascotasRepository.getMascotas(), mascotaParaEliminar = null)
    }

    fun iniciarSesion(email: String, clave: String) {
        if (uiState.cargando) return

        if (email.isBlank() || clave.isBlank()) {
            uiState = uiState.copy(errorAuth = "Completa el correo y la contraseña.", mensajeAuth = null)
            return
        }

        uiState = uiState.copy(cargando = true, errorAuth = null, mensajeAuth = null)

        AuthRepository.iniciarSesion(email.trim(), clave).addOnCompleteListener {
            inicio ->
                if (inicio.isSuccessful)
                    uiState = uiState.copy(usuarioActual = AuthRepository.obtenerUsuarioActual(), cargando = false, errorAuth = null)
                else
                    uiState = uiState.copy(cargando = false, errorAuth = "No se ha podido iniciar sesión. Comprueba los datos y la conexión.")

            }
    }

    fun registrar(email: String, clave: String, repetirClave: String) {
        if (uiState.cargando) return

        val correo = email.trim()

        val error = when {
            correo.isBlank() || clave.isBlank() || repetirClave.isBlank() -> "Completa todos los campos"

            !correo.contains("@") -> "Introduce un correo válido"

            clave.length < 6 -> "La contraseña debe tener al menos 6 caracteres"

            clave != repetirClave -> "Las contraseñas no coinciden"

            else -> null
        }

        if (error != null) {
            uiState = uiState.copy(errorAuth = error, mensajeAuth = null)
            return
        }

        uiState = uiState.copy(cargando = true, errorAuth = null, mensajeAuth = null
        )

        AuthRepository.registrar(correo, clave).addOnCompleteListener {
            registro ->
                if (registro.isSuccessful)
                    uiState = uiState.copy(usuarioActual = AuthRepository.obtenerUsuarioActual(), cargando = false)
                else
                    uiState = uiState.copy(
                        cargando = false,
                        errorAuth =
                            if (registro.exception is FirebaseAuthUserCollisionException)
                                "Ese correo ya está registrado. Inicia sesión o recupera tu contraseña."
                            else
                                "No se ha podido crear la cuenta. Comprueba los datos y la conexión."
                    )
            }
    }

    fun recuperarClave(email: String) {
        if (uiState.cargando) return

        val correo = email.trim()

        if (correo.isBlank() || !correo.contains("@")) {
            uiState = uiState.copy(errorAuth = "Introduce un correo válido.", mensajeAuth = null)
            return
        }

        uiState = uiState.copy(cargando = true, errorAuth = null, mensajeAuth = null)

        AuthRepository.recuperarClave(correo).addOnCompleteListener {
            resultado ->
                if (resultado.isSuccessful)
                    uiState = uiState.copy(cargando = false, mensajeAuth = "Recibiras un enlace para cambiar la contraseña")
                else
                    uiState = uiState.copy(cargando = false, errorAuth = "No se ha podido enviar la solicitud")
            }
    }

    fun cerrarSesion() {
        if (uiState.cargando) return

        AuthRepository.cerrarSesion()

        uiState = uiState.copy(
            usuarioActual = null,
            errorAuth = null,
            mensajeAuth = null,
            mostrarFormulario = false,
            mascotaParaEditar = null,
            mascotaParaEliminar = null
        )
    }

    fun limpiarMensajesAuth() {
        uiState = uiState.copy(errorAuth = null, mensajeAuth = null)
    }
}
