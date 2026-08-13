package com.tuapellido.directorioapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.tuapellido.directorioapp.data.Contacto
import com.tuapellido.directorioapp.ui.screens.ContactosScreen
import com.tuapellido.directorioapp.ui.screens.DetalleContactoScreen
import com.tuapellido.directorioapp.ui.screens.FormularioContactoScreen
import com.tuapellido.directorioapp.ui.screens.InicioScreen


sealed class Pantalla(
    val ruta: String
) {

    object Inicio :
        Pantalla("inicio")


    object Contactos :
        Pantalla("contactos")


    object Detalle :
        Pantalla("detalle/{contactoId}") {

        fun crearRuta(id: Int): String {

            return "detalle/$id"
        }
    }


    object Formulario :
        Pantalla("formulario/{contactoId}") {

        fun crearRuta(id: Int): String {

            return "formulario/$id"
        }
    }
}


@Composable
fun AppNavigation() {

    val navController =
        rememberNavController()


    var contactos by remember {

        mutableStateOf(

            listOf(

                Contacto(
                    id = 1,
                    nombre = "Ana López",
                    telefono = "809-555-0101",
                    email = "ana@email.com"
                ),

                Contacto(
                    id = 2,
                    nombre = "Carlos Pérez",
                    telefono = "829-555-0202",
                    email = "carlos@email.com"
                ),

                Contacto(
                    id = 3,
                    nombre = "María Rodríguez",
                    telefono = "849-555-0303",
                    email = "maria@email.com"
                )
            )
        )
    }


    NavHost(

        navController = navController,

        startDestination =
            Pantalla.Inicio.ruta

    ) {


        // ====================================================
        // INICIO
        // ====================================================

        composable(
            Pantalla.Inicio.ruta
        ) {

            InicioScreen(

                totalContactos =
                    contactos.size,

                onVerContactos = {

                    navController.navigate(
                        Pantalla.Contactos.ruta
                    )
                },

                onAgregarContacto = {

                    navController.navigate(
                        Pantalla.Formulario
                            .crearRuta(-1)
                    )
                }
            )
        }


        // ====================================================
        // LISTA
        // ====================================================

        composable(
            Pantalla.Contactos.ruta
        ) {

            ContactosScreen(

                contactos = contactos,


                onAgregarContacto = {

                    navController.navigate(
                        Pantalla.Formulario
                            .crearRuta(-1)
                    )
                },


                onVerContacto = { id ->

                    navController.navigate(
                        Pantalla.Detalle
                            .crearRuta(id)
                    )
                },


                onEditarContacto = { id ->

                    navController.navigate(
                        Pantalla.Formulario
                            .crearRuta(id)
                    )
                },


                onEliminarContacto = { contacto ->

                    contactos =
                        contactos.filter {

                            it.id != contacto.id
                        }
                },


                onVolver = {

                    navController.popBackStack()
                }
            )
        }


        // ====================================================
        // DETALLE
        // ====================================================

        composable(

            route =
                Pantalla.Detalle.ruta,

            arguments = listOf(

                navArgument(
                    "contactoId"
                ) {

                    type =
                        NavType.IntType
                }
            )

        ) { backStackEntry ->


            val contactoId =

                backStackEntry
                    .arguments
                    ?.getInt(
                        "contactoId"
                    )
                    ?: 0


            val contacto =

                contactos.find {

                    it.id ==
                            contactoId
                }


            DetalleContactoScreen(

                contacto = contacto,


                onEditar = {

                    navController.navigate(

                        Pantalla.Formulario
                            .crearRuta(
                                contactoId
                            )
                    )
                },


                onVolver = {

                    navController
                        .popBackStack()
                }
            )
        }


        // ====================================================
        // AGREGAR / EDITAR
        // ====================================================

        composable(

            route =
                Pantalla.Formulario.ruta,

            arguments = listOf(

                navArgument(
                    "contactoId"
                ) {

                    type =
                        NavType.IntType
                }
            )

        ) { backStackEntry ->


            val contactoId =

                backStackEntry
                    .arguments
                    ?.getInt(
                        "contactoId"
                    )
                    ?: -1


            val contactoExistente =

                contactos.find {

                    it.id ==
                            contactoId
                }


            FormularioContactoScreen(

                contacto =
                    contactoExistente,


                onGuardar = { nombre,
                              telefono,
                              email ->


                    if (
                        contactoExistente == null
                    ) {

                        // ================================
                        // AGREGAR
                        // ================================

                        val nuevoId =

                            (
                                    contactos
                                        .maxOfOrNull {
                                            it.id
                                        } ?: 0
                                    ) + 1


                        val nuevoContacto =

                            Contacto(

                                id =
                                    nuevoId,

                                nombre =
                                    nombre,

                                telefono =
                                    telefono,

                                email =
                                    email
                            )


                        contactos =
                            contactos +
                                    nuevoContacto


                    } else {

                        // ================================
                        // EDITAR
                        // ================================

                        contactos =

                            contactos.map {

                                if (
                                    it.id ==
                                    contactoExistente.id
                                ) {

                                    it.copy(

                                        nombre =
                                            nombre,

                                        telefono =
                                            telefono,

                                        email =
                                            email
                                    )

                                } else {

                                    it
                                }
                            }
                    }


                    navController
                        .popBackStack()
                },


                onCancelar = {

                    navController
                        .popBackStack()
                }
            )
        }
    }
}