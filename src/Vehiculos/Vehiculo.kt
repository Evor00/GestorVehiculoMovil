package vehiculos

// Clase abstracta
abstract class Vehiculo(
    open var marca: String,
    open var modelo: String,
    open var anio: Int
) {
    abstract fun descripcion(): String
}
