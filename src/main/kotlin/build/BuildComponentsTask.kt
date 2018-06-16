@file:JvmName("BuildComponentsTask")

package build

import java.io.File
import kotlin.reflect.KClass

private val components: List<KClass<out Any>> by lazy {
    File("src/main/kotlin/game/components").walk()
            .filter { it.name.endsWith(".kt") }
            .map { val name = it.name.removeSuffix(".kt")
                Class.forName("game.components.$name").kotlin }
            .toList()
}

private val types: String by lazy {
    components.mapIndexed { i, c -> "\t${c.simpleName}::class to $i" }
            .joinToString(separator = ",\n")
}

private val extensions: String by lazy {
    components.joinToString(separator = "\n\n") {
        val name = it.simpleName!!
        val checkPrefix = if (it.isData) "has" else "is"
        val addPrefix = if (it.isData) "add" else "markAs"
        val initializer = if (it.isData) "init: $name.() -> Unit" else ""
        val addCall = if (it.isData) "(init)" else " { }"
        val getter = if (it.isData) """
            |val Entity.${name.toLowerCase()}: $name
            |   get() = get<$name>()
            |
        """.trimMargin() else ""

        """
            |fun Entity.$addPrefix$name($initializer) = add<$name>$addCall
            |val Entity.$checkPrefix$name: Boolean
            |   get() = hasComponent<$name>()
            |$getter
        """.trimMargin()
}}

private val content: String by lazy { """
        |/* GENERATED FILE; DO NOT EDIT */
        |
        |@file:Suppress("unused", "RemoveExplicitTypeArguments")
        |
        |package generated
        |
        |import ecs.Component
        |import ecs.Entity
        |import game.components.*
        |import kotlin.reflect.KClass
        |
        |
        |
        |/* Exact Component Number and indexed Types */
        |const val MAX_COMPONENTS = ${components.size}
        |val COMPONENT_TYPES: HashMap<KClass<out Component>, Int> = hashMapOf(
        |$types
        |)
        |
        |val KClass<out Component>.index
        |   get() = COMPONENT_TYPES.getValue(this)
        |
        |
        |
        |/* Extensions */
        |$extensions
    """.trimMargin()
}


fun main(args: Array<String>) {
    File("src/main/kotlin", "Generated.kt")
            .apply { writeText(content) }
}
