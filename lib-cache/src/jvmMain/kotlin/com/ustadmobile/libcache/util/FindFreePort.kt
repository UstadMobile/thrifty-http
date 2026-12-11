package com.ustadmobile.libcache.util

import java.io.IOException
import java.net.ServerSocket

internal fun findFreePort(): Int {
    return try {
        ServerSocket(0).use { socket ->
            socket.localPort
        }
    } catch (e: IOException) {
        throw RuntimeException(e)
    }
}