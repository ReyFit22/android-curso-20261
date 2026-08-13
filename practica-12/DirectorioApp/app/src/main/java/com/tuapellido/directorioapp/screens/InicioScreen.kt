package com.tuapellido.directorioapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Contacts

import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun InicioScreen(

    totalContactos: Int,

    onVerContactos: () -> Unit,

    onAgregarContacto: () -> Unit
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally,

        verticalArrangement =
            Arrangement.Center
    ) {


        Icon(

            imageVector =
                Icons.Default.Contacts,

            contentDescription =
                "Directorio",

            tint =
                MaterialTheme
                    .colorScheme
                    .primary
        )


        Spacer(
            Modifier.height(16.dp)
        )


        Text(

            text =
                "Directorio Móvil",

            fontSize =
                28.sp,

            fontWeight =
                FontWeight.Bold,

            color =
                MaterialTheme
                    .colorScheme
                    .primary
        )


        Spacer(
            Modifier.height(8.dp)
        )


        Text(

            text =
                "Gestiona tus contactos de forma sencilla"
        )


        Spacer(
            Modifier.height(24.dp)
        )


        Text(

            text =
                "Contactos registrados: $totalContactos",

            fontWeight =
                FontWeight.Medium
        )


        Spacer(
            Modifier.height(32.dp)
        )


        Button(

            onClick =
                onVerContactos
        ) {

            Text(
                "Ver contactos"
            )
        }


        Spacer(
            Modifier.height(12.dp)
        )


        FilledTonalButton(

            onClick =
                onAgregarContacto
        ) {

            Text(
                "Agregar contacto"
            )
        }
    }
}