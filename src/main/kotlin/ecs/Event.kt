package ecs

import kotlinx.coroutines.experimental.launch

class Event<A : Event.Arguments> {
    private val listeners: MutableSet<EventListener<A>> = mutableSetOf()

    @Synchronized
    operator fun plusAssign(listener: EventListener<A>) {
        listeners.add(listener)
    }

    @Synchronized
    fun hasListener(listener: EventListener<A>) = listeners.contains(listener)

    @Synchronized
    fun dispatch(source: Any, arguments: A) {
        for (listener in listeners)
            launch { listener.invoke(source, arguments) }
    }

    interface Arguments
}

typealias EventListener<A> = (Any, A) -> Unit
