// ===============================
// PRÁCTICA 06 - CLASES ESPECIALES EN KOTLIN
// IDS-368 Programación de Dispositivos Móviles I
// UNICDA 2026
// ===============================


// ====================================================
// EJERCICIO 1 - DATA CLASS: GESTOR DE TAREAS
// ====================================================

enum class Prioridad {
    BAJA,
    MEDIA,
    ALTA,
    CRITICA
}

data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String = "",
    val prioridad: Prioridad = Prioridad.MEDIA,
    val completada: Boolean = false,
) {

    fun resumen(): String {
        return "[${if (completada) "X" else " "}] #$id $titulo (${prioridad.name})"
    }
}

fun ejecutarEjercicio1() {

    println("\n==============================")
    println("EJERCICIO 1 - GESTOR DE TAREAS")
    println("==============================")

    var tarea1 = Tarea(
        id = 1,
        titulo = "Instalar Android Studio",
        prioridad = Prioridad.ALTA
    )

    val tarea2 = Tarea(
        id = 2,
        titulo = "Crear repositorio GitHub"
    )

    var tarea3 = Tarea(
        id = 3,
        titulo = "Completar Práctica 1",
        prioridad = Prioridad.CRITICA
    )

    // copy()

    tarea1 = tarea1.copy(completada = true)

    tarea3 = tarea3.copy(completada = true)

    val tareas = listOf(
        tarea1,
        tarea2,
        tarea3
    )

    println("\n=== LISTA DE TAREAS ===")

    tareas.forEach {
        println(it.resumen())
    }

    // Desestructuración

    val (id, titulo, _, prioridad, completada) = tarea2

    println("\nDesestructuración:")
    println("Tarea $id")
    println("Título: $titulo")
    println("Prioridad: $prioridad")
    println("Completada: $completada")

    // TODO completado:
    // Mostrar tareas pendientes ordenadas por prioridad

    val pendientes = tareas
        .filter { !it.completada }
        .sortedByDescending { it.prioridad.ordinal }

    println("\n=== TAREAS PENDIENTES ===")

    pendientes.forEach {
        println(it.resumen())
    }
}


// ====================================================
// EJERCICIO 2 - SEALED CLASS
// ====================================================

sealed class Resultado<out T> {

    data class Exito<T>(
        val datos: T
    ) : Resultado<T>()

    data class Error(
        val mensaje: String,
        val codigo: Int = 0
    ) : Resultado<Nothing>()

    object Cargando : Resultado<Nothing>()
}


// Simulación API

fun obtenerEstudiante(id: Int): Resultado<String> {

    return when (id) {

        1 -> Resultado.Exito(
            "Ana López — Ing. Software"
        )

        2 -> Resultado.Exito(
            "Carlos Ruiz — Ing. Software"
        )

        0 -> Resultado.Cargando

        else -> Resultado.Error(
            "Estudiante $id no encontrado",
            404
        )
    }
}


fun manejarResultado(resultado: Resultado<String>) {

    when (resultado) {

        is Resultado.Exito -> {
            println("Éxito: ${resultado.datos}")
        }

        is Resultado.Error -> {
            println("Error ${resultado.codigo}: ${resultado.mensaje}")
        }

        Resultado.Cargando -> {
            println("Cargando...")
        }
    }
}


// TODO: EstadoConexion

sealed class EstadoConexion {

    object Conectado : EstadoConexion()

    object Desconectado : EstadoConexion()

    data class Reconectando(
        val intentos: Int
    ) : EstadoConexion()
}


fun mostrarEstadoConexion(estado: EstadoConexion) {

    when (estado) {

        EstadoConexion.Conectado -> {
            println("✓ Conexión establecida.")
        }

        EstadoConexion.Desconectado -> {
            println("✗ Sin conexión a Internet.")
        }

        is EstadoConexion.Reconectando -> {
            println("↻ Intentando reconectar... Intento #${estado.intentos}")
        }
    }
}


fun ejecutarEjercicio2() {

    println("\n==============================")
    println("EJERCICIO 2 - SEALED CLASS")
    println("==============================")

    listOf(1, 2, 0, 99).forEach { id ->

        print("ID $id → ")

        manejarResultado(
            obtenerEstudiante(id)
        )
    }

    println("\n=== ESTADOS DE CONEXIÓN ===")

    val estados = listOf(

        EstadoConexion.Conectado,

        EstadoConexion.Desconectado,

        EstadoConexion.Reconectando(1),

        EstadoConexion.Reconectando(2)

    )

    estados.forEach {

        mostrarEstadoConexion(it)

    }
}


// ====================================================
// EJERCICIO 3 - COMPANION OBJECT
// ====================================================

class Producto private constructor(

    val codigo: String,

    val nombre: String,

    val precio: Double,

    val categoria: String

) {

    companion object {

        const val IMPUESTO = 0.18

        private var contador = 0


        // Factory Method

        fun crear(

            nombre: String,

            precio: Double,

            categoria: String

        ): Producto {

            contador++

            val codigo = "PROD-${contador.toString().padStart(4, '0')}"

            return Producto(

                codigo,

                nombre,

                precio,

                categoria

            )
        }


        fun totalProductosCreados(): Int {

            return contador
        }


        // TODO completado

        fun buscarPorCategoria(

            productos: List<Producto>,

            cat: String

        ): List<Producto> {

            return productos.filter {

                it.categoria.equals(

                    cat,

                    ignoreCase = true

                )
            }
        }
    }


    val precioConImpuesto: Double

        get() = precio * (1 + IMPUESTO)


    override fun toString(): String {

        return "[$codigo] $nombre | RD$ %.2f (+ IVA: RD$ %.2f)"
            .format(precio, precioConImpuesto)
    }
}


fun ejecutarEjercicio3() {

    println("\n==============================")
    println("EJERCICIO 3 - COMPANION OBJECT")
    println("==============================")

    val p1 = Producto.crear(

        "Samsung Galaxy A55",

        22000.0,

        "Smartphones"

    )

    val p2 = Producto.crear(

        "Funda protectora",

        850.0,

        "Accesorios"

    )

    val p3 = Producto.crear(

        "Audífonos Bluetooth",

        3200.0,

        "Accesorios"

    )

    val productos = listOf(

        p1,

        p2,

        p3

    )

    productos.forEach {

        println(it)

    }

    println(
        "\nTotal de productos creados: ${
            Producto.totalProductosCreados()
        }"
    )

    println("\n=== PRODUCTOS DE ACCESORIOS ===")

    val accesorios = Producto.buscarPorCategoria(

        productos,

        "Accesorios"

    )

    accesorios.forEach {

        println(it)

    }
}


// ====================================================
// MAIN PRINCIPAL
// ====================================================

fun main() {

    ejecutarEjercicio1()

    ejecutarEjercicio2()

    ejecutarEjercicio3()

}