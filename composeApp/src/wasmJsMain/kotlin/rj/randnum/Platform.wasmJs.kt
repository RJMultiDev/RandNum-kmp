package rj.randnum

class WasmPlatform: Platform {
    override val name: String = "HTML/WebAssembly"
}

actual val platform: Platform
    get() = WasmPlatform()