package com.example.scaffold.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.FabPosition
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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

@Preview(showBackground = true)
@Composable
fun Ejercicio1(){
    var temaSeleccionado by remember { mutableStateOf("") }
    var pestañaSeleccionada by rememberSaveable { mutableStateOf("Configuración") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {MyTopAppBar {}},
        bottomBar = {
            BottomBar(
                pestañaActual = pestañaSeleccionada,
                onPestañaChange = { pestañaSeleccionada = it }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) {
            contentPadding ->
        CuerpoApp1(
            modifier = Modifier.padding(contentPadding),
            texto = "Pestaña actual: $pestañaSeleccionada",
            temaSeleccionado = temaSeleccionado,
            onTemaChange = { tema ->
                temaSeleccionado = tema
                scope.launch {
                    snackbarHostState.showSnackbar("Tema $tema activado")
                }
            }
        )
    }
}
@Composable
fun BottomBar(
    pestañaActual: String,
    onPestañaChange: (String) -> Unit
) {
    NavigationBar {
        NavigationBarItem(
            selected = pestañaActual == "Inicio",
            onClick = { onPestañaChange("Inicio") },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") }
        )

        NavigationBarItem(
            selected = pestañaActual == "Configuración",
            onClick = { onPestañaChange("Configuración") },
            icon = { Icon(Icons.Filled.Settings, contentDescription = "Configuración") },
            label = { Text("Configuración") }
        )

        NavigationBarItem(
            selected = pestañaActual == "Perfil",
            onClick = { onPestañaChange("Perfil") },
            icon = { Icon(Icons.Filled.AccountBox, contentDescription = "Perfil") },
            label = { Text("Perfil") }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(onClickIcon: (String) -> Unit){
    TopAppBar(
        modifier= Modifier.windowInsetsPadding(
            insets= WindowInsets.statusBars.only(sides= WindowInsetsSides.Top)
        ),
        title = {Text(
            "Configuración",
            modifier = Modifier.padding(start = 14.dp)
        )},
        navigationIcon={
            Icon(imageVector = Icons.Default.Settings, contentDescription = "Configuracion")
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFFC8A2C8),
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White
        )
    )
}

@Composable
fun TemaCard(
    titulo: String,
    descripcion: String,
    imagen: String,
    color: Color,
    onClick: () -> Unit
) {

    val textColor = if (color.luminance() < 0.5f) Color.White else Color.Black
    val descColor = if (color.luminance() < 0.5f) Color(0xFFCCCCCC) else Color.DarkGray

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .height(120.dp),
        colors = CardDefaults.cardColors(
            containerColor = color
        ),
        onClick = onClick
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column(modifier = Modifier.weight(1f)) {
                Text(titulo, color = textColor)
                Spacer(modifier = Modifier.height(4.dp))
                Text(descripcion, color = descColor)
            }

            Spacer(modifier = Modifier.width(12.dp))

            AsyncImage(
                model = imagen,
                contentDescription = titulo,
                modifier = Modifier.height(70.dp)
            )
        }
    }
}



@Composable
fun CuerpoApp1(
    modifier: Modifier = Modifier,
    texto: String,
    temaSeleccionado: String,
    onTemaChange: (String) -> Unit
) {
    Column(modifier = modifier.padding(16.dp)) {

        Text(texto)

        Spacer(modifier = Modifier.height(16.dp))

        TemaCard(
            titulo = "Tema Claro",
            descripcion = "Interfaz luminosa y clara.",
            imagen = "https://cdn-icons-png.freepik.com/512/6661/6661565.png",
            color = Color(0xFFD9D9D9),
            onClick = { onTemaChange("Claro")}
        )

        Spacer(modifier = Modifier.height(12.dp))

        TemaCard(
            titulo = "Tema Oscuro",
            descripcion = "Interfaz oscura para ambientes con poca luz.",
            imagen = "https://static.vecteezy.com/system/resources/thumbnails/060/121/522/small/minimalist-white-crescent-moon-icon-free-png.png",
            color = Color(0xFF2C2C2C),
            onClick = { onTemaChange("Oscuro") }
        )

        Spacer(modifier = Modifier.height(12.dp))

        TemaCard(
            titulo = "Tema del Sistema",
            descripcion = "Usa el tema configurado en el dispositivo.",
            imagen = "https://cdn-icons-png.flaticon.com/512/10043/10043897.png",
            color = Color(0xFFD9D9D9),
            onClick = { onTemaChange("del Sistema") }
        )
    }
}
