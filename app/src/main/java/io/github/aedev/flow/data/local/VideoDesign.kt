package io.github.aedev.flow.data.local

internal enum class VideoStyle {
    ORIGINAL,
    EXPRESSIVE,
    EDITORIAL,
    NOTHING,
    SPATIAL,
    NEO_BRUTAL,
    CINEMA,
    FUTURISTIC,
    FROSTED,
    LIQUID,
    AMOLED,
}

internal enum class VideoDock {
    AUTO,
    EXISTING,
    SOLID,
    FROSTED,
    LIQUID,
}

internal data class VideoDesign(
    val style: VideoStyle = VideoStyle.ORIGINAL,
    val dock: VideoDock = VideoDock.AUTO,
) {
    val resolvedDock: VideoDock
        get() =
            when {
                dock != VideoDock.AUTO -> dock
                style == VideoStyle.ORIGINAL -> VideoDock.EXISTING
                style == VideoStyle.SPATIAL || style == VideoStyle.LIQUID -> VideoDock.LIQUID
                style == VideoStyle.FROSTED || style == VideoStyle.FUTURISTIC -> VideoDock.FROSTED
                else -> VideoDock.SOLID
            }

    fun forPage(music: Boolean): VideoDesign = if (music) VideoDesign() else this

    companion object {
        fun decode(
            style: String?,
            dock: String?,
        ): VideoDesign =
            VideoDesign(
                VideoStyle.entries.firstOrNull { it.name == style } ?: VideoStyle.ORIGINAL,
                VideoDock.entries.firstOrNull { it.name == dock } ?: VideoDock.AUTO,
            )
    }
}
