package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.GemColor
import com.example.ui.components.JungleFoliageOverlay
import com.example.ui.components.OrnatePurpleBackground
import com.example.ui.components.TreasureChestBadge
import com.example.ui.components.drawFacetedGem
import com.example.ui.components.drawStarShape
import com.example.ui.theme.*

private data class PlacedGem(
    val row: Int,
    val col: Int,
    val color: GemColor,
)

private val StaticBoardGems = listOf(
    // Row 6
    PlacedGem(6, 5, GemColor.GOLD),
    PlacedGem(6, 6, GemColor.RUBY),
    PlacedGem(6, 7, GemColor.RUBY),
    PlacedGem(6, 8, GemColor.RUBY),
    // Row 7
    PlacedGem(7, 5, GemColor.GOLD),
    PlacedGem(7, 6, GemColor.RUBY),
    PlacedGem(7, 7, GemColor.RUBY),
    PlacedGem(7, 8, GemColor.RUBY),
    // Row 8
    PlacedGem(8, 3, GemColor.GOLD),
    PlacedGem(8, 4, GemColor.GOLD),
    PlacedGem(8, 5, GemColor.GOLD),
    PlacedGem(8, 6, GemColor.SAPPHIRE),
    PlacedGem(8, 7, GemColor.SAPPHIRE),
    PlacedGem(8, 8, GemColor.SAPPHIRE),
    // Row 9
    PlacedGem(9, 6, GemColor.SAPPHIRE),
    PlacedGem(9, 7, GemColor.SAPPHIRE),
    PlacedGem(9, 8, GemColor.SAPPHIRE),
    PlacedGem(9, 9, GemColor.GOLD),
)

@Composable
fun GameScreen(
    onOpenSettings: () -> Unit,
    onNavigateHome: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onNavigateHome)

    Box(modifier = modifier.fillMaxSize()) {
        OrnatePurpleBackground()
        JungleFoliageOverlay()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 520.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(modifier = Modifier.height(6.dp))

                TopScoreHudBar(
                    onMenuClick = onOpenSettings,
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(10.dp))

                StarProgressRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                )
            }

            // Center 10x10 Puzzle Board (UI only, non-interactive)
            BoxWithConstraints(
                modifier = Modifier
                    .widthIn(max = 500.dp)
                    .weight(1f, fill = false)
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center,
            ) {
                val boardSize = minOf(maxWidth, maxHeight)
                GemPuzzleBoard(
                    modifier = Modifier
                        .size(boardSize)
                        .testTag("game_puzzle_board"),
                )
            }

            // Bottom Controls: Rotate Pill + Piece Tray (UI only, non-functional)
            Column(
                modifier = Modifier
                    .widthIn(max = 520.dp)
                    .fillMaxWidth()
                    .padding(bottom = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                RotateCounterPill(
                    modifier = Modifier
                        .padding(start = 10.dp)
                        .testTag("rotate_counter_pill"),
                )

                BottomPieceTray(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("bottom_piece_tray"),
                )
            }
        }
    }
}

@Composable
private fun TopScoreHudBar(
    onMenuClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(HudFrameOuter)
            .border(1.5.dp, HudFrameBorder, RoundedCornerShape(16.dp))
            .padding(6.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(HudFrameInner)
            .padding(6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        // Left pill: Crown + 7760
        Row(
            modifier = Modifier
                .weight(1f)
                .height(44.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(HighScoreTeal, HighScoreTealDark),
                    ),
                )
                .border(1.5.dp, HudGoldBorder, RoundedCornerShape(10.dp))
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            CrownIcon(modifier = Modifier.size(26.dp))
            Text(
                text = stringResource(R.string.game_high_score),
                color = HudGoldText,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                ),
                maxLines = 1,
            )
            Spacer(modifier = Modifier.width(2.dp))
        }

        // Middle pill: 180
        Box(
            modifier = Modifier
                .weight(1f)
                .height(44.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(ScoreMagenta, ScoreMagentaDark),
                    ),
                )
                .border(1.5.dp, HudGoldBorder, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = stringResource(R.string.game_current_score),
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                ),
                maxLines = 1,
            )
        }

        // Right button: Red Menu button (opens Settings modal)
        Box(
            modifier = Modifier
                .minimumInteractiveComponentSize()
                .size(48.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(MenuBtnRedTop, MenuBtnRedBottom),
                    ),
                )
                .border(1.5.dp, Color(0xFFFF7D73), RoundedCornerShape(10.dp))
                .clickable(onClick = onMenuClick)
                .testTag("game_menu_button"),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.FormatListBulleted,
                contentDescription = stringResource(R.string.cd_menu_button),
                tint = Color.White,
                modifier = Modifier.size(26.dp),
            )
        }
    }
}

@Composable
private fun CrownIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.12f, h * 0.78f)
            lineTo(w * 0.08f, h * 0.30f)
            lineTo(w * 0.32f, h * 0.50f)
            lineTo(w * 0.50f, h * 0.18f)
            lineTo(w * 0.68f, h * 0.50f)
            lineTo(w * 0.92f, h * 0.30f)
            lineTo(w * 0.88f, h * 0.78f)
            close()
        }
        drawPath(
            path = path,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFFFFEC70), Color(0xFFE69500)),
            ),
        )
        drawRoundRect(
            color = Color(0xFFFFD84D),
            topLeft = Offset(w * 0.12f, h * 0.76f),
            size = Size(w * 0.76f, h * 0.12f),
            cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()),
        )
    }
}

