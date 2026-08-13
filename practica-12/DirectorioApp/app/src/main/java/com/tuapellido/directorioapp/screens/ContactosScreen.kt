package com.tuapellido.directorioapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.tuapellido.directorioapp.data.Contacto
import com.tuapellido.directorioapp.ui.components.ContactoItem


@OptIn(
    ExperimentalMaterial3Api::class
)
@Composable
fun ContactosScreen(

    contactos: List<Contacto>,

    onAgregarContacto: () -> Unit,

    onVerContacto: (Int) -> Unit,

    onEditarContacto: (Int) -> Unit,

    onEliminarContacto: (Contacto) -> Unit,

    onVolver: () -> Unit
) {


    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "Mis Contactos"
                    )
                },

                navigationIcon = {

                    IconButton(

                        onClick =
                            onVolver
                    ) {

                        Icon(

                            imageVector =
                                Icons.Default.ArrowBack,

                            contentDescription =
                                "Regresar"
                        )
                    }
                }
            )
        },


        floatingActionButton = {

            FloatingActionButton(

                onClick =
                    onAgregarContacto
            ) {

                Icon(

                    imageVector =
                        Icons.Default.Add,

                    contentDescription =
                        "Agregar contacto"
                )
            }
        }

    ) { paddingValues ->


        if (
            contactos.isEmpty()
        ) {


            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp)
            ) {

                Text(
                    "No hay contactos registrados."
                )
            }


        } else {


            LazyColumn(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        paddingValues
                    ),

                contentPadding =
                    PaddingValues(
                        16.dp
                    ),

                verticalArrangement =
                    Arrangement.spacedBy(
                        8.dp
                    )

            ) {


                items(

                    items = contactos,

                    key = {
                        it.id
                    }

                ) { contacto ->


                    ContactoItem(

                        contacto =
                            contacto,


                        onClick = {

                            onVerContacto(
                                contacto.id
                            )
                        },


                        onEditar = {

                            onEditarContacto(
                                contacto.id
                            )
                        },


                        onEliminar = {

                            onEliminarContacto(
                                contacto
                            )
                        }
                    )
                }
            }
        }
    }
}