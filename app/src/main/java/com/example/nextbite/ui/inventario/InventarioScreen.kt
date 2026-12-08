package com.example.nextbite.ui.inventario

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.data.Lote
import com.example.nextbite.data.lotesDePrueba
import com.example.nextbite.ui.components.CabeceraPantalla
import com.example.nextbite.ui.components.TarjetaLote
import com.example.nextbite.ui.theme.NextBiteTheme

/**
 * Gestiona la posición de desplazamiento y muestra los lotes recibidos.
 *
 * Ejemplo: `InventarioScreen(lotes = alimentos)`.
 * @param lotes Registros en memoria que debe mostrar el inventario.
 * @param modifier Tamaño y posición del listado.
 */
@Composable
fun InventarioScreen(modifier: Modifier = Modifier, lotes: List<Lote> = lotesDePrueba()) {
    val listaState = rememberLazyListState()
    InventarioContent(lotes, listaState, modifier)
}

/**
 * Listado visual del inventario con tarjetas reutilizables.
 *
 * Ejemplo: `InventarioContent(lotes, listaState)`.
 *
 * @param lotes Datos que debe mostrar el listado.
 * @param listaState Posición del listado que conserva la pantalla.
 * @param modifier Tamaño y posición de la pantalla.
 */
@Composable
fun InventarioContent(lotes: List<Lote>, listaState: LazyListState, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        state = listaState,
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            CabeceraPantalla("TU DESPENSA", "Alimentos en casa", "Todo lo que tienes, de un vistazo.")
        }
        if (lotes.isEmpty()) {
            item { Text("Todavía no hay alimentos en el inventario.") }
        }
        items(lotes, key = { it.id }) { lote -> TarjetaLote(lote) }
    }
}

@Preview(
    name = "Claro",
    showBackground = true,
    widthDp = 360,
    heightDp = 800,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Preview(
    name = "Oscuro",
    showBackground = true,
    widthDp = 360,
    heightDp = 800,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun InventarioPreview() {
    NextBiteTheme { InventarioContent(lotesDePrueba(), rememberLazyListState()) }
}
