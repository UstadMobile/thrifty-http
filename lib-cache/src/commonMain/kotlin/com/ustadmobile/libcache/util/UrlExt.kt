package com.ustadmobile.libcache.util

import io.ktor.http.Url
import io.ktor.http.toURI

internal fun Url.resolve(href: String): Url {
    return Url(toURI().resolve(href).toString())
}