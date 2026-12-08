package com.example.nextbite.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.R
import com.example.nextbite.ui.theme.NextBiteTheme

/**
 * Acción principal de los formularios.
 *
 * Ejemplo: `BotonGuardar("Guardar", onGuardar = guardarFormulario)`.
 *
 * @param texto Etiqueta visible del botón.
 * @param onGuardar Solicita validar y guardar el formulario en memoria.
 * @param habilitado Indica si la pantalla admite guardar cambios.
 * @param modifier Tamaño y posición del botón.
 */
@Composable
fun BotonGuardar(texto: String, onGuardar: () -> Unit, modifier: Modifier = Modifier, habilitado: Boolean = true) {
    Button(
        onClick = onGuardar,
        enabled = habilitado,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.fillMaxWidth().heightIn(min = 54.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(painterResource(R.drawable.ic_guardar), contentDescription = null, modifier = Modifier.size(20.dp))
            Text(texto)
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
private fun BotonGuardarPreview() {
    NextBiteTheme { BotonGuardar("Guardar lote", {}) }
}
