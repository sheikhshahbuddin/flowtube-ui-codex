package io.github.aedev.flow.ui.screens.settings.appearance.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp
import io.github.aedev.flow.R
import io.github.aedev.flow.data.local.VideoDesign
import io.github.aedev.flow.data.local.VideoDock
import io.github.aedev.flow.data.local.VideoStyle
import io.github.aedev.flow.ui.theme.LocalAppPalette
import io.github.aedev.flow.ui.theme.corners
import io.github.aedev.flow.ui.theme.scheme
import io.github.aedev.flow.ui.theme.title

@Composable
internal fun VideoDesignPicker(
    design: VideoDesign,
    onStyle: (VideoStyle) -> Unit,
    onDock: (VideoDock) -> Unit,
) {
    val gap = Arrangement.spacedBy(10.dp)
    val padding = PaddingValues(horizontal = 16.dp)
    Column(verticalArrangement = gap, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(stringResource(R.string.video_design_hint), Modifier.padding(padding), style = MaterialTheme.typography.bodyMedium)
        LazyRow(modifier = Modifier.selectableGroup(), contentPadding = padding, horizontalArrangement = gap) {
            items(VideoStyle.entries, key = { it.name }) { style ->
                StyleTile(style, design.style == style) { onStyle(style) }
            }
        }
        Text(stringResource(R.string.video_dock_title), Modifier.padding(padding), style = MaterialTheme.typography.titleMedium)
        Text(stringResource(R.string.video_dock_hint), Modifier.padding(padding), style = MaterialTheme.typography.bodyMedium)
        LazyRow(horizontalArrangement = gap, contentPadding = padding) {
            items(VideoDock.entries, key = { it.name }) { dock ->
                FilterChip(selected = design.dock == dock, onClick = { onDock(dock) }, label = { Text(stringResource(dock.label())) })
            }
        }
    }
}

@Composable
private fun StyleTile(
    style: VideoStyle,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val base = MaterialTheme.colorScheme
    val app = LocalAppPalette.current ?: base
    val shapes = MaterialTheme.shapes
    val palette = remember(style, app) { style.scheme(app) }
    val sampleShape = remember(style, shapes) { style.corners(shapes).large }
    Column(
        modifier =
            Modifier
                .width(164.dp)
                .clip(shapes.large)
                .background(if (selected) base.secondaryContainer else base.surfaceContainer)
                .selectable(selected, role = Role.RadioButton, onClick = onClick)
                .padding(8.dp),
    ) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clip(sampleShape)
                    .background(palette.background)
                    .padding(12.dp)
                    .clearAndSetSemantics {},
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                stringResource(R.string.app_name_uppercase),
                style = style.title(MaterialTheme.typography.titleMedium),
                color = palette.onSurface,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(16.dp).background(palette.primary, CircleShape))
                Box(Modifier.weight(1f).height(6.dp).background(palette.secondary, CircleShape))
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected, onClick = null, modifier = Modifier.padding(8.dp))
            Text(
                stringResource(style.label()),
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) base.onSecondaryContainer else base.onSurface,
            )
        }
    }
}

private fun VideoStyle.label(): Int =
    when (this) {
        VideoStyle.ORIGINAL -> R.string.video_style_original
        VideoStyle.EXPRESSIVE -> R.string.video_style_expressive
        VideoStyle.EDITORIAL -> R.string.video_style_editorial
        VideoStyle.NOTHING -> R.string.video_style_nothing
        VideoStyle.SPATIAL -> R.string.video_style_spatial
        VideoStyle.NEO_BRUTAL -> R.string.video_style_neo_brutal
        VideoStyle.CINEMA -> R.string.video_style_cinema
        VideoStyle.FUTURISTIC -> R.string.video_style_futuristic
        VideoStyle.FROSTED -> R.string.video_style_frosted
        VideoStyle.LIQUID -> R.string.video_style_liquid
        VideoStyle.AMOLED -> R.string.video_style_amoled
    }

private fun VideoDock.label(): Int =
    when (this) {
        VideoDock.AUTO -> R.string.video_dock_auto
        VideoDock.EXISTING -> R.string.video_dock_existing
        VideoDock.SOLID -> R.string.video_dock_solid
        VideoDock.FROSTED -> R.string.video_dock_frosted
        VideoDock.LIQUID -> R.string.video_dock_liquid
    }
