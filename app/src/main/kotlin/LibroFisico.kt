//clase que hereda de la clase Libro
class LibroFisico (titulo: String,
                   autor: String,
                   precioBase: Double,
                   diasDePrestamo: Int,
                   val permitePrestar: Boolean

//Aca le digo “Inicializa el Libro base con estos datos, y además agrega lo que es exclusivo de LibroFisico.”
): Libro(titulo,autor,precioBase, diasDePrestamo, "Fisico"){

    //Le doy a esta clase su propia version del metodo
    override fun  precioFinal(): Double {
        //“Si el atributo permitePrestar es true, entonces devuelvo el precioBase del libro
        return if (permitePrestar) precioBase
        //Si es false, devuelvo 0.0, porque el libro no se puede prestar y por lo tanto no tiene costo.”
        else 0.0


    }

}
