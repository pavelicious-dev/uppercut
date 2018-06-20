import ecs.Entity
import generated.hasHealth
import generated.isDamagable
import org.junit.Test
import kotlin.test.assertTrue

internal class Components {

    @Test
    fun `with Require annotation add those components when added`() {
        val e = Entity(1)
        e.isDamagable = true

        // to be damagable, health is required
        assertTrue { e.isDamagable }
        assertTrue { e.hasHealth }

        println("isDamagable: ${e.isDamagable}, hasHealth: ${e.hasHealth}")
    }
}