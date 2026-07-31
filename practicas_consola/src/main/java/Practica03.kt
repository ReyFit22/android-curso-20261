
data class ResultadoValidacion(
    val esValido: Boolean,
    val mensaje: String
)

//---------------------------------------------------
// Ejercicio 1 - Null Safety
//---------------------------------------------------

fun validarUsuario(nombre: String?, email: String?): ResultadoValidacion {

    // Safe Call
    val nombreLimpio = nombre?.trim()

    // Elvis Operator
    val longitudNombre = nombreLimpio?.length ?: 0

    if (longitudNombre < 3) {
        return ResultadoValidacion(false, "Nombre muy corto o vacío")
    }

    // Validación del email
    val emailValido = email?.contains("@") ?: false

    if (!emailValido) {
        return ResultadoValidacion(false, "Email inválido")
    }

    return ResultadoValidacion(
        true,
        "Usuario '$nombreLimpio' registrado correctamente"
    )
}

fun ejecutarEjercicio4() {

    println("======================================")
    println("EJERCICIO 1 - NULL SAFETY")
    println("======================================")

    val casos = listOf(
        Pair(null, "test@mail.com"),
        Pair("Ana", null),
        Pair("Bo", "noesmail"),
        Pair("Carlos Pérez", "carlos@ejemplo.com")
    )

    casos.forEach { (nombre, email) ->

        val resultado = validarUsuario(nombre, email)

        println(
            "[${if (resultado.esValido) "OK" else "ERROR"}] ${resultado.mensaje}"
        )
    }
}

//---------------------------------------------------
// Ejercicio 2 - Colecciones
//---------------------------------------------------

fun analizarNotas(notas: List<Int>) {

    if (notas.isEmpty()) {
        println("Sin datos")
        return
    }

    val promedio = notas.average()
    val aprobados = notas.filter { it >= 70 }
    val reprobados = notas.filter { it < 70 }
    val ordenadas = notas.sortedDescending()
    val mayor = ordenadas.first()
    val menor = ordenadas.last()

    println("Total estudiantes : ${notas.size}")
    println("Promedio          : %.2f".format(promedio))
    println("Aprobados         : ${aprobados.size}")
    println("Reprobados        : ${reprobados.size}")
    println("Nota más alta     : $mayor")
    println("Nota más baja     : $menor")

    println("\nNotas aprobadas (mayor a menor):")
    println(aprobados.sortedDescending())

    val porcentaje = aprobados.size.toDouble() / notas.size * 100

    println("Porcentaje aprobados: %.2f%%".format(porcentaje))
}

fun ejecutarEjercicio5() {

    println("\n======================================")
    println("EJERCICIO 2 - COLECCIONES")
    println("======================================")

    val notas = mutableListOf(
        85, 92, 61, 78, 45, 90, 73, 55, 88, 67
    )

    analizarNotas(notas)

    notas.addAll(
        listOf(95, 40, 82)
    )

    println("\n--- Con nuevas notas ---")

    analizarNotas(notas)
}

//---------------------------------------------------
// Ejercicio 3 - Map y GroupBy
//---------------------------------------------------

fun ejecutarEjercicio6() {

    println("\n======================================")
    println("EJERCICIO 3 - MAP Y GROUPBY")
    println("======================================")

    val estudiantes = mapOf(
        "Ana López" to 92,
        "Carlos Ruiz" to 65,
        "María Díaz" to 88,
        "Pedro Soto" to 55,
        "Laura Vega" to 75,
        "Juan Torres" to 48,
        "Sofía Reyes" to 91
    )

    val grupos = estudiantes.entries.groupBy { entry ->
        when {
            entry.value >= 90 -> "Sobresaliente"
            entry.value >= 70 -> "Aprobado"
            else -> "Reprobado"
        }
    }

    grupos.forEach { (categoria, lista) ->
        println("\n$categoria:")
        lista.forEach { entry ->
            println(" - ${entry.key}: ${entry.value}")
        }
    }

    println("\nCantidad por categoría:")
    grupos.forEach { (categoria, lista) ->
        println("$categoria: ${lista.size}")
    }

    val mejor = estudiantes.maxByOrNull { it.value }

    mejor?.let {
        println("\nEstudiante con la nota más alta: ${it.key} (${it.value})")
    }
}

//---------------------------------------------------
// MAIN
//---------------------------------------------------

fun main() {
    ejecutarEjercicio4()
    ejecutarEjercicio5()
    ejecutarEjercicio5()
}