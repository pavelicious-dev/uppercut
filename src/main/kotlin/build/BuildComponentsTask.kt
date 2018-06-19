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

private val imports: String by lazy {
    components.joinToString(separator = "\n") { "import game.components.${it.simpleName}" }
}

private val types: String by lazy {
    components.mapIndexed { i, c -> "\t${c.simpleName}::class to $i" }
            .joinToString(separator = ",\n")
}

private val extensions: String by lazy {
    components.joinToString(separator = "\n\n") {
        val name = it.simpleName!!
        if (it.isData) """
            |fun Entity.add$name(init: $name.() -> Unit) = add<$name>(init)
            |val Entity.has$name: Boolean
            |    get() = has<$name>()
            |var Entity.${name.toLowerCase()}: $name
            |    get() = get<$name>()
            |    set(value) = add(value)
            """.trimMargin() else """
            |var Entity.is$name: Boolean
            |    get() = has<$name>()
            |    set(value) = if (value) add<$name> { } else remove<$name>()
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
        |$imports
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
        |    get() = COMPONENT_TYPES.getValue(this)
        |
        |
        |
        |/* Extensions */
        |$extensions
    """.trimMargin()
}


fun main(args: Array<String>) {
    File("src/main/kotlin", "generated/Generated.kt")
            .apply { writeText(content) }
}
