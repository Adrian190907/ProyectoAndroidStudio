package com.example.proyectoandroidstudio

import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectoandroidstudio.ui.theme.BordeFotoAmiko
import com.example.proyectoandroidstudio.ui.theme.CoralAmiko
import com.example.proyectoandroidstudio.ui.theme.FondoAmiko
import com.example.proyectoandroidstudio.ui.theme.FondoFotoAmiko
import com.example.proyectoandroidstudio.ui.theme.TextoAmiko
import com.example.proyectoandroidstudio.ui.theme.TextoSecundarioAmiko
import com.example.proyectoandroidstudio.ui.theme.VerdeAmiko
import com.example.proyectoandroidstudio.ui.theme.VerdeSuaveAmiko
import com.example.proyectoandroidstudio.ui.theme.colores

@Composable
fun PantallaLogin(
    cargando: Boolean,
    error: String?,
    onEntrar: (String, String) -> Unit,
    onIrARegistro: () -> Unit,
    onIrARecuperar: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var clave by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().background(FondoAmiko).padding(24.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.amiko_icono),
                contentDescription = null,
                modifier = Modifier.size(32.dp),
            )

            Text(
                text = "amiko",
                color = VerdeAmiko,
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Spacer(Modifier.height(20.dp))

        Box(
            modifier = Modifier.fillMaxWidth().height(184.dp).clip(RoundedCornerShape(20.dp)).background(FondoFotoAmiko).border(1.dp, BordeFotoAmiko, RoundedCornerShape(20.dp))
        )

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Qué bueno verte.",
            color = TextoAmiko,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = "El cuidado de los tuyos empieza aquí.",
            color = TextoSecundarioAmiko,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(24.dp))

        Text("Correo electrónico", color = TextoAmiko, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            singleLine = true,
            enabled = !cargando,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                focusedBorderColor = VerdeAmiko,
                unfocusedBorderColor = Color(0xFFE1E2DD),
                unfocusedLeadingIconColor = TextoSecundarioAmiko
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text("Contraseña", color = TextoAmiko, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = clave,
            onValueChange = { clave = it },
            singleLine = true,
            enabled = !cargando,
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                focusedBorderColor = VerdeAmiko,
                unfocusedBorderColor = Color(0xFFE1E2DD),
                unfocusedLeadingIconColor = TextoSecundarioAmiko
            ),
            modifier = Modifier.fillMaxWidth()
        )

        if (error != null) {
            Spacer(Modifier.height(8.dp))
            Text(text = error, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(4.dp))

        TextButton(
            onClick = onIrARecuperar,
            enabled = !cargando,
            modifier = Modifier.align(Alignment.End),
        ) {
            Text("¿Olvidaste tu contraseña?", color = VerdeAmiko, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }

        Spacer(Modifier.height(4.dp))

        Button(
            onClick = { onEntrar(email, clave) },
            enabled = !cargando,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VerdeAmiko)
        ) {
            if (!cargando) {
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
            }
            Text("Iniciar sesión", fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            Text("¿Aún no tienes cuenta?", color = TextoSecundarioAmiko, fontSize = 13.sp)
            Spacer(Modifier.width(4.dp))

            TextButton(
                onClick = onIrARegistro,
                enabled = !cargando,
            ) {
                Text("Crear cuenta", color = VerdeAmiko, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }

    }
}

@Composable
fun PantallaRegistro(
    cargando: Boolean,
    error: String?,
    onRegistrar: (String, String, String) -> Unit,
    onVolver: () -> Unit,
    onIrARecuperar: () -> Unit = {}
) {
    var email by rememberSaveable { mutableStateOf("") }
    var clave by remember { mutableStateOf("") }
    var repetirClave by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().background(FondoAmiko).padding(24.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.amiko_icono),
                contentDescription = null,
                modifier = Modifier.size(32.dp)
            )

            Text(
                text = "amiko",
                color = VerdeAmiko,
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "Una familia más feliz.",
            color = TextoAmiko,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(6.dp))

        Text(
            "Crea tu cuenta y acompaña cada etapa de su vida.",
            color = TextoSecundarioAmiko,
            fontSize = 14.sp
            )

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(VerdeSuaveAmiko).padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.weight(1f).clip(RoundedCornerShape(10.dp)).background(Color.White).padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Crear cuenta", color = TextoAmiko, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }

            TextButton(
                onClick = onIrARecuperar,
                enabled = !cargando,
                modifier = Modifier.weight(1f)
            ) {
                Text("Recuperar acceso", color = TextoSecundarioAmiko, fontSize = 12.sp)
            }
        }

        Spacer(Modifier.height(24.dp))

        Text("Correo electrónico", color = TextoAmiko, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            singleLine = true,
            enabled = !cargando,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                focusedBorderColor = VerdeAmiko,
                unfocusedBorderColor = Color(0xFFE1E2DD),
                unfocusedLeadingIconColor = TextoSecundarioAmiko
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text("Contraseña", color = TextoAmiko, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = clave,
            onValueChange = { clave = it },
            singleLine = true,
            enabled = !cargando,
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                focusedBorderColor = VerdeAmiko,
                unfocusedBorderColor = Color(0xFFE1E2DD),
                unfocusedLeadingIconColor = TextoSecundarioAmiko
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text("Repetir contraseña", color = TextoAmiko, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = repetirClave,
            onValueChange = { repetirClave = it },
            singleLine = true,
            enabled = !cargando,
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                focusedBorderColor = VerdeAmiko,
                unfocusedBorderColor = Color(0xFFE1E2DD),
                unfocusedLeadingIconColor = TextoSecundarioAmiko
            ),
            modifier = Modifier.fillMaxWidth()
        )

        if (error != null) {
            Spacer(Modifier.height(8.dp))
            Text(text = error, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { onRegistrar(email, clave, repetirClave) },
            enabled = !cargando,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VerdeAmiko)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text("Crear cuenta", fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(8.dp))

        TextButton(
            onClick = onVolver,
            enabled = !cargando,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text("Volver al login", color = VerdeAmiko, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PantallaRecuperarClave(
    cargando: Boolean,
    error: String?,
    mensaje: String?,
    onEnviar: (String) -> Unit,
    onVolver: () -> Unit,
    onIrARegistro: () -> Unit = {}
) {
    var email by rememberSaveable { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize().background(FondoAmiko).padding(24.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.amiko_icono),
                contentDescription = null,
                modifier = Modifier.size(32.dp)
            )

            Text(
                text = "amiko",
                color = VerdeAmiko,
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "Volvamos a conectar.",
            color = TextoAmiko,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(6.dp))

        Text(
            "Te ayudamos a recuperar el acceso a tu cuenta.",
            color = TextoSecundarioAmiko,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(VerdeSuaveAmiko).padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = onIrARegistro,
                enabled = !cargando,
                modifier = Modifier.weight(1f)
            ) {
                Text("Crear cuenta", color = TextoSecundarioAmiko, fontSize = 12.sp)
            }

            Box(
                modifier = Modifier.weight(1f).clip(RoundedCornerShape(10.dp)).background(Color.White).padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Recuperar acceso", color = TextoAmiko, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(24.dp))

        Column(
            modifier = Modifier.fillMaxWidth().height(148.dp).clip(RoundedCornerShape(24.dp)).background(Color(0xFFF5E6DA)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(56.dp).clip(CircleShape).background(FondoAmiko),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Email, contentDescription = null, tint = CoralAmiko, modifier = Modifier.size(28.dp))
            }

            Spacer(Modifier.height(12.dp))

            Text("Estamos a un correo de distancia.", color = CoralAmiko, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }

        Spacer(Modifier.height(24.dp))

        Text("Correo electrónico", color = TextoAmiko, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            singleLine = true,
            enabled = !cargando,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                focusedBorderColor = VerdeAmiko,
                unfocusedBorderColor = Color(0xFFE1E2DD),
                unfocusedLeadingIconColor = TextoSecundarioAmiko
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Enviaremos un enlace para que puedas elegir una nueva contraseña de forma segura.",
            color = TextoSecundarioAmiko,
            fontSize = 14.sp
        )

        if (error != null) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error
            )
        }
        if (mensaje != null) {
            Spacer(Modifier.height(8.dp))
            Text(text = mensaje, color = VerdeAmiko)
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { onEnviar(email) },
            enabled = !cargando,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VerdeAmiko)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))

            Spacer(Modifier.width(8.dp))

            Text("Enviar enlace", fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(8.dp))

        TextButton(
            onClick = onVolver,
            enabled = !cargando,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text("Volver al login", color = VerdeAmiko, fontWeight = FontWeight.Bold)
        }
    }
}
