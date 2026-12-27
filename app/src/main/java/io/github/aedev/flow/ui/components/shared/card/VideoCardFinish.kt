package io.github.aedev.flow.ui.components.shared.card

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import io.github.aedev.flow.data.local.VideoStyle
import io.github.aedev.flow.ui.theme.LocalVideoDesign

@Composable
internal fun Modifier.videoCardFinish(
    inset: Boolean,
    dense: Boolean,
): Modifier {
    val style = LocalVideoDesign.current.style
    if (dense || style == VideoStyle.ORIGINAL || style == VideoStyle.CINEMA || style == VideoStyle.AMOLED) return this
    val shape = MaterialTheme.shapes.large
    val colors = MaterialTheme.colorScheme
    val frame = if (inset) this else padding(horizontal = VideoCardDefaults.Inset)
    return when (style) {
        VideoStyle.EXPRESSIVE -> {
            frame.background(colors.secondaryContainer, shape)
        }

        VideoStyle.NEO_BRUTAL -> {
            frame.background(colors.surface, shape).border(2.dp, colors.onSurface, shape)
        }

        VideoStyle.FUTURISTIC -> {
            frame.background(colors.surface, shape).padding(6.dp)
        }

        VideoStyle.LIQUID, VideoStyle.SPATIAL, VideoStyle.FROSTED -> {
            frame
                .clip(shape)
                .background(colors.surfaceContainerHigh.copy(alpha = 0.86f))
                .border(1.dp, colors.onSurface.copy(alpha = 0.1f), shape)
        }

        VideoStyle.NOTHING -> {
            frame.background(colors.surfaceContainerLow, shape)
        }

        else -> {
            frame
        }
    }
}
