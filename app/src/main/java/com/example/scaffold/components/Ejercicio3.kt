@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.scaffold.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.coroutines.launch
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true)
@Composable
fun Ejercicio3() {
    var imagenActual by remember { mutableStateOf("https://cdn.pixabay.com/photo/2018/09/17/14/27/headphones-3683983_1280.jpg") }
    var pestañaSeleccionada by rememberSaveable { mutableStateOf("Inicio") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val imagenes = listOf(
        "https://cdn.pixabay.com/photo/2018/01/16/10/18/headphones-3085681_640.jpg",
        "https://cdn.pixabay.com/photo/2018/09/17/14/27/headphones-3683983_1280.jpg",
        "https://cdn.pixabay.com/photo/2020/02/13/04/41/audio-4844443_640.jpg"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Auriculares Pro X",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFC8A2C8),
                    titleContentColor = Color.White
                ),
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Volver",
                        tint = Color.White,
                        modifier = Modifier
                            .padding(horizontal = 12.dp)
                            .clickable {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Volver no implementado")
                                }
                            }
                    )
                },
                modifier = Modifier
                    .background(Color(0xFF6200EE))
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = pestañaSeleccionada == "Inicio",
                    onClick = { pestañaSeleccionada = "Inicio" },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = pestañaSeleccionada == "Catálogo",
                    onClick = { pestañaSeleccionada = "Catálogo" },
                    icon = { Icon(Icons.Default.List, contentDescription = "Catálogo") },
                    label = { Text("Catálogo") }
                )
                NavigationBarItem(
                    selected = pestañaSeleccionada == "Carrito",
                    onClick = { pestañaSeleccionada = "Carrito" },
                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Carrito") },
                    label = { Text("Carrito") }
                )
            }
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = imagenActual,
                contentDescription = "Imagen principal",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                imagenes.forEach { url ->
                    AsyncImage(
                        model = url,
                        contentDescription = "Miniatura",
                        modifier = Modifier
                            .size(60.dp)
                            .clickable { imagenActual = url }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Auriculares Pro X", style = MaterialTheme.typography.titleMedium)
            Text("29.99€", style = MaterialTheme.typography.titleLarge, color = Color(0xFF6200EE))
            Text(
                "Auriculares de alta fidelidad con cancelación de ruido activa, batería de larga duración y diseño cómodo.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = {
                    scope.launch { snackbarHostState.showSnackbar("Producto añadido al carrito") }
                }) {
                    Text("Añadir al carrito")
                }

                Button(onClick = {
                    scope.launch { snackbarHostState.showSnackbar("Compra rápida no disponible") }
                }) {
                    Text("Comprar ahora")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Sección activa: $pestañaSeleccionada", color = Color.Gray)
        }
    }
}
