package io.github.aedev.flow.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

private val styleKey = stringPreferencesKey("video_design_style")
private val dockKey = stringPreferencesKey("video_design_dock")

internal val Context.videoDesign: Flow<VideoDesign>
    get() =
        devicePreferencesDataStore.data
            .map {
                VideoDesign.decode(it[styleKey], it[dockKey])
            }.distinctUntilChanged()

internal suspend fun Context.setVideoStyle(style: VideoStyle) {
    devicePreferencesDataStore.edit { it[styleKey] = style.name }
}

internal suspend fun Context.setVideoDock(dock: VideoDock) {
    devicePreferencesDataStore.edit { it[dockKey] = dock.name }
}
