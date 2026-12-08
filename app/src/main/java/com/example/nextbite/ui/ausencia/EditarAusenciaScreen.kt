package com.example.nextbite.ui.ausencia

import android.content.res.Configuration
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.R
import com.example.nextbite.data.Ausencia
import com.example.nextbite.data.ausenciaDePrueba
import com.example.nextbite.data.fechaDentroDe
import com.example.nextbite.ui.components.BotonGuardar
import com.example.nextbite.ui.components.CabeceraPantalla
import com.example.nextbite.ui.components.CampoFecha
import com.example.nextbite.ui.components.DialogoFecha
import com.example.nextbite.ui.components.SeccionFormulario
import com.example.nextbite.ui.theme.NextBiteTheme

private enum class FechaAusencia { Salida, Regreso }

/**
 * Gestiona la edición del registro obtenido mediante el ID de la ruta.
 * Conserva la selección provisional de los calendarios fuera del contenido visual.
 *
 * Ejemplo: `EditarAusenciaScreen(ausencia, onGuardar = actualizarAusencia)`.
 * @param ausencia Registro simulado que corresponde al argumento de navegación.
 * @param onGuardar Recibe la ausencia cuando las fechas son válidas.
 * @param modifier Tamaño y posición del formulario.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarAusenciaScreen(ausencia: Ausencia, onGuardar: (Ausencia) -> Unit, modifier: Modifier = Modifier) {
    var state by remember(ausencia.id) { mutableStateOf(AusenciaState(ausencia.id, ausencia.salida, ausencia.regreso)) }
    var fechaActiva by remember { mutableStateOf<FechaAusencia?>(null) }
    val scrollState = rememberScrollState()
    // Una ausencia que ya empezó no se puede editar según los requisitos de NextBite.
    val editable = ausencia.salida >= fechaDentroDe(0)
    val eventos = AusenciaEvents(
        onAbrirSalida = { if (editable) fechaActiva = FechaAusencia.Salida },
        onAbrirRegreso = { if (editable) fechaActiva = FechaAusencia.Regreso },
        onGuardar = {
            val errores = validarAusencia(state)
            val guardada = if (editable && errores.isEmpty()) Ausencia(
                state.id, requireNotNull(state.salida), requireNotNull(state.regreso)
            ) else null
            state = state.copy(mostrarErrores = true, ausenciaGuardada = guardada)
            if (guardada != null) onGuardar(guardada)
        }
    )
    EditarAusenciaContent(state, eventos,
        if (state.mostrarErrores) validarAusencia(state) else emptyMap(), scrollState, editable, modifier)

    if (fechaActiva != null) {
        val fecha = if (fechaActiva == FechaAusencia.Salida) state.salida else state.regreso
        val calendario = rememberDatePickerState(initialSelectedDateMillis = fecha)
        DialogoFecha(
            estado = calendario,
            onConfirmar = {
                state = if (fechaActiva == FechaAusencia.Salida) state.copy(salida = it, ausenciaGuardada = null)
                    else state.copy(regreso = it, ausenciaGuardada = null)
                fechaActiva = null
            },
            onCancelar = { fechaActiva = null }
        )
    }
}

/**
 * Formulario visual para modificar las fechas de una ausencia existente.
 *
 * Ejemplo: `EditarAusenciaContent(state, eventos, errores, scrollState, editable = true)`.
 *
 * @param state Identificador y fechas actuales.
 * @param eventos Solicitudes de apertura de calendarios y guardado.
 * @param errores Mensajes por campo que calcula la pantalla.
 * @param scrollState Posición de desplazamiento externa.
 * @param editable Indica si la ausencia todavía admite cambios.
 * @param modifier Tamaño y posición de la pantalla.
 */
@Composable
fun EditarAusenciaContent(
    state: AusenciaState,
    eventos: AusenciaEvents,
    errores: Map<String, String>,
    scrollState: ScrollState,
    editable: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState).padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        CabeceraPantalla("ORGANIZA TUS FECHAS", "Tu próxima ausencia", "¿Cuándo estarás fuera de casa?")
        Box(Modifier.fillMaxWidth().padding(vertical = 4.dp), contentAlignment = Alignment.Center) {
            Box(Modifier.size(96.dp).clip(RoundedCornerShape(30.dp))
                .background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) {
                Icon(painterResource(R.drawable.ic_calendario), contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
            }
        }
        SeccionFormulario("Días fuera de casa") {
            CampoFecha(state.salida, "Fecha de salida", eventos.onAbrirSalida,
                Modifier.fillMaxWidth(), errores["salida"])
            CampoFecha(state.regreso, "Fecha de regreso", eventos.onAbrirRegreso,
                Modifier.fillMaxWidth(), errores["regreso"])
        }
        BotonGuardar("Guardar cambios", eventos.onGuardar, habilitado = editable)
        if (!editable) Text("Esta ausencia ya ha comenzado y no se puede modificar.")
        if (errores.isNotEmpty()) {
            Text("Revisa las fechas antes de guardar.", color = MaterialTheme.colorScheme.error)
        }
        if (state.ausenciaGuardada != null) {
            Text("Ausencia actualizada en memoria.", color = MaterialTheme.colorScheme.primary)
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
private fun EditarAusenciaPreview() {
    val ausencia = ausenciaDePrueba()
    NextBiteTheme {
        EditarAusenciaContent(AusenciaState(ausencia.id, ausencia.salida, ausencia.regreso),
            AusenciaEvents({}, {}, {}), emptyMap(), rememberScrollState(), editable = true)
    }
}
