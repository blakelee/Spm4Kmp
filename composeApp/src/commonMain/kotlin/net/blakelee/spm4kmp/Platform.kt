package net.blakelee.spm4kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform