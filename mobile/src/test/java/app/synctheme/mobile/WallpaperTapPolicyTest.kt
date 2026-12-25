package app.synctheme.mobile

import android.app.WallpaperManager
import app.synctheme.mobile.wallpaper.WallpaperTapPolicy
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WallpaperTapPolicyTest {
    @Test fun onlyLauncherConfirmedEmptyAreaCanOpen() {
        assertTrue(WallpaperTapPolicy.isEmptyAreaTap(WallpaperManager.COMMAND_TAP))
        assertFalse(WallpaperTapPolicy.isEmptyAreaTap(WallpaperManager.COMMAND_SECONDARY_TAP))
        assertFalse(WallpaperTapPolicy.isEmptyAreaTap(WallpaperManager.COMMAND_DROP))
        assertFalse(WallpaperTapPolicy.isEmptyAreaTap(null))
        assertFalse(WallpaperTapPolicy.isEmptyAreaTap("raw_touch"))
    }
}
