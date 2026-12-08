package com.example.nextbite.ui.components

import android.content.res.Configuration
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.R
import com.example.nextbite.ui.theme.NextBiteTheme

/**
 * Agrupa campos relacionados en una tarjeta del formulario.
 *
 * Ejemplo: `SeccionFormulario("Producto") { Text("Datos del alimento") }`.
 *
 * @param titulo Nombre de la sección.
 * @param icono Icono opcional que acompaña el título.
 * @param modifier Tamaño y posición de la tarjeta.
 * @param content Campos que dibuja la pantalla, con su estado y eventos externos.
 */
@Composable
fun SeccionFormulario(
    titulo: String,
    modifier: Modifier = Modifier,
    @DrawableRes icono: Int? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (icono != null) {
                    Icon(painterResource(icono), contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                }
                Text(titulo, style = MaterialTheme.typography.titleMedium)
            }
            content()
        }
    }
}

/**
 * Cabecera visual de las tres pantallas.
 *
 * Ejemplo: `CabeceraPantalla("INVENTARIO", "Alimentos", "Productos disponibles en casa")`.
 *
 * @param antetitulo Texto breve que identifica la función de la pantalla.
 * @param titulo Título principal.
 * @param descripcion Explicación breve para el usuario.
 */
@Composable
fun CabeceraPantalla(antetitulo: String, titulo: String, descripcion: String) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(antetitulo, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
        Text(titulo, style = MaterialTheme.typography.headlineMedium)
        Text(descripcion, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
private fun SeccionFormularioPreview() {
    NextBiteTheme {
        SeccionFormulario("Producto", icono = R.drawable.ic_alimento) {
            CampoTexto("Leche", "Producto", R.drawable.ic_alimento, {})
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
private fun CabeceraPantallaPreview() {
    NextBiteTheme { CabeceraPantalla("TU DESPENSA", "Alimentos en casa", "Todo lo que tienes, de un vistazo.") }
}
