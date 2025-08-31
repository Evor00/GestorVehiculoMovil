package vehiculos

// Interfaz con comportamiento común
interface Conducible {
    fun conducir()
}

// Clase Coche que hereda de Vehiculo
class Coche(
    override var marca: String,
    override var modelo: String,
    override var anio: Int,
    var puertas: Int
) : Vehiculo(marca, modelo, anio), Conducible {

    override fun descripcion(): String {
        return "Auto: $marca $modelo ($anio) con $puertas puertas"
    }

    override fun conducir() {
        println("El coche $marca $modelo está en marcha 🚗")
    }
}

// Clase Moto que hereda de Vehiculo
class Moto(
    override var marca: String,
    override var modelo: String,
    override var anio: Int,
    var tipo: String
) : Vehiculo(marca, modelo, anio), Conducible {

    override fun descripcion(): String {
        return "Moto: $marca $modelo ($anio) tipo $tipo"
    }

    override fun conducir() {
        println("La moto $marca $modelo está recorriendo la ciudad 🏍️")
    }
}
