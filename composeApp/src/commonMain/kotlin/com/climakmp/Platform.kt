package com.climakmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform