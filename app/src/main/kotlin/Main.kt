import kotlinx.coroutines.delay

suspend fun main() {
    // 1. Crear catálogo
    val catalogo = listOf(
        LibroFisico("Percy Jackson", "Rick Riordan", 13990.0, 7, true),
        LibroFisico("El psicoanalista", "John Katzenbach", 14990.0, 7, false),
        LibroFisico("El hombre invisible", "H.G. Wells", 12990.0, 5, true),
        LibroDigital("Harry Potter y las Reliquias de la Muerte", "J.K. Rowling", 9990.0, 3, true),
        LibroDigital("Siddharta", "Hermann Hesse", 8990.0, 2, true),
        LibroDigital("Un mundo feliz", "Aldous Huxley", 10990.0, 2, false)
    )

    // 2. Mostrar catálogo
    println("=== SISTEMA BOOKSMART ===")
    println("Catálogo disponible:")
    catalogo.forEachIndexed { i, libro ->
        val tipo = if (libro is LibroFisico) "Físico" else "Digital"
        val extra = when {
            libro is LibroFisico && !libro.permitePrestar -> " + Referencia: NO SE PRESTA"
            libro is LibroDigital && libro.tieneDRM -> " + DRM"
            else -> ""
        }
        println("${i + 1}. ${libro.titulo} = $${"%.0f".format(libro.precioBase)} ($tipo$extra)")
    }

    // 3. Selección de libros con validación
    var librosSeleccionados: List<Libro> = emptyList()
    while (librosSeleccionados.isEmpty()) {
        println("\nSeleccione libros para préstamo (números separados por coma):")
        val input = readLine() ?: ""

        val indicesValidos = input.split(",").mapNotNull { raw ->
            val index = raw.trim().toIntOrNull()
            when {
                index == null -> {
                    println("'$raw' no es un número válido.")
                    null
                }
                index < 1 || index > catalogo.size -> {
                    println("Libro #$index no está disponible en el catálogo.")
                    null
                }
                else -> index - 1
            }
        }

        val seleccionados = indicesValidos.mapNotNull { catalogo.getOrNull(it) }

        librosSeleccionados = seleccionados.filter {
            if (it is LibroFisico && !it.permitePrestar) {
                println("El libro '${it.titulo}' es de referencia y no puede ser prestado.")
                false
            } else true
        }

        if (librosSeleccionados.isEmpty()) {
            println("No se seleccionó ningún libro válido para préstamo. Intenta nuevamente.")
        }
    }

    // 4. Crear préstamos con estado inicial Pendiente
    val prestamos = librosSeleccionados.map {
        Prestamo(it, "2025-09-27", EstadoPrestamo.Pendiente)
    }

    // 5. Tipo de usuario con validación
    var tipoUsuario: Int? = null
    while (tipoUsuario == null) {
        println("\nTipo de usuario (1 = Estudiante, 2 = Docente, 3 = Externo):")
        val input = readLine()?.toIntOrNull()
        if (input in 1..3) tipoUsuario = input
        else println("Opción inválida. Ingresa 1, 2 o 3.")
    }

    val nombreUsuario = when (tipoUsuario) {
        1 -> "Estudiante"
        2 -> "Docente"
        else -> "Externo"
    }

    val porcentajeDescuento = when (tipoUsuario) {
        1 -> 15
        2 -> 10
        else -> 0
    }

    // 6. Días de retraso con validación
    var diasRetraso: Int? = null
    while (diasRetraso == null) {
        println("\n¿Cuántos días de retraso tuviste en la devolución?")
        val input = readLine()?.toIntOrNull()
        if (input != null && input >= 0) diasRetraso = input
        else println("Ingresa un número válido de días (0 o más).")
    }

    // 7. Calcular valores
    val subtotal = librosSeleccionados.sumOf { it.precioFinal() }
    val descuento = GestorPrestamos.aplicarDescuento(subtotal, porcentajeDescuento)
    val multa = GestorPrestamos.calcularMulta(diasRetraso)

    // 8. Simular entrega y actualizar estado
    println("\nProcesando préstamo...")

    prestamos.forEachIndexed { i, prestamo ->
        println("\nLibro ${i + 1}: ${prestamo.libro.titulo}")

        prestamo.estado = EstadoPrestamo.Pendiente
        println("Estado: Pendiente")
        delay(1000)

        println("Validando disponibilidad...")
        delay(2000)

        println("Activando entrega o retiro físico...")
        delay(2000)

        prestamo.estado = EstadoPrestamo.Prestado
        println("Estado actualizado: Prestado")
    }

    println("\nTodos los libros fueron procesados correctamente.")

    // 9. Mostrar resumen
    println("\n=== RESUMEN DEL PRÉSTAMO ===")
    println(nombreUsuario)
    prestamos.forEach {
        println("------------------------------------------------------------")
        it.mostrarResumen()
        println("Plazo permitido: ${it.libro.diasDePrestamo} días")
        it.procesarEstado()
        println("------------------------------------------------------------")
    }

    GestorPrestamos.mostrarResumenFinal(subtotal, descuento, multa)
    println("Tiempo estimado para retiro/activación digital: 3 días hábiles.")
}
