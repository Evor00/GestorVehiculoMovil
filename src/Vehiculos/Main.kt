package vehiculos

fun main() {
    println("===== Gestión de Vehículos =====")

    val coche1 = Coche("Toyota", "Corolla", 2020, 4)
    val moto1 = Moto("Yamaha", "MT-07", 2022, "Deportiva")

    // Mostrar descripción
    println(coche1.descripcion())
    println(moto1.descripcion())

    // Usar interfaz
    coche1.conducir()
    moto1.conducir()

    // Polimorfismo con lista de Vehiculos
    val vehiculos: List<Vehiculo> = listOf(coche1, moto1)
    println("\nListado de Vehículos:")
    for (v in vehiculos) {
        println(v.descripcion())
    }
}
