import ecs.*
import game.components.Damage
import game.components.Health
import game.components.Position
import game.components.Velocity
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

internal class Entities {

    private lateinit var entity: Entity

    private val componentAdded: EventListener<ComponentAdded> = EventListener()
    private val componentsAdded: EventListener<ComponentsAdded> = EventListener()
    private val componentReplaced: EventListener<ComponentReplaced> = EventListener()
    private val componentsReplaced: EventListener<ComponentsReplaced> = EventListener()

    @Before
    fun setup() {
        entity = Pool.entity
    }

    @After
    fun cleanup() {
        Component.onComponentAdded -= componentAdded
        Component.onComponentsAdded -= componentsAdded
        Component.onComponentReplaced -= componentReplaced
        Component.onComponentsReplaced -= componentsReplaced
    }

    @Test
    fun `trigger the ComponentAdded event when a component is added`() {
        val component = Position()

        componentAdded.handler = { args ->
            println("ComponentAdded: ${args.component}")
            assertEquals(component, args.component)
        }
        Component.onComponentAdded += componentAdded

        entity.add(component)
    }

    @Test
    fun `trigger the ComponentReplaced event when they already had a component of the given type`() {
        val p1 = Position(2.0, 4.0)
        val p2 = Position(10.0, 8.0)

        componentReplaced.handler = { args ->
            println("ComponentReplaced: old=${args.old}, new=${args.new}")
            assertEquals(p1, args.old)
            assertEquals(p2, args.new)
        }
        Component.onComponentReplaced += componentReplaced

        entity.add(p1)
        entity.add(p2)
    }

    @Test
    fun `trigger the according ComponentsAdded and ComponentsReplaced events when multiple components are added`() {
        entity.add(Position())
        entity.add(Velocity())

        componentsAdded.handler = { args ->
            println("ComponentsAdded: ${args.components}")
            assertEquals(listOf(Health(20), Damage(7)), args.components)
        }
        Component.onComponentsAdded += componentsAdded

        componentsReplaced.handler = { args ->
            println("ComponentsReplaced: ${args.old}")
            assertEquals(listOf(Velocity(5.0)), args.new)
            assertEquals(listOf(Velocity()), args.old)
        }
        Component.onComponentsReplaced += componentsReplaced

        entity.add(listOf(
                Health(20),
                Velocity(5.0),
                Damage(7)))
    }

}
