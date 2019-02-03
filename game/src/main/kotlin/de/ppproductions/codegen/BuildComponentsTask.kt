@file:JvmName("BuildComponentsTask")

package de.ppproductions.codegen

import de.ppproductions.ecs.Component
import de.ppproductions.ecs.EmptyComponent
import org.reflections.Reflections
import java.io.File
import kotlin.reflect.full.primaryConstructor

const val BASE_CLASSPATH = "src/main/kotlin/de/ppproductions"


fun main() {
    val reflections = Reflections("de.ppproductions")
    val components = reflections.getSubTypesOf(Component::class.java).also {
        it.remove(EmptyComponent::class.java)
    }

    val componentMap = components
            .mapIndexed { index, component -> "${component.simpleName}::class to $index" }
            .joinToString(separator = ", ")

    val componentArrays = components.joinToString { "Array<Component>(capacity) { EmptyComponent }" }

    val extensions = components.map { it.kotlin }
            .filter { it.primaryConstructor!!.parameters.isEmpty() }
            .joinToString("\n") {
                val name = it.simpleName
                "var Entity.is$name: Boolean get() = has<$name>(); " +
                        "set(value) = if (value) add<$name> { } else remove<$name>()"
            }

    val content = """
        |/* GENERATED FILE; DO NOT EDIT */
        |@file:Suppress("unused", "RemoveExplicitTypeArguments")
        |
        |package de.ppproductions.codegen
        |
        |import kotlin.reflect.KClass
        |
        |import de.ppproductions.ecs.Component
        |import de.ppproductions.ecs.EmptyComponent
        |import de.ppproductions.ecs.Entity
        |import de.ppproductions.ecs.World
        |
        |import de.ppproductions.engine.util.Settings
        |${components.joinToString("\n") { "import ${it.name}" }}
        |
        |
        |/* Component Type Indices and Arrays */
        |val capacity: Int = Settings.MAX_COMPONENTS
        |
        |class GameWorld : World() {
        |    override val componentTypes: Map<KClass<out Component>, Int> = mapOf($componentMap)
        |    override val componentArrays: Array<Array<Component>> = arrayOf($componentArrays)
        |}
        |
        |/* Convenience Extension Functions for Tag-Components */
        |$extensions
    """.trimMargin()


    File("$BASE_CLASSPATH/codegen", "Generated.kt").apply { writeText(content) }
}
