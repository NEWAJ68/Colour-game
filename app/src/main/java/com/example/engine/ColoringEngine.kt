package com.example.engine

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import com.example.model.ColoringPage
import com.example.model.ColoringRegion
import com.example.model.ColoringStroke
import com.example.model.StrokePoint
import kotlin.math.roundToInt

data class CompletionReport(
    val regionCoverages: Map<String, Float>,
    val completedRegionIds: Set<String>,
    val overallProgress: Float,
    val isFullyCompleted: Boolean,
    val nextSuggestedRegion: ColoringRegion?
)

/**
 * Precomputed geometry & fast hit-testing / coverage mask for a single ColoringPage.
 * Normalized coordinate space is 0..1000 in both X and Y.
 */
class PreparedColoringPage(val page: ColoringPage) {

    companion object {
        const val NORMALIZED_SIZE = 1000f
        const val MASK_SIZE = 200
        private const val MASK_SCALE = MASK_SIZE / NORMALIZED_SIZE
    }

    val normalizedPaths: Map<String, Path> = page.regions.associate { region ->
        region.id to ShapePathBuilder.buildNormalizedPath(region.shape)
    }

    private val maskPaths: List<Path> = page.regions.map { region ->
        ShapePathBuilder.buildPath(region.shape, MASK_SCALE, MASK_SCALE)
    }

    private val regionIndexGrid: IntArray = IntArray(MASK_SIZE * MASK_SIZE) { -1 }
    private val regionPixelTotals: IntArray = IntArray(page.regions.size)

