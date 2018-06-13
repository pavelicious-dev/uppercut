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

    companion object {
        fun of(vararg components: KClass<out Component>): Family {
            return Family(null, *components)
        }
    }
}