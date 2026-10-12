package homework

/**
 * ДЗ 5: параметризованный класс Box.
 *
 * Класс Box с тремя параметризованными типами (T, S, R).
 * Созданы 3 коробки с типами String/Integer/Float и выведена
 * сумма всех чисел, переданных в коробки.
 */
class Box<T, S, R>(
    var first: T,
    var second: S,
    var third: R
) {
    /** Все три значения коробки как список. */
    fun values(): List<Any?> = listOf(first, second, third)

    override fun toString(): String = "Box(first=$first, second=$second, third=$third)"
}

fun main() {
    // Три коробки с разными комбинациями типов: String, Integer (Int) и Float
    val stringBox = Box<String, Int, Float>("Война и мир", 864, 4.5f)
    val intBox = Box<Int, Int, Int>(100, 200, 300)
    val floatBox = Box<Float, Float, Float>(0.5f, 1.5f, 2.0f)

    println("Коробки:")
    println("  1. $stringBox")
    println("  2. $intBox")
    println("  3. $floatBox")

    // Собираем все значения из всех коробок и суммируем числа (Int и Float)
    val boxes = listOf<Box<*, *, *>>(stringBox, intBox, floatBox)

    val numbers: List<Number> = boxes
        .flatMap { box -> box.values() }
        .filterIsInstance<Number>()

    val sum = numbers.sumOf { it.toDouble() }

    println("Числа из коробок: ${numbers.joinToString(", ")}")
    println("Сумма всех переданных в коробки чисел: $sum")

    // Сумма чисел внутри каждой коробки отдельно
    boxes.forEachIndexed { index, box ->
        val boxSum = box.values()
            .filterIsInstance<Number>()
            .sumOf { it.toDouble() }
        println("Сумма чисел в коробке ${index + 1}: $boxSum")
    }
}
