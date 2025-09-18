package com.example.composeplayground.ui.utils

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

/**
 * Wrapper enums for Compose parameter types to enable stable UI control.
 * These enums map to their corresponding Compose types.
 */

enum class HArrangement(val value: Arrangement.Horizontal, val displayName: String) {
    START(Arrangement.Start, "Start"),
    CENTER(Arrangement.Center, "Center"),  
    END(Arrangement.End, "End"),
    SPACE_BETWEEN(Arrangement.SpaceBetween, "Space Between"),
    SPACE_AROUND(Arrangement.SpaceAround, "Space Around"),
    SPACE_EVENLY(Arrangement.SpaceEvenly, "Space Evenly")
}

enum class VArrangement(val value: Arrangement.Vertical, val displayName: String) {
    TOP(Arrangement.Top, "Top"),
    CENTER(Arrangement.Center, "Center"),
    BOTTOM(Arrangement.Bottom, "Bottom"),
    SPACE_BETWEEN(Arrangement.SpaceBetween, "Space Between"),
    SPACE_AROUND(Arrangement.SpaceAround, "Space Around"),
    SPACE_EVENLY(Arrangement.SpaceEvenly, "Space Evenly")
}

enum class HAlignment(val value: Alignment.Horizontal, val displayName: String) {
    START(Alignment.Start, "Start"),
    CENTER_HORIZONTALLY(Alignment.CenterHorizontally, "Center"),
    END(Alignment.End, "End")
}

enum class VAlignment(val value: Alignment.Vertical, val displayName: String) {
    TOP(Alignment.Top, "Top"),
    CENTER_VERTICALLY(Alignment.CenterVertically, "Center"),
    BOTTOM(Alignment.Bottom, "Bottom")
}

enum class BoxAlignment(val value: Alignment, val displayName: String) {
    TOP_START(Alignment.TopStart, "Top Start"),
    TOP_CENTER(Alignment.TopCenter, "Top Center"),
    TOP_END(Alignment.TopEnd, "Top End"),
    CENTER_START(Alignment.CenterStart, "Center Start"),
    CENTER(Alignment.Center, "Center"),
    CENTER_END(Alignment.CenterEnd, "Center End"),
    BOTTOM_START(Alignment.BottomStart, "Bottom Start"),
    BOTTOM_CENTER(Alignment.BottomCenter, "Bottom Center"),
    BOTTOM_END(Alignment.BottomEnd, "Bottom End")
}

enum class ContentScaleType(val value: ContentScale, val displayName: String) {
    CROP(ContentScale.Crop, "Crop"),
    FIT(ContentScale.Fit, "Fit"),
    FILL_BOUNDS(ContentScale.FillBounds, "Fill Bounds"),
    FILL_WIDTH(ContentScale.FillWidth, "Fill Width"),
    FILL_HEIGHT(ContentScale.FillHeight, "Fill Height"),
    INSIDE(ContentScale.Inside, "Inside"),
    NONE(ContentScale.None, "None")
}

enum class TextAlignType(val value: TextAlign, val displayName: String) {
    LEFT(TextAlign.Left, "Left"),
    RIGHT(TextAlign.Right, "Right"),
    CENTER(TextAlign.Center, "Center"),
    JUSTIFY(TextAlign.Justify, "Justify"),
    START(TextAlign.Start, "Start"),
    END(TextAlign.End, "End")
}

enum class FontWeightType(val value: FontWeight, val displayName: String) {
    THIN(FontWeight.Thin, "Thin"),
    EXTRA_LIGHT(FontWeight.ExtraLight, "Extra Light"),
    LIGHT(FontWeight.Light, "Light"),
    NORMAL(FontWeight.Normal, "Normal"),
    MEDIUM(FontWeight.Medium, "Medium"),
    SEMI_BOLD(FontWeight.SemiBold, "Semi Bold"),
    BOLD(FontWeight.Bold, "Bold"),
    EXTRA_BOLD(FontWeight.ExtraBold, "Extra Bold"),
    BLACK(FontWeight.Black, "Black")
}
