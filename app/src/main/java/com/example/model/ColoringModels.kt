package com.example.model

import androidx.compose.ui.graphics.Color

enum class ColoringCategory(
    val id: String,
    val displayName: String,
    val accentHex: Long,
    val secondaryHex: Long,
    val badgeSymbol: String
) {
    FRUITS("fruits", "Fruits", 0xFFFF595E, 0xFFFFCA3A, "🍎"),
    VEGETABLES("vegetables", "Vegetables", 0xFF52B788, 0xFF95D5B2, "🥕"),
    BIRDS("birds", "Birds", 0xFF4CC9F0, 0xFF4895EF, "🦜"),
    ANIMALS("animals", "Animals", 0xFFFF9F1C, 0xFFFFBF69, "🦁"),
    SEA_ANIMALS("sea_animals", "Sea Animals", 0xFF0096C7, 0xFF48CAE4, "🐬"),
    FLOWERS_NATURE("flowers_nature", "Flowers & Nature", 0xFFFF5D8F, 0xFFFFACC5, "🌻"),
    VEHICLES("vehicles", "Vehicles", 0xFF4361EE, 0xFF4CC9F0, "🚗"),
    FOOD("food", "Yummy Food", 0xFFF72585, 0xFFFF9F1C, "🍦"),
    EVERYDAY_OBJECTS("everyday_objects", "Everyday Objects", 0xFF7209B7, 0xFFB5179E, "🏠"),
    UNDERWATER_WORLD("underwater_world", "Underwater World", 0xFF0077B6, 0xFF00B4D8, "🐠"),
    SPACE("space", "Space", 0xFF3A0CA3, 0xFF7209B7, "🚀"),
    DINOSAURS("dinosaurs", "Dinosaurs", 0xFF38B000, 0xFF70E000, "🦕"),
    CHRISTMAS("christmas", "Christmas", 0xFFD90429, 0xFF2B9348, "🎄"),
    BIRTHDAY_PARTY("birthday_party", "Birthday Party", 0xFFFF4D6D, 0xFFFFD166, "🎂"),
    FARM_ANIMALS("farm_animals", "Farm Animals", 0xFFE76F51, 0xFFF4A261, "🐄"),
    FAIRY_TALE("fairy_tale", "Fairy Tale", 0xFF9B5DE5, 0xFFF15BB5, "🦄")
}

data class PencilColor(
    val id: String,
    val name: String,
    val color: Color,
    val darkShade: Color,
    val lightShade: Color,
    val funExample: String
)

object PencilPalette {
    val pencils: List<PencilColor> = listOf(
        PencilColor("red", "Red", Color(0xFFE63946), Color(0xFFB51D29), Color(0xFFFF7582), "Red like a sweet Apple!"),
        PencilColor("orange", "Orange", Color(0xFFFF7B00), Color(0xFFCC5800), Color(0xFFFFAA4C), "Orange like a crunchy Carrot!"),
        PencilColor("yellow", "Yellow", Color(0xFFFFD500), Color(0xFFD6A800), Color(0xFFFFEA75), "Yellow like the sunny Sun!"),
        PencilColor("light_green", "Light Green", Color(0xFF70E000), Color(0xFF4FA800), Color(0xFFB5FF66), "Light Green like fresh Peas!"),
        PencilColor("green", "Green", Color(0xFF2B9348), Color(0xFF1B6B32), Color(0xFF62C97D), "Green like a tree Leaf!"),
        PencilColor("dark_green", "Dark Green", Color(0xFF1B4332), Color(0xFF0D281E), Color(0xFF40755C), "Dark Green like a Pine Tree!"),
        PencilColor("sky_blue", "Sky Blue", Color(0xFF4CC9F0), Color(0xFF1B9EC9), Color(0xFF9CE6FF), "Sky Blue like fluffy Clouds!"),
        PencilColor("blue", "Blue", Color(0xFF2563EB), Color(0xFF1A45AD), Color(0xFF6DA0FF), "Blue like the Ocean waves!"),
        PencilColor("dark_blue", "Dark Blue", Color(0xFF1D3557), Color(0xFF0F1E36), Color(0xFF486691), "Dark Blue like the Night Sky!"),
        PencilColor("turquoise", "Turquoise", Color(0xFF06D6A0), Color(0xFF039E74), Color(0xFF6CF2CE), "Turquoise like a Mermaid Lagoon!"),
        PencilColor("purple", "Purple", Color(0xFF7B2CBF), Color(0xFF531887), Color(0xFFB36CE8), "Purple like juicy Grapes!"),
        PencilColor("violet", "Violet", Color(0xFF9D4EDD), Color(0xFF7229B0), Color(0xFFC991F5), "Violet like magic Flowers!"),
        PencilColor("magenta", "Magenta", Color(0xFFD90368), Color(0xFFA1004B), Color(0xFFFF5EA8), "Magenta like Dragon Fruit!"),
        PencilColor("pink", "Pink", Color(0xFFFF6B9D), Color(0xFFD43F73), Color(0xFFFFA8C6), "Pink like a Flamingo!"),
        PencilColor("coral", "Coral", Color(0xFFFF6B6B), Color(0xFFD14141), Color(0xFFFFA3A3), "Coral like an Ocean Reef!"),
        PencilColor("peach", "Peach", Color(0xFFFFB5A7), Color(0xFFE08677), Color(0xFFFFD8D1), "Peach like a soft Peach!"),
        PencilColor("brown", "Brown", Color(0xFF8B5A2B), Color(0xFF5C3A19), Color(0xFFB88454), "Brown like a Teddy Bear!"),
        PencilColor("tan", "Light Brown", Color(0xFFC68B59), Color(0xFF946134), Color(0xFFE3B68D), "Light Brown like a Lion!"),
        PencilColor("gold", "Gold", Color(0xFFEAB308), Color(0xFFB58500), Color(0xFFFFDF73), "Gold like a Royal Crown!"),
        PencilColor("silver", "Silver", Color(0xFFB0BEC5), Color(0xFF7E8E96), Color(0xFFDCE5EA), "Silver like a Space Rocket!"),
        PencilColor("grey", "Grey", Color(0xFF6C757D), Color(0xFF495057), Color(0xFFA2ABB3), "Grey like a friendly Elephant!"),
        PencilColor("cream", "Cream", Color(0xFFFFF3C4), Color(0xFFD9C789), Color(0xFFFFFAE0), "Cream like Vanilla Ice Cream!"),
        PencilColor("white", "White", Color(0xFFF8F9FA), Color(0xFFCFD6DE), Color(0xFFFFFFFF), "White like a happy Snowman!"),
        PencilColor("black", "Black", Color(0xFF212529), Color(0xFF000000), Color(0xFF525A63), "Black like a cute Penguin!")
    )

