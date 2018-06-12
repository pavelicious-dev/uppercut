package ecs

import kotlinx.coroutines.experimental.launch
import java.util.*
import kotlin.reflect.KClass
import kotlin.reflect.full.createInstance

object Pool {
    private val entities: MutableSet<Entity> = mutableSetOf()
    private val families: HashMap<BitSet, MutableSet<Entity>> = hashMapOf()
    private var entityIndex = 0

    val onEntityAdded: Event<EntityAdded> = Event()
    val onEntityRemoved: Event<EntityRemoved> = Event()


    // TODO reuse entities (of the same family?)
    val entity: Entity
        get() {
            val entity = Entity(entityIndex++)

            entity.onComponentAdded += { source, arguments ->
                updateFamilyMempership(source as Entity, arguments) }
            entity.onComponentRemoved += { source, arguments ->
                updateFamilyMempership(source as Entity, arguments) }

            entities.add(entity)
            onEntityAdded.dispatch(this, EntityAdded(entity))

            return entity
        }

    inline fun entity(init: Entity.() -> Unit): Entity {
        return entity.apply(init)
    }

    fun destroy(entity: Entity) {
        onEntityRemoved.dispatch(this, EntityRemoved(entity))
        entities.remove(entity)
        families.asSequence()
                .filter { Mapper.belongsToFamily(entity, it.key) }
                .forEach { it.value.remove(entity) }
    }

    fun destroyAll(entities: Set<Entity>) {
        for (entity in entities.iterator())
            launch { destroy(entity) }
    }

    fun family(vararg componentClasses: KClass<out Component>): Set<Entity> =
            family(Mapper.bitsFor(*componentClasses))

    fun family(family: Family) = family(family.componentBits)

    private fun family(bits: BitSet): MutableSet<Entity> {
        return families.getOrPut(bits, { entities
                .filter { Mapper.belongsToFamily(it, bits) }
                .toMutableSet() })
    }

    internal fun updateFamilyMempership(entity: Entity, arguments: ComponentArguments) {
        when (arguments) {
            is ComponentAdded -> families.asSequence()
                    .filter { Mapper.belongsToFamily(entity, it.key)}
                    .forEach { it.value.add(entity) }

            is ComponentRemoved, AllComponentsRemoved -> families.asSequence()
                    .filter { !Mapper.belongsToFamily(entity, it.key) }
                    .forEach { it.value.remove(entity) }
        }
    }

}

infix fun Entity.ofFamily(family: Family): Entity {
    for (component in family.componentSet)
        this.add(component.createInstance())

    return this
}

fun Entity.destroy() = Pool.destroy(this)
