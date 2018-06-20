package game.systems.shooting

import ecs.Component
import ecs.ComponentAdded
import ecs.Event
import ecs.EventFilter
import ecs.systems.EventSystem
import game.components.Cooldown
import game.components.CooldownFinished
import java.util.*
import kotlin.concurrent.schedule

object HandleCooldowns : EventSystem<ComponentAdded>() {
    override val event: Event<ComponentAdded>
        get() = Component.onComponentAdded

    override val filter: EventFilter<ComponentAdded>
        get() = { args -> args.component is Cooldown }

    override fun handle(args: ComponentAdded) {
        val cooldown = args.component as Cooldown
        Timer().schedule(cooldown.millis, {
            args.entity.remove<Cooldown>()
            Cooldown.onCooldownFinished.dispatch(CooldownFinished(args.entity))
        })
    }
}