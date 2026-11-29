package com.example.guiaturistico.uiApp

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(
    titulo: String,
    mostrarRegreso: Boolean,
    onVolver: () -> Unit,
    onAcercaDe: () -> Unit
) {

    var menuAbierto by remember {
        mutableStateOf(false)
    }

    TopAppBar(

        title = {
            Text(
                text = titulo,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },

        navigationIcon = {

            if (mostrarRegreso) {

                IconButton(
                    onClick = onVolver
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Regresar"
                    )
                }
            }
        },

        actions = {

            IconButton(
                onClick = {
                    menuAbierto = true
                }
            ) {

                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Opciones"
                )
            }

            DropdownMenu(
                expanded = menuAbierto,
                onDismissRequest = {
                    menuAbierto = false
                }
            ) {

                DropdownMenuItem(
                    text = {
                        Text("Acerca de")
                    },
                    onClick = {
                        menuAbierto = false
                        onAcercaDe()
                    }
                )
            }
        }
    )
}