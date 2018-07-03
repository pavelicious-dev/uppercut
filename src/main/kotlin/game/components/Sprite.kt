package game.components

import ecs.Component

data class Sprite(var fileName: String = "",
                  var layer: Int = 0) : Component()