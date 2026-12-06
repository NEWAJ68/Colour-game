package com.example.engine

import android.graphics.Matrix
import android.graphics.Path
import android.graphics.RectF
import com.example.model.ShapeSpec
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Converts normalized (0..1000) ShapeSpecs and SVG path data strings into Android Graphics Paths.
 */
object ShapePathBuilder {

    fun buildPath(spec: ShapeSpec, scaleX: Float = 1f, scaleY: Float = 1f, offsetX: Float = 0f, offsetY: Float = 0f): Path {
        val raw = buildNormalizedPath(spec)
        if (scaleX == 1f && scaleY == 1f && offsetX == 0f && offsetY == 0f) return raw
        val matrix = Matrix().apply {
            setScale(scaleX, scaleY)
            postTranslate(offsetX, offsetY)
        }
        val transformed = Path()
        raw.transform(matrix, transformed)
        return transformed
    }

    fun buildNormalizedPath(spec: ShapeSpec): Path {
        return when (spec) {
            is ShapeSpec.Circle -> Path().apply {
                addCircle(spec.cx, spec.cy, spec.r, Path.Direction.CW)
            }

            is ShapeSpec.Oval -> Path().apply {
                addOval(
                    RectF(spec.cx - spec.rx, spec.cy - spec.ry, spec.cx + spec.rx, spec.cy + spec.ry),
                    Path.Direction.CW
                )
                if (spec.rotationDeg != 0f) {
                    val m = Matrix().apply { setRotate(spec.rotationDeg, spec.cx, spec.cy) }
                    transform(m)
                }
            }

            is ShapeSpec.RoundRect -> Path().apply {
                addRoundRect(
                    RectF(spec.left, spec.top, spec.right, spec.bottom),
                    spec.radius,
                    spec.radius,
                    Path.Direction.CW
                )
                if (spec.rotationDeg != 0f) {
                    val cx = (spec.left + spec.right) / 2f
                    val cy = (spec.top + spec.bottom) / 2f
                    val m = Matrix().apply { setRotate(spec.rotationDeg, cx, cy) }
                    transform(m)
                }
            }

            is ShapeSpec.Polygon -> Path().apply {
                val pts = spec.points
                if (pts.size >= 3) {
                    if (!spec.smooth) {
                        moveTo(pts[0].x, pts[0].y)
                        for (i in 1 until pts.size) {
                            lineTo(pts[i].x, pts[i].y)
                        }
                        close()
                    } else {
                        val firstMidX = (pts.last().x + pts[0].x) / 2f
                        val firstMidY = (pts.last().y + pts[0].y) / 2f
                        moveTo(firstMidX, firstMidY)
                        for (i in pts.indices) {
                            val curr = pts[i]
                            val next = pts[(i + 1) % pts.size]
                            val midX = (curr.x + next.x) / 2f
                            val midY = (curr.y + next.y) / 2f
                            quadTo(curr.x, curr.y, midX, midY)
                        }
                        close()
                    }
                }
            }

            is ShapeSpec.Star -> Path().apply {
                val count = spec.spikes * 2
                for (i in 0 until count) {
                    val radius = if (i % 2 == 0) spec.outerR else spec.innerR
                    val angle = Math.toRadians((spec.rotationDeg + i * 360.0 / count))
                    val x = spec.cx + (radius * cos(angle)).toFloat()
                    val y = spec.cy + (radius * sin(angle)).toFloat()
                    if (i == 0) moveTo(x, y) else lineTo(x, y)
                }
                close()
            }

            is ShapeSpec.Heart -> Path().apply {
                val w = spec.width
                val h = spec.height
                val cx = spec.cx
                val topY = spec.cy - h * 0.25f
                moveTo(cx, spec.cy + h * 0.5f)
                cubicTo(cx - w * 0.55f, spec.cy + h * 0.12f, cx - w * 0.58f, topY - h * 0.35f, cx, topY + h * 0.05f)
                cubicTo(cx + w * 0.58f, topY - h * 0.35f, cx + w * 0.55f, spec.cy + h * 0.12f, cx, spec.cy + h * 0.5f)
                close()
            }

            is ShapeSpec.Leaf -> Path().apply {
                val halfL = spec.length / 2f
                val halfW = spec.width / 2f
                moveTo(spec.cx - halfL, spec.cy)
                quadTo(spec.cx, spec.cy - halfW * 1.45f, spec.cx + halfL, spec.cy)
                quadTo(spec.cx, spec.cy + halfW * 1.45f, spec.cx - halfL, spec.cy)
                close()
                if (spec.angleDeg != 0f) {
                    val m = Matrix().apply { setRotate(spec.angleDeg, spec.cx, spec.cy) }
                    transform(m)
                }
            }

            is ShapeSpec.Teardrop -> Path().apply {
                val halfW = spec.width / 2f
                val halfH = spec.height / 2f
                val topY = spec.cy - halfH
                val botY = spec.cy + halfH
                moveTo(spec.cx, topY)
                cubicTo(spec.cx + halfW * 1.25f, spec.cy - halfH * 0.05f, spec.cx + halfW, botY, spec.cx, botY)
                cubicTo(spec.cx - halfW, botY, spec.cx - halfW * 1.25f, spec.cy - halfH * 0.05f, spec.cx, topY)
                close()
                if (spec.rotationDeg != 0f) {
                    val m = Matrix().apply { setRotate(spec.rotationDeg, spec.cx, spec.cy) }
                    transform(m)
                }
            }

            is ShapeSpec.Cloud -> {
                val w = spec.width
                val h = spec.height
                val p1 = Path().apply { addCircle(spec.cx - w * 0.28f, spec.cy + h * 0.08f, h * 0.36f, Path.Direction.CW) }
                val p2 = Path().apply { addCircle(spec.cx - w * 0.10f, spec.cy - h * 0.14f, h * 0.44f, Path.Direction.CW) }
                val p3 = Path().apply { addCircle(spec.cx + w * 0.15f, spec.cy - h * 0.08f, h * 0.40f, Path.Direction.CW) }
                val p4 = Path().apply { addCircle(spec.cx + w * 0.32f, spec.cy + h * 0.10f, h * 0.32f, Path.Direction.CW) }
                val base = Path().apply {
                    addRoundRect(
                        RectF(spec.cx - w * 0.36f, spec.cy - h * 0.05f, spec.cx + w * 0.38f, spec.cy + h * 0.44f),
                        h * 0.25f,
                        h * 0.25f,
                        Path.Direction.CW
                    )
                }
                val result = Path(base)
                result.op(p1, Path.Op.UNION)
                result.op(p2, Path.Op.UNION)
                result.op(p3, Path.Op.UNION)
                result.op(p4, Path.Op.UNION)
                result
            }

            is ShapeSpec.Crescent -> {
                val outer = Path().apply { addCircle(spec.cx, spec.cy, spec.r, Path.Direction.CW) }
                val inner = Path().apply {
                    addCircle(
                        spec.cx + spec.r * spec.offsetX,
                        spec.cy + spec.r * spec.offsetY,
                        spec.r * 0.84f,
                        Path.Direction.CW
                    )
                }
                val result = Path(outer)
                result.op(inner, Path.Op.DIFFERENCE)
                result
            }

            is ShapeSpec.ArcBand -> Path().apply {
                val outerRect = RectF(spec.cx - spec.outerR, spec.cy - spec.outerR, spec.cx + spec.outerR, spec.cy + spec.outerR)
                val innerRect = RectF(spec.cx - spec.innerR, spec.cy - spec.innerR, spec.cx + spec.innerR, spec.cy + spec.innerR)
                arcTo(outerRect, spec.startAngleDeg, spec.sweepAngleDeg, true)
                arcTo(innerRect, spec.startAngleDeg + spec.sweepAngleDeg, -spec.sweepAngleDeg, false)
                close()
            }

            is ShapeSpec.SvgPath -> parseSvgPath(spec.pathData)

            is ShapeSpec.Union -> {
                if (spec.shapes.isEmpty()) Path()
                else {
                    val result = Path(buildNormalizedPath(spec.shapes.first()))
                    for (i in 1 until spec.shapes.size) {
                        val next = buildNormalizedPath(spec.shapes[i])
                        result.op(next, Path.Op.UNION)
                    }
                    result
                }
            }
        }
    }

    /**
     * Parses standard SVG path commands (M, L, H, V, Q, C, Z and lowercase relative variants).
     */
    fun parseSvgPath(data: String): Path {
        val path = Path()
        val tokens = tokenizeSvg(data)
        var i = 0
        var curX = 0f
        var curY = 0f
        var startX = 0f
        var startY = 0f
        var lastCmd = ' '

        fun nextFloat(): Float = tokens[i++].toFloat()

        while (i < tokens.size) {
            val token = tokens[i]
            val cmd = if (token.length == 1 && token[0].isLetter()) {
                i++
                token[0]
            } else {
                when (lastCmd) {
                    'M' -> 'L'
                    'm' -> 'l'
                    else -> lastCmd
                }
            }
            lastCmd = cmd

            when (cmd) {
                'M' -> {
                    curX = nextFloat()
                    curY = nextFloat()
                    startX = curX
                    startY = curY
                    path.moveTo(curX, curY)
                }
                'm' -> {
                    curX += nextFloat()
                    curY += nextFloat()
                    startX = curX
                    startY = curY
                    path.moveTo(curX, curY)
                }
                'L' -> {
                    curX = nextFloat()
                    curY = nextFloat()
                    path.lineTo(curX, curY)
                }
                'l' -> {
                    curX += nextFloat()
                    curY += nextFloat()
                    path.lineTo(curX, curY)
                }
                'H' -> {
                    curX = nextFloat()
                    path.lineTo(curX, curY)
                }
                'h' -> {
                    curX += nextFloat()
                    path.lineTo(curX, curY)
                }
                'V' -> {
                    curY = nextFloat()
                    path.lineTo(curX, curY)
                }
                'v' -> {
                    curY += nextFloat()
                    path.lineTo(curX, curY)
                }
                'Q' -> {
                    val x1 = nextFloat()
                    val y1 = nextFloat()
                    val x = nextFloat()
                    val y = nextFloat()
                    path.quadTo(x1, y1, x, y)
                    curX = x
                    curY = y
                }
                'q' -> {
                    val x1 = curX + nextFloat()
                    val y1 = curY + nextFloat()
                    val x = curX + nextFloat()
                    val y = curY + nextFloat()
                    path.quadTo(x1, y1, x, y)
                    curX = x
                    curY = y
                }
                'C' -> {
                    val x1 = nextFloat()
                    val y1 = nextFloat()
                    val x2 = nextFloat()
                    val y2 = nextFloat()
                    val x = nextFloat()
                    val y = nextFloat()
                    path.cubicTo(x1, y1, x2, y2, x, y)
                    curX = x
                    curY = y
                }
                'c' -> {
                    val x1 = curX + nextFloat()
                    val y1 = curY + nextFloat()
                    val x2 = curX + nextFloat()
                    val y2 = curY + nextFloat()
                    val x = curX + nextFloat()
                    val y = curY + nextFloat()
                    path.cubicTo(x1, y1, x2, y2, x, y)
                    curX = x
                    curY = y
                }
                'Z', 'z' -> {
                    path.close()
                    curX = startX
                    curY = startY
                }
                else -> break
            }
        }
        return path
    }

    private fun tokenizeSvg(data: String): List<String> {
        val result = ArrayList<String>()
        val sb = StringBuilder()
        var i = 0
        while (i < data.length) {
            val ch = data[i]
            when {
                ch.isLetter() -> {
                    if (sb.isNotEmpty()) {
                        result.add(sb.toString())
                        sb.clear()
                    }
                    result.add(ch.toString())
                }
                ch == ',' || ch.isWhitespace() -> {
                    if (sb.isNotEmpty()) {
                        result.add(sb.toString())
                        sb.clear()
                    }
                }
                ch == '-' -> {
                    if (sb.isNotEmpty()) {
                        result.add(sb.toString())
                        sb.clear()
                    }
                    sb.append(ch)
                }
                else -> sb.append(ch)
            }
            i++
        }
        if (sb.isNotEmpty()) result.add(sb.toString())
        return result
    }
}
