package com.example.nextbite.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.R
import com.example.nextbite.data.unidadesLote
import com.example.nextbite.ui.theme.NextBiteTheme

/**
 * Selector de una unidad de la lista admitida por el formulario.
 *
 * Ejemplo: `SelectorUnidad(unidad, expandido, cambiarExpansion, seleccionarUnidad)`.
 *
 * @param unidad Abreviatura seleccionada: ud, g, kg, ml o l.
 * @param expandido Indica si el menú está abierto.
 * @param onExpandidoChange Solicita abrir o cerrar el menú en el estado de la pantalla.
 * @param onUnidadChange Devuelve la abreviatura elegida.
 * @param modifier Tamaño y posición del selector.
 * @param error Mensaje de validación opcional.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorUnidad(
    unidad: String,
    expandido: Boolean,
    onExpandidoChange: (Boolean) -> Unit,
    onUnidadChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    error: String? = null
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("Unidad", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        ExposedDropdownMenuBox(expanded = expandido, onExpandedChange = onExpandidoChange) {
            OutlinedTextField(
                value = unidad,
                onValueChange = {},
                readOnly = true,
                singleLine = true,
                leadingIcon = { Icon(painterResource(R.drawable.ic_unidad), contentDescription = null) },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant),
                isError = error != null,
                supportingText = error?.let { mensaje -> { Text(mensaje) } },
                modifier = Modifier.fillMaxWidth()
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                    .semantics { contentDescription = "Unidad" }
            )
            ExposedDropdownMenu(expanded = expandido, onDismissRequest = { onExpandidoChange(false) }) {
                unidadesLote.forEach { (abreviatura, nombre) ->
                    DropdownMenuItem(
                        text = { Text("$nombre ($abreviatura)") },
                        onClick = { onUnidadChange(abreviatura) }
                    )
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
private fun SelectorUnidadPreview() {
    NextBiteTheme { SelectorUnidad("l", false, {}, {}) }
}
