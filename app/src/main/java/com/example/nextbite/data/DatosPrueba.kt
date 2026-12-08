package com.example.nextbite.data

val etiquetasLote = listOf("Desayuno", "Comida", "Cena")

fun ausenciaDePrueba() = Ausencia(1, fechaDentroDe(2), fechaDentroDe(5))

fun lotesDePrueba() = listOf(
    Lote(1, "Leche", "Leche", 1.0, "l", fechaDentroDe(2), true, listOf("Desayuno")),
    Lote(2, "Tomates", "Tomate", 500.0, "g", fechaDentroDe(3), false, listOf("Comida", "Cena")),
    Lote(3, "Yogur natural", "Yogur", 4.0, "ud", fechaDentroDe(7), false, listOf("Desayuno")),
    Lote(4, "Arroz", "Arroz", 1.0, "kg", fechaDentroDe(90), true, listOf("Comida"))
)
