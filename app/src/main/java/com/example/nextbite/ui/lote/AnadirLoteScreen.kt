package com.example.nextbite.ui.lote

import android.content.res.Configuration
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.R
import com.example.nextbite.data.Lote
import com.example.nextbite.data.etiquetasLote
import com.example.nextbite.data.fechaDentroDe
import com.example.nextbite.ui.components.BotonGuardar
import com.example.nextbite.ui.components.CabeceraPantalla
import com.example.nextbite.ui.components.CampoFecha
import com.example.nextbite.ui.components.CampoTexto
import com.example.nextbite.ui.components.DialogoFecha
import com.example.nextbite.ui.components.SeccionFormulario
import com.example.nextbite.ui.components.SelectorEtiquetas
import com.example.nextbite.ui.components.SelectorUnidad
import com.example.nextbite.ui.theme.NextBiteTheme

private enum class FechaLote { Caducidad, Apertura }

/**
 * Gestiona los campos, la validación y los calendarios del alta de alimentos.
 * Solo entrega un lote al callback cuando todos sus datos son válidos.
 *
 * Ejemplo: `AnadirLoteScreen(onGuardar = agregarLote)`.
 * @param modifier Tamaño y posición del formulario.
 * @param onGuardar Recibe el lote validado para añadirlo al inventario en memoria.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnadirLoteScreen(modifier: Modifier = Modifier, onGuardar: (Lote) -> Unit = {}) {
    var state by remember { mutableStateOf(LoteState()) }
    var fechaActiva by remember { mutableStateOf<FechaLote?>(null) }
    val scrollState = rememberScrollState()

    fun actualizar(nuevo: LoteState) {
        state = nuevo.copy(loteGuardado = null)
    }

    val eventos = LoteEvents(
        onProductoChange = { actualizar(state.copy(producto = it)) },
        onIngredienteChange = { actualizar(state.copy(ingrediente = it)) },
        onCantidadChange = { actualizar(state.copy(cantidad = it)) },
        onUnidadChange = { actualizar(state.copy(unidad = it, unidadesExpandidas = false)) },
        onUnidadMenuChange = { state = state.copy(unidadesExpandidas = it) },
        onAbrirCaducidad = { fechaActiva = FechaLote.Caducidad },
        onAbrirApertura = { fechaActiva = FechaLote.Apertura },
        onQuitarApertura = { actualizar(state.copy(apertura = null, diasTrasAbrir = "")) },
        onDiasChange = { actualizar(state.copy(diasTrasAbrir = it)) },
        onCompartidoChange = { actualizar(state.copy(compartido = it)) },
        onEtiquetaChange = { etiqueta ->
            val seleccion = if (etiqueta in state.etiquetas) state.etiquetas - etiqueta
                else state.etiquetas + etiqueta
            actualizar(state.copy(etiquetas = seleccion))
        },
        onGuardar = {
            val errores = validarLote(state)
            val lote = if (errores.isEmpty()) Lote(
                id = 1,
                producto = state.producto.trim(),
                ingrediente = state.ingrediente.trim(),
                cantidad = state.cantidad.replace(',', '.').toDouble(),
                unidad = state.unidad.trim().lowercase(),
                caducidad = requireNotNull(state.caducidad),
                compartido = state.compartido,
                etiquetas = state.etiquetas,
                apertura = state.apertura,
                diasTrasAbrir = state.diasTrasAbrir.toIntOrNull()
            ) else null
            state = state.copy(mostrarErrores = true, loteGuardado = lote)
            if (lote != null) onGuardar(lote)
        }
    )
    AnadirLoteContent(
        state = state,
        eventos = eventos,
        errores = if (state.mostrarErrores) validarLote(state) else emptyMap(),
        scrollState = scrollState,
        modifier = modifier
    )

    if (fechaActiva != null) {
        val fecha = if (fechaActiva == FechaLote.Caducidad) state.caducidad else state.apertura
        val calendario = rememberDatePickerState(initialSelectedDateMillis = fecha)
        DialogoFecha(
            estado = calendario,
            onConfirmar = {
                actualizar(if (fechaActiva == FechaLote.Caducidad) state.copy(caducidad = it)
                    else state.copy(apertura = it))
                fechaActiva = null
            },
            onCancelar = { fechaActiva = null }
        )
    }
}

/**
 * Dibuja el alta de un lote sin gestionar sus datos internamente.
 *
 * Ejemplo: `AnadirLoteContent(state, eventos, errores, scrollState)`.
 *
 * @param state Valores actuales del formulario y resultado del guardado en memoria.
 * @param eventos Callbacks que actualizan los valores o solicitan acciones.
 * @param errores Mensajes de validación por campo.
 * @param scrollState Posición de desplazamiento gestionada por la pantalla.
 * @param modifier Tamaño y posición de la pantalla.
 */
