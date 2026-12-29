package me.anno.ecs.components.mesh

import me.anno.ecs.Transform
import me.anno.ecs.components.mesh.material.MaterialBase

fun interface MeshCallback {
    /**
     * if true is returned, exit early
     * */
    fun call(mesh: IMesh, materialOverride: MaterialBase?, transform: Transform): Boolean
}