package com.example.nextbite.ui.lote

import com.example.nextbite.data.Lote
import com.example.nextbite.data.fechaDentroDe
import com.example.nextbite.data.unidadesLote

data class LoteState(
    val producto: String = "",
    val ingrediente: String = "",
    val cantidad: String = "",
    val unidad: String = "ud",
    val caducidad: Long? = null,
    val apertura: Long? = null,
    val diasTrasAbrir: String = "",
    val compartido: Boolean = false,
    val etiquetas: List<String> = emptyList(),
    val mostrarErrores: Boolean = false,
    val loteGuardado: Lote? = null,
    val unidadesExpandidas: Boolean = false
)

data class LoteEvents(
    val onProductoChange: (String) -> Unit,
    val onIngredienteChange: (String) -> Unit,
    val onCantidadChange: (String) -> Unit,
    val onUnidadChange: (String) -> Unit,
    val onAbrirCaducidad: () -> Unit,
    val onAbrirApertura: () -> Unit,
    val onQuitarApertura: () -> Unit,
    val onDiasChange: (String) -> Unit,
    val onCompartidoChange: (Boolean) -> Unit,
    val onEtiquetaChange: (String) -> Unit,
    val onGuardar: () -> Unit,
    val onUnidadMenuChange: (Boolean) -> Unit = {}
)

fun validarLote(state: LoteState): Map<String, String> {
    val errores = mutableMapOf<String, String>()
    if (state.producto.isBlank()) errores["producto"] = "Indica el producto"
    if (state.ingrediente.isBlank()) errores["ingrediente"] = "Indica el ingrediente"
    val cantidad = state.cantidad.replace(',', '.').toDoubleOrNull()
    if (cantidad == null || !cantidad.isFinite() || cantidad <= 0) {
        errores["cantidad"] = "Introduce una cantidad mayor que cero"
    }
    if (state.unidad.trim().lowercase() !in unidadesLote) {
        errores["unidad"] = "Usa ud, g, kg, ml o l"
    }
    if (state.caducidad == null) errores["caducidad"] = "Selecciona la caducidad"
    if (state.apertura != null) {
        if (state.apertura > fechaDentroDe(0)) errores["apertura"] = "La apertura no puede ser futura"
        val dias = state.diasTrasAbrir.toIntOrNull()
        if (dias == null || dias <= 0) errores["dias"] = "Introduce días enteros mayores que cero"
    } else if (state.diasTrasAbrir.isNotBlank()) {
        errores["apertura"] = "Selecciona la fecha de apertura"
    }
    return errores
}
