package com.example.nextbite.ui.components

import android.content.res.Configuration
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.R
import com.example.nextbite.ui.theme.NextBiteTheme

/**
 * Campo de formulario con icono y mensaje de error.
 *
 * Ejemplo: `CampoTexto(nombre, "Producto", R.drawable.ic_alimento, onNombreChange)`.
 *
 * @param valor Texto que gestiona la pantalla.
 * @param etiqueta Nombre visible del campo.
 * @param icono Recurso que representa el dato solicitado.
 * @param onValorChange Comunica cada cambio a la pantalla.
 * @param modifier Tamaño y posición del campo.
 * @param error Mensaje de validación, o null si no hay error.
 * @param teclado Tipo de teclado para introducir el dato.
 */
@Composable
fun CampoTexto(
    valor: String,
    etiqueta: String,
    @DrawableRes icono: Int,
    onValorChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    error: String? = null,
    teclado: KeyboardType = KeyboardType.Text
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(etiqueta, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        OutlinedTextField(
            value = valor,
            onValueChange = onValorChange,
            leadingIcon = { Icon(painterResource(icono), contentDescription = null) },
            modifier = Modifier.fillMaxWidth().semantics { contentDescription = etiqueta },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = teclado),
            isError = error != null,
            supportingText = error?.let { mensaje -> { Text(mensaje) } }
        )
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
private fun CampoTextoPreview() {
    NextBiteTheme {
        CampoTexto("", "Producto", R.drawable.ic_alimento, {}, error = "Indica el producto")
    }
}
