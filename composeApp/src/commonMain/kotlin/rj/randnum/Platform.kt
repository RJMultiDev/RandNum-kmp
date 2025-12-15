package rj.randnum

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform