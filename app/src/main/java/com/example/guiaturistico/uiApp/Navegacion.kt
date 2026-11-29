package com.example.guiaturistico.uiApp

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.compose.currentBackStackEntryAsState

import com.example.guiaturistico.Data.lugaresTuristicos

@Composable
fun Navegacion() {

    val navController = rememberNavController()

    val backStackEntry by navController
        .currentBackStackEntryAsState()

    val rutaActual = backStackEntry
        ?.destination
        ?.route ?: "inicio"

    val titulo = when {

        rutaActual == "inicio" ->
            "Guía Baja California"

        rutaActual == "catalogo" ->
            "Lugares turísticos"

        rutaActual.startsWith("detalle/") ->
            "Detalle del lugar"

        rutaActual == "acerca" ->
            "Acerca de"

        else ->
            "Guía Baja California"
    }

    Scaffold(

        topBar = {

            BarraSuperior(
                titulo = titulo,

                mostrarRegreso = rutaActual != "inicio",

                onVolver = {
                    navController.popBackStack()
                },

                onAcercaDe = {
                    navController.navigate("acerca") {
                        launchSingleTop = true
                    }
                }
            )
        }

    ) { paddingValores ->

        NavHost(
            navController = navController,
            startDestination = "inicio",
            modifier = Modifier.padding(paddingValores)
        ) {

            // INICIO

            composable("inicio") {

                PantallaInicio(
                    onExplorar = {

                        navController.navigate("catalogo") {
                            launchSingleTop = true
                        }
                    }
                )
            }

            // CATÁLOGO

            composable("catalogo") {

                PantallaCatalogo(
                    lugares = lugaresTuristicos,

                    onSeleccionar = { id ->

                        navController.navigate("detalle/$id")
                    }
                )
            }

            // DETALLE

            composable(

                route = "detalle/{id}",

                arguments = listOf(
                    navArgument("id") {
                        type = NavType.IntType
                    }
                )

            ) { entrada ->

                val id = entrada.arguments
                    ?.getInt("id")

                val lugar = lugaresTuristicos
                    .find { it.id == id }

                PantallaDetalle(
                    lugar = lugar,

                    onVolver = {
                        navController.popBackStack()
                    }
                )
            }

            // ACERCA DE

            composable("acerca") {

                PantallaAcercaDe()
            }
        }
    }
}