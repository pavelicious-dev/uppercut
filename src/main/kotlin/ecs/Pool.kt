package ecs

import java.util.*
import kotlin.reflect.KClass
import kotlin.reflect.full.createInstance

object Pool {
    val entities: MutableList<Entity> = mutableListOf()
    val families: HashMap<BitSet, MutableList<Entity>> = hashMapOf()
    private var entityIndex = 0
    private val entitiesToDestroy: MutableSet<Entity> = mutableSetOf()

    init {
        Component.onComponentAdded += EventListener { args -> updateFamilies(args) }
        Component.onComponentsAdded += EventListener { args -> updateFamilies(args) }
        Component.onComponentRemoved += EventListener { args -> updateFamilies(args) }
    }


    // TODO reuse entities (of the same family?)
    val entity: Entity
        @Synchronized
        get() {
            val entity = Entity(entityIndex++)
            safeAdd(entities, entity)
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
                    .filter { it.belongsToFamily(familyBits) }
                    .toMutableList()
        }).toList()
    }


    /**
     * Adds an [entity] to the given collection in a thread-safe way
     */
    @Synchronized
    private fun safeAdd(entities: MutableList<Entity>, entity: Entity) {
        val iterator = entities.listIterator()
        while (iterator.hasNext()) {
            if (iterator.next() == entity)
                return
        }
        iterator.add(entity)
    }


    /**
     * Removes an [entity] from the given collection in a thread-safe way
     */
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


    /**
     * Destroys all entities whose [Entity.destroy] function was called this cycle
     */
    @Synchronized
    fun cleanup() {
        for (entity in entitiesToDestroy) {
//            onEntityRemoved.dispatch(this, EntityRemoved(entity))

            for (family in entity.families)
                safeRemove(families.getValue(family), entity)

            safeRemove(entities, entity)
        }
        entitiesToDestroy.clear()
    }

    @Synchronized
    private fun updateFamilies(args: ComponentArguments) {
        fun addToFittingFamilies(entity: Entity) {
            families.asSequence()
                    .filter { entity.belongsToFamily(it.key) && it.key !in entity.families }
                    .forEach {
                        entity.families.add(it.key)
                        safeAdd(it.value, entity)
                        Family.onFamilyChanged.dispatch(FamilyArguments(it.key))
                    }
        }

        fun removeFromFittingFamilies(entity: Entity) {
            families.asSequence()
                    .filter { !entity.belongsToFamily(it.key) && it.key in entity.families }
                    .forEach {
                        entity.families.remove(it.key)
                        safeRemove(it.value, entity)
                        Family.onFamilyChanged.dispatch(FamilyArguments(it.key))
                    }
        }

        when (args) {
            is ComponentAdded -> addToFittingFamilies(args.entity)
            is ComponentsAdded -> addToFittingFamilies(args.entity)
            is ComponentRemoved -> removeFromFittingFamilies(args.entity)
        }
    }
}

infix fun Entity.ofFamily(family: Family): Entity {
    add(family.componentSet.map { it.createInstance() })
    return this
}

infix fun Entity.Companion.fromPrefab(prefab: Prefab): Entity {
    val entity = Pool.entity
    entity.add(prefab.initComponents)

    prefab.baseFamily?.let {
        entity.add(it.componentSet
                .filter { !entity.hasComponent(it) }
                .map { it.createInstance() })
    }
    return entity
}

fun Entity.destroy() = Pool.destroy(this)
