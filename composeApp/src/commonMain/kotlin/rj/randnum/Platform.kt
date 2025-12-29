package rj.randnum

interface Platform {
    val name: String
}

expect val platform: Platform