    init {
        val bitmap = Bitmap.createBitmap(MASK_SIZE, MASK_SIZE, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(Color.TRANSPARENT)
        val paint = Paint().apply {
            style = Paint.Style.FILL
            isAntiAlias = false
        }
        // Render regions back-to-front so topmost visible region owns overlapping pixels
        page.regions.forEachIndexed { idx, _ ->
            paint.color = (0xFF000000.toInt()) or (idx + 1)
            canvas.drawPath(maskPaths[idx], paint)
        }
        val pixels = IntArray(MASK_SIZE * MASK_SIZE)
        bitmap.getPixels(pixels, 0, MASK_SIZE, 0, 0, MASK_SIZE, MASK_SIZE)
        bitmap.recycle()

        for (i in pixels.indices) {
            val px = pixels[i]
            val idx = (px and 0x00FFFFFF) - 1
            if ((px ushr 24) == 0xFF && idx in page.regions.indices) {
                regionIndexGrid[i] = idx
                regionPixelTotals[idx]++
            }
        }
    }

    /**
     * O(1) hit test in normalized (0..1000) coordinates. Returns topmost ColoringRegion or null if outside illustration.
     */
    fun hitTestRegion(normX: Float, normY: Float): ColoringRegion? {
        val gx = (normX * MASK_SCALE).roundToInt()
        val gy = (normY * MASK_SCALE).roundToInt()
        if (gx !in 0 until MASK_SIZE || gy !in 0 until MASK_SIZE) return null
        val idx = regionIndexGrid[gy * MASK_SIZE + gx]
        return if (idx in page.regions.indices) page.regions[idx] else null
    }

    /**
     * Measures real finger-stroke coverage per region using clipped mask rendering.
     */
    fun evaluateCoverage(strokes: List<ColoringStroke>): CompletionReport {
        if (strokes.isEmpty()) {
            val zeros = page.regions.associate { it.id to 0f }
            return CompletionReport(
                regionCoverages = zeros,
                completedRegionIds = emptySet(),
                overallProgress = 0f,
                isFullyCompleted = false,
                nextSuggestedRegion = page.regions.firstOrNull()
            )
        }

        val bitmap = Bitmap.createBitmap(MASK_SIZE, MASK_SIZE, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(Color.WHITE)

        val paint = Paint().apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            isAntiAlias = false
        }
        val dotPaint = Paint().apply {
            style = Paint.Style.FILL
            isAntiAlias = false
        }

        val regionIdxById = page.regions.mapIndexed { idx, r -> r.id to idx }.toMap()

        for (stroke in strokes) {
            val idx = regionIdxById[stroke.regionId] ?: continue
            if (stroke.points.isEmpty()) continue
            val clipPath = maskPaths[idx]
            val paintColor = if (stroke.isEraser) Color.WHITE else Color.rgb(0, 200, 80)
            val widthPx = (stroke.brushWidthNormalized * MASK_SCALE).coerceAtLeast(3f)

            canvas.save()
            canvas.clipPath(clipPath)
            if (stroke.points.size == 1) {
                dotPaint.color = paintColor
                val p = stroke.points.first()
                canvas.drawCircle(p.x * MASK_SCALE, p.y * MASK_SCALE, widthPx / 2f, dotPaint)
            } else {
                paint.color = paintColor
                paint.strokeWidth = widthPx
                val strokePath = buildSmoothAndroidPath(stroke.points, MASK_SCALE)
                canvas.drawPath(strokePath, paint)
            }
            canvas.restore()
        }

        val pixels = IntArray(MASK_SIZE * MASK_SIZE)
        bitmap.getPixels(pixels, 0, MASK_SIZE, 0, 0, MASK_SIZE, MASK_SIZE)
        bitmap.recycle()

        val coloredCounts = IntArray(page.regions.size)
        for (i in pixels.indices) {
            val idx = regionIndexGrid[i]
            if (idx >= 0 && pixels[i] != Color.WHITE) {
                coloredCounts[idx]++
            }
        }

        val coverages = LinkedHashMap<String, Float>()
        val completed = LinkedHashSet<String>()
        var sumRatio = 0f

        page.regions.forEachIndexed { idx, region ->
            val total = regionPixelTotals[idx]
            val ratio = if (total <= 0) 1f else (coloredCounts[idx].toFloat() / total.toFloat()).coerceIn(0f, 1f)
            coverages[region.id] = ratio
            // Toddler-friendly auto-complete threshold: once kids color most of a part,
            // small uncolored side edges automatically fill cleanly!
            val threshold = if (total < 160) 0.28f else 0.42f
            if (ratio >= threshold) {
                completed.add(region.id)
            }
            sumRatio += (ratio / threshold).coerceIn(0f, 1f)
        }

        val overall = if (page.regions.isEmpty()) 0f else (sumRatio / page.regions.size).coerceIn(0f, 1f)
        val allDone = page.regions.isNotEmpty() && completed.size == page.regions.size
        val nextSuggested = page.regions.firstOrNull { it.id !in completed }

        return CompletionReport(
            regionCoverages = coverages,
            completedRegionIds = completed,
            overallProgress = if (allDone) 1f else overall,
            isFullyCompleted = allDone,
            nextSuggestedRegion = nextSuggested
        )
    }

    fun getRegionCenter(regionId: String): StrokePoint {
        val path = normalizedPaths[regionId] ?: return StrokePoint(500f, 500f)
        val bounds = RectF()
        path.computeBounds(bounds, true)
        return StrokePoint(bounds.centerX(), bounds.centerY())
    }
}

fun buildSmoothAndroidPath(points: List<StrokePoint>, scale: Float, offsetX: Float = 0f, offsetY: Float = 0f): Path {
    val path = Path()
    if (points.isEmpty()) return path
    val first = points.first()
    path.moveTo(first.x * scale + offsetX, first.y * scale + offsetY)
    if (points.size == 1) return path
    for (i in 1 until points.size) {
        val prev = points[i - 1]
        val curr = points[i]
        val midX = ((prev.x + curr.x) * 0.5f) * scale + offsetX
        val midY = ((prev.y + curr.y) * 0.5f) * scale + offsetY
        path.quadTo(prev.x * scale + offsetX, prev.y * scale + offsetY, midX, midY)
    }
    val last = points.last()
    path.lineTo(last.x * scale + offsetX, last.y * scale + offsetY)
    return path
}
