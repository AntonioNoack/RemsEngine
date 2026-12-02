package me.anno.ecs.components.light

import me.anno.ecs.annotations.ExtendableEnum
import me.anno.gpu.shader.GLSLType
import me.anno.language.translation.NameDesc

open class LightType(
    override val nameDesc: NameDesc,
    val shadowMapType: GLSLType,
) : ExtendableEnum {

    open fun getShaderCode(cutoffKeyword: String, withShadows: Boolean): String {
        return when (this) {
            SPOT -> SpotLight.getShaderCode(cutoffKeyword, withShadows)
            DIRECTIONAL -> DirectionalLight.getShaderCode(cutoffKeyword, withShadows)
            POINT -> PointLight.getShaderCode(cutoffKeyword, withShadows)
            CIRCLE -> CircleLight.getShaderCode(cutoffKeyword, withShadows)
            RECTANGLE -> RectangleLight.getShaderCode(cutoffKeyword, withShadows)
            else -> throw NotImplementedError("$nameDesc must implement getShaderCode()")
        }
    }

    override val id: Int = entries.size
    override val values: List<ExtendableEnum> get() = entries

    init {
        entries.add(this)
    }

    companion object {

        val entries = ArrayList<LightType>()

        // with shadows
        val DIRECTIONAL = LightType(NameDesc("Directional"), GLSLType.S2DAShadow)
        val SPOT = LightType(NameDesc("Spot"), GLSLType.S2DAShadow)
        val POINT = LightType(NameDesc("Point"), GLSLType.SCubeShadow)

        // without shadows for now
        val CIRCLE = LightType(NameDesc("Circle"), GLSLType.S2D)
        val RECTANGLE = LightType(NameDesc("Rectangle"), GLSLType.S2D)

    }
}