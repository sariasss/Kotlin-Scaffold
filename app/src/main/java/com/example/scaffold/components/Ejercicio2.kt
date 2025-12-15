package com.example.scaffold.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

@Preview(showBackground = true)
@Composable
fun Ejercicio2() {
    PantallaPerfil()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPerfil() {

    var pestañaSeleccionada by rememberSaveable() { mutableStateOf("Perfil") }
    var avatarUrl by remember {
        mutableStateOf("https://inte.upc.edu/ca/shared/img/pingu.jpeg")
    }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text("Mi perfil") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFC8A2C8),
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            BottomBarPerfil(
                pestañaActual = pestañaSeleccionada,
                onPestañaChange = { pestañaSeleccionada = it }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->

        when (pestañaSeleccionada) {

            "Perfil" -> PerfilContenido(
                modifier = Modifier.padding(padding),
                avatarUrl = avatarUrl,
                onAvatarChange = { nuevaUrl ->
                    avatarUrl = nuevaUrl
                    scope.launch {
                        snackbarHostState.showSnackbar("Avatar actualizado")
                    }
                }
            )

            "Notificaciones" -> Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No tienes notificaciones")
            }

            "Ajustes" -> AjustesContenido(
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
fun PerfilContenido(
    modifier: Modifier = Modifier,
    avatarUrl: String,
    onAvatarChange: (String) -> Unit
) {
    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        AsyncImage(
            model = avatarUrl,
            contentDescription = "Avatar",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Sara Arias", style = MaterialTheme.typography.titleMedium)
        Text("sara.arias@gmail.com", color = Color.Gray)

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button (onClick = {
                onAvatarChange("https://inte.upc.edu/ca/shared/img/pingu.jpeg")
            }) {
                Text("Avatar 1")
            }

            Button (onClick = {
                onAvatarChange("https://cdn.pixabay.com/photo/2023/02/18/11/00/icon-7797704_640.png")
            }) {
                Text("Avatar 2")
            }

            Button(onClick = {
                onAvatarChange("https://i.pinimg.com/236x/5e/f5/b5/5ef5b5465147514c10b85aa6d4845d11.jpg")
            }) {
                Text("Avatar 3")
            }
        }
    }
}

@Composable
fun AjustesContenido(modifier: Modifier = Modifier) {

    var recibirEmails by remember { mutableStateOf(true) }
    var modoOscuro by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Recibir emails", modifier = Modifier.weight(1f))
            Switch(
                checked = recibirEmails,
                onCheckedChange = { recibirEmails = it }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Modo oscuro", modifier = Modifier.weight(1f))
            Switch(
                checked = modoOscuro,
                onCheckedChange = { modoOscuro = it }
            )
        }
    }
}

@Composable
fun BottomBarPerfil(
    pestañaActual: String,
    onPestañaChange: (String) -> Unit
) {
    NavigationBar {
        NavigationBarItem(
            selected = pestañaActual == "Perfil",
            onClick = { onPestañaChange("Perfil") },
            icon = { Icon(Icons.Default.AccountBox, contentDescription = "Perfil") },
            label = { Text("Perfil") }
        )

        NavigationBarItem(
            selected = pestañaActual == "Notificaciones",
            onClick = { onPestañaChange("Notificaciones") },
            icon = { Icon(Icons.Default.Notifications, contentDescription = "Notificaciones") },
            label = { Text("Notificaciones") }
        )

        NavigationBarItem(
            selected = pestañaActual == "Ajustes",
            onClick = { onPestañaChange("Ajustes") },
            icon = { Icon(Icons.Default.Settings, contentDescription = "Ajustes") },
            label = { Text("Ajustes") }
        )
    }
}

