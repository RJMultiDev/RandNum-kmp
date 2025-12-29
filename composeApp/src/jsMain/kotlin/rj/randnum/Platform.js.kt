package rj.randnum

class JsPlatform: Platform {
    override val name: String = "HTML/JavaScript"
}

actual val platform: Platform
    get() = JsPlatform()