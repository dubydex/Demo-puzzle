package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.*
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

enum class GemColor {
    GOLD,
    RUBY,
    SAPPHIRE,
    EMERALD,
}

@Composable
fun GemTile(
    gemColor: GemColor,
    modifier: Modifier = Modifier,
    showStar: Boolean = false,
) {
    Canvas(modifier = modifier) {
        drawFacetedGem(
            topLeft = Offset.Zero,
            tileSize = size,
            gemColor = gemColor,
            showStar = showStar,
        )
    }
}

fun DrawScope.drawFacetedGem(
    topLeft: Offset,
    tileSize: Size,
    gemColor: GemColor,
    showStar: Boolean = false,
) {
    val (base, light, dark) = when (gemColor) {
        GemColor.GOLD -> Triple(GemGoldBase, GemGoldLight, GemGoldDark)
        GemColor.RUBY -> Triple(GemRubyBase, GemRubyLight, GemRubyDark)
        GemColor.SAPPHIRE -> Triple(GemSapphireBase, GemSapphireLight, GemSapphireDark)
        GemColor.EMERALD -> Triple(GemEmeraldBase, GemEmeraldLight, GemEmeraldDark)
    }

    val w = tileSize.width
    val h = tileSize.height
    val corner = minOf(w, h) * 0.14f
    val inset = minOf(w, h) * 0.10f

    // Outer bronze-gold metallic rim
    drawRoundRect(
        brush = Brush.linearGradient(
            colors = listOf(GemRimLight, GemRimDark),
            start = topLeft,
            end = Offset(topLeft.x + w, topLeft.y + h),
        ),
        topLeft = topLeft,
        size = tileSize,
        cornerRadius = CornerRadius(corner, corner),
    )

    val innerTL = Offset(topLeft.x + inset, topLeft.y + inset)
    val innerW = w - inset * 2f
    val innerH = h - inset * 2f

    // Base jewel body
    drawRoundRect(
        color = base,
        topLeft = innerTL,
        size = Size(innerW, innerH),
        cornerRadius = CornerRadius(corner * 0.5f, corner * 0.5f),
    )

    // Top & Left bright bevel facets
    val topFacet = Path().apply {
        moveTo(innerTL.x, innerTL.y)
        lineTo(innerTL.x + innerW, innerTL.y)
        lineTo(innerTL.x + innerW * 0.76f, innerTL.y + innerH * 0.24f)
        lineTo(innerTL.x + innerW * 0.24f, innerTL.y + innerH * 0.24f)
        close()
    }
    drawPath(topFacet, color = light.copy(alpha = 0.85f))

    val leftFacet = Path().apply {
        moveTo(innerTL.x, innerTL.y)
        lineTo(innerTL.x + innerW * 0.24f, innerTL.y + innerH * 0.24f)
        lineTo(innerTL.x + innerW * 0.24f, innerTL.y + innerH * 0.76f)
        lineTo(innerTL.x, innerTL.y + innerH)
        close()
    }
    drawPath(leftFacet, color = light.copy(alpha = 0.55f))

    // Bottom & Right deep bevel facets
    val bottomFacet = Path().apply {
        moveTo(innerTL.x, innerTL.y + innerH)
        lineTo(innerTL.x + innerW * 0.24f, innerTL.y + innerH * 0.76f)
        lineTo(innerTL.x + innerW * 0.76f, innerTL.y + innerH * 0.76f)
        lineTo(innerTL.x + innerW, innerTL.y + innerH)
        close()
    }
    drawPath(bottomFacet, color = dark.copy(alpha = 0.85f))

    val rightFacet = Path().apply {
        moveTo(innerTL.x + innerW, innerTL.y)
        lineTo(innerTL.x + innerW, innerTL.y + innerH)
        lineTo(innerTL.x + innerW * 0.76f, innerTL.y + innerH * 0.76f)
        lineTo(innerTL.x + innerW * 0.76f, innerTL.y + innerH * 0.24f)
        close()
    }
    drawPath(rightFacet, color = dark.copy(alpha = 0.6f))

    // Center glowing facet table
    drawRect(
        brush = Brush.linearGradient(
            colors = listOf(light.copy(alpha = 0.7f), base),
            start = Offset(innerTL.x + innerW * 0.24f, innerTL.y + innerH * 0.24f),
            end = Offset(innerTL.x + innerW * 0.76f, innerTL.y + innerH * 0.76f),
        ),
        topLeft = Offset(innerTL.x + innerW * 0.24f, innerTL.y + innerH * 0.24f),
        size = Size(innerW * 0.52f, innerH * 0.52f),
    )

    // Crisp specular shine dot in top-left corner
    drawCircle(
        color = Color.White.copy(alpha = 0.65f),
        radius = minOf(w, h) * 0.055f,
        center = Offset(innerTL.x + innerW * 0.20f, innerTL.y + innerH * 0.20f),
    )

    if (showStar) {
        drawStarShape(
            center = Offset(topLeft.x + w * 0.5f, topLeft.y + h * 0.5f),
            outerRadius = minOf(w, h) * 0.28f,
            innerRadius = minOf(w, h) * 0.13f,
            color = Color.White,
        )
    }
}

