
//Clase prestamo con sus parametros
//Dejamos estado como var para que permita cambiar de estado, de pendiente a prestado por ejemplo.
class Prestamo(
    val libro : Libro,
    val fechaPrestamo: String,
    var estado: EstadoPrestamo
){
//En esta función imprimimos un resumen del prestamo
    fun mostrarResumen() {
        println("Libro: ${libro.titulo} (${libro.categoria})")
        println("Fecha: $fechaPrestamo")
        println("Estado: ${estado::class.simpleName}")
    }

// En esta funcion dejamos un mensaje especifico dependiendo de su estado y en caso de error.
    fun procesarEstado() {
        when (estado) {
            is EstadoPrestamo.Pendiente -> println("El préstamo está pendiente.")
            is EstadoPrestamo.Prestado -> println("El libro está actualmente prestado.")
            is EstadoPrestamo.Devuelto -> println("El libro fue devuelto correctamente.")
            is EstadoPrestamo.Error -> println("Error: ${(estado as EstadoPrestamo.Error).msg}")
        }
    }
}