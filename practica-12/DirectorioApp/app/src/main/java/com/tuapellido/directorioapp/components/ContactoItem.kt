package com.tuapellido.directorioapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit

import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.tuapellido.directorioapp.data.Contacto


@Composable
fun ContactoItem(

    contacto: Contacto,

    onClick: () -> Unit,

    onEditar: () -> Unit,

    onEliminar: () -> Unit
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
    ) {


        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment =
                Alignment.CenterVertically,

            horizontalArrangement =
                Arrangement.SpaceBetween
        ) {


            Column(

                modifier =
                    Modifier.weight(1f)
            ) {


                Text(

                    text =
                        contacto.nombre,

                    fontWeight =
                        FontWeight.Bold
                )


                Text(

                    text =
                        contacto.telefono,

                    color =
                        MaterialTheme
                            .colorScheme
                            .onSurfaceVariant
                )


                Text(

                    text =
                        contacto.email,

                    color =
                        MaterialTheme
                            .colorScheme
                            .onSurfaceVariant
                )
            }


            IconButton(

                onClick =
                    onEditar
            ) {

                Icon(

                    imageVector =
                        Icons.Default.Edit,

                    contentDescription =
                        "Editar contacto"
                )
            }


            IconButton(

                onClick =
                    onEliminar
            ) {

                Icon(

                    imageVector =
                        Icons.Default.Delete,

                    contentDescription =
                        "Eliminar contacto",

                    tint =
                        MaterialTheme
                            .colorScheme
                            .error
                )
            }
        }
    }
}