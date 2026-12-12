package nl.entreco.elchrono

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class TabletopRegionSourceTest {
    @Test
    fun `accepts valid bounds and clears invalid or unavailable regions`() {
        val source = TabletopRegionSource()
        source.update(270.0, 290.0, 600.0, 800.0)
        assertEquals(TabletopRegion(270.0, 290.0, 600.0, 800.0), source.region)
        source.update(270.0, 290.0, 600.0, Double.NaN)
        assertNull(source.region)
        source.update(300.0, 290.0, 600.0, 800.0)
        assertNull(source.region)
        source.update(0.0, 290.0, 600.0, 800.0)
        assertNull(source.region)
        source.update(270.0, 290.0, 600.0, 800.0)
        source.clear()
        assertNull(source.region)
    }
}
