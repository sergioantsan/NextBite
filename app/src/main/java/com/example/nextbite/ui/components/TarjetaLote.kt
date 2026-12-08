package com.example.nextbite.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.R
import com.example.nextbite.data.Lote
import com.example.nextbite.data.lotesDePrueba
import com.example.nextbite.data.mostrarFecha
import com.example.nextbite.ui.theme.NextBiteTheme
import java.text.NumberFormat
import java.util.Locale

/**
 * Tarjeta con icono y datos principales de un lote.
 *
 * Ejemplo: `TarjetaLote(lote = alimento)`.
 *
 * @param lote Producto, cantidad, caducidad y condición personal o compartida.
 * @param modifier Tamaño y posición de la tarjeta dentro del listado.
 */
@Composable
fun TarjetaLote(lote: Lote, modifier: Modifier = Modifier) {
    val icono = when (lote.ingrediente.lowercase()) {
        "leche" -> R.drawable.ic_leche
        "tomate" -> R.drawable.ic_tomate
        "yogur" -> R.drawable.ic_yogur
        "arroz" -> R.drawable.ic_cereal
        else -> R.drawable.ic_alimento
    }
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(width = 54.dp, height = 66.dp).clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(painterResource(icono), contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer, modifier = Modifier.size(30.dp))
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(lote.producto, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(end = 6.dp))
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (lote.compartido) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.background,
                        contentColor = if (lote.compartido) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    ) {
                        Text(if (lote.compartido) "Compartido" else "Personal",
                            Modifier.padding(horizontal = 7.dp, vertical = 3.dp), style = MaterialTheme.typography.labelMedium)
                    }
                }
                val cantidad = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-ES")).format(lote.cantidad)
                Text("$cantidad ${lote.unidad}", style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                HorizontalDivider(Modifier.padding(top = 8.dp, bottom = 4.dp), color = MaterialTheme.colorScheme.outlineVariant)
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.ic_calendario), contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(14.dp))
                    Text("Caduca: ${mostrarFecha(lote.caducidad)}", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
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
private fun TarjetaLotePreview() {
    NextBiteTheme { TarjetaLote(lotesDePrueba().first()) }
}
