import java.util.Locale

// ============================================================================
// EJERCICIO 1: Parámetros nombrados y valores por defecto
// ============================================================================

/**
 * Genera un recibo de pago con parámetros opcionales y formateo completo.
 */
fun generarRecibo(
    nombreCliente: String,
    monto: Double,
    descuento: Double = 0.0, // opcional
    impuesto: Double = 0.18,  // ITBIS 18% por defecto
    moneda: String = "DOP"
): String {
    val subtotal = monto - (monto * descuento)
    val impuestoVal = subtotal * impuesto
    val total = subtotal + impuestoVal

    val porcentajeDescuento = (descuento * 100).toInt()
    val porcentajeImpuesto = (impuesto * 100).toInt()

    return """
        ========================================
        RECIBO ($moneda)
        ========================================
        Cliente   : $nombreCliente
        Monto Base: ${String.format(Locale.US, "%.2f", monto)}
        Descuento : $porcentajeDescuento% (-${String.format(Locale.US, "%.2f", monto * descuento)})
        Subtotal  : ${String.format(Locale.US, "%.2f", subtotal)}
        ITBIS/Imp : $porcentajeImpuesto% (+${String.format(Locale.US, "%.2f", impuestoVal)})
        ----------------------------------------
        TOTAL     : $moneda ${String.format(Locale.US, "%.2f", total)}
        ========================================
    """.trimIndent()
}

// ============================================================================
// EJERCICIO 2: Funciones de extensión
// ============================================================================

// --- Extensiones de String ---

// Verifica si el String es un email válido (contiene '@' y '.')
fun String.esEmail(): Boolean = contains('@') && contains('.')

// Convierte a formato de título: "hola mundo" -> "Hola Mundo"
fun String.aTitulo(): String = split(" ").joinToString(" ") { word ->
    word.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
}

// TODO Resuelto: Oculta los primeros 12 dígitos de una tarjeta de 16 dígitos
fun String.mascararTarjeta(): String {
    return if (this.length == 16) {
        "*" .repeat(12) + this.takeLast(4)
    } else {
        this // En caso de no tener 16 caracteres, retorna la cadena original
    }
}

// --- Extensiones de List<Int> ---

// Retorna el promedio de la lista
fun List<Int>.promedio(): Double = if (isEmpty()) 0.0 else sum().toDouble() / size

// TODO Resuelto: Retorna lista de notas aprobadas (>= 70)
fun List<Int>.aprobados(): List<Int> = filter { it >= 70 }

// TODO Resuelto: Imprime min, max y promedio
fun List<Int>.estadisticas() {
    if (isEmpty()) {
        println("Lista vacía, no hay estadísticas disponibles.")
    } else {
        println("=== Estadísticas de Notas ===")
        println("Mínima  : ${minOrNull()}")
        println("Máxima  : ${maxOrNull()}")
        println("Promedio: ${String.format(Locale.US, "%.2f", promedio())}")
    }
}

// ============================================================================
// EJERCICIO 3: Funciones de orden superior y de ámbito (Scope Functions)
// ============================================================================

data class Pedido(
    val id: Int,
    var producto: String,
    var precio: Double,
    var activo: Boolean = true
)

// Función de orden superior: recibe una lambda como filtro
fun filtrarPedidos(pedidos: List<Pedido>, criterio: (Pedido) -> Boolean): List<Pedido> {
    return pedidos.filter(criterio)
}

// ============================================================================
// FUNCIÓN PRINCIPAL (MAIN)
// ============================================================================

fun main() {
    println(">>> EJERCICIO 1: Parámetros nombrados y recibo <<<\n")

    // Uso con parámetros nombrados
    println(generarRecibo(nombreCliente = "Ana López", monto = 1500.0, descuento = 0.10))
    println()
    println(generarRecibo("Pedro Ruiz", 2800.0))
    println()
    println(generarRecibo(monto = 500.0, nombreCliente = "Empresa ABC", moneda = "USD", impuesto = 0.0))

    println("\n\n>>> EJERCICIO 2: Funciones de Extensión <<<\n")

    println("test@mail.com es email?: ${"test@mail.com".esEmail()}") // true
    println("noesmail es email?: ${"noesmail".esEmail()}")           // false
    println("Texto a título: ${"programacion movil".aTitulo()}")    // Programacion Movil

    // Prueba de la extensión mascararTarjeta()
    val tarjeta = "1234567890123456"
    println("Tarjeta enmascarada: ${tarjeta.mascararTarjeta()}")

    val notas = listOf(85, 92, 61, 78, 45, 90)
    println("\nNotas originales: $notas")
    println("Notas aprobadas : ${notas.aprobados()}")
    notas.estadisticas()

    println("\n\n>>> EJERCICIO 3: Lambdas y Funciones de Ámbito <<<\n")

    // apply: configura el objeto durante su creación
    val p1 = Pedido(1, "", 0.0).apply {
        producto = "Smartphone"
        precio = 25000.0
    }

    val pedidos = listOf(
        p1,
        Pedido(2, "Audífonos", 1800.0),
        Pedido(3, "Tablet", 18000.0, activo = false),
        Pedido(4, "Cargador", 850.0)
    )

    // Lambdas como filtros
    val activos = filtrarPedidos(pedidos) { it.activo }
    val caros = filtrarPedidos(pedidos) { it.precio > 5000.0 && it.activo }
    val economicos = filtrarPedidos(pedidos) { it.precio < 2000.0 }

    println("Pedidos activos    : ${activos.size}")
    println("Pedidos caros      : ${caros.map { it.producto }}")
    println("Pedidos económicos : ${economicos.map { it.producto }}")

    // also: ejecuta un bloque y retorna el objeto original
    val resumen = pedidos
        .filter { it.activo }
        .map { it.precio }
        .also { println("Precios activos    : $it") }
        .sum()

    println("Total activos      : DOP ${String.format(Locale.US, "%.2f", resumen)}")

    // TODO Resuelto: Usar let para imprimir el producto más caro de forma segura
    print("Producto más caro activo: ")
    pedidos.filter { it.activo }.maxByOrNull { it.precio }?.let { pedidoCaro ->
        println("${pedidoCaro.producto} con un precio de DOP ${String.format(Locale.US, "%.2f", pedidoCaro.precio)}")
    }
}