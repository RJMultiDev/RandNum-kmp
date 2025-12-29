package rj.randnum

class JVMPlatform: Platform {
    override val name: String = "JVM/${System.getProperty("java.version")}"
}

actual val platform: Platform
    get() = JVMPlatform()