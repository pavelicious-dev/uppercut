package ecs

import java.util.*
import kotlin.reflect.KClass

object Mapper {
    private val componentTypes: HashMap<KClass<out Component>, Int> = hashMapOf()
    private var typeIndex: Int = 0

    fun indexFor(componentClass: KClass<out Component>): Int {
        return componentTypes.getOrPut(componentClass, { typeIndex++} )
    }

    fun indicesFor(vararg componentClasses: KClass<out Component>): List<Int> {
        return componentClasses.map { indexFor(it) }
    }

    fun bitsFor(vararg componentClasses: KClass<out Component>) : BitSet {
        val bits = BitSet(Entity.MAX_COMPONENTS)
        val indices = indicesFor(*componentClasses)
        for (index in indices.iterator())
            bits[index] = true

        return bits
    }

    /**
     * Returns true when the [entity] has every component the [family] requires.
     * If the [entity] has additional components it still belongs to the given [family].
     */
    fun belongsToFamily(entity: Entity, family: BitSet): Boolean {
        val entityBits = entity.componentBits.clone() as BitSet
        entityBits.and(family)

        return entityBits == family
    }
}
