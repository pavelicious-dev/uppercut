package de.ppproductions.engine.app

import de.ppproductions.ecs.World
import de.ppproductions.engine.util.Time
import javafx.animation.AnimationTimer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.javafx.JavaFx
import kotlinx.coroutines.launch

class GameLoop(val world: World) : AnimationTimer() {
    var previousTime: Long = System.nanoTime()
    var accumulated: Double = 0.0

    /* seconds and frames since last fps update */
    var seconds: Double = 0.0
    var frames: Int = 0

    override fun handle(now: Long) {
        val elapsedSeconds = (now - previousTime) * 1.0e-9
        Time.deltaTime.set(elapsedSeconds)
        previousTime = now
        accumulated += elapsedSeconds

        GlobalScope.launch(Dispatchers.Main) {
            launch { world.dispatchEvents() }
            while (accumulated >= Time.TIME_STEP) {
                launch(Dispatchers.Default) { world.updateSystems(this, Time.TIME_STEP) }
                accumulated -= Time.TIME_STEP
            }
            launch(Dispatchers.JavaFx) { world.render(this) }
        }

        seconds += elapsedSeconds
        frames++
        if (seconds >= 0.5) {
            Time.framesPerSecond.set((frames / seconds).toInt())
            seconds = 0.0
            frames = 0
        }
    }
}