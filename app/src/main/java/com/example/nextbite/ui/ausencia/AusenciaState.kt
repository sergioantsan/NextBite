package com.example.nextbite.ui.ausencia

import com.example.nextbite.data.Ausencia
import com.example.nextbite.data.fechaDentroDe

data class AusenciaState(
    val id: Int,
    val salida: Long?,
    val regreso: Long?,
    val mostrarErrores: Boolean = false,
    val ausenciaGuardada: Ausencia? = null
)

data class AusenciaEvents(
    val onAbrirSalida: () -> Unit,
    val onAbrirRegreso: () -> Unit,
    val onGuardar: () -> Unit
)

fun validarAusencia(state: AusenciaState): Map<String, String> {
    val errores = mutableMapOf<String, String>()
    if (state.salida == null) errores["salida"] = "Selecciona la salida"
    else if (state.salida < fechaDentroDe(0)) errores["salida"] = "La salida debe ser hoy o posterior"
    if (state.regreso == null) errores["regreso"] = "Selecciona el regreso"
    else if (state.salida != null && state.regreso <= state.salida) {
        errores["regreso"] = "El regreso debe ser posterior a la salida"
    }
    return errores
}
