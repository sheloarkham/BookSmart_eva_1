//Clase que hereda atributos de la clase Libro
class LibroDigital (titulo: String,
                    autor: String,
                    precioBase: Double,
                    diasDePrestamo: Int,
                    val tieneDRM: Boolean

):Libro(titulo, autor, precioBase, diasDePrestamo,"Digital") {

    //DRM: puede tener restricciones de descarga (DRM - Digital Rights Management 
    override fun precioFinal(): Double{
        //Si tiene DRM,se aplica un interes de 15% y sino solo devuelve el precio base
        return if(tieneDRM) precioBase * 1.15 else precioBase
    }
}