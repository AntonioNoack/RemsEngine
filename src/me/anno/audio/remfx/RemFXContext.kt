package me.anno.audio.remfx

class RemFXContext {

    var amplitudeL0 = 0f
    var amplitudeR0 = 0f

    var deltaAmplitudeL = 0f
    var deltaAmplitudeR = 0f

    var bufferSize = 1024
    var sampleRate = 48000
    var sampleOffset = 0L
    var bufferOffset = 0

    val indices get() = bufferOffset until bufferOffset + bufferSize

    /**
     * .indices has dynamic allocations with the current Kotlin compiler,
     * so we should rather use this
     * */
    inline fun forEach(callback: (Int) -> Unit) {
        val i0 = bufferOffset
        for (i in i0 until i0 + bufferSize) {
            callback(i)
        }
    }

}