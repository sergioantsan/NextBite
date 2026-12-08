package com.example.nextbite.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.nextbite.data.ausenciaDePrueba
import com.example.nextbite.data.lotesDePrueba
import com.example.nextbite.ui.ausencia.EditarAusenciaScreen
import com.example.nextbite.ui.components.BarraSuperior
import com.example.nextbite.ui.inventario.InventarioScreen
import com.example.nextbite.ui.lote.AnadirLoteScreen
import com.example.nextbite.ui.theme.NextBiteTheme

private const val INVENTARIO = "inventario"
private const val ANADIR = "anadir"
private const val EDITAR = "editar/{ausenciaId}"

/**
 * Gestiona las rutas y los registros simulados compartidos entre las pantallas.
 * Los cambios duran mientras la actividad permanece abierta.
 *
 * Ejemplo: `NextBiteTheme { NextBiteScreen() }`.
 * @param modifier Tamaño y posición del contenedor principal.
 */
@Composable
fun NextBiteScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    var lotes by remember { mutableStateOf(lotesDePrueba()) }
    var ausencias by remember { mutableStateOf(listOf(ausenciaDePrueba())) }

    NextBiteContent(
        onAnadir = { navController.navigate(ANADIR) { launchSingleTop = true } },
        onEditar = {
            navController.navigate("editar/${ausencias.first().id}") { launchSingleTop = true }
        },
        onListar = { navController.navigate(INVENTARIO) { launchSingleTop = true } },
        modifier = modifier
    ) { contentModifier ->
        NavHost(navController, startDestination = INVENTARIO, modifier = contentModifier) {
            composable(INVENTARIO) {
                InventarioScreen(lotes = lotes)
            }
            composable(ANADIR) {
                AnadirLoteScreen(onGuardar = { nuevo ->
                    val siguienteId = (lotes.maxOfOrNull { it.id } ?: 0) + 1
                    lotes = lotes + nuevo.copy(id = siguienteId)
                })
            }
            composable(
                route = EDITAR,
                arguments = listOf(navArgument("ausenciaId") { type = NavType.IntType })
            ) { entry ->
                val id = entry.arguments?.getInt("ausenciaId")
                val ausencia = ausencias.firstOrNull { it.id == id }
                if (ausencia != null) {
                    EditarAusenciaScreen(ausencia = ausencia, onGuardar = { guardada ->
                        ausencias = ausencias.map { if (it.id == guardada.id) guardada else it }
                    })
                } else {
                    Text("No se encuentra la ausencia seleccionada.")
                }
            }
        }
    }
}

/**
 * Estructura visual común: una barra con tres acciones y el contenido de la ruta.
 * No conserva estado ni conoce el controlador de navegación.
 *
 * Ejemplo: `NextBiteContent({}, {}, {}) { Text("Inventario", modifier = it) }`.
 * @param onAnadir Solicita abrir el formulario de alta.
 * @param onEditar Solicita abrir la edición de la ausencia seleccionada.
 * @param onListar Solicita abrir el inventario.
 * @param modifier Tamaño y posición de la pantalla principal.
 * @param content Destino que recibe los márgenes de las barras del sistema.
 */
@Composable
fun NextBiteContent(
    onAnadir: () -> Unit,
    onEditar: () -> Unit,
    onListar: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (Modifier) -> Unit
) {
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { BarraSuperior(onAnadir = onAnadir, onEditar = onEditar, onListar = onListar) }
    ) { innerPadding ->
        content(Modifier.fillMaxSize().padding(innerPadding).consumeWindowInsets(innerPadding))
    }
}

@Preview(name = "Claro", showBackground = true, widthDp = 360, heightDp = 800,
    uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Oscuro", showBackground = true, widthDp = 360, heightDp = 800,
    uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun NextBitePreview() {
    NextBiteTheme {
        NextBiteContent({}, {}, {}) { InventarioScreen(modifier = it) }
    }
}
