package app.synctheme.mobile.wallpaper

import android.app.WallpaperManager

/**
 * Only the host's empty-area command is a wallpaper click. Raw MotionEvents
 * cannot distinguish a launcher icon/widget from empty background.
 */
object WallpaperTapPolicy {
    fun isEmptyAreaTap(action: String?): Boolean = action == WallpaperManager.COMMAND_TAP
}
