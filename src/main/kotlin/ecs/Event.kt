package ecs

import kotlinx.coroutines.experimental.launch

class Event<A : Event.Arguments> {
    private val listeners: MutableSet<EventListener<in A>> = mutableSetOf()

    @Synchronized
    operator fun plusAssign(listener: EventListener<in A>) {
        listeners.add(listener)
    }

    @Synchronized
    fun dispatch(arguments: A) {
        for ((filter, handler) in listeners)
            if (filter.invoke(arguments))
                launch { handler.invoke(arguments) }
    }

    interface Arguments
}

typealias EventHandler<A> = (A) -> Unit

typealias EventFilter<A> = (A) -> Boolean

data class EventListener<A>(val filter: EventFilter<A> = {true},
                            val handler: EventHandler<A>)
