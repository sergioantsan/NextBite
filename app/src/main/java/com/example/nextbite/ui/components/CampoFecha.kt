package com.example.nextbite.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nextbite.R
import com.example.nextbite.data.fechaDentroDe
import com.example.nextbite.data.mostrarFecha
import com.example.nextbite.ui.theme.NextBiteTheme

/**
 * Campo de solo lectura que solicita abrir el calendario al pulsarlo.
 *
 * Ejemplo: `CampoFecha(fecha, "Caducidad", onAbrir = abrirCalendario)`.
 *
 * @param fecha Día seleccionado en milisegundos UTC, o null si está vacío.
 * @param etiqueta Nombre del campo, por ejemplo "Caducidad".
 * @param onAbrir Solicita a la pantalla mostrar su DatePickerDialog.
 * @param modifier Tamaño y posición del campo.
 * @param error Mensaje de validación opcional.
 */
@Composable
fun CampoFecha(
    fecha: Long?,
    etiqueta: String,
    onAbrir: () -> Unit,
    modifier: Modifier = Modifier,
    error: String? = null
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(etiqueta, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Box {
            OutlinedTextField(
                value = mostrarFecha(fecha),
                onValueChange = {},
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant),
                leadingIcon = { Icon(painterResource(R.drawable.ic_calendario), contentDescription = null) },
                readOnly = true,
                singleLine = true,
                isError = error != null,
                supportingText = error?.let { mensaje -> { Text(mensaje) } },
                modifier = Modifier.fillMaxWidth().clearAndSetSemantics {}
            )
            Spacer(
                Modifier.matchParentSize()
                    .clickable(role = Role.Button, onClick = onAbrir)
                    .semantics {
                        contentDescription = "$etiqueta: ${mostrarFecha(fecha).ifEmpty { "Sin seleccionar" }}" +
                            (error?.let { ". $it" } ?: "")
                    }
            )
        }
    }
}

/**
 * Calendario reutilizable cuyo estado pertenece a la pantalla.
 *
 * Ejemplo: `DialogoFecha(estadoCalendario, onConfirmar = aceptarFecha, onCancelar = cerrarCalendario)`.
 *
 * @param estado Selección provisional del calendario.
 * @param onConfirmar Devuelve el día aceptado. Cancelar no cambia el formulario.
 * @param onCancelar Cierra el diálogo sin aceptar la selección provisional.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialogoFecha(estado: DatePickerState, onConfirmar: (Long) -> Unit, onCancelar: () -> Unit) {
    DatePickerDialog(
        onDismissRequest = onCancelar,
        confirmButton = {
            TextButton(
                onClick = { estado.selectedDateMillis?.let(onConfirmar) },
                enabled = estado.selectedDateMillis != null
            ) { Text("Aceptar") }
        },
        dismissButton = { TextButton(onClick = onCancelar) { Text("Cancelar") } }
    ) {
        DatePicker(state = estado, showModeToggle = false)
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
private fun CampoFechaPreview() {
    NextBiteTheme { CampoFecha(fechaDentroDe(3), "Caducidad", {}) }
}

@OptIn(ExperimentalMaterial3Api::class)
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
private fun DialogoFechaPreview() {
    NextBiteTheme {
        DialogoFecha(rememberDatePickerState(initialSelectedDateMillis = fechaDentroDe(3)), {}, {})
    }
}
