package ecs

import generated.*
import java.util.*
import kotlin.reflect.KClass

object Mapper {
    /**
     * Returns a corresponding [BitSet] for the given component classes
     */
    fun bitsFor(vararg componentClasses: KClass<out Component>) : BitSet {
        val bits = BitSet(MAX_COMPONENTS)
        componentClasses
                .asSequence()
                .map { it.index }
                .forEach { bits[it] = true }

        return bits
    }


    /**
     * Returns true when the [entity] hasComponent every component the [family] requires.
     * If the [entity] hasComponent additional components it still belongs to the given [family].
     */
    fun belongsToFamily(entity: Entity, family: BitSet): Boolean {
        val entityBits = entity.componentBits.clone() as BitSet
        entityBits.and(family)

        return entityBits == family
    }
}

fun Entity.belongsToFamily(family: BitSet) = Mapper.belongsToFamily(this, family)