fun DrawScope.drawStarShape(
    center: Offset,
    outerRadius: Float,
    innerRadius: Float,
    color: Color,
) {
    val path = Path()
    val points = 5
    for (i in 0 until points * 2) {
        val radius = if (i % 2 == 0) outerRadius else innerRadius
        val angleRad = (i * PI / points) - (PI / 2.0)
        val x = center.x + (radius * cos(angleRad)).toFloat()
        val y = center.y + (radius * sin(angleRad)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path, color = color)
}

@Composable
fun SmilingSunMascot(
    sizeDp: Dp = 138.dp,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.size(sizeDp)) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val sunRadius = size.minDimension * 0.27f
        val rayInner = sunRadius * 1.07f
        val rayOuter = size.minDimension * 0.48f

        val rayColors = listOf(
            Color(0xFFFFD426),
            Color(0xFF9BE32B),
            Color(0xFF28D872),
            Color(0xFF26C9F5),
            Color(0xFF4778FF),
            Color(0xFF8C4DFF),
            Color(0xFFE03CCB),
            Color(0xFFFF466E),
            Color(0xFFFF6D2E),
            Color(0xFFFF9F1A),
            Color(0xFFFFCE26),
            Color(0xFF56DC4F),
            Color(0xFF2CD0D8),
            Color(0xFF6B5BFF),
        )

        val rayCount = rayColors.size
        val halfAngle = (PI / rayCount) * 0.62

        for (i in 0 until rayCount) {
            val angle = (2.0 * PI * i / rayCount) - (PI / 2.0)
            val tipX = cx + (rayOuter * cos(angle)).toFloat()
            val tipY = cy + (rayOuter * sin(angle)).toFloat()
            val leftX = cx + (rayInner * cos(angle - halfAngle)).toFloat()
            val leftY = cy + (rayInner * sin(angle - halfAngle)).toFloat()
            val rightX = cx + (rayInner * cos(angle + halfAngle)).toFloat()
            val rightY = cy + (rayInner * sin(angle + halfAngle)).toFloat()

            val rayPath = Path().apply {
                moveTo(tipX, tipY)
                lineTo(leftX, leftY)
                lineTo(rightX, rightY)
                close()
            }
            drawPath(rayPath, color = rayColors[i])
        }

        // Outer soft glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0x66FFD94A), Color.Transparent),
                center = Offset(cx, cy),
                radius = sunRadius * 1.45f,
            ),
            radius = sunRadius * 1.45f,
            center = Offset(cx, cy),
        )

        // Sun body
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFFF494), Color(0xFFFFC518), Color(0xFFF38900)),
                center = Offset(cx - sunRadius * 0.22f, cy - sunRadius * 0.25f),
                radius = sunRadius * 1.35f,
            ),
            radius = sunRadius,
            center = Offset(cx, cy),
        )

        // Eyes
        val eyeY = cy - sunRadius * 0.14f
        val eyeOffsetX = sunRadius * 0.32f
        val eyeRadius = sunRadius * 0.115f
        val eyeColor = Color(0xFF3E1C00)
        drawCircle(color = eyeColor, radius = eyeRadius, center = Offset(cx - eyeOffsetX, eyeY))
        drawCircle(color = eyeColor, radius = eyeRadius, center = Offset(cx + eyeOffsetX, eyeY))

        // Rosy cheeks
        drawCircle(
            color = Color(0x44FF6A00),
            radius = sunRadius * 0.14f,
            center = Offset(cx - sunRadius * 0.50f, cy + sunRadius * 0.12f),
        )
        drawCircle(
            color = Color(0x44FF6A00),
            radius = sunRadius * 0.14f,
            center = Offset(cx + sunRadius * 0.50f, cy + sunRadius * 0.12f),
        )

        // Friendly smile arc
        drawArc(
            color = eyeColor,
            startAngle = 20f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(cx - sunRadius * 0.42f, cy - sunRadius * 0.12f),
            size = Size(sunRadius * 0.84f, sunRadius * 0.62f),
            style = Stroke(width = sunRadius * 0.11f, cap = StrokeCap.Round),
        )
    }
}

@Composable
fun FloatingMenuBlocks(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        data class FloatingSquare(
            val xFraction: Float,
            val yFraction: Float,
            val sizeRatio: Float,
            val rotation: Float,
            val color: Color,
            val alpha: Float,
        )

        val blocks = listOf(
            FloatingSquare(0.08f, 0.06f, 0.045f, 8f, Color(0xFFD99A26), 0.72f),
            FloatingSquare(0.32f, 0.07f, 0.105f, -11f, Color(0xFFC66845), 0.62f),
            FloatingSquare(0.14f, 0.25f, 0.092f, 6f, Color(0xFF4295BD), 0.68f),
            FloatingSquare(0.84f, 0.35f, 0.095f, 12f, Color(0xFFBA5168), 0.66f),
            FloatingSquare(0.87f, 0.44f, 0.080f, 8f, Color(0xFFC4922B), 0.70f),
            FloatingSquare(0.46f, 0.69f, 0.085f, -9f, Color(0xFF9C543A), 0.42f),
            FloatingSquare(0.55f, 0.77f, 0.070f, 5f, Color(0xFF418C4A), 0.45f),
            FloatingSquare(0.14f, 0.88f, 0.062f, -6f, Color(0xFF8C459C), 0.70f),
        )

        blocks.forEach { b ->
            val blockPx = size.width * b.sizeRatio
            val cx = size.width * b.xFraction
            val cy = size.height * b.yFraction
            rotate(degrees = b.rotation, pivot = Offset(cx, cy)) {
                drawRoundRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            b.color.copy(alpha = b.alpha),
                            b.color.copy(alpha = b.alpha * 0.65f),
                        ),
                        start = Offset(cx - blockPx / 2f, cy - blockPx / 2f),
                        end = Offset(cx + blockPx / 2f, cy + blockPx / 2f),
                    ),
                    topLeft = Offset(cx - blockPx / 2f, cy - blockPx / 2f),
                    size = Size(blockPx, blockPx),
                    cornerRadius = CornerRadius(blockPx * 0.24f, blockPx * 0.24f),
                )
            }
        }
    }
}

@Composable
fun OrnatePurpleBackground(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(GameBgCenter, GameBgEdge),
                center = Offset(size.width * 0.5f, size.height * 0.42f),
                radius = size.maxDimension * 0.75f,
            ),
        )

        // Subtle decorative damask/swirl arcs matching the reference purple wallpaper
        val swirlStroke = Stroke(width = 3.5.dp.toPx(), cap = StrokeCap.Round)
        for (row in 0..7) {
            for (col in 0..4) {
                val cx = (col + if (row % 2 == 0) 0.1f else 0.55f) * (size.width / 3.5f)
                val cy = row * (size.height / 6.5f)
                drawArc(
                    color = GameSwirlTint,
                    startAngle = 15f,
                    sweepAngle = 210f,
                    useCenter = false,
                    topLeft = Offset(cx - 34.dp.toPx(), cy - 34.dp.toPx()),
                    size = Size(68.dp.toPx(), 68.dp.toPx()),
                    style = swirlStroke,
                )
            }
        }
    }
}

@Composable
fun JungleFoliageOverlay(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        // Top-left tropical leaves
        drawLeafCluster(
            origin = Offset(-12.dp.toPx(), -8.dp.toPx()),
            angles = listOf(22f, 52f, 82f),
            lengths = listOf(115.dp.toPx(), 92.dp.toPx(), 78.dp.toPx()),
            widths = listOf(38.dp.toPx(), 32.dp.toPx(), 26.dp.toPx()),
        )
        // Top-right tropical leaves
        drawLeafCluster(
            origin = Offset(size.width + 12.dp.toPx(), -8.dp.toPx()),
            angles = listOf(158f, 128f, 98f),
            lengths = listOf(118.dp.toPx(), 94.dp.toPx(), 76.dp.toPx()),
            widths = listOf(38.dp.toPx(), 32.dp.toPx(), 26.dp.toPx()),
        )
        // Bottom-left lush leaves
        drawLeafCluster(
            origin = Offset(18.dp.toPx(), size.height + 16.dp.toPx()),
            angles = listOf(-82f, -54f, -26f),
            lengths = listOf(110.dp.toPx(), 132.dp.toPx(), 98.dp.toPx()),
            widths = listOf(38.dp.toPx(), 42.dp.toPx(), 34.dp.toPx()),
        )
        // Bottom-center lush leaves
        drawLeafCluster(
            origin = Offset(size.width * 0.50f, size.height + 18.dp.toPx()),
            angles = listOf(-116f, -88f, -62f),
            lengths = listOf(102.dp.toPx(), 126.dp.toPx(), 108.dp.toPx()),
            widths = listOf(36.dp.toPx(), 44.dp.toPx(), 36.dp.toPx()),
        )
        // Bottom-right lush leaves
        drawLeafCluster(
            origin = Offset(size.width - 14.dp.toPx(), size.height + 16.dp.toPx()),
            angles = listOf(-142f, -114f, -86f),
            lengths = listOf(104.dp.toPx(), 128.dp.toPx(), 96.dp.toPx()),
            widths = listOf(36.dp.toPx(), 40.dp.toPx(), 32.dp.toPx()),
        )
    }
}

