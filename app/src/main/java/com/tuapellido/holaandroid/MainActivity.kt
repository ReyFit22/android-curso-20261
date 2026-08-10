package com.tuapellido.holaandroid
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone

import androidx.compose.material3.*

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                TarjetaContacto(
                    nombre = "Reymi Martínez",
                    cargo = "Estudiante — Ingeniería de Software",
                    email = "tuemail@ejemplo.com",
                    telefono = "+1 (809) 000-0000",
                    github = "github.com/tuusuario"
                )
            }
        }
    }
}


@Composable
fun TarjetaContacto(
    nombre: String,
    cargo: String,
    email: String,
    telefono: String,
    github: String
) {

    // Estado para mostrar u ocultar la información adicional
    var mostrarInfo by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // =====================================================
        // TARJETA SUPERIOR
        // =====================================================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // =============================================
                // FOTO CIRCULAR CON INICIALES
                // =============================================

                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),

                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = obtenerIniciales(nombre),
                        color = Color.White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                }


                Spacer(
                    modifier = Modifier.height(16.dp)
                )


                // Nombre

                Text(
                    text = nombre,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )


                Spacer(
                    modifier = Modifier.height(4.dp)
                )


                // Cargo / carrera

                Text(
                    text = cargo,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        // =====================================================
        // TARJETA DE CONTACTO
        // =====================================================

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                FilaContacto(
                    icono = Icons.Default.Email,
                    etiqueta = "Email",
                    valor = email
                )

                FilaContacto(
                    icono = Icons.Default.Phone,
                    etiqueta = "Teléfono",
                    valor = telefono
                )

                FilaContacto(
                    icono = Icons.Default.Code,
                    etiqueta = "GitHub",
                    valor = github
                )
            }
        }


        Spacer(
            modifier = Modifier.height(24.dp)
        )


        // =====================================================
        // BOTÓN MOSTRAR / OCULTAR INFORMACIÓN
        // =====================================================

        Button(
            onClick = {
                mostrarInfo = !mostrarInfo
            }
        ) {

            Text(
                text = if (mostrarInfo) {
                    "Ocultar info"
                } else {
                    "Más información"
                }
            )
        }


        // =====================================================
        // INFORMACIÓN ADICIONAL
        // =====================================================

        if (mostrarInfo) {

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Carrera:",
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Ingeniería de Software"
                    )


                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )


                    Text(
                        text = "Universidad:",
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Universidad Dominico-Americano"
                    )


                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )


                    // TODO de la práctica completado

                    Text(
                        text = "Semestre:",
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Tu semestre actual"
                    )


                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )


                    Text(
                        text = "Año de ingreso:",
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Tu año de ingreso"
                    )
                }
            }
        }
    }
}


// =========================================================
// COMPONENTE REUTILIZABLE PARA DATOS DE CONTACTO
// =========================================================

@Composable
fun FilaContacto(
    icono: ImageVector,
    etiqueta: String,
    valor: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = icono,
            contentDescription = etiqueta,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )


        Spacer(
            modifier = Modifier.width(16.dp)
        )


        Column {

            Text(
                text = etiqueta,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = valor,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}


// =========================================================
// FUNCIÓN PARA OBTENER LAS INICIALES
// =========================================================

fun obtenerIniciales(nombre: String): String {

    return nombre
        .trim()
        .split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") {
            it.first().uppercase()
        }
}


// =========================================================
// PREVIEW
// =========================================================

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun PreviewTarjetaContacto() {

    MaterialTheme {

        TarjetaContacto(
            nombre = "Reymi Martínez",
            cargo = "Estudiante — Ingeniería de Software",
            email = "reymi@email.com",
            telefono = "+1 (809) 000-0000",
            github = "github.com/reymi"
        )
    }
}