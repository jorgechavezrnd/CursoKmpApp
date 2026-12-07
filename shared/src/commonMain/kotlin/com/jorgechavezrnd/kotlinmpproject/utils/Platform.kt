package com.jorgechavezrnd.kotlinmpproject.utils

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform