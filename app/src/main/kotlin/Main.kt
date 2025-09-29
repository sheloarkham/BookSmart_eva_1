//Importamos importar la función delay desde la librería de corrutinas de Kotlin
import kotlinx.coroutines.delay

//Dejamos main como suspend esto indica que una función puede pausar su ejecución sin bloquear el hilo y es parte del sistema de corrutinas, que permite escribir código asincrónico de forma limpia..
//
//Es parte del sistema de corrutinas, que permite escribir código asincrónico de forma limpia.
suspend fun main() {
    // 1. Crear catálogo
    //Creamos una lista inmutable, que contiene objetos de tipo fisico y digital
    //Cada libro tiene un atributo unico diferente al que hereda de la clase padre.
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
    //Aca recorremos el catalogo y mostramos cada libro con un numero y sus detalles
    catalogo.forEachIndexed { i, libro ->
        //Si libro es fisico muestra fisico y sino muestra digital
        val tipo = if (libro is LibroFisico) "Físico" else "Digital"
        //usamos la variable extra para guardar informacion adicional.
        val extra = when {
        //Aca usamos el when: “Si el libro es físico y no se puede prestar, entonces mostrar el texto: ‘+ Referencia: NO SE PRESTA’.
            libro is LibroFisico && !libro.permitePrestar -> " + Referencia: NO SE PRESTA"
            libro is LibroDigital && libro.tieneDRM -> " + DRM"
            else -> ""
        }
        //Imprime en pantalla los detalles de un libro, como estamos en una funcion forEach, el indice funciona
        println("${i + 1}. ${libro.titulo} = $${"%.0f".format(libro.precioBase)} ($tipo$extra)")
    }

    // 3. Selección de libros con validación
    var librosSeleccionados: List<Libro> = emptyList()

//Este while se ejecuta mientras no se haya seleccionado ningún libro válido.
    while (librosSeleccionados.isEmpty()) {
        println("\nSeleccione libros para préstamo (números separados por coma):")

        //Lee la entrada del usuario. Si no escribe nada, se asigna una cadena vacía para evitar errores.
        val input = readLine() ?: ""

        //El split divide el texto que escribió el usuario en partes, usando la coma como separador.
        //Convierte los números ingresados en índices válidos del catálogo.
        val indicesValidos = input.split(",").mapNotNull { raw ->
            val index = raw.trim().toIntOrNull()
            when {
                //Esto dice algo como: “Si no se pudo convertir el texto a número (por ejemplo, si el usuario escribió letras o símbolos), muestra un mensaje de error y descarta ese valor.”
                index == null -> {
                    println("'$raw' no es un número válido.")
                    null
                }
                //Verifica si el número está fuera del rango válido:
                index < 1 || index > catalogo.size -> {
                    println("Libro #$index no está disponible en el catálogo.")
                    null
                }
                else -> index - 1 //Ajusta el índice para acceder correctamente a la lista (base 0)
            }
        }

        //Obtiene los libros seleccionados según los índices válidos
        val seleccionados = indicesValidos.mapNotNull { catalogo.getOrNull(it) }

        //Clasifica los libros seleccionados en válidos e inválidos
        val librosValidos = mutableListOf<Libro>()

        seleccionados.forEach {
            //Si es físico y no se puede prestar, se descarta y se muestra el mensaje
            if (it is LibroFisico && !it.permitePrestar) {
                println("El libro '${it.titulo}' de ${it.autor} es de referencia y no puede ser prestado.")
            } else {2
                librosValidos.add(it)
            }
        }

        //Asigna los libros válidos a la lista principal
        librosSeleccionados = librosValidos

        //Muestra los libros válidos seleccionados
        if (librosSeleccionados.isNotEmpty()) {
            println("\nLibros seleccionados válidos para préstamo:")
            librosSeleccionados.forEach { println("- ${it.titulo} de ${it.autor} ") }
        }

        //Si no hay libros válidos, se muestra un mensaje por pantalla
        if (librosSeleccionados.isEmpty()) {
            println("No se seleccionó ningún libro válido para préstamo. Intenta nuevamente.")
        }
    }


    // 4. Crear préstamos con estado inicial Pendiente
    //Por cada libro (it), ejecuta el bloque { ... }
    //Con el map creamos una nueva lista en este caso con objeto prrstamo.
    val prestamos = librosSeleccionados.map {
        Prestamo(it, "2025-09-27", EstadoPrestamo.Pendiente)
    }

    // 5. Tipo de usuario con validación
    //Int? significa que la variable puede contener un número entero o el valor especial null.
    //= null es lo que la deja “vacía” al principio: no tiene un número asignado todavía.
    var tipoUsuario: Int? = null
    //
    //Se inicializa como null para que el ciclo while se active, se podria leer como que siga preguntando mientras el tipo de usuario no este definido.
    while (tipoUsuario == null) {
        println("\nTipo de usuario (1 = Estudiante, 2 = Docente, 3 = Externo):")
        //“Lee lo que el usuario escribió y, si es un número entero válido, guárdalo en input. Si no, guarda null.”
        val input = readLine()?.toIntOrNull()
        //Como tipoUsuario ya no es null, el ciclo while (tipoUsuario == null) termina.
        if (input in 1..3) tipoUsuario = input
        else println("Opción inválida. Ingresa 1, 2 o 3.")
    }

    //“El tipo de usuario ahora es el número que el usuario ingresó.”
    val nombreUsuario = when (tipoUsuario) {
        1 -> "Estudiante"
        2 -> "Docente"
        else -> "Externo"
    }

    //Asignamos un descuento segun el tipo de usuario
    val porcentajeDescuento = when (tipoUsuario) {
        1 -> 15
        2 -> 10
        else -> 0
    }

    // 6. Días de retraso con validación
    var diasRetraso: Int? = null
    while (diasRetraso == null) {
        println("\n¿Cuántos días de retraso tuviste en la devolución?")
        //Lee lo que el usuario escribe en consola.
        //Intenta convertirlo a número entero.
        //Si el usuario escribe letras, símbolos o deja vacío, devuelve null en vez de lanzar un error.
        val input = readLine()?.toIntOrNull()
        if (input != null && input >= 0) diasRetraso = input
        else println("Ingresa un número válido de días (0 o más).")
    }

    // 7. Calcular valores

// Calcula el subtotal sumando el precio final de cada libro seleccionado.
// Usa try-catch para manejar errores inesperados, como precios negativos o fallos internos.
    val subtotal = try {
        librosSeleccionados.sumOf { libro ->
            val precio = libro.precioFinal()
            //“Exijo que el precio sea mayor o igual a 0. Si no lo es, lanzo un error que dice: ‘El precio no puede ser negativo.’”
            require(precio >= 0) { "El precio no puede ser negativo." }
            precio
        }
    } catch (e: Exception) {
        println("Error al calcular el subtotal: ${e.message}")
        return
    }

// Aplica el porcentaje de descuento según el tipo de usuario.
// La función aplicarDescuento recibe el subtotal y el porcentaje, y devuelve el monto descontado.
// Se protege con try-catch por si el porcentaje es inválido o hay errores internos.
    val descuento = try {
        GestorPrestamos.aplicarDescuento(subtotal, porcentajeDescuento)
    } catch (e: Exception) {
        println("Error al aplicar descuento: ${e.message}")
        0.0
    }

// Calcula la multa total en base a los días de retraso.
// La función calcularMulta puede aplicar una tarifa fija por día o lógica escalonada.
// Se protege con try-catch por si los días son negativos o hay errores internos.
    val multa = try {
        GestorPrestamos.calcularMulta(diasRetraso)
    } catch (e: Exception) {
        println("Error al calcular multa: ${e.message}")
        0.0
    }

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

    GestorPrestamos.mostrarResumenFinal(subtotal, descuento, multa,tipoUsuario)
    println("Tiempo estimado para retiro/activación digital: 3 días hábiles.")
}
