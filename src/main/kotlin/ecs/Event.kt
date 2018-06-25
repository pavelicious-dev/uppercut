package ecs

class Event<A : Event.Arguments> {
    private val listeners: MutableSet<EventListener<A>> = mutableSetOf()

    @Synchronized
    operator fun plusAssign(listener: EventListener<A>) {
        listeners.add(listener)
    }

    @Synchronized
    operator fun minusAssign(listener: EventListener<A>) {
        listeners.remove(listener)
    }

    @Synchronized
    fun dispatch(arguments: A) {
        for ((filter, handler) in listeners)
            if (filter.invoke(arguments))
                handler.invoke(arguments)
    }

    interface Arguments
}

typealias EventHandler<A> = (A) -> Unit

typealias EventFilter<A> = (A) -> Boolean


data class EventListener<A : Event.Arguments>(
        var filter: EventFilter<A> = { true },
        var handler: EventHandler<A> = {  })
