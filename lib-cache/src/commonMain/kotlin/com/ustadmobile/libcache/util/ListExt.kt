package com.ustadmobile.libcache.util

internal inline fun <T, K> List<T>.lastDistinctBy(
    selector: (T) -> K
): List<T> {
    val map = mutableMapOf<K, T>()
    forEach {
        map[selector(it)] = it
    }
    return map.values.toList()
}