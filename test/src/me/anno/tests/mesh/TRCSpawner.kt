package me.anno.tests.mesh

import me.anno.ecs.Transform
import me.anno.ecs.components.mesh.IMesh
import me.anno.ecs.components.mesh.MeshSpawnerCallback
import me.anno.ecs.components.mesh.MeshSpawner
import me.anno.ecs.components.mesh.material.MaterialBase
import me.anno.engine.ECSRegistry
import me.anno.engine.ui.render.SceneView.Companion.testSceneWithUI
import me.anno.gpu.pipeline.Pipeline
import me.anno.mesh.Shapes
import me.anno.utils.Color.withAlpha
import me.anno.utils.structures.arrays.FloatArrayList
import me.anno.utils.structures.arrays.FloatArrayListUtils.add
import me.anno.utils.structures.lists.Lists.createArrayList

/**
 * tests a mode, where a lot more meshes are supported by limiting their transform, and therefore reducing bandwidth
 * press shift to activate the mode
 * */
fun main() {
    // fixed:
    // - size was missing, so the pipeline wasn't drawn
    // - order of operations was incorrect
    ECSRegistry.init()
    val transforms = createArrayList(25) {
        val x = it % 5
        val y = it / 5
        Transform().apply {
            localPosition = localPosition.set(x * 2.5, 0.0, y * 2.5)
            localRotation = localRotation.rotationX(x * 0.1f).rotateY(y * 0.1f)
        }
    }
    val mesh = Shapes.flatCube.front
    val spawner = object : MeshSpawner() {

        override fun forEachMesh(pipeline: Pipeline?, callback: MeshSpawnerCallback) {
            for (tr in transforms) {
                if (callback.call(mesh, null, tr)) break
            }
        }

        override fun forEachMeshGroupTRC(
            pipeline: Pipeline,
            callback: (IMesh, MaterialBase?) -> FloatArrayList,
        ): Boolean {
            val data = callback(mesh, null)
            data.ensureExtra(transforms.size * 8)
            for (i in transforms.indices) {
                val tr = transforms[i]
                val color = (0x10101 * i * 2).withAlpha(255)
                data.add(tr.localPosition)
                data.add(Float.fromBits(color))
                data.add(tr.localRotation)
            }
            return true
        }
    }
    testSceneWithUI("TRCSpawner", spawner)
}