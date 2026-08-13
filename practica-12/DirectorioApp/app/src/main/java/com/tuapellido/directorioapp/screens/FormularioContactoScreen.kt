package com.tuapellido.directorioapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.text.KeyboardOptions

import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

import com.tuapellido.directorioapp.data.Contacto


@Composable
fun FormularioContactoScreen(

    contacto: Contacto?,

    onGuardar:
        (
        nombre: String,
        telefono: String,
        email: String
    ) -> Unit,

    onCancelar: () -> Unit
) {


    var nombre by rememberSaveable(
        contacto?.id
    ) {

        mutableStateOf(
            contacto?.nombre ?: ""
        )
    }


    var telefono by rememberSaveable(
        contacto?.id
    ) {

        mutableStateOf(
            contacto?.telefono ?: ""
        )
    }


    var email by rememberSaveable(
        contacto?.id
    ) {

        mutableStateOf(
            contacto?.email ?: ""
        )
    }


    val nombreValido =

        nombre
            .trim()
            .length >= 3


    val telefonoValido =

        telefono
            .trim()
            .length >= 7


    val emailValido =

        email.isBlank() ||
                (
                        email.contains("@") &&
                                email.contains(".")
                        )


    val formularioValido =

        nombreValido &&
                telefonoValido &&
                emailValido


    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement =
            Arrangement.spacedBy(
                16.dp
            )
    ) {


        Text(

            text =
                if (
                    contacto == null
                ) {

                    "Agregar contacto"

                } else {

                    "Editar contacto"
                },

            style =
                MaterialTheme
                    .typography
                    .headlineMedium,

            fontWeight =
                FontWeight.Bold
        )


        OutlinedTextField(

            value =
                nombre,

            onValueChange = {
                nombre = it
            },

            label = {
                Text("Nombre")
            },

            singleLine = true,

            isError =
                nombre.isNotEmpty() &&
                        !nombreValido,

            supportingText = {

                if (
                    nombre.isNotEmpty() &&
                    !nombreValido
                ) {

                    Text(
                        "Mínimo 3 caracteres"
                    )
                }
            },

            modifier =
                Modifier.fillMaxWidth()
        )


        OutlinedTextField(

            value =
                telefono,

            onValueChange = {
                telefono = it
            },

            label = {
                Text("Teléfono")
            },

            singleLine = true,

            keyboardOptions =
                KeyboardOptions(
                    keyboardType =
                        KeyboardType.Phone
                ),

            isError =
                telefono.isNotEmpty() &&
                        !telefonoValido,

            supportingText = {

                if (
                    telefono.isNotEmpty() &&
                    !telefonoValido
                ) {

                    Text(
                        "Teléfono inválido"
                    )
                }
            },

            modifier =
                Modifier.fillMaxWidth()
        )


        OutlinedTextField(

            value =
                email,

            onValueChange = {
                email = it
            },

            label = {
                Text("Email")
            },

            singleLine = true,

            keyboardOptions =
                KeyboardOptions(
                    keyboardType =
                        KeyboardType.Email
                ),

            isError =
                email.isNotEmpty() &&
                        !emailValido,

            supportingText = {

                if (
                    email.isNotEmpty() &&
                    !emailValido
                ) {

                    Text(
                        "Email inválido"
                    )
                }
            },

            modifier =
                Modifier.fillMaxWidth()
        )


        Button(

            onClick = {

                onGuardar(

                    nombre.trim(),

                    telefono.trim(),

                    email.trim()
                )
            },

            enabled =
                formularioValido,

            modifier =
                Modifier.fillMaxWidth()
        ) {

            Text(
                "Guardar"
            )
        }


        OutlinedButton(

            onClick =
                onCancelar,

            modifier =
                Modifier.fillMaxWidth()
        ) {

            Text(
                "Cancelar"
            )
        }
    }
}