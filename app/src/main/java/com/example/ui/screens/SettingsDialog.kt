package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.*

@Composable
fun SettingsModalOverlay(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onDismiss)

    val scrimInteraction = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SettingsScrim)
            .clickable(
                interactionSource = scrimInteraction,
                indication = null,
                onClick = {}, // Prevent clicks passing behind modal
            )
            .padding(horizontal = 28.dp, vertical = 24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 360.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(SettingsCardWhite),
        ) {
            // Royal indigo/blue header bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(SettingsHeaderHighlight, SettingsHeaderBlue),
                        ),
                    )
                    .padding(horizontal = 10.dp, vertical = 8.dp),
            ) {
                // Left speech bubble badge (non-functional UI)
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF7B90F2)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Filled.Sms,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp),
                    )
                }

                // Centered "Settings" title
                Text(
                    text = stringResource(R.string.settings_title),
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    modifier = Modifier.align(Alignment.Center),
                )

                // Right "X" close button
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .minimumInteractiveComponentSize()
                        .testTag("close_settings_button"),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(R.string.cd_close_settings),
                        tint = Color.White,
                        modifier = Modifier.size(24.dp),
                    )
                }
            }

            // Upper light periwinkle toggle rows (non-functional UI only)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SettingsBodyBg)
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                SettingsStaticToggleRow(
                    icon = Icons.AutoMirrored.Filled.VolumeUp,
                    iconDescription = stringResource(R.string.cd_sound_icon),
                    label = stringResource(R.string.settings_sound),
                    modifier = Modifier.testTag("settings_sound_row"),
                )
                SettingsStaticToggleRow(
                    icon = Icons.Filled.MusicNote,
                    iconDescription = stringResource(R.string.cd_music_icon),
                    label = stringResource(R.string.settings_music),
                    modifier = Modifier.testTag("settings_music_row"),
                )
                SettingsStaticToggleRow(
                    icon = Icons.Filled.Vibration,
                    iconDescription = stringResource(R.string.cd_vibrate_icon),
                    label = stringResource(R.string.settings_vibrate),
                    modifier = Modifier.testTag("settings_vibrate_row"),
                )
            }

            // Lower white action area (Home, Replay, Terms & Privacy — non-functional UI only)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SettingsCardWhite)
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SettingsGreenActionButton(
                    icon = Icons.Filled.Home,
                    iconDescription = stringResource(R.string.cd_home_icon),
                    label = stringResource(R.string.settings_home),
                    onClick = {}, // Non-functional UI only
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_home_button"),
                )

                Spacer(modifier = Modifier.height(14.dp))

                SettingsGreenActionButton(
                    icon = Icons.Filled.Replay,
                    iconDescription = stringResource(R.string.cd_replay_icon),
                    label = stringResource(R.string.settings_replay),
                    onClick = {}, // Non-functional UI only
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_replay_button"),
                )

                Spacer(modifier = Modifier.height(54.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.settings_terms),
                        color = SettingsLinkSlate,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            textDecoration = TextDecoration.Underline,
                        ),
                        modifier = Modifier
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = {}, // Non-functional UI only
                            )
                            .padding(vertical = 6.dp)
                            .testTag("settings_terms_link"),
                    )

                    Text(
                        text = stringResource(R.string.settings_privacy),
                        color = SettingsLinkSlate,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            textDecoration = TextDecoration.Underline,
                        ),
                        modifier = Modifier
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = {}, // Non-functional UI only
                            )
                            .padding(vertical = 6.dp)
                            .testTag("settings_privacy_link"),
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsStaticToggleRow(
    icon: ImageVector,
    iconDescription: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    val noOpInteraction = remember { MutableInteractionSource() }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .clickable(
                interactionSource = noOpInteraction,
                indication = null,
                onClick = {}, // Non-functional UI only
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = iconDescription,
                tint = SettingsIconIndigo,
                modifier = Modifier.size(30.dp),
            )
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = label,
                color = SettingsLabelIndigo,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                ),
            )
        }

        // Static green ON pill toggle
        Box(
            modifier = Modifier
                .width(64.dp)
                .height(32.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(SettingsGreen)
                .padding(3.dp),
            contentAlignment = Alignment.CenterEnd,
        ) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.White, Color(0xFFDDE3F2)),
                        ),
                    )
                    .border(0.5.dp, Color(0x44000000), CircleShape),
            )
        }
    }
}

@Composable
private fun SettingsGreenActionButton(
    icon: ImageVector,
    iconDescription: String,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val noOpInteraction = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .height(54.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(SettingsGreenShadow)
            .clickable(
                interactionSource = noOpInteraction,
                indication = null,
                onClick = onClick,
            )
            .padding(bottom = 4.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(13.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF0CD066), SettingsGreen),
                    ),
                )
                .padding(horizontal = 18.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = iconDescription,
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(26.dp),
            )
            Text(
                text = label,
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                ),
                modifier = Modifier.align(Alignment.Center),
            )
        }
    }
}
