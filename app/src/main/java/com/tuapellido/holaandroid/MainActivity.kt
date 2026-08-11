package com.tuapellido.holaandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.text.KeyboardOptions

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {

                    PantallaPractica11()
                }
            }
        }
    }
}


// ============================================================
// PANTALLA PRINCIPAL
// ============================================================

@Composable
fun PantallaPractica11() {

    var mostrarFormulario by rememberSaveable {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Button(
                onClick = {
                    mostrarFormulario = false
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Contador")
            }

            Button(
                onClick = {
                    mostrarFormulario = true
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Formulario")
            }
        }


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        if (mostrarFormulario) {

            FormularioRegistro()

        } else {

            ContadorApp()
        }
    }
}


// ============================================================
// EJERCICIO 1
// CONTADOR CON ESTADO
// ============================================================

@Composable
fun ContadorApp() {

    /*
     * rememberSaveable mantiene el valor incluso
     * cuando se rota el dispositivo.
     */
    var contador by rememberSaveable {
        mutableStateOf(0)
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center
    ) {


        // ----------------------------------------------------
        // CONTADOR
        // ----------------------------------------------------

        Text(
            text = "$contador",

            style = MaterialTheme.typography.displayLarge,

            color = when {

                contador > 0 ->
                    MaterialTheme.colorScheme.primary

                contador < 0 ->
                    MaterialTheme.colorScheme.error

                else ->
                    MaterialTheme.colorScheme.onBackground
            }
        )


        Spacer(
            modifier = Modifier.height(32.dp)
        )


        // ----------------------------------------------------
        // BOTONES PRINCIPALES
        // ----------------------------------------------------

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {


            FilledTonalButton(
                onClick = {
                    contador--
                }
            ) {

                Text("-")
            }


            Button(
                onClick = {
                    contador = 0
                }
            ) {

                Text("Reiniciar")
            }


            FilledTonalButton(
                onClick = {
                    contador++
                }
            ) {

                Text("+")
            }
        }


        Spacer(
            modifier = Modifier.height(24.dp)
        )


        // ====================================================
        // TODO 1 COMPLETADO
        // MENSAJE SEGÚN EL VALOR
        // ====================================================

        Text(
            text = when {

                contador < 0 ->
                    "En números rojos"

                contador == 0 ->
                    "En cero"

                else ->
                    "En positivo"
            },

            fontSize = 18.sp,

            fontWeight = FontWeight.Bold,

            color = when {

                contador < 0 ->
                    MaterialTheme.colorScheme.error

                contador > 0 ->
                    MaterialTheme.colorScheme.primary

                else ->
                    MaterialTheme.colorScheme.onBackground
            }
        )


        Spacer(
            modifier = Modifier.height(24.dp)
        )


        // ====================================================
        // TODO 2 COMPLETADO
        // BOTÓN DUPLICAR
        // ====================================================

        Button(
            onClick = {
                contador *= 2
            }
        ) {

            Text(
                text = "Duplicar"
            )
        }
    }
}


// ============================================================
// EJERCICIO 2
// STATE HOISTING
// ============================================================

@Composable
fun CampoNombre(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    OutlinedTextField(
        value = value,

        onValueChange = onValueChange,

        label = {
            Text("Nombre completo")
        },

        singleLine = true,

        modifier = modifier.fillMaxWidth()
    )
}


// ============================================================
// FORMULARIO DE REGISTRO
// ============================================================

@Composable
fun FormularioRegistro() {

    /*
     * El estado vive aquí en el padre.
     * CampoNombre NO tiene estado propio.
     */

    var nombre by rememberSaveable {
        mutableStateOf("")
    }

    var email by rememberSaveable {
        mutableStateOf("")
    }

    var aceptado by rememberSaveable {
        mutableStateOf(false)
    }

    var mostrarDialogo by rememberSaveable {
        mutableStateOf(false)
    }


    // --------------------------------------------------------
    // VALIDACIONES REACTIVAS
    // --------------------------------------------------------

    val nombreValido =
        nombre.trim().length >= 3


    val emailValido =
        email.contains("@") &&
                email.contains(".")


    val puedeEnviar =
        nombreValido &&
                emailValido &&
                aceptado


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {


        Text(
            text = "Registro de Usuario",

            style =
                MaterialTheme.typography.headlineSmall,

            fontWeight = FontWeight.Bold
        )


        // ====================================================
        // CAMPO NOMBRE CON STATE HOISTING
        // ====================================================

        CampoNombre(
            value = nombre,

            onValueChange = {
                nombre = it
            }
        )


        // ====================================================
        // TODO EJERCICIO 2
        // CAMPO EMAIL
        // ====================================================

        OutlinedTextField(
            value = email,

            onValueChange = {
                email = it
            },

            label = {
                Text("Correo electrónico")
            },

            singleLine = true,

            keyboardOptions =
                KeyboardOptions(
                    keyboardType =
                        KeyboardType.Email
                ),

            isError =
                !emailValido &&
                        email.isNotEmpty(),

            supportingText = {

                if (
                    !emailValido &&
                    email.isNotEmpty()
                ) {

                    Text(
                        text = "Email inválido",
                        color =
                            MaterialTheme
                                .colorScheme
                                .error
                    )
                }
            },

            modifier =
                Modifier.fillMaxWidth()
        )


        // ====================================================
        // CHECKBOX
        // ====================================================

        Row(
            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Checkbox(
                checked = aceptado,

                onCheckedChange = {
                    aceptado = it
                }
            )


            Text(
                text =
                    "Acepto los términos y condiciones"
            )
        }


        // ====================================================
        // BOTÓN REGISTRARSE
        // ====================================================

        Button(
            onClick = {

                mostrarDialogo = true
            },

            enabled = puedeEnviar,

            modifier =
                Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Registrarse"
            )
        }


        // ====================================================
        // VALIDACIÓN DEL NOMBRE EN TIEMPO REAL
        // ====================================================

        if (nombre.isNotEmpty()) {

            Text(
                text =
                    if (nombreValido)
                        "✓ Nombre válido"
                    else
                        "✗ Mínimo 3 caracteres",

                color =
                    if (nombreValido)

                        MaterialTheme
                            .colorScheme
                            .primary

                    else

                        MaterialTheme
                            .colorScheme
                            .error,

                fontSize = 12.sp
            )
        }


        // ====================================================
        // INDICADOR EMAIL
        // ====================================================

        if (email.isNotEmpty()) {

            Text(
                text =
                    if (emailValido)
                        "✓ Email válido"
                    else
                        "✗ Email inválido",

                color =
                    if (emailValido)

                        MaterialTheme
                            .colorScheme
                            .primary

                    else

                        MaterialTheme
                            .colorScheme
                            .error,

                fontSize = 12.sp
            )
        }
    }


    // ========================================================
    // TODO CONFIRMACIÓN
    // DIALOG
    // ========================================================

    if (mostrarDialogo) {

        AlertDialog(

            onDismissRequest = {
                mostrarDialogo = false
            },

            title = {

                Text(
                    text = "Registro exitoso"
                )
            },

            text = {

                Text(
                    text =
                        "El usuario $nombre ha sido registrado correctamente."
                )
            },

            confirmButton = {

                TextButton(
                    onClick = {
                        mostrarDialogo = false
                    }
                ) {

                    Text(
                        text = "Aceptar"
                    )
                }
            }
        )
    }
}


// ============================================================
// PREVIEW
// ============================================================

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun PreviewPractica11() {

    MaterialTheme {

        PantallaPractica11()
    }
}