package com.tuapellido.directorioapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person

import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.tuapellido.directorioapp.data.Contacto


@Composable
fun DetalleContactoScreen(

    contacto: Contacto?,

    onEditar: () -> Unit,

    onVolver: () -> Unit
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


        if (
            contacto == null
        ) {


            Text(
                "Contacto no encontrado"
            )


            Spacer(
                Modifier.height(24.dp)
            )


            OutlinedButton(

                onClick =
                    onVolver
            ) {

                Text(
                    "Regresar"
                )
            }


            return@Column
        }


        Icon(

            imageVector =
                Icons.Default.Person,

            contentDescription =
                "Contacto",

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
                contacto.nombre,

            style =
                MaterialTheme
                    .typography
                    .headlineMedium,

            fontWeight =
                FontWeight.Bold
        )


        Spacer(
            Modifier.height(24.dp)
        )


        Text(
            "Teléfono"
        )


        Text(

            text =
                contacto.telefono,

            fontWeight =
                FontWeight.Bold
        )


        Spacer(
            Modifier.height(16.dp)
        )


        Text(
            "Email"
        )


        Text(

            text =
                if (
                    contacto.email
                        .isBlank()
                ) {

                    "Sin email"

                } else {

                    contacto.email
                },

            fontWeight =
                FontWeight.Bold
        )


        Spacer(
            Modifier.height(32.dp)
        )


        Button(

            onClick =
                onEditar
        ) {


            Icon(

                imageVector =
                    Icons.Default.Edit,

                contentDescription =
                    null
            )


            Text(
                " Editar"
            )
        }


        Spacer(
            Modifier.height(12.dp)
        )


        OutlinedButton(

            onClick =
                onVolver
        ) {

            Text(
                "Regresar"
            )
        }
    }
}