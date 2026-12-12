package nl.entreco.elchrono

import androidx.compose.ui.window.ComposeUIViewController
import nl.entreco.elchrono.di.initApp

fun ViewController(tabletopRegionSource: TabletopRegionSource) = run {
    initApp()
    ComposeUIViewController { App(tabletopRegionSource.region) }
}
