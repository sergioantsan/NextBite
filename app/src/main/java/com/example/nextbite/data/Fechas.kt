package com.example.nextbite.data

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// DatePicker representa cada día a las 00:00 UTC. También se usa ese formato
// al comparar y mostrar fechas para evitar cambios de día por el huso horario.
fun fechaDentroDe(dias: Int): Long {
    val madrid = Calendar.getInstance(TimeZone.getTimeZone("Europe/Madrid"))
    val fecha = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
    fecha.clear()
    fecha.set(madrid.get(Calendar.YEAR), madrid.get(Calendar.MONTH), madrid.get(Calendar.DAY_OF_MONTH))
    fecha.add(Calendar.DAY_OF_MONTH, dias)
    return fecha.timeInMillis
}

fun mostrarFecha(fecha: Long?): String {
    if (fecha == null) return ""
    val formato = SimpleDateFormat("dd/MM/yyyy", Locale.forLanguageTag("es-ES"))
    formato.timeZone = TimeZone.getTimeZone("UTC")
    return formato.format(Date(fecha))
}