@Composable
fun AnadirLoteContent(
    state: LoteState,
    eventos: LoteEvents,
    errores: Map<String, String>,
    scrollState: ScrollState,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.background(MaterialTheme.colorScheme.background)) {
        val apilarCantidadUnidad = maxWidth < 360.dp || LocalDensity.current.fontScale > 1.3f
        Column(
            modifier = Modifier.fillMaxSize()
                .imePadding().verticalScroll(scrollState).padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            CabeceraPantalla("CUIDA LO QUE TIENES", "Añadir alimento", "Cada envase cuenta. Guarda sus datos.")
            SeccionFormulario("Producto", icono = R.drawable.ic_alimento) {
                CampoTexto(state.producto, "Producto", R.drawable.ic_alimento, eventos.onProductoChange,
                    Modifier.fillMaxWidth(), errores["producto"])
                CampoTexto(state.ingrediente, "Ingrediente genérico", R.drawable.ic_ingrediente,
                    eventos.onIngredienteChange, Modifier.fillMaxWidth(), errores["ingrediente"])
                if (apilarCantidadUnidad) {
                    CampoTexto(state.cantidad, "Cantidad", R.drawable.ic_cantidad, eventos.onCantidadChange,
                        Modifier.fillMaxWidth(), errores["cantidad"], KeyboardType.Decimal)
                    SelectorUnidad(state.unidad, state.unidadesExpandidas, eventos.onUnidadMenuChange,
                        eventos.onUnidadChange, Modifier.fillMaxWidth(), errores["unidad"])
                } else {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        CampoTexto(state.cantidad, "Cantidad", R.drawable.ic_cantidad, eventos.onCantidadChange,
                            Modifier.weight(1f), errores["cantidad"], KeyboardType.Decimal)
                        SelectorUnidad(state.unidad, state.unidadesExpandidas, eventos.onUnidadMenuChange,
                            eventos.onUnidadChange, Modifier.weight(1f), errores["unidad"])
                    }
                }
                Text("Unidades, gramos, kilogramos, mililitros o litros.",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            SeccionFormulario("Fechas", icono = R.drawable.ic_calendario) {
                CampoFecha(state.caducidad, "Caducidad", eventos.onAbrirCaducidad,
                    Modifier.fillMaxWidth(), errores["caducidad"])
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                FlowRow(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Después de abrir", style = MaterialTheme.typography.titleSmall)
                    Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.background) {
                        Text("Opcional", Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                CampoFecha(state.apertura, "Fecha de apertura", eventos.onAbrirApertura,
                    Modifier.fillMaxWidth(), errores["apertura"])
                if (state.apertura != null) {
                    TextButton(onClick = eventos.onQuitarApertura) { Text("Quitar fecha de apertura") }
                }
                CampoTexto(state.diasTrasAbrir, "Días para consumir tras abrir", R.drawable.ic_reloj,
                    eventos.onDiasChange, Modifier.fillMaxWidth(), errores["dias"], KeyboardType.Number)
            }
            SeccionFormulario("Uso y disponibilidad", icono = R.drawable.ic_compartido) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Compartido con el piso", style = MaterialTheme.typography.titleSmall)
                        Text(if (state.compartido) "Inventario compartido" else "Inventario personal",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = state.compartido, onCheckedChange = eventos.onCompartidoChange,
                        modifier = Modifier.semantics { contentDescription = "Compartido con el piso" })
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Text("Etiquetas de uso", style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                SelectorEtiquetas(etiquetasLote, state.etiquetas, eventos.onEtiquetaChange, Modifier.fillMaxWidth())
            }
            BotonGuardar("Guardar lote", eventos.onGuardar)
            if (errores.isNotEmpty()) {
                Text("Revisa los campos indicados antes de guardar.", color = MaterialTheme.colorScheme.error)
            }
            if (state.loteGuardado != null) {
                Text("Lote guardado en memoria.", color = MaterialTheme.colorScheme.primary)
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
private fun AnadirLotePreview() {
    NextBiteTheme {
        AnadirLoteContent(
            state = LoteState(producto = "Leche", ingrediente = "Leche", cantidad = "1",
                unidad = "l", caducidad = fechaDentroDe(3), etiquetas = listOf("Desayuno")),
            eventos = LoteEvents({}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}),
            errores = emptyMap(),
            scrollState = rememberScrollState()
        )
    }
}
