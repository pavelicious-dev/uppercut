package de.ppproductions.ecs

import java.util.*
import kotlin.reflect.KClass

abstract class Component {
    var id: Int = -1
    var ownerId: Int = -1
}


class ComponentGroup(val components: List<Component>) {
    inline operator fun <reified T: Component> component1() = components[0] as T
    inline operator fun <reified T: Component> component2() = components[1] as T
    inline operator fun <reified T: Component> component3() = components[2] as T
    inline operator fun <reified T: Component> component4() = components[3] as T
    inline operator fun <reified T: Component> component5() = components[4] as T
    inline operator fun <reified T: Component> component6() = components[5] as T
    inline operator fun <reified T: Component> component7() = components[6] as T
    inline operator fun <reified T: Component> component8() = components[7] as T
    inline operator fun <reified T: Component> component9() = components[8] as T
    inline operator fun <reified T: Component> component10() = components[9] as T
}


class ComponentFamily(val bits: BitSet, vararg componentClasses: KClass<out Component>) {
    val classes: Array<out KClass<out Component>> = componentClasses
}


object EmptyComponent : Component()


data class ComponentAdded(
        val entity: Entity,
        val component: Component) : Event.Arguments


data class ComponentRemoved(
        val entity: Entity,
        val component: Component) : Event.Arguments
