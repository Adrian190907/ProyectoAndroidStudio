package com.example.proyectoandroidstudio.ui.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectoandroidstudio.R
import com.example.proyectoandroidstudio.ui.theme.*

@Composable
fun PantallaInicio(onMisMascotas: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(VerdeAmiko)
            .padding(24.dp)
    ) {
        Row(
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
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BlancoAmiko
            )
        }

        Spacer(Modifier.weight(1f))

        Text(
            text = "SU BIENESTAR, MÁS CERCA.",
            fontSize = 10.sp,
            color = VerdeSuaveAmiko
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Una vida mejor,\njuntos.",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = BlancoAmiko
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Conoce, cuida y acompaña a quien siempre está a tu lado.",
            fontSize = 14.sp,
            color = BlancoAmiko
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = onMisMascotas,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BlancoAmiko,
                contentColor = VerdeAmiko
            )
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )

            Spacer(Modifier.width(8.dp))

            Text(
                text = "Comenzar",
                fontWeight = FontWeight.Bold
            )
        }
    }
}