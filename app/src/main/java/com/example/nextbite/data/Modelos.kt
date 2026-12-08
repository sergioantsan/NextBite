package com.example.nextbite.data

val unidadesLote = mapOf(
    "ud" to "Unidades", "g" to "Gramos", "kg" to "Kilogramos",
    "ml" to "Mililitros", "l" to "Litros"
)

data class Lote(
    val id: Int,
    val producto: String,
    val ingrediente: String,
    val cantidad: Double,
    val unidad: String,
    val caducidad: Long,
    val compartido: Boolean = false,
    val etiquetas: List<String> = emptyList(),
    val apertura: Long? = null,
    val diasTrasAbrir: Int? = null
)

data class Ausencia(val id: Int, val salida: Long, val regreso: Long)
