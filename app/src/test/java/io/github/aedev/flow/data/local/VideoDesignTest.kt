package io.github.aedev.flow.data.local

import org.junit.Assert.assertEquals
import org.junit.Test

class VideoDesignTest {
    @Test
    fun missingOrRetiredNamesRestoreTheAppDefaults() {
        assertEquals(VideoDesign(), VideoDesign.decode(null, null))
        assertEquals(VideoDesign(), VideoDesign.decode("retired", "unknown"))
        assertEquals(VideoDock.EXISTING, VideoDesign().resolvedDock)
    }

    @Test
    fun everyStyleKeepsAnExplicitDockAndLeavesMusicAlone() {
        for (style in VideoStyle.entries) {
            for (dock in VideoDock.entries) {
                val design = VideoDesign.decode(style.name, dock.name)
                assertEquals(VideoDesign(style, dock), design)
                assertEquals(VideoDesign(), design.forPage(music = true))
                assertEquals(design, design.forPage(music = false))
                if (dock != VideoDock.AUTO) assertEquals(dock, design.resolvedDock)
            }
        }
    }

    @Test
    fun automaticDockMatchesThePreset() {
        assertEquals(VideoDock.LIQUID, VideoDesign(VideoStyle.SPATIAL).resolvedDock)
        assertEquals(VideoDock.FROSTED, VideoDesign(VideoStyle.FUTURISTIC).resolvedDock)
        assertEquals(VideoDock.SOLID, VideoDesign(VideoStyle.AMOLED).resolvedDock)
    }
}
