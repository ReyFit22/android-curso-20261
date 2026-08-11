package com.tuapellido.holaandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings

import androidx.compose.material3.*

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.tuapellido.holaandroid.ui.theme.HolaAndroidTheme


// ============================================================
// MAIN ACTIVITY
// ============================================================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            HolaAndroidTheme {

                AppPrincipal()
            }
        }
    }
}


// ============================================================
// MODELO PARA NAVEGACIÓN
// ============================================================

data class ItemNav(
    val ruta: String,
    val etiqueta: String,
    val icono: ImageVector
)


// ============================================================
// ELEMENTOS DE LA BARRA INFERIOR
// ============================================================

val itemsNav = listOf(

    ItemNav(
        ruta = "inicio",
        etiqueta = "Inicio",
        icono = Icons.Default.Home
    ),

    ItemNav(
        ruta = "lista",
        etiqueta = "Lista",
        icono = Icons.Default.List
    ),

    ItemNav(
        ruta = "perfil",
        etiqueta = "Perfil",
        icono = Icons.Default.Person
    )
)


// ============================================================
// MODELO DE AFIRMACIONES
// ============================================================

data class Afirmacion(
    val id: Int,
    val texto: String,
    val categoria: String
)


// ============================================================
// LISTA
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
    )
)


// ============================================================
// APLICACIÓN PRINCIPAL
// ============================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPrincipal() {

    val navController = rememberNavController()

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val rutaActual =
        backStackEntry?.destination?.route


    Scaffold(

        // ====================================================
        // TOP APP BAR
        // ====================================================

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Mi App Android"
                    )
                },

                colors =
                    TopAppBarDefaults.topAppBarColors(

                        containerColor =
                            MaterialTheme.colorScheme.primaryContainer
                    ),

                // TODO DEL EJERCICIO COMPLETADO
                actions = {

                    IconButton(
                        onClick = {
                            // No se requiere navegación
                            // para este botón en la práctica
                        }
                    ) {

                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Configuración"
                        )
                    }
                }
            )
        },


        // ====================================================
        // BARRA DE NAVEGACIÓN INFERIOR
        // ====================================================

        bottomBar = {

            NavigationBar {

                itemsNav.forEach { item ->

                    NavigationBarItem(

                        selected =
                            rutaActual == item.ruta,

                        onClick = {

                            navController.navigate(
                                item.ruta
                            ) {

                                popUpTo(
                                    navController
                                        .graph
                                        .startDestinationId
                                ) {

                                    saveState = true
                                }

                                launchSingleTop = true

                                restoreState = true
                            }
                        },

                        icon = {

                            Icon(
                                imageVector = item.icono,
                                contentDescription = item.etiqueta
                            )
                        },

                        label = {

                            Text(
                                text = item.etiqueta
                            )
                        }
                    )
                }
            }
        }

    ) { paddingValues ->


        // ====================================================
        // NAV HOST
        // ====================================================

        NavHost(

            navController = navController,

            startDestination = "inicio",

            modifier = Modifier.padding(
                paddingValues
            )

        ) {

            // Pantalla Inicio

            composable(
                route = "inicio"
            ) {

                PantallaInicio(
                    navController = navController
                )
            }


            // Pantalla Lista

            composable(
                route = "lista"
            ) {

                PantallaLista(
                    navController = navController
                )
            }


            // Pantalla Perfil

            composable(
                route = "perfil"
            ) {

                PantallaPerfil()
            }


            // =================================================
            // PANTALLA DETALLE CON ARGUMENTO
            // =================================================

            composable(

                route = "detalle/{itemId}",

                arguments = listOf(

                    navArgument(
                        name = "itemId"
                    ) {

                        type = NavType.IntType
                    }
                )

            ) { backStackEntry ->


                val id =

                    backStackEntry
                        .arguments
                        ?.getInt("itemId")
                        ?: 0


                PantallaDetalle(

                    itemId = id,

                    navController = navController
                )
            }
        }
    }
}


// ============================================================
// PANTALLA INICIO
// ============================================================

@Composable
fun PantallaInicio(
    navController: NavController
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

        Text(
            text = "Bienvenido",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        Text(
            text = "Práctica 10 — Material 3 y Navegación",
            textAlign = TextAlign.Center
        )


        Spacer(
            modifier = Modifier.height(24.dp)
        )


        Button(

            onClick = {

                navController.navigate(
                    "lista"
                )
            }

        ) {

            Text(
                text = "Ver afirmaciones"
            )
        }
    }
}


// ============================================================
// PANTALLA LISTA
// ============================================================

@Composable
fun PantallaLista(
    navController: NavController
) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(

            text = "Lista de afirmaciones",

            fontSize = 22.sp,

            fontWeight = FontWeight.Bold,

            modifier =
                Modifier.padding(
                    bottom = 16.dp
                )
        )


        LazyColumn(

            verticalArrangement =
                Arrangement.spacedBy(8.dp)

        ) {

            items(
                afirmaciones
            ) { afirmacion ->


                ItemAfirmacion(

                    afirmacion =
                        afirmacion,

                    onClick = {

                        navController.navigate(

                            "detalle/${afirmacion.id}"
                        )
                    }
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

    afirmacion: Afirmacion,

    onClick: () -> Unit
) {

    Card(

        modifier = Modifier

            .fillMaxWidth()

            // TODO DEL EJERCICIO 3
            .clickable {

                onClick()
            },

        shape =
            RoundedCornerShape(
                12.dp
            ),

        elevation =
            CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
    ) {

        Column(

            modifier =
                Modifier.padding(
                    16.dp
                )
        ) {

            Text(

                text =
                    afirmacion.categoria,

                color =
                    MaterialTheme
                        .colorScheme
                        .primary,

                fontWeight =
                    FontWeight.Bold
            )


            Spacer(
                modifier =
                    Modifier.height(
                        4.dp
                    )
            )


            Text(

                text =
                    afirmacion.texto
            )
        }
    }
}


// ============================================================
// PANTALLA PERFIL
// ============================================================

@Composable
fun PantallaPerfil() {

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
                Icons.Default.Person,

            contentDescription =
                "Perfil",

            modifier =
                Modifier.size(
                    80.dp
                ),

            tint =
                MaterialTheme
                    .colorScheme
                    .primary
        )


        Spacer(
            modifier =
                Modifier.height(
                    16.dp
                )
        )


        Text(

            text =
                "Reymi Martínez",

            fontSize =
                24.sp,

            fontWeight =
                FontWeight.Bold
        )


        Spacer(
            modifier =
                Modifier.height(
                    8.dp
                )
        )


        Text(

            text =
                "Estudiante de Ingeniería de Software"
        )
    }
}


// ============================================================
// PANTALLA DETALLE
// ============================================================

@Composable
fun PantallaDetalle(

    itemId: Int,

    navController: NavController
) {

    val afirmacion =

        afirmaciones.find {

            it.id == itemId
        }


    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally,

        verticalArrangement =
            Arrangement.Center
    ) {


        if (afirmacion != null) {


            Text(

                text =
                    afirmacion.categoria,

                style =
                    MaterialTheme
                        .typography
                        .labelLarge,

                color =
                    MaterialTheme
                        .colorScheme
                        .primary
            )


            Spacer(
                modifier =
                    Modifier.height(
                        16.dp
                    )
            )


            Text(

                text =
                    afirmacion.texto,

                style =
                    MaterialTheme
                        .typography
                        .headlineSmall,

                textAlign =
                    TextAlign.Center
            )


        } else {


            Text(

                text =
                    "Afirmación no encontrada"
            )
        }


        Spacer(
            modifier =
                Modifier.height(
                    32.dp
                )
        )


        OutlinedButton(

            onClick = {

                navController
                    .popBackStack()
            }

        ) {

            Text(
                text = "Regresar"
            )
        }
    }
}


// ============================================================
// PREVIEW
// ============================================================

@Preview(
    showBackground = true
)
@Composable
fun PreviewApp() {

    HolaAndroidTheme {

        PantallaPerfil()
    }
}