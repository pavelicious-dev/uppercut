package ecs

import java.util.*
import kotlin.reflect.KClass
import kotlin.reflect.full.createInstance

object Pool {
    val entities: MutableList<Entity> = mutableListOf()
    val families: HashMap<BitSet, MutableList<Entity>> = hashMapOf()

    private var entityIndex = 0
    private val entitiesToDestroy: MutableSet<Entity> = mutableSetOf()

    val onEntityAdded: Event<EntityAdded> = Event()
    val onEntityRemoved: Event<EntityRemoved> = Event()


    // TODO reuse entities (of the same family?)
    val entity: Entity
        @Synchronized
        get() {
            val entity = Entity(entityIndex++)

            entity.onComponentAdded += { source, _ ->
                updateFamilies(source as Entity) }
            entity.onComponentRemoved += { source, _ ->
                updateFamilies(source as Entity) }
//
            safeAdd(entities, entity)
            onEntityAdded.dispatch(this, EntityAdded(entity))

            return entity
        }

    @Synchronized
    inline fun entity(init: Entity.() -> Unit): Entity {
        return entity.apply(init)
    }

    @Synchronized
    fun destroy(entity: Entity) = entitiesToDestroy.add(entity)

    @Synchronized
    fun family(vararg components: KClass<out Component>): List<Entity> {
        val family = Family.of(*components)
        return family(family)
    }

    @Synchronized
    fun family(family: Family) : List<Entity> {
        val familyBits = family.componentBits
        return families.getOrPut(familyBits, {
            entities.asSequence()
                    .filter { Mapper.belongsToFamily(it, familyBits) }
                    .toMutableList()
        }).toList()
    }

    @Synchronized
    private fun safeAdd(entities: MutableList<Entity>, entity: Entity) {
        val iterator = entities.listIterator()
        while (iterator.hasNext()) {
            if (iterator.next() == entity)
                return
        }
        iterator.add(entity)
    }

    @Synchronized
    private fun safeRemove(entities: MutableList<Entity>, entity: Entity) {
        val iterator = entities.listIterator()
        while (iterator.hasNext()) {
            if (iterator.next() == entity) {
                iterator.remove()
                return
            }
        }
    }

    @Synchronized
    fun cleanup() {
        for (entity in entitiesToDestroy) {
            onEntityRemoved.dispatch(this, EntityRemoved(entity))

            for (family in entity.families)
                safeRemove(families.getValue(family), entity)
        }
        entitiesToDestroy.clear()
    }

    @Synchronized
    private fun updateFamilies(entity: Entity) {
        families.asSequence()
                .partition { Mapper.belongsToFamily(entity, it.key) }
                .run {
                    first.forEach {
                        entity.families.add(it.key)
                        safeAdd(it.value, entity)
                    }
                    second.forEach {
                        entity.families.remove(it.key)
                        safeRemove(it.value, entity)
                    }
                }
    }
}

infix fun Entity.ofFamily(family: Family): Entity {
    for (component in family.componentSet)
        this.add(component.createInstance())

    return this
}

fun Entity.destroy() = Pool.destroy(this)
