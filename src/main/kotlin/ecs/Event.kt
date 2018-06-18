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
        for (listener in listeners)
            launch { listener.invoke(arguments) }
    }

    interface Arguments
}

typealias EventListener<A> = (A) -> Unit
