package ecs

interface Prefab {
    val baseFamily: Family?
    val initComponents: List<Component>
}