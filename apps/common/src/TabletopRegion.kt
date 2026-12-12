package nl.entreco.elchrono

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class TabletopRegion(val top: Double, val bottom: Double, val width: Double, val height: Double)

class TabletopRegionSource {
    var region by mutableStateOf<TabletopRegion?>(null)
        private set

    fun update(top: Double, bottom: Double, width: Double, height: Double) {
        region = if (top.isFinite() && bottom.isFinite() && width.isFinite() && height.isFinite() &&
            width > 0 && height > 0 && top > 0 && bottom >= top && bottom < height
        ) TabletopRegion(top, bottom, width, height) else null
    }

    fun clear() {
        region = null
    }
}