    fun byId(id: String): PencilColor = pencils.firstOrNull { it.id == id } ?: pencils.first()
}

data class Pt(val x: Float, val y: Float)

/**
 * Composable vector geometry primitives normalized to a 1000 x 1000 canvas.
 */
sealed class ShapeSpec {
    data class Circle(val cx: Float, val cy: Float, val r: Float) : ShapeSpec()
    data class Oval(val cx: Float, val cy: Float, val rx: Float, val ry: Float, val rotationDeg: Float = 0f) : ShapeSpec()
    data class RoundRect(
        val left: Float,
        val top: Float,
        val right: Float,
        val bottom: Float,
        val radius: Float = 24f,
        val rotationDeg: Float = 0f
    ) : ShapeSpec()
    data class Polygon(val points: List<Pt>, val smooth: Boolean = false) : ShapeSpec()
    data class Star(
        val cx: Float,
        val cy: Float,
        val outerR: Float,
        val innerR: Float,
        val spikes: Int = 5,
        val rotationDeg: Float = -90f
    ) : ShapeSpec()
    data class Heart(val cx: Float, val cy: Float, val width: Float, val height: Float) : ShapeSpec()
    data class Leaf(val cx: Float, val cy: Float, val length: Float, val width: Float, val angleDeg: Float = -35f) : ShapeSpec()
    data class Teardrop(val cx: Float, val cy: Float, val width: Float, val height: Float, val rotationDeg: Float = 0f) : ShapeSpec()
    data class Cloud(val cx: Float, val cy: Float, val width: Float, val height: Float) : ShapeSpec()
    data class Crescent(val cx: Float, val cy: Float, val r: Float, val offsetX: Float = 0.38f, val offsetY: Float = -0.1f) : ShapeSpec()
    data class ArcBand(
        val cx: Float,
        val cy: Float,
        val outerR: Float,
        val innerR: Float,
        val startAngleDeg: Float,
        val sweepAngleDeg: Float
    ) : ShapeSpec()
    data class SvgPath(val pathData: String) : ShapeSpec()
    data class Union(val shapes: List<ShapeSpec>) : ShapeSpec()
}

/**
 * Non-colorable decorative line art drawn on top (cute eyes, smiles, seeds, stripes).
 */
sealed class DetailSpec {
    data class Dot(val cx: Float, val cy: Float, val r: Float, val filled: Boolean = true) : DetailSpec()
    data class Line(val x1: Float, val y1: Float, val x2: Float, val y2: Float, val strokeWidth: Float = 8f) : DetailSpec()
    data class Smile(val cx: Float, val cy: Float, val rx: Float, val ry: Float, val startDeg: Float = 15f, val sweepDeg: Float = 150f) : DetailSpec()
    data class CuteEyes(val cx: Float, val cy: Float, val spacing: Float = 64f, val eyeR: Float = 14f) : DetailSpec()
    data class CurvePath(val pathData: String, val strokeWidth: Float = 8f) : DetailSpec()
}

data class ColoringRegion(
    val id: String,
    val name: String,
    val suggestedColorId: String,
    val shape: ShapeSpec
)

data class ColoringPage(
    val id: String,
    val title: String,
    val category: ColoringCategory,
    val regions: List<ColoringRegion>,
    val details: List<DetailSpec> = emptyList()
)

data class StrokePoint(val x: Float, val y: Float)

data class ColoringStroke(
    val regionId: String,
    val colorArgb: Int,
    val isEraser: Boolean,
    val brushWidthNormalized: Float,
    val points: List<StrokePoint>
)
