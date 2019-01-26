package de.ppproductions.ecs

import java.util.*
import kotlin.reflect.KClass

class Event<T : Event.Arguments> {
    val listeners: MutableSet<EventListener<T>> = mutableSetOf()

    operator fun plusAssign(listener: EventListener<T>) {
        listeners.add(listener)
    }

    operator fun minusAssign(listener: EventListener<T>) {
        listeners.remove(listener)
    }

    operator fun invoke(arguments: T) = listeners
            .filter { it.filter(arguments) }
            .forEach { it.handler(arguments) }


    interface Arguments
}


class EventBus {
    private val types: MutableMap<KClass<out Event.Arguments>, Event<out Event.Arguments>> = mutableMapOf()
    internal val queue: Queue<EventQueueEntry<Event.Arguments>> = ArrayDeque()


//    internal fun dispatch() {
//        while (queue.isNotEmpty()) {
//            val entry = queue.poll()
//            entry.event(entry.arguments)
//        }
//    }

    @Suppress("UNCHECKED_CAST")
    operator fun <T : Event.Arguments> get(eventClass: KClass<T>): Event<T> {
        return types.getOrPut(eventClass) { Event<T>()} as Event<T>
    }

    inline fun <reified T : Event.Arguments> subscribe(listener: EventListener<T>) {
        val event = this[T::class]
        event.listeners.add(listener)
    }

    inline fun <reified T : Event.Arguments> unsubscribe(listener: EventListener<T>) {
        val event = this[T::class]
        event.listeners.remove(listener)
    }

    @Suppress("UNCHECKED_CAST")
    infix fun <T : Event.Arguments> publish(arguments: T) {
        val event = this[arguments::class] as Event<Event.Arguments>
        val entry = EventQueueEntry(event, arguments)
        queue.offer(entry)
    }


    data class EventQueueEntry<T : Event.Arguments>(val event: Event<T>, val arguments: T)
}


typealias EventHandler<T> = (T) -> Unit


typealias EventFilter<T> = (T) -> Boolean


data class EventListener<T : Event.Arguments>(
        var filter: EventFilter<T> = { true },
        var handler: EventHandler<T> = { })