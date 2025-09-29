object GestorPrestamos {

    //Si el usuario se atraso en devolver el libro, se le cobra una multa de $500 pesos por día.
    fun calcularMulta(diasRetraso: Int): Double = if (diasRetraso > 0) diasRetraso * 500.0 else 0.0

    //sirve para calcular cuánto se descuenta del monto total segun el porcentaje que le pases.
    fun aplicarDescuento(monto: Double, porcentaje: Int): Double = monto * porcentaje / 100

    //Muestra un resumen de los productos seleccionados
    //"%.0f".format(valor) Usamos esto para limitar los decimales que aparecen
    fun mostrarResumenFinal(subtotal: Double, descuento: Double, multa: Double, tipoUsuario: Int) {
        val total = subtotal - descuento + multa

        val motivoDescuento = when (tipoUsuario) {
            1 -> "Estudiante"
            2 -> "Docente"
            3 -> "Usuario externo"
            else -> "Usuario desconocido"
        }

        println("\nResumen Final:")
        println("Subtotal: $${"%.0f".format(subtotal)}")
        println("Descuento aplicado por ser $motivoDescuento: -$${"%.0f".format(descuento)}")
        println("Multa: +$${"%.0f".format(multa)}")
        println("Total a pagar: $${"%.0f".format(total)}")
    }

}
