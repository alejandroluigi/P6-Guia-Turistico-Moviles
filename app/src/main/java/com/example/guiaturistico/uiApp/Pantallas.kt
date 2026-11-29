package com.example.guiaturistico.uiApp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.example.guiaturistico.Data.LugarTuristico
import androidx.compose.foundation.Image
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.res.painterResource

@Composable
fun PantallaInicio(
    onExplorar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Descubre Baja California",
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Explora los paisajes, destinos, " +
                    "cultura y lugares turísticos " +
                    "más representativos de Baja California.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = onExplorar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Explorar")
        }
    }
}

@Composable
fun PantallaCatalogo(
    lugares: List<LugarTuristico>,
    onSeleccionar: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        items(
            items = lugares,
            key = { it.id }
        ) { lugar ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onSeleccionar(lugar.id)
                    }
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = lugar.nombre,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = lugar.municipio,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaDetalle(
    lugar: LugarTuristico?,
    onVolver: () -> Unit
) {

    if (lugar == null) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "No se encontró el lugar turístico.",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onVolver
            ) {
                Text("Regresar")
            }
        }

    } else {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Image(
                painter = painterResource(id = lugar.imagen),
                contentDescription = lugar.nombre,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = lugar.nombre,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Municipio: ${lugar.municipio}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = lugar.descripcion,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = onVolver,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Regresar al catálogo")
            }
        }
    }
}

@Composable
fun PantallaAcercaDe() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Acerca de",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Esta aplicación fue desarrollada " +
                    "con el propósito de proporcionar " +
                    "una guía turística digital de " +
                    "Baja California."
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "En ella se presentan diferentes " +
                    "destinos turísticos, sus municipios, " +
                    "descripciones y fotografías, " +
                    "facilitando la consulta de " +
                    "información turística."
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Creador: Lopez Meza Alejandro"
        )

        Text(
            text = "Asignatura: Programacion de dispositivos moviles"
        )

        Text(
            text = "Tecnología: Kotlin y Jetpack Compose"
        )
    }
}
