package com.example.demo

import kotlin.math.sqrt
import kotlin.collections.List

// Single-line comment

/*
 * Multi-line comment
 */

// --- Types & Nullability ---

val greeting: String = "Hello, World!"
val nullableName: String? = null
val pi: Double = 3.14159
val count: Int = 42
val bigNum: Long = 100_000L
val flag: Boolean = true
val letter: Char = 'K'
val hex: Int = 0xFF
val binary: Int = 0b1010

// --- Core keywords: val / var / fun / class ---

var mutableCounter: Int = 0

fun add(a: Int, b: Int): Int {
    return a + b
}

fun greet(name: String?): String {
    return if (name != null) "Hello, $name" else "Hello, stranger"
}

// --- Data class with modifiers ---

data class Point(val x: Double, val y: Double) {
    fun distanceTo(other: Point): Double {
        val dx = x - other.x
        val dy = y - other.y
        return sqrt(dx * dx + dy * dy)
    }
}

// --- Sealed class hierarchy ---

sealed class Shape {
    data class Circle(val radius: Double) : Shape()
    data class Rectangle(val width: Double, val height: Double) : Shape()
    object Unknown : Shape()
}

fun area(shape: Shape): Double = when (shape) {
    is Shape.Circle    -> pi * shape.radius * shape.radius
    is Shape.Rectangle -> shape.width * shape.height
    is Shape.Unknown   -> 0.0
}

// --- Interface & open class ---

interface Drawable {
    fun draw(): String
}

open class Animal(val name: String) : Drawable {
    override fun draw() = "Animal: $name"
}

// --- Generics & collections ---

fun <T : Comparable<T>> clamp(value: T, min: T, max: T): T = when {
    value < min -> min
    value > max -> max
    else        -> value
}

fun collectionDemo() {
    val numbers: List<Int> = listOf(1, 2, 3, 4, 5)
    val mutable: MutableList<String> = mutableListOf("a", "b", "c")
    val map: Map<String, Int> = mapOf("one" to 1, "two" to 2)
    val set: Set<Double> = setOf(1.0, 2.0, 3.0)

    for (n in numbers) {
        if (n % 2 == 0) {
            mutableCounter += n
        }
    }
}

// --- Enum ---

enum class Direction { NORTH, SOUTH, EAST, WEST }

// --- Object / companion ---

class Counter(private var value: Int = 0) {
    companion object {
        const val MAX: Int = 100
    }

    fun increment(): Unit { value++ }
    fun reset() { value = 0 }
    fun get(): Int = value
}

// --- suspend / tailrec ---

tailrec fun factorial(n: Int, acc: Long = 1L): Long =
    if (n <= 1) acc else factorial(n - 1, acc * n)

suspend fun fetchData(url: String): String {
    return "data from $url"
}

// --- Inline / reified ---

inline fun <reified T> isType(value: Any): Boolean = value is T

// --- try / catch / finally ---

fun safeDivide(a: Int, b: Int): Int {
    return try {
        a / b
    } catch (e: ArithmeticException) {
        -1
    } finally {
        println("done")
    }
}

// --- String templates & multiline strings ---

fun stringDemo() {
    val name = "Kotlin"
    val version: Int = 2
    val msg = "Language: $name, version: $version"
    val multiline = """
        This is a
        multiline string
        in $name
    """.trimIndent()
}
