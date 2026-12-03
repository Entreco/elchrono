package nl.entreco.elchrono

import java.awt.Color as AwtColor
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import nl.entreco.elchrono.desktop.resources.Res
import nl.entreco.elchrono.desktop.resources.app_icon
import nl.entreco.elchrono.di.initApp
import org.jetbrains.compose.resources.painterResource

fun main() {
    initApp()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "El Chrono",
            icon = painterResource(Res.drawable.app_icon),
        ) {
            App(onBackgroundChanged = { window.background = AwtColor(it.toInt(), true) })
        }
    }
}
