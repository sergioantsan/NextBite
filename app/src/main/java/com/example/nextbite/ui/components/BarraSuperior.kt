package com.example.nextbite.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.R
import com.example.nextbite.ui.theme.BlancoCalido
import com.example.nextbite.ui.theme.NextBiteTheme
import com.example.nextbite.ui.theme.VerdeBosque

/**
 * Barra común con los tres iconos solicitados en la práctica.
 *
 * Ejemplo: `BarraSuperior(onAnadir = abrirAlta, onEditar = abrirEdicion, onListar = abrirLista)`.
 *
 * @param titulo Nombre de la aplicación.
 * @param onAnadir Solicita navegar al alta de un lote de alimento.
 * @param onEditar Solicita navegar a la edición de una ausencia pasando su identificador.
 * @param onListar Solicita navegar al inventario de alimentos.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(
    titulo: String = "NextBite",
    onAnadir: () -> Unit = {},
    onEditar: () -> Unit = {},
    onListar: () -> Unit = {}
) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = VerdeBosque,
            scrolledContainerColor = VerdeBosque,
            titleContentColor = BlancoCalido,
            actionIconContentColor = BlancoCalido
        ),
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(painterResource(R.drawable.ic_hoja), contentDescription = null, modifier = Modifier.size(26.dp))
                Text(titulo, style = MaterialTheme.typography.titleLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        },
        actions = {
            IconButton(onClick = onAnadir) {
                Icon(painterResource(R.drawable.ic_anadir), contentDescription = "Añadir")
            }
            IconButton(onClick = onEditar) {
                Icon(painterResource(R.drawable.ic_editar), contentDescription = "Editar")
            }
            IconButton(onClick = onListar) {
                Icon(painterResource(R.drawable.ic_lista), contentDescription = "Listar")
            }
        }
    )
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
private fun BarraSuperiorPreview() {
    NextBiteTheme { BarraSuperior() }
}
