package nl.entreco.elchrono

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document
import nl.entreco.elchrono.di.initApp

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val body = checkNotNull(document.body) { "Browser document body is unavailable." }
    body.style.backgroundColor = DEFAULT_STARTUP_BACKGROUND
    initApp()
    ComposeViewport {
        App(onBackgroundChanged = { body.style.backgroundColor = it.toCssColor() })
    }
}

private fun Long.toCssColor(): String {
    val alpha = (this shr 24) and 0xFF
    val red = (this shr 16) and 0xFF
    val green = (this shr 8) and 0xFF
    val blue = this and 0xFF
    return "rgba($red, $green, $blue, ${alpha / 255.0})"
}

private const val DEFAULT_STARTUP_BACKGROUND = "#151517"
