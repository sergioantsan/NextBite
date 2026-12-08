package com.example.nextbite.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.data.etiquetasLote
import com.example.nextbite.ui.theme.NextBiteTheme

/**
 * Permite seleccionar varias etiquetas de una lista horizontal.
 *
 * Ejemplo: `SelectorEtiquetas(opciones, seleccionadas, onAlternar = alternarEtiqueta)`.
 *
 * @param opciones Etiquetas disponibles, sin duplicados.
 * @param seleccionadas Etiquetas marcadas en el estado del formulario.
 * @param onAlternar Comunica qué etiqueta debe marcarse o desmarcarse.
 * @param modifier Tamaño y posición de la lista.
 */
@Composable
fun SelectorEtiquetas(
    opciones: List<String>,
    seleccionadas: List<String>,
    onAlternar: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(opciones, key = { it }) { etiqueta ->
            FilterChip(
                selected = etiqueta in seleccionadas,
                onClick = { onAlternar(etiqueta) },
                label = { Text(etiqueta) },
                shape = RoundedCornerShape(50),
                modifier = Modifier.heightIn(min = 44.dp),
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                ),
                border = BorderStroke(1.dp, if (etiqueta in seleccionadas)
                    MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)
            )
        }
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
private fun SelectorEtiquetasPreview() {
    NextBiteTheme {
        SelectorEtiquetas(etiquetasLote, listOf("Comida", "Cena"), {})
    }
}
