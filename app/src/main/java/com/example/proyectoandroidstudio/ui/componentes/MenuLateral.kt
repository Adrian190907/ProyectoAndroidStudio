package com.example.proyectoandroidstudio.ui.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination
import com.example.proyectoandroidstudio.R
import com.example.proyectoandroidstudio.ui.navegacion.Seccion
import com.example.proyectoandroidstudio.ui.navegacion.esSeccion
import com.example.proyectoandroidstudio.ui.navegacion.seccionesMenu
import com.example.proyectoandroidstudio.ui.theme.*

@Composable
fun ContenidoMenuLateral(
    email: String,
    destino: NavDestination?,
    onSeccionClick: (Seccion) -> Unit,
    onCerrarSesion: () -> Unit
) {
    ModalDrawerSheet(
        drawerContainerColor = FondoAmiko
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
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

            Spacer(Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(FondoFotoAmiko),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = email.take(1).uppercase(),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = VerdeAmiko
                )
            }

            Text(
                text = email,
                fontSize = 13.sp,
                color = TextoSecundarioAmiko
            )

            HorizontalDivider()

            seccionesMenu.forEach { seccion ->
                NavigationDrawerItem(
                    label = {
                        Text(
                            text = seccion.titulo,
                            fontWeight = FontWeight.Bold
                        )
                    },

                    icon = {
                        Icon(
                            painter = painterResource(seccion.icono),
                            contentDescription = null,
                            tint = VerdeAmiko
                        )
                    },

                    selected = destino.esSeccion(seccion),
                    onClick = { onSeccionClick(seccion) },
                    shape = RoundedCornerShape(12.dp)
                )
            }

            NavigationDrawerItem(
                label = {
                    Text(
                        text = "Cerrar sesión",
                        color = CoralAmiko
                    )
                },

                icon = {
                    Icon(
                        Icons.AutoMirrored.Filled.ExitToApp,
                        contentDescription = null,
                        tint = CoralAmiko
                    )
                },

                selected = false,
                onClick = onCerrarSesion,
                shape = RoundedCornerShape(12.dp)
            )
        }
    }
}