private fun DrawScope.drawLeafCluster(
    origin: Offset,
    angles: List<Float>,
    lengths: List<Float>,
    widths: List<Float>,
) {
    angles.forEachIndexed { idx, deg ->
        val len = lengths[idx]
        val wid = widths[idx]
        rotate(degrees = deg, pivot = origin) {
            val leafPath = Path().apply {
                moveTo(origin.x, origin.y)
                quadraticTo(
                    origin.x + len * 0.45f,
                    origin.y - wid,
                    origin.x + len,
                    origin.y,
                )
                quadraticTo(
                    origin.x + len * 0.45f,
                    origin.y + wid,
                    origin.x,
                    origin.y,
                )
                close()
            }
            drawPath(
                path = leafPath,
                brush = Brush.linearGradient(
                    colors = listOf(LeafDark, LeafMid, LeafBright),
                    start = origin,
                    end = Offset(origin.x + len, origin.y),
                ),
            )
            // Leaf center vein
            drawLine(
                color = LeafBright.copy(alpha = 0.6f),
                start = origin,
                end = Offset(origin.x + len * 0.85f, origin.y),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round,
            )
        }
    }
}

@Composable
fun TreasureChestBadge(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Soft golden aura
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0x88FFD94A), Color.Transparent),
                center = Offset(w / 2f, h / 2f),
                radius = w * 0.65f,
            ),
            radius = w * 0.65f,
            center = Offset(w / 2f, h / 2f),
        )

        // Chest base (purple-magenta body with gold trim)
        drawRoundRect(
            color = Color(0xFF9C3080),
            topLeft = Offset(w * 0.14f, h * 0.42f),
            size = Size(w * 0.72f, h * 0.44f),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
        )
        drawRoundRect(
            color = Color(0xFFFFCA28),
            topLeft = Offset(w * 0.14f, h * 0.42f),
            size = Size(w * 0.72f, h * 0.44f),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
            style = Stroke(width = 2.5.dp.toPx()),
        )

        // Chest lid
        drawRoundRect(
            color = Color(0xFF3E263D),
            topLeft = Offset(w * 0.10f, h * 0.20f),
            size = Size(w * 0.80f, h * 0.25f),
            cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx()),
        )
        drawRoundRect(
            color = Color(0xFFFFD84D),
            topLeft = Offset(w * 0.10f, h * 0.20f),
            size = Size(w * 0.80f, h * 0.25f),
            cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx()),
            style = Stroke(width = 2.dp.toPx()),
        )

        // Center golden clasp
        drawRoundRect(
            color = Color(0xFFFFD84D),
            topLeft = Offset(w * 0.42f, h * 0.37f),
            size = Size(w * 0.16f, h * 0.18f),
            cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()),
        )
    }
}

@Composable
fun TrophyBadgeIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        // Cup bowl
        val cup = Path().apply {
            moveTo(w * 0.22f, h * 0.16f)
            lineTo(w * 0.78f, h * 0.16f)
            lineTo(w * 0.68f, h * 0.56f)
            lineTo(w * 0.32f, h * 0.56f)
            close()
        }
        drawPath(cup, color = tint)
        // Handles
        drawArc(
            color = tint,
            startAngle = 90f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.08f, h * 0.20f),
            size = Size(w * 0.22f, h * 0.28f),
            style = Stroke(width = 2.dp.toPx()),
        )
        drawArc(
            color = tint,
            startAngle = -90f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.70f, h * 0.20f),
            size = Size(w * 0.22f, h * 0.28f),
            style = Stroke(width = 2.dp.toPx()),
        )
        // Stem & base
        drawRect(
            color = tint,
            topLeft = Offset(w * 0.44f, h * 0.56f),
            size = Size(w * 0.12f, h * 0.18f),
        )
        drawRoundRect(
            color = tint,
            topLeft = Offset(w * 0.28f, h * 0.74f),
            size = Size(w * 0.44f, h * 0.14f),
            cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()),
        )
    }
}
