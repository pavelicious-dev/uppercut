@file:JvmName("BuildComponentsTask")

package de.ppproductions.codegen

import de.ppproductions.ecs.Component
import de.ppproductions.engine.app.Uppercut
import java.io.File
import java.nio.file.Paths
import kotlin.reflect.KClass
import kotlin.reflect.full.primaryConstructor

const val BASE_CLASSPATH = "src/main/kotlin/de/ppproductions"
const val ENGINE_COMPONENTS = "$BASE_CLASSPATH/engine/components"
const val GAME_COMPONENTS = "$BASE_CLASSPATH/game/components"


fun main() {
    val root = File("../")

    val engineComponents = File(root, "engine/$ENGINE_COMPONENTS").walk()
            .filter { it.name.endsWith(".kt") }
            .map { pathToClass(it.path.removePrefix("..\\engine\\")) }

    val gameComponents = File(root, "game/$GAME_COMPONENTS").walk()
            .filter { it.name.endsWith(".kt") }
            .map { pathToClass(it.path.removePrefix("..\\game\\")) }

    val allComponents = ArrayList<KClass<out Any>>().also {
        it.addAll(engineComponents)
        it.addAll(gameComponents)
    }

    val componentMap = allComponents
            .mapIndexed { index, component -> "${component.simpleName}::class to $index" }
            .joinToString(separator = ", ")

    val componentArrays = allComponents.joinToString { "Array<Component>(capacity) { ${it.simpleName}() }" }

    val extensions = allComponents.joinToString("\n") {
        val name = it.simpleName
        it.primaryConstructor?.let { ctor ->
            return@joinToString when {
                ctor.parameters.isEmpty() -> "var Entity.is$name: Boolean get() = has<$name>(); " +
                        "set(value) = if (value) add<$name> { } else remove<$name>()"
                else -> "fun Entity.add$name(init: $name.() -> Unit) = add<$name>(init); " +
                        "val Entity.has$name: Boolean get() = has<$name>(); " +
                        "var Entity.${name?.toLowerCase()}: $name get() = get<$name>(); set(value) = add(value)"
            }
        }
        return@joinToString ""
    }


    val content = """
        |/* GENERATED FILE; DO NOT EDIT */
        |@file:Suppress("unused", "RemoveExplicitTypeArguments")
        |
        |package de.ppproductions.codegen
        |
        |import kotlin.collections.ArrayList
        |import kotlin.reflect.KClass
        |
        |import de.ppproductions.ecs.Entity
        |import de.ppproductions.ecs.Component
        |
        |import de.ppproductions.engine.app.Uppercut
        |${engineComponents.joinToString("\n") { "import ${it.qualifiedName}" }}
        |import de.ppproductions.engine.util.Settings
        |
        |${gameComponents.joinToString("\n") { "import ${it.qualifiedName}" }}
        |
        |
        |/* Component Type Indices and Arrays */
        |val capacity: Int = Settings.MAX_COMPONENTS
        |object Generated {
        |    init {
        |        Uppercut.world.componentTypes = mapOf($componentMap)
        |        Uppercut.world.componentArrays = arrayOf($componentArrays)
        |    }
        |}
        |
        |/* Convenience Extension Functions */
        |$extensions
    """.trimMargin()


    File("$BASE_CLASSPATH/codegen", "Generated.kt").apply { writeText(content) }
}


fun pathToClass(path: String): KClass<out Any> {
    val classPath = path.replace('\\', '.')
            .removePrefix("src.main.kotlin.")
            .removeSuffix(".kt")

    return Class.forName(classPath).kotlin
}
