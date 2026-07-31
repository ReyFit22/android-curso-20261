fun main() {

    println("======================================")
    println(" PRÁCTICA 2 - FUNDAMENTOS DE KOTLIN")
    println("======================================")

    //-----------------------------------------
    // EJERCICIO 1
    //-----------------------------------------

    println("\n===== EJERCICIO 1 =====")

    // val: valor inmutable
    val nombreCurso = "Programación Móvil I"
    val añoInicio: Int = 2026

    // var: valor mutable
    var calificacion: Double = 95.5
    calificacion = 88.0

    println("Curso: $nombreCurso")
    println("Año: $añoInicio")
    println("30% de la calificación: ${calificacion * 0.30}")

    // TODO 1
    val nombreCompleto = "Reymi Martínez"

    // TODO 2
    var edad = 22

    // TODO 3
    println("Me llamo $nombreCompleto y tengo $edad años.")

    //-----------------------------------------
    // EJERCICIO 2
    //-----------------------------------------

    println("\n===== EJERCICIO 2 =====")

    val notas = listOf(100, 92, 85, 73, 61, 45, -5)

    for (nota in notas) {
        println("Nota $nota -> ${clasificarNota(nota)}")
    }

    //-----------------------------------------
    // RETO OPCIONAL (DOUBLE)
    //-----------------------------------------

    println("\n===== RETO OPCIONAL =====")

    val notasDouble = listOf(
        95.5,
        82.7,
        76.3,
        60.8,
        48.1
    )

    for (nota in notasDouble) {
        println("$nota -> ${clasificarNota(nota)}")
    }

    //-----------------------------------------
    // EJERCICIO 3
    //-----------------------------------------

    println("\n===== EJERCICIO 3 =====")

    fizzBuzz()

    println()

    print("\nDigite un número para ver su tabla de multiplicar: ")

    val numero = readLine()?.toIntOrNull() ?: 1

    tablaMultiplicar(numero)
}

//---------------------------------------------------------
// EJERCICIO 2
//---------------------------------------------------------

fun clasificarNota(nota: Int): String = when {

    nota < 0 || nota > 100 -> "Nota inválida"

    nota >= 90 -> "Sobresaliente (A)"

    nota >= 80 -> "Muy Bueno (B)"

    nota >= 70 -> "Bueno (C)"

    nota >= 60 -> "Aprobado (D)"

    else -> "Reprobado (F)"
}

//---------------------------------------------------------
// RETO OPCIONAL
//---------------------------------------------------------

fun clasificarNota(nota: Double): String {

    return when {

        nota < 0 || nota > 100 -> "Nota inválida"

        nota >= 90 -> "Sobresaliente (A)"

        nota >= 80 -> "Muy Bueno (B)"

        nota >= 70 -> "Bueno (C)"

        nota >= 60 -> "Aprobado (D)"

        else -> "Reprobado (F)"
    }
}

//---------------------------------------------------------
// EJERCICIO 3A
//---------------------------------------------------------

fun fizzBuzz() {

    println("=== FizzBuzz ===")

    for (i in 1..30) {

        val resultado = when {

            i % 15 == 0 -> "FizzBuzz"

            i % 3 == 0 -> "Fizz"

            i % 5 == 0 -> "Buzz"

            else -> "$i"
        }

        print("$resultado ")

        if (i % 10 == 0)
            println()
    }
}

//---------------------------------------------------------
// EJERCICIO 3B
//---------------------------------------------------------

fun tablaMultiplicar(n: Int) {

    println("\n===== TABLA DEL $n =====")

    for (i in 1..10) {

        println("$n x $i = ${n * i}")
    }
}