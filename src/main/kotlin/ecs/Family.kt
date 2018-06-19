package ecs

import java.util.*
import kotlin.reflect.KClass

open class Family(base: Family? = null, vararg components: KClass<out Component>) {

    val componentBits: BitSet by lazy { Mapper.bitsFor(*components) }
    val componentSet: MutableSet<KClass<out Component>> = components.toMutableSet()

    init {
        base?.let {
            componentBits.or(it.componentBits)
            componentSet.addAll(it.componentSet)
        }
    }

    /**
     * Combines this [Family] with the given other [family]
     */
    infix fun and(family: Family): Family {
        val newFamily = Family(this)
        newFamily.componentBits.or(family.componentBits)
        newFamily.componentSet.addAll(family.componentSet)

        return newFamily
    }

    companion object {
        /**
         * Creates a basic [Family] composed of the given [components]
         */
        fun of(vararg components: KClass<out Component>): Family {
            return Family(null, *components)
        }

        val onFamilyChanged: Event<FamilyArguments> = Event()
    }
}

data class FamilyArguments(val family: BitSet) : Event.Arguments