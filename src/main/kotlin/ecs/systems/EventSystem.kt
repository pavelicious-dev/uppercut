package ecs.systems

import ecs.Event
import ecs.EventFilter
import ecs.EventListener
import ecs.Initializer
import ecs.System

abstract class EventSystem<A : Event.Arguments> : System, Initializer {
    abstract val event: Event<A>
    abstract val filter: EventFilter<A>

    override fun initialize() {
        event +=  EventListener(filter = filter){ arguments ->  handle(arguments) }
    }

    abstract fun handle(args: A)
}