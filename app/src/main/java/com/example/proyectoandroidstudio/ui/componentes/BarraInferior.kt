package com.example.proyectoandroidstudio.ui.componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination
import com.example.proyectoandroidstudio.ui.navegacion.Seccion
import com.example.proyectoandroidstudio.ui.navegacion.esSeccion
import com.example.proyectoandroidstudio.ui.navegacion.seccionesMenu
import com.example.proyectoandroidstudio.ui.theme.*

@Composable
fun BarraInferior(
    destino: NavDestination?,
    onSeccionClick: (Seccion) -> Unit
) {
    NavigationBar(
        containerColor = FondoAmiko
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            seccionesMenu.forEach { seccion ->
                val seleccionada = destino.esSeccion(seccion)

                Button(
                    onClick = { onSeccionClick(seccion) },

                    modifier = Modifier.weight(1f).height(48.dp),

                    shape = RoundedCornerShape(12.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (seleccionada) {
                            VerdeAmiko
                        } else {
                            FondoAmiko
                        },

                        contentColor = if (seleccionada) {
                            BlancoAmiko
                        } else {
                            TextoSecundarioAmiko
                        }
                    )
                ) {
                    Icon(
                        painter = painterResource(seccion.icono),
                        contentDescription = null,
                    )

                    Spacer(Modifier.width(8.dp))

                    Text(
                        text = seccion.titulo,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}