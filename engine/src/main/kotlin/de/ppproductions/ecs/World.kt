package de.ppproductions.ecs

import de.ppproductions.engine.util.Settings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import java.util.*
import kotlin.reflect.KClass

class World {
    lateinit var componentTypes: Map<KClass<out Component>, Int>
    lateinit var componentArrays: Array<Array<Component>>

    val componentIds: IntArray by lazy { IntArray(componentTypes.size) }
    val numberOfComponents: Int by lazy { componentTypes.size }

    var entityId = 0
    private val emptyEntity = Entity(this)
    private val entities: Array<Entity> = Array(Settings.MAX_ENTITIES) { emptyEntity }
    private val entitiesToDestroy: BitSet = BitSet(Settings.MAX_ENTITIES)
    val families: MutableMap<BitSet, BitSet> = hashMapOf()

    val events: EventBus = EventBus()
    val executeSystems: MutableSet<Executer> = mutableSetOf()
    val renderSystems: MutableSet<Renderer> = mutableSetOf()


    fun addSystem(system: System) {
        if (system is Initializer)
            system.initialize()

        when (system) {
            is Executer -> executeSystems.add(system)
            is Renderer -> renderSystems.add(system)
        }
        events publish SystemAdded(system)
    }


    operator fun plusAssign(system: System) = addSystem(system)


    inline fun entity(init: Entity.() -> Unit): Entity =
            Entity(this).apply {
                addEntity(this)
                init()
            }


    fun families(entity: Entity): List<BitSet> = families.keys.filter {
        val bits = entity.componentBits.clone() as BitSet
        bits.and(it)
        bits == it
    }


    fun family(vararg componentClasses: KClass<out Component>): ComponentFamily {
        val bits = bitsFor(*componentClasses)
        families.putIfAbsent(bits, BitSet(Settings.MAX_ENTITIES))
        return ComponentFamily(bits, *componentClasses)
    }


    fun componentsFor(family: ComponentFamily): List<ComponentGroup> =
            families.getValue(family.bits).setBits().map { group(it, family) }


    fun group(entityId: Int, family: ComponentFamily): ComponentGroup =
            ComponentGroup(family.classes.map { componentArrays[indexOf(it)][entityId] })


    fun addEntity(entity: Entity) {
        entity.id = entityId++
        entities[entity.id] = entity

        events.publish(EntityAdded(entity))
    }


    fun removeEntity(id: Int) {
        entitiesToDestroy[id] = true
    }


    fun addComponent(entity: Entity, component: Component) {
        val index = indexOf(component::class)
        component.id = componentIds[index]++
        component.ownerId = entity.id

        entity.componentBits[index] = true
        entity.components[index] = component.id

        componentArrays[index][component.id] = component
        events publish ComponentAdded(component)

        families(entity).forEach {
            val family = families.getValue(it)
            if (!family[entity.id]) {
                family[entity.id] = true
                events publish AddedToFamily(entity.id, it)
            }
        }
    }


    inline fun <reified T : Component> getComponentOfType(entity: Entity): T {
        val index = indexOf(T::class)
        return componentArrays[index][entity.components[index]] as T
    }


    inline fun <reified T : Component> removeComponentOfType(entity: Entity) {
        val index = indexOf(T::class)
        if (!entity.componentBits[index])
            return

        val componentIndex = entity.components[index]
        val component = componentArrays[index][componentIndex]

        entity.componentBits[index] = false
        entity.components[index] = -1

        componentArrays[index][componentIds[index]--] = EmptyComponent
        events publish ComponentRemoved(component)

        families(entity).forEach {
            families[it]?.set(entity.id, false)
            events publish RemovedFromFamily(entity.id, it)
        }
    }


    fun dispatchEvents() {
        while (events.queue.isNotEmpty()) {
            val entry = events.queue.poll()
            entry.event(entry.arguments)
            println("Event dispatched: ${entry.arguments}")
        }
    }


    fun updateSystems(scope: CoroutineScope, delta: Double) = executeSystems
            .filter { it.isActive }
            .forEach { scope.launch { it.execute(delta) } }


    fun render(scope: CoroutineScope) = renderSystems
            .filter { it.isActive }
            .forEach { scope.launch { it.render() } }


    fun cleanup() {
        for ((_, entities) in families)
            entities.andNot(entitiesToDestroy)

        for (id in entitiesToDestroy.stream()) {
            // TODO(remove entity from array / add to pool)
            events publish EntityRemoved(entities[id])
        }
        entitiesToDestroy.clear()
    }


    fun bitsFor(vararg componentClasses: KClass<out Component>): BitSet =
            BitSet(numberOfComponents).also { bits ->
                componentClasses
                        .map { indexOf(it) }
                        .forEach { bits[it] = true }
            }


    fun indexOf(componentClass: KClass<out Component>): Int =
            componentTypes.getValue(componentClass)
}


data class AddedToFamily(val entityId: Int, val family: BitSet) : Event.Arguments
data class RemovedFromFamily(val entityId: Int, val family: BitSet) : Event.Arguments


fun BitSet.setBits(): IntArray =
        (0 until length()).filter { this[it] }.toIntArray()