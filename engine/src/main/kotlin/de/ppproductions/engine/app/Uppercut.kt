package de.ppproductions.engine.app

import de.ppproductions.ecs.World
import de.ppproductions.engine.systems.InputSystem
import javafx.scene.layout.Region

object Uppercut {
    const val VERSION = 0.1

    val world: World = World()
    val screen: Region = Region()

    val input: InputSystem by lazy { InputSystem(world, screen) }
}