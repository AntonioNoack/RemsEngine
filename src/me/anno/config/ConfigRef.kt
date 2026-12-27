package me.anno.config

import me.anno.io.files.FileReference
import kotlin.reflect.KProperty

/**
 * reference/delegate to default configuration;
 * makes writing settings for UI much more elegant
 * */
class ConfigRef<V>(val key: String, val default: V) {

    operator fun getValue(thisRef: Any?, property: KProperty<*>): V = get()
    operator fun setValue(thisRef: Any?, property: KProperty<*>, value: V) = set(value)

    fun get(): V {
        val default = default
        @Suppress("UNCHECKED_CAST")
        return when (default) {
            // this looks really stupid, but there's lots of different functions, actually
            is Int -> DefaultConfig[key, default]
            is Long -> DefaultConfig[key, default]
            is Float -> DefaultConfig[key, default]
            is Double -> DefaultConfig[key, default]
            is Boolean -> DefaultConfig[key, default]
            is String -> DefaultConfig[key, default]
            is FileReference -> DefaultConfig[key, default]
            else -> DefaultConfig[key, default]
        } as V
    }

    fun set(value: V) {
        DefaultConfig[key] = value
    }
}