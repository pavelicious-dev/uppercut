package ecs

import kotlinx.coroutines.experimental.launch

class Event<A : Event.Arguments> {
    private val listeners: MutableList<EventListener<A>> = mutableListOf()

    operator fun plusAssign(listener: EventListener<A>) {
        listeners.add(listener)
    }

    fun dispatch(source: Any, arguments: A) {
        for (listener in listeners.iterator())
            launch { listener.invoke(source, arguments) }
    }

    interface Arguments
}

typealias EventListener<A> = (Any, A) -> Unit
