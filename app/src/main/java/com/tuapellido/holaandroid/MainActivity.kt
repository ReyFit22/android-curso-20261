package com.tuapellido.holaandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Pending

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text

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


// ============================================================
// MAIN ACTIVITY
// ============================================================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    PantallaDashboard()
                }
            }
        }
    }
}


// ============================================================
// MODELO DE DATOS
// ============================================================

data class Afirmacion(
    val id: Int,
    val texto: String,
    val categoria: String
)


// ============================================================
// LISTA DE AFIRMACIONES
// ============================================================

val afirmaciones = listOf(

    Afirmacion(
        1,
        "El código limpio no se escribe, se refactoriza.",
        "Código"
    ),

    Afirmacion(
        2,
        "Un bug encontrado es un bug que ya no puede fallar en producción.",
        "Debug"
    ),

    Afirmacion(
        3,
        "Git commit temprano, git commit seguido.",
        "Versionamiento"
    ),

    Afirmacion(
        4,
        "La documentación es una carta para tu yo futuro.",
        "Buenas prácticas"
    ),

    Afirmacion(
        5,
        "Divide el problema y conquista.",
        "Algoritmos"
    ),

    Afirmacion(
        6,
        "null es un valor, no un error: manéjalo.",
        "Kotlin"
    ),

    Afirmacion(
        7,
        "El emulador es tu laboratorio: experimenta sin miedo.",
        "Android"
    ),

    Afirmacion(
        8,
        "Cada práctica te acerca a tu primer app en producción.",
        "Motivación"
    ),

    // ========================================================
    // 4 AFIRMACIONES PROPIAS
    // ========================================================

    Afirmacion(
        9,
        "Cada error de compilación es una oportunidad para aprender.",
        "Aprendizaje"
    ),

    Afirmacion(
        10,
        "Un buen programador primero entiende el problema y luego escribe código.",
        "Buenas prácticas"
    ),

    Afirmacion(
        11,
        "La práctica constante convierte conceptos difíciles en habilidades.",
        "Motivación"
    ),

    Afirmacion(
        12,
        "Un proyecto organizado facilita su mantenimiento y crecimiento.",
        "Código"
    )
)


// ============================================================
// PANTALLA DASHBOARD
// ============================================================

@Composable
fun PantallaDashboard() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // ====================================================
        // ENCABEZADO
        // ====================================================

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.15f)
                .background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(12.dp)
                ),

            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "Mi Dashboard",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        // ====================================================
        // FILA DE ESTADÍSTICAS
        // ====================================================

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.20f),

            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TarjetaStat(
                titulo = "Tareas",
                valor = "12",
                icono = Icons.Default.List,
                modifier = Modifier.weight(1f)
            )

            TarjetaStat(
                titulo = "Completadas",
                valor = "8",
                icono = Icons.Default.Check,
                modifier = Modifier.weight(1f)
            )

            TarjetaStat(
                titulo = "Pendientes",
                valor = "4",
                icono = Icons.Default.Pending,
                modifier = Modifier.weight(1f)
            )
        }


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        // ====================================================
        // TÍTULO DE ACTIVIDAD
        // ====================================================

        Text(
            text = "Actividad reciente",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )


        // ====================================================
        // LISTA DE AFIRMACIONES
        // ====================================================

        ListaAfirmaciones(
            modifier = Modifier.weight(0.65f)
        )
    }
}


// ============================================================
// TARJETA DE ESTADÍSTICA
// ============================================================

@Composable
fun TarjetaStat(
    titulo: String,
    valor: String,
    icono: ImageVector,
    modifier: Modifier
) {

    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Icon(
                imageVector = icono,
                contentDescription = titulo,
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = valor,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = titulo,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


// ============================================================
// LISTA DE AFIRMACIONES
// ============================================================

@Composable
fun ListaAfirmaciones(
    modifier: Modifier = Modifier
) {

    var categoriaSeleccionada by remember {
        mutableStateOf("Todas")
    }


    // --------------------------------------------------------
    // OBTENER CATEGORÍAS
    // --------------------------------------------------------

    val categorias = listOf("Todas") +
            afirmaciones
                .map { it.categoria }
                .distinct()


    // --------------------------------------------------------
    // FILTRAR AFIRMACIONES
    // --------------------------------------------------------

    val afirmacionesFiltradas =
        if (categoriaSeleccionada == "Todas") {

            afirmaciones

        } else {

            afirmaciones.filter {
                it.categoria == categoriaSeleccionada
            }
        }


    Column(
        modifier = modifier
    ) {

        // ====================================================
        // LAZY ROW CON CHIPS
        // ====================================================

        LazyRow(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.spacedBy(8.dp),

            contentPadding = PaddingValues(
                bottom = 12.dp
            )
        ) {

            items(categorias) { categoria ->

                FilterChip(

                    selected =
                        categoriaSeleccionada == categoria,

                    onClick = {
                        categoriaSeleccionada = categoria
                    },

                    label = {

                        Text(
                            text = categoria
                        )
                    }
                )
            }
        }


        // ====================================================
        // LAZY COLUMN
        // ====================================================

        LazyColumn(
            modifier = Modifier.fillMaxSize(),

            verticalArrangement = Arrangement.spacedBy(8.dp),

            contentPadding = PaddingValues(
                bottom = 16.dp
            )
        ) {

            items(afirmacionesFiltradas) { afirmacion ->

                ItemAfirmacion(
                    afirmacion = afirmacion
                )
            }
        }
    }
}


// ============================================================
// ITEM DE AFIRMACIÓN
// ============================================================

@Composable
fun ItemAfirmacion(
    afirmacion: Afirmacion
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Row(
            modifier = Modifier.padding(16.dp),

            verticalAlignment = Alignment.Top
        ) {

            // =================================================
            // CÍRCULO CON NÚMERO
            // =================================================

            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(
                        MaterialTheme.colorScheme.primaryContainer
                    ),

                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "${afirmacion.id}",
                    fontWeight = FontWeight.Bold,
                    color =
                        MaterialTheme.colorScheme.onPrimaryContainer
                )
            }


            Spacer(
                modifier = Modifier.width(12.dp)
            )


            // =================================================
            // TEXTO
            // =================================================

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = afirmacion.categoria,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(
                    modifier = Modifier.height(2.dp)
                )

                Text(
                    text = afirmacion.texto,
                    fontSize = 14.sp
                )
            }
        }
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
fun PreviewDashboard() {

    MaterialTheme {

        Surface(
            modifier = Modifier.fillMaxSize()
        ) {

            PantallaDashboard()
        }
    }
}