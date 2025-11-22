class NumberCalculator<T : Number> {

    fun sum(a: T, b: T): Double {
        return a.toDouble() + b.toDouble()
    }

    fun average(items: List<T>): Double {
        if (items.isEmpty()) return 0.0
        return items.sumOf { it.toDouble() } / items.size
    }
    fun <T : Comparable<T>> minmax(items: List<T>): Pair<T, T>? {
        if (items.isEmpty()) return null
        return items.min() to items.max()
    }
}

fun main() {
    val calculator = NumberCalculator<Number>()

    println("=== СУММА ===")
    println("Int: ${calculator.sum(5, 3)}")
    println("Double: ${calculator.sum(2.5, 3.7)}")
    println("Float: ${calculator.sum(1.5f, 2.3f)}")
    println()

    println("=== СРЕДНЕЕ ЗНАЧЕНИЕ ===")
    val intList = listOf(1, 2, 3, 4, 5)
    val doubleList = listOf(1.5, 2.5, 3.5, 4.5)
    val floatList = listOf(1.1f, 2.2f, 3.3f)

    println("Int list: ${calculator.average(intList)}")
    println("Double list: ${calculator.average(doubleList)}")
    println("Float list: ${calculator.average(floatList)}")
    println("Empty list: ${calculator.average(emptyList())}")
    println()

    println("=== MIN И MAX ===")
    val comparableInts = listOf(5, 2, 8, 1, 9)
    val comparableDoubles = listOf(3.5, 1.2, 8.9, 0.5)
    val strings = listOf("apple", "zoo", "banana", "cat")

    println("Int minmax: ${calculator.minmax(comparableInts)}")
    println("Double minmax: ${calculator.minmax(comparableDoubles)}")
    println("String minmax: ${calculator.minmax(strings)}")
    println("Empty list minmax: ${calculator.minmax(emptyList<Int>())}")
}