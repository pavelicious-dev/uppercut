package ecs

import java.util.*
import kotlin.reflect.KClass

open class Family(base: Family? = null, vararg components: KClass<out Component>) {

    val componentBits: BitSet by lazy { Mapper.bitsFor(*components) }
    val componentSet: MutableSet<KClass<out Component>> = components.toMutableSet()

    init {
        base?.let { and(base) }
    }

    /**
     * Combines this [Family] with the given other [family]
     */
    infix fun and(family: Family): Family {
        componentBits.or(family.componentBits)
        componentSet.addAll(family.componentSet)
        return this
    }

    companion object {
        /**
         * Creates a basic [Family] composed of the given [components]
         */
        fun of(vararg components: KClass<out Component>): Family {
            return Family(null, *components)
        }
    }
}

data class FamilyArguments(val family: BitSet) : Event.Arguments

object FamilyEvents {
    val onFamilyChanged: Event<FamilyArguments> = Event()
}