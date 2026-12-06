package com.example.engine

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.FileProvider
import com.example.model.ColoringPage
import com.example.model.ColoringStroke
import com.example.model.DetailSpec
import com.example.model.StrokePoint
import java.io.File
import java.io.FileOutputStream

/**
 * Renders ColoringPages + clipped user strokes to crisp high-resolution Bitmaps,
 * handles stroke serialization for reopening artwork, PNG export via MediaStore,
 * and zero-permission sharing via FileProvider.
 */
object ArtworkRenderer {

    fun renderToBitmap(
        page: ColoringPage,
        strokes: List<ColoringStroke>,
        sizePx: Int = 1080,
        highContrastOutlines: Boolean = false
    ): Bitmap {
        val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(Color.WHITE)

        val scale = sizePx / PreparedColoringPage.NORMALIZED_SIZE
        val scaledPaths = page.regions.associate { r ->
            r.id to ShapePathBuilder.buildPath(r.shape, scale, scale)
        }

        val whiteFill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.WHITE
        }
        val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
        val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
        }
        val outlinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.BLACK
            strokeWidth = (if (highContrastOutlines) 16f else 11.5f) * scale
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }

        // Group strokes by region while preserving each region's back-to-front paint layering
        val strokesByRegion = strokes.groupBy { it.regionId }
        val completedIds = PreparedColoringPage(page).evaluateCoverage(strokes).completedRegionIds
        val autoFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }

        for (region in page.regions) {
            val path = scaledPaths[region.id] ?: continue
            // 1. Paint clean white region base so underlying overlapping regions don't bleed through
            canvas.drawPath(path, whiteFill)

            val regionStrokes = strokesByRegion[region.id].orEmpty()
            val lastColorStroke = regionStrokes.lastOrNull { !it.isEraser }

            // 2. If region is completed, auto-fill any tiny remaining side edges cleanly!
            if (region.id in completedIds && lastColorStroke != null) {
                autoFillPaint.color = lastColorStroke.colorArgb
                canvas.drawPath(path, autoFillPaint)
            } else if (regionStrokes.isNotEmpty()) {
                canvas.save()
                canvas.clipPath(path)
                for (s in regionStrokes) {
                    if (s.points.isEmpty()) continue
                    val widthPx = s.brushWidthNormalized * scale
                    val drawColor = if (s.isEraser) Color.WHITE else s.colorArgb
                    if (s.points.size == 1) {
                        dotPaint.color = drawColor
                        val p = s.points.first()
                        canvas.drawCircle(p.x * scale, p.y * scale, widthPx / 2f, dotPaint)
                    } else {
                        strokePaint.color = drawColor
                        strokePaint.strokeWidth = widthPx
                        canvas.drawPath(buildSmoothAndroidPath(s.points, scale), strokePaint)
                    }
                }
                canvas.restore()
            }

            // 3. Crisp thick black outline on top
            canvas.drawPath(path, outlinePaint)
        }

        // 4. Draw decorative cartoon details (eyes, smiles, lines, dots)
        drawDetails(canvas, page.details, scale, highContrastOutlines)
        return bitmap
    }

    private fun drawDetails(
        canvas: Canvas,
        details: List<DetailSpec>,
        scale: Float,
        highContrastOutlines: Boolean
    ) {
        val fillBlack = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.BLACK
        }
        val fillWhite = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.WHITE
        }
        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.BLACK
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
        val widthBoost = if (highContrastOutlines) 1.3f else 1f

        for (detail in details) {
            when (detail) {
                is DetailSpec.Dot -> {
                    if (detail.filled) {
                        canvas.drawCircle(detail.cx * scale, detail.cy * scale, detail.r * scale, fillBlack)
                    } else {
                        linePaint.strokeWidth = 8f * scale * widthBoost
                        canvas.drawCircle(detail.cx * scale, detail.cy * scale, detail.r * scale, linePaint)
                    }
                }
                is DetailSpec.Line -> {
                    linePaint.strokeWidth = detail.strokeWidth * scale * widthBoost
                    canvas.drawLine(
                        detail.x1 * scale,
                        detail.y1 * scale,
                        detail.x2 * scale,
                        detail.y2 * scale,
                        linePaint
                    )
                }
                is DetailSpec.Smile -> {
                    linePaint.strokeWidth = 9f * scale * widthBoost
                    val rect = RectF(
                        (detail.cx - detail.rx) * scale,
                        (detail.cy - detail.ry) * scale,
                        (detail.cx + detail.rx) * scale,
                        (detail.cy + detail.ry) * scale
                    )
                    canvas.drawArc(rect, detail.startDeg, detail.sweepDeg, false, linePaint)
                }
                is DetailSpec.CuteEyes -> {
                    val half = detail.spacing / 2f
                    val r = detail.eyeR * scale
                    canvas.drawCircle((detail.cx - half) * scale, detail.cy * scale, r, fillBlack)
                    canvas.drawCircle((detail.cx + half) * scale, detail.cy * scale, r, fillBlack)
                    canvas.drawCircle((detail.cx - half - detail.eyeR * 0.25f) * scale, (detail.cy - detail.eyeR * 0.25f) * scale, r * 0.34f, fillWhite)
                    canvas.drawCircle((detail.cx + half - detail.eyeR * 0.25f) * scale, (detail.cy - detail.eyeR * 0.25f) * scale, r * 0.34f, fillWhite)
                }
                is DetailSpec.CurvePath -> {
                    linePaint.strokeWidth = detail.strokeWidth * scale * widthBoost
                    val raw = ShapePathBuilder.parseSvgPath(detail.pathData)
                    val matrix = android.graphics.Matrix().apply { setScale(scale, scale) }
                    raw.transform(matrix)
                    canvas.drawPath(raw, linePaint)
                }
            }
        }
    }

    fun saveInternalThumbnail(context: Context, artworkId: String, bitmap: Bitmap): String {
        val dir = File(context.filesDir, "artworks").apply { mkdirs() }
        val file = File(dir, "$artworkId.png")
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 95, out)
        }
        return file.absolutePath
    }

    /**
     * Zero-permission PNG download to public Pictures/MagicPencilWorld via MediaStore on API 29+.
     */
    fun exportPngToGallery(context: Context, title: String, bitmap: Bitmap): Boolean {
        return try {
            val safeName = title.lowercase().replace(Regex("[^a-z0-9]+"), "_")
            val fileName = "magic_pencil_${safeName}_${System.currentTimeMillis()}.png"
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val values = ContentValues().apply {
                    put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                    put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                    put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/MagicPencilWorld")
                    put(MediaStore.Images.Media.IS_PENDING, 1)
                }
                val resolver = context.contentResolver
                val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) ?: return false
                resolver.openOutputStream(uri)?.use { out ->
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                }
                values.clear()
                values.put(MediaStore.Images.Media.IS_PENDING, 0)
                resolver.update(uri, values, null, null)
                true
            } else {
                val dir = File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "MagicPencilWorld").apply { mkdirs() }
                val file = File(dir, fileName)
                FileOutputStream(file).use { out ->
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                }
                true
            }
        } catch (_: Exception) {
            false
        }
    }

    fun shareArtworkPng(context: Context, title: String, bitmap: Bitmap) {
        val shareDir = File(context.cacheDir, "shared_artworks").apply { mkdirs() }
        val file = File(shareDir, "magic_pencil_share_${System.currentTimeMillis()}.png")
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Look at my $title from Magic Pencil World!")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val chooser = Intent.createChooser(intent, "Share $title Artwork").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(chooser)
    }

    /**
     * Compact, fast local stroke serialization so saved drawings reopen with full editability.
     */
    fun serializeStrokes(strokes: List<ColoringStroke>): String {
        val sb = StringBuilder()
        strokes.forEachIndexed { idx, s ->
            if (idx > 0) sb.append('\n')
            sb.append(s.regionId).append('|')
                .append(s.colorArgb).append('|')
                .append(if (s.isEraser) "1" else "0").append('|')
                .append(s.brushWidthNormalized).append('|')
            s.points.forEachIndexed { pIdx, pt ->
                if (pIdx > 0) sb.append(';')
                sb.append(pt.x.toInt()).append(',').append(pt.y.toInt())
            }
        }
        return sb.toString()
    }

    fun deserializeStrokes(serialized: String): List<ColoringStroke> {
        if (serialized.isBlank()) return emptyList()
        return serialized.lineSequence().mapNotNull { line ->
            val parts = line.split('|')
            if (parts.size < 5) return@mapNotNull null
            val regionId = parts[0]
            val colorArgb = parts[1].toIntOrNull() ?: return@mapNotNull null
            val isEraser = parts[2] == "1"
            val width = parts[3].toFloatOrNull() ?: 48f
            val points = parts[4].split(';').mapNotNull { pair ->
                val xy = pair.split(',')
                if (xy.size != 2) return@mapNotNull null
                val x = xy[0].toFloatOrNull() ?: return@mapNotNull null
                val y = xy[1].toFloatOrNull() ?: return@mapNotNull null
                StrokePoint(x, y)
            }
            if (points.isEmpty()) null else ColoringStroke(regionId, colorArgb, isEraser, width, points)
        }.toList()
    }
}
