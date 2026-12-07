package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.FloatingMenuBlocks
import com.example.ui.components.SmilingSunMascot
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    onOpenGame: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(HomeBgTop, HomeBgMid, HomeBgBottom),
                ),
            ),
    ) {
        FloatingMenuBlocks()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            SmilingSunMascot(
                sizeDp = 136.dp,
                modifier = Modifier.testTag("sun_mascot"),
            )

            Spacer(modifier = Modifier.height(10.dp))

            // "SUN BLASTER" gradient title
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.home_title_sun),
                    style = TextStyle(
                        fontFamily = FredokaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 31.sp,
                        letterSpacing = 2.sp,
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFFFFE042), Color(0xFFFFA826)),
                        ),
                    ),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = stringResource(R.string.home_title_blaster),
                    style = TextStyle(
                        fontFamily = FredokaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 31.sp,
                        letterSpacing = 2.sp,
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFFFF7A45), Color(0xFFFF3A7A), Color(0xFFD53BE6)),
                        ),
                    ),
                )
            }

            // "PUZZLE" rainbow gradient title
            Text(
                text = stringResource(R.string.home_title_puzzle),
                style = TextStyle(
                    fontFamily = FredokaFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 52.sp,
                    letterSpacing = 3.sp,
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFF34AD8),
                            Color(0xFF9C5CFF),
                            Color(0xFF39C9FF),
                            Color(0xFF56E06D),
                            Color(0xFFFFD43B),
                            Color(0xFFFF6E40),
                        ),
                    ),
                ),
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Main Menu Panel Card
            Column(
                modifier = Modifier
                    .widthIn(max = 520.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(HomePanelBg)
                    .border(
                        width = 1.dp,
                        color = HomePanelBorder,
                        shape = RoundedCornerShape(24.dp),
                    )
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Row 1: CLASSIC & CHALLENGE
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    GameModeButton(
                        title = stringResource(R.string.mode_classic),
                        bestLabel = stringResource(R.string.best_classic),
                        topColor = ClassicGold,
                        bottomShadowColor = ClassicGoldShadow,
                        textColor = Color(0xFF1F1600),
                        subTextColor = Color(0xFF3D2D00),
                        onClick = onOpenGame,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("classic_mode_button"),
                        icon = {
                            Icon(
                                imageVector = Icons.Filled.Extension,
                                contentDescription = null,
                                tint = ClassicIconGreen,
                                modifier = Modifier.size(20.dp),
                            )
                        },
                    )

                    GameModeButton(
                        title = stringResource(R.string.mode_challenge),
                        bestLabel = stringResource(R.string.best_challenge),
                        topColor = ChallengeMagenta,
                        bottomShadowColor = ChallengeMagentaShadow,
                        textColor = Color.White,
                        subTextColor = Color.White.copy(alpha = 0.9f),
                        onClick = onOpenGame,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("challenge_mode_button"),
                        icon = {
                            Icon(
                                imageVector = Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = Color(0xFFFFD84D),
                                modifier = Modifier.size(20.dp),
                            )
                        },
                    )
                }

                // Row 2: BOOM & TIME
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    GameModeButton(
                        title = stringResource(R.string.mode_boom),
                        bestLabel = stringResource(R.string.best_boom),
                        topColor = BoomCoral,
                        bottomShadowColor = BoomCoralShadow,
                        textColor = Color.White,
                        subTextColor = Color.White.copy(alpha = 0.9f),
                        onClick = onOpenGame,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("boom_mode_button"),
                        icon = {
                            BombGlyphIcon(modifier = Modifier.size(20.dp))
                        },
                    )

                    GameModeButton(
                        title = stringResource(R.string.mode_time),
                        bestLabel = stringResource(R.string.best_time),
                        topColor = TimeCyan,
                        bottomShadowColor = TimeCyanShadow,
                        textColor = Color(0xFF0A2430),
                        subTextColor = Color(0xFF123647),
                        onClick = onOpenGame,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("time_mode_button"),
                        icon = {
                            Icon(
                                imageVector = Icons.Filled.Timer,
                                contentDescription = null,
                                tint = Color(0xFF0A2430),
                                modifier = Modifier.size(20.dp),
                            )
                        },
                    )
                }

                // Row 3: Rate Us & Sound ON (non-functional UI only)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    SecondaryActionPill(
                        label = stringResource(R.string.rate_us),
                        icon = {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp),
                            )
                        },
                        onClick = {}, // Non-functional UI only
                        modifier = Modifier
                            .weight(1f)
                            .testTag("rate_us_button"),
                    )

                    SecondaryActionPill(
                        label = stringResource(R.string.sound_on),
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = null,
                                tint = Color(0xFFA3D1FF),
                                modifier = Modifier.size(18.dp),
                            )
                        },
                        onClick = {}, // Non-functional UI only
                        modifier = Modifier
                            .weight(1f)
                            .testTag("sound_toggle_button"),
                    )
                }

                // Row 4: Static Music Volume Bar (non-functional UI only)
                StaticMusicSliderBar(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp)
                        .testTag("home_music_slider"),
                )
            }
        }
    }
}

@Composable
private fun GameModeButton(
    title: String,
    bestLabel: String,
    topColor: Color,
    bottomShadowColor: Color,
    textColor: Color,
    subTextColor: Color,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .height(68.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(bottomShadowColor)
            .clickable(onClick = onClick)
            .padding(bottom = 5.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(15.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(topColor, topColor.copy(alpha = 0.92f)),
                    ),
                )
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                icon()
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = title,
                    color = textColor,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = 17.sp,
                        letterSpacing = 0.4.sp,
                    ),
                    maxLines = 1,
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = bestLabel,
                color = subTextColor,
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp),
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun SecondaryActionPill(
    label: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .height(50.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(SecondaryPurpleBtnShadow)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .padding(bottom = 3.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(15.dp))
                .background(SecondaryPurpleBtn),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            icon()
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                color = Color.White,
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun StaticMusicSliderBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF140829))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Filled.MusicNote,
                contentDescription = stringResource(R.string.cd_music_icon),
                tint = Color(0xFF1E0E3B),
                modifier = Modifier.size(18.dp),
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .height(24.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            // Dark track
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(SliderTrackDark),
            )
            // Gold fill (~50%)
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.50f)
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(SliderFillGold),
            )
            // Circular gold thumb knob at ~50%
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Spacer(modifier = Modifier.weight(0.47f))
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .offset(x = (-2).dp)
                        .clip(CircleShape)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(Color(0xFFFFDE59), SliderFillGold),
                            ),
                        )
                        .border(1.5.dp, Color(0xFFFFF1A8), CircleShape),
                )
                Spacer(modifier = Modifier.weight(0.53f))
            }
        }
    }
}

@Composable
private fun BombGlyphIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width * 0.46f
        val cy = size.height * 0.58f
        val r = size.minDimension * 0.34f
        drawCircle(
            color = Color(0xFF23252C),
            radius = r,
            center = Offset(cx, cy),
        )
        drawCircle(
            color = Color(0x55FFFFFF),
            radius = r * 0.25f,
            center = Offset(cx - r * 0.3f, cy - r * 0.3f),
        )
        // Fuse
        val fuse = Path().apply {
            moveTo(cx + r * 0.45f, cy - r * 0.65f)
            quadraticTo(cx + r * 0.85f, cy - r * 1.15f, size.width * 0.84f, size.height * 0.22f)
        }
        drawPath(
            path = fuse,
            color = Color(0xFF3E2A22),
            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
        )
        // Spark
        drawCircle(
            color = Color(0xFFFFE14A),
            radius = size.minDimension * 0.10f,
            center = Offset(size.width * 0.84f, size.height * 0.20f),
        )
    }
}
