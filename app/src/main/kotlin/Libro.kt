//Creamos la clase libro con open para que las clases hijos puedan heredar sus atributos
open class Libro (val titulo: String,
                  val autor: String,
                  val precioBase: Double,
                  val diasDePrestamo: Int,
                  val categoria: String
){
    //Aca basicamente hacemos que el precio del libro se transforme a Double.
    open fun  precioFinal(): Double = precioBase.toDouble()
    }





