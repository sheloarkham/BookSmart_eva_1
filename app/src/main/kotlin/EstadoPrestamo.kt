
//Aca creamos una clase sellada donde le decimos que un préstamo solo puede estar en uno de estos cuatro estados. Nada más.”
sealed class EstadoPrestamo{
    object Pendiente : EstadoPrestamo()
    object Prestado : EstadoPrestamo()
    object Devuelto : EstadoPrestamo()
    //data es una clase especial que guarda datos
    data class Error(val msg: String) : EstadoPrestamo()
    //Nos permite crear un estado de error con un mensaje personalizado.
}