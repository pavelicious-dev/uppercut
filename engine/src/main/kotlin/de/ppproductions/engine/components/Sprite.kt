package de.ppproductions.engine.components

import de.ppproductions.ecs.Component

data class Sprite(var fileName: String = "",
                  var layer: Int = 0) : Component()