@Composable
private fun StarProgressRow(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.height(32.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(28.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            // Dark track
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(Color(0xFF1F1228))
                    .border(1.dp, Color(0xFF533964), RoundedCornerShape(5.dp)),
            )
            // Gold fill (36%)
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.36f)
                    .height(10.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFFFFB300), Color(0xFFFFEE58)),
                        ),
                    ),
            )
            // Star badge at 36%
            Canvas(
                modifier = Modifier
                    .fillMaxWidth(0.38f)
                    .height(26.dp),
            ) {
                drawStarShape(
                    center = Offset(size.width - 10.dp.toPx(), size.height / 2f),
                    outerRadius = 11.dp.toPx(),
                    innerRadius = 5.dp.toPx(),
                    color = Color(0xFFFFE042),
                )
            }
        }

        Spacer(modifier = Modifier.width(6.dp))

        TreasureChestBadge(
            modifier = Modifier.size(34.dp),
        )
    }
}

@Composable
private fun GemPuzzleBoard(modifier: Modifier = Modifier) {
    val gemMap = StaticBoardGems.associateBy { it.row to it.col }

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(14.dp))
            .background(BoardFrameOuter)
            .border(1.5.dp, Color(0xFF8C6A78), RoundedCornerShape(14.dp))
            .padding(5.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(BoardFrameMid)
            .padding(4.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(BoardFrameInner)
            .padding(4.dp),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val gridCount = 10
            val gap = 2.dp.toPx()
            val cellSize = (size.minDimension - gap * (gridCount - 1)) / gridCount

            for (r in 0 until gridCount) {
                for (c in 0 until gridCount) {
                    val left = c * (cellSize + gap)
                    val top = r * (cellSize + gap)
                    val topLeft = Offset(left, top)
                    val cellRect = Size(cellSize, cellSize)

                    val placed = gemMap[r to c]
                    if (placed != null) {
                        drawFacetedGem(
                            topLeft = topLeft,
                            tileSize = cellRect,
                            gemColor = placed.color,
                            showStar = false,
                        )
                    } else {
                        // Recessed empty board cell
                        drawRoundRect(
                            color = BoardCellShadow,
                            topLeft = topLeft,
                            size = cellRect,
                            cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
                        )
                        drawRoundRect(
                            color = BoardCellBase,
                            topLeft = Offset(left + 1.dp.toPx(), top + 1.dp.toPx()),
                            size = Size(cellSize - 2.dp.toPx(), cellSize - 2.dp.toPx()),
                            cornerRadius = CornerRadius(2.5.dp.toPx(), 2.5.dp.toPx()),
                        )
                        drawLine(
                            color = BoardCellHighlight,
                            start = Offset(left + 2.dp.toPx(), top + 1.5.dp.toPx()),
                            end = Offset(left + cellSize - 2.dp.toPx(), top + 1.5.dp.toPx()),
                            strokeWidth = 1.dp.toPx(),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RotateCounterPill(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .height(34.dp)
            .clip(RoundedCornerShape(17.dp))
            .background(RotatePillGreen)
            .border(1.5.dp, RotatePillBorder, RoundedCornerShape(17.dp))
            .padding(start = 18.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(
            text = stringResource(R.string.game_rotate_count),
            color = Color.White,
            style = MaterialTheme.typography.titleMedium.copy(
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
            ),
        )

        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFE561), RotateCoinGold),
                    ),
                )
                .border(1.5.dp, RotateCoinRim, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Filled.Refresh,
                contentDescription = stringResource(R.string.cd_rotate_icon),
                tint = Color(0xFF7A4500),
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

@Composable
private fun BottomPieceTray(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.height(92.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        // Wide plum beveled tray bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 18.dp)
                .height(78.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(TrayFrameBg)
                .border(1.5.dp, Color(0xFF7B5E6B), RoundedCornerShape(16.dp))
                .padding(5.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(TrayFrameInner)
                .padding(start = 16.dp, end = 76.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            // Left piece: 2x3 Emerald block with rotate badge
            TrayGemPiecePreview(
                rows = 3,
                cols = 2,
                gemColor = GemColor.EMERALD,
                starCell = 2 to 1,
                cellDp = 17.dp,
            )

            // Center piece: 3x3 Ruby block with rotate badge
            TrayGemPiecePreview(
                rows = 3,
                cols = 3,
                gemColor = GemColor.RUBY,
                starCell = 0 to 2,
                cellDp = 17.dp,
            )
        }

        // Right circular socket
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(90.dp)
                .clip(CircleShape)
                .background(TrayFrameBg)
                .border(2.dp, Color(0xFF7D616F), CircleShape)
                .padding(8.dp)
                .clip(CircleShape)
                .background(TraySocketDark)
                .border(2.dp, TraySocketRing, CircleShape),
        )
    }
}

@Composable
private fun TrayGemPiecePreview(
    rows: Int,
    cols: Int,
    gemColor: GemColor,
    starCell: Pair<Int, Int>,
    cellDp: androidx.compose.ui.unit.Dp,
    modifier: Modifier = Modifier,
) {
    val width = cellDp * cols + (cols - 1).dp
    val height = cellDp * rows + (rows - 1).dp

    Box(
        modifier = modifier.size(width = width, height = height),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val gap = 1.dp.toPx()
            val cw = (size.width - gap * (cols - 1)) / cols
            val ch = (size.height - gap * (rows - 1)) / rows
            for (r in 0 until rows) {
                for (c in 0 until cols) {
                    drawFacetedGem(
                        topLeft = Offset(c * (cw + gap), r * (ch + gap)),
                        tileSize = Size(cw, ch),
                        gemColor = gemColor,
                        showStar = (r to c) == starCell,
                    )
                }
            }
        }

        // White circular refresh/rotate ring overlay matching Image 1
        Box(
            modifier = Modifier
                .size(28.dp)
                .offset(y = 1.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.28f))
                .border(2.dp, Color.White.copy(alpha = 0.9f), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Filled.Autorenew,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}
