package com.example.proyectoandroidstudio.repository

import com.google.firebase.auth.FirebaseAuth

object AuthRepository {
    private val auth = FirebaseAuth.getInstance()

    fun registrar(email: String, clave: String) = auth.createUserWithEmailAndPassword(email, clave)

    fun iniciarSesion(email: String, clave: String) = auth.signInWithEmailAndPassword(email, clave)

    fun recuperarClave(email: String) = auth.sendPasswordResetEmail(email)

    fun obtenerUsuarioActual() = auth.currentUser

    fun cerrarSesion() = auth.signOut()
}