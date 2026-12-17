@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package com.shihab.sabr.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Timelapse
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.graphics.shapes.RoundedPolygon
import com.shihab.sabr.SabrUiState
import com.shihab.sabr.i18n.SabrStrings
import com.shihab.sabr.ui.components.AmbientMorphIconBadge
import com.shihab.sabr.ui.components.ResetStreakDialog
import com.shihab.sabr.ui.components.SabrWavyProgress
import com.shihab.sabr.ui.components.ShapeIconBadge
import com.shihab.sabr.ui.components.StreakDial
import com.shihab.sabr.ui.components.sabrPressShapes
import com.shihab.sabr.ui.theme.LocalSabrFonts
import com.shihab.sabr.ui.theme.LocalSabrPalette

@Composable
fun HomeScreen(
    state: SabrUiState,
    onResetStreak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val lang = state.lang
    var showResetDialog by remember { mutableStateOf(false) }
    val animatedRank by animateFloatAsState(
        targetValue = state.rankProgress.coerceIn(0f, 1f),
        animationSpec = MaterialTheme.motionScheme.slowEffectsSpec(),
        label = "home-rank-progress"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedVisibility(visible = state.showFreshStartBanner) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .background(palette.statusOkWash, RoundedCornerShape(26.dp))
                    .border(1.dp, palette.statusOkLine, RoundedCornerShape(26.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AmbientMorphIconBadge(
                    from = MaterialShapes.Sunny,
                    to = MaterialShapes.Cookie4Sided,
                    container = palette.statusOk,
                    contentColor = palette.surface,
                    icon = Icons.Outlined.AutoAwesome,
                    size = 36.dp,
                    iconSize = 18.dp,
                    durationMillis = 4200
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = SabrStrings.t("একটি নতুন শুরু", "A fresh start", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = palette.statusOk
                    )
                    Text(
                        text = SabrStrings.t(
                            "আজ থেকেই নতুন যাত্রা শুরু হলো।",
                            "A new journey starts today.",
                            lang
                        ),
                        fontFamily = fonts.body,
                        fontSize = 13.sp,
                        color = palette.ink
                    )
                }
            }
        }

        // Main counter card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        listOf(palette.surfaceRaised, palette.surface)
                    ),
                    shape = RoundedCornerShape(38.dp)
                )
                .border(1.dp, palette.lineSoft, RoundedCornerShape(38.dp))
                .padding(horizontal = 18.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                AmbientMorphIconBadge(
                    from = MaterialShapes.Cookie9Sided,
                    to = MaterialShapes.SoftBurst,
                    container = palette.accent,
                    contentColor = palette.onAccent,
                    icon = Icons.Outlined.LocalFireDepartment,
                    size = 28.dp,
                    iconSize = 15.dp,
                    durationMillis = 5200
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = SabrStrings.t("আপনার স্ট্রিক", "YOUR STREAK", lang),
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    letterSpacing = 1.2.sp,
                    color = palette.accentInk
                )
            }
            Spacer(modifier = Modifier.height(6.dp))

            StreakDial(
                days = state.days,
                seconds = state.seconds,
                rankProgress = state.rankProgress,
                rankName = state.currentRank.nameFor(lang),
                lang = lang
            )

            Spacer(modifier = Modifier.height(12.dp))

            // HH : MM : SS live strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TimeCell(
                    value = SabrStrings.pad2(state.hours, lang),
                    label = SabrStrings.t("ঘণ্টা", "Hours", lang),
                    shape = MaterialShapes.Cookie4Sided,
                    icon = Icons.Outlined.Schedule,
                    container = palette.accentWash,
                    content = palette.accentInk,
                    border = palette.accentLine,
                    modifier = Modifier.weight(1f)
                )
                TimeCell(
                    value = SabrStrings.pad2(state.minutes, lang),
                    label = SabrStrings.t("মিনিট", "Minutes", lang),
                    shape = MaterialShapes.Cookie7Sided,
                    icon = Icons.Outlined.Timelapse,
                    container = palette.goldWash,
                    content = palette.gold,
                    border = palette.goldLine,
                    modifier = Modifier.weight(1f)
                )
                TimeCell(
                    value = SabrStrings.pad2(state.seconds, lang),
                    label = SabrStrings.t("সেকেন্ড", "Seconds", lang),
                    shape = MaterialShapes.Sunny,
                    icon = Icons.Outlined.Bolt,
                    container = palette.accentWash,
                    content = palette.accentInk,
                    border = palette.accentLine,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Next rank strip inside card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(palette.bg.copy(alpha = 0.7f), RoundedCornerShape(24.dp))
                    .border(1.dp, palette.lineSoft, RoundedCornerShape(24.dp))
                    .padding(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ShapeIconBadge(
                        shape = MaterialShapes.Gem,
                        icon = Icons.Outlined.EmojiEvents,
                        container = palette.goldWash,
                        contentColor = palette.gold,
                        borderColor = palette.goldLine,
                        size = 36.dp,
                        iconSize = 18.dp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = SabrStrings.t("পরের র‍্যাঙ্ক", "Next rank", lang),
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.Medium,
                            fontSize = 11.sp,
                            color = palette.muted
                        )
                        val next = state.nextRank
                        Text(
                            text = if (next != null) {
                                "${next.nameFor(lang)} · ${SabrStrings.daysText(state.daysToNextRank, lang)} ${SabrStrings.t("বাকি", "left", lang)}"
                            } else {
                                SabrStrings.t("সর্বোচ্চ র‍্যাঙ্কে আছেন", "At the top rank", lang)
                            },
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = palette.ink
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                SabrWavyProgress(
                    progress = animatedRank.coerceIn(0.02f, 1f),
                    modifier = Modifier.fillMaxWidth(),
                    color = palette.accent,
                    trackColor = palette.track,
                    amplitude = 0.34f,
                    wavelength = 22.dp
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Today's line card
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(30.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(30.dp))
                .padding(16.dp)
        ) {
            ShapeIconBadge(
                shape = MaterialShapes.Cookie6Sided,
                icon = Icons.Outlined.FormatQuote,
                container = palette.accent,
                contentColor = palette.onAccent,
                size = 44.dp,
                iconSize = 22.dp
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = SabrStrings.t("আজকের কথা", "TODAY'S LINE", lang),
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    letterSpacing = 0.8.sp,
                    color = palette.accentInk
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = state.dailyQuote.textFor(lang),
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = if (lang == com.shihab.sabr.model.AppLang.BN) 21.sp else 19.sp,
                    lineHeight = if (lang == com.shihab.sabr.model.AppLang.BN) 34.sp else 31.sp,
                    color = palette.ink
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Reset button
        Button(
            onClick = { showResetDialog = true },
            shapes = sabrPressShapes(corner = 26.dp, pressedCorner = 14.dp),
            border = androidx.compose.foundation.BorderStroke(1.5.dp, palette.dangerLine),
            colors = ButtonDefaults.buttonColors(
                containerColor = palette.dangerWash,
                contentColor = palette.danger
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 0.dp,
                pressedElevation = 0.dp,
                focusedElevation = 0.dp,
                hoveredElevation = 0.dp
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
        ) {
            AmbientMorphIconBadge(
                from = MaterialShapes.Boom,
                to = MaterialShapes.Cookie4Sided,
                container = palette.dangerWashStrong,
                contentColor = palette.danger,
                icon = Icons.Outlined.RestartAlt,
                size = 30.dp,
                iconSize = 17.dp,
                durationMillis = 5600
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = SabrStrings.t("স্ট্রিক রিসেট", "Reset streak", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }

    if (showResetDialog) {
        ResetStreakDialog(
            lang = lang,
            onDismiss = { showResetDialog = false },
            onConfirmReset = { reason ->
                showResetDialog = false
                onResetStreak(reason)
            }
        )
    }
}

@Composable
private fun TimeCell(
    value: String,
    label: String,
    shape: RoundedPolygon,
    icon: ImageVector,
    container: Color,
    content: Color,
    border: Color,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Column(
        modifier = modifier
            .background(palette.surfaceRaised, RoundedCornerShape(24.dp))
            .border(1.dp, palette.lineSoft, RoundedCornerShape(24.dp))
            .padding(vertical = 12.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ShapeIconBadge(
            shape = shape,
            icon = icon,
            container = container,
            contentColor = content,
            borderColor = border,
            size = 32.dp,
            iconSize = 16.dp
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = value,
            fontFamily = fonts.display,
            fontWeight = FontWeight.Black,
            fontSize = 25.sp,
            lineHeight = 28.sp,
            color = palette.ink,
            textAlign = TextAlign.Center
        )
        Text(
            text = label,
            fontFamily = fonts.body,
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp,
            color = palette.muted,
            textAlign = TextAlign.Center
        )
    }
}
