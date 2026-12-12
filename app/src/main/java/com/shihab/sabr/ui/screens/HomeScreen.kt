package com.shihab.sabr.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shihab.sabr.SabrUiState
import com.shihab.sabr.i18n.SabrStrings
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.ui.components.ResetStreakDialog
import com.shihab.sabr.ui.components.StreakDial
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

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedVisibility(visible = state.showFreshStartBanner) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .background(palette.statusOkWash, RoundedCornerShape(16.dp))
                    .border(1.dp, palette.statusOkLine, RoundedCornerShape(16.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Column {
                    Text(
                        text = SabrStrings.t("একটি নতুন শুরু", "A fresh start", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.SemiBold,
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
                .background(palette.surface, RoundedCornerShape(24.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(24.dp))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = SabrStrings.t("আপনার স্ট্রিক", "YOUR STREAK", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                letterSpacing = 0.8.sp,
                color = palette.muted
            )
            Spacer(modifier = Modifier.height(12.dp))

            StreakDial(
                days = state.days,
                seconds = state.seconds,
                rankProgress = state.rankProgress,
                rankName = state.currentRank.nameFor(lang),
                lang = lang
            )

            Spacer(modifier = Modifier.height(16.dp))

            // HH : MM : SS live strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TimeCell(
                    value = SabrStrings.pad2(state.hours, lang),
                    label = SabrStrings.t("ঘণ্টা", "Hours", lang),
                    modifier = Modifier.weight(1f)
                )
                TimeCell(
                    value = SabrStrings.pad2(state.minutes, lang),
                    label = SabrStrings.t("মিনিট", "Minutes", lang),
                    modifier = Modifier.weight(1f)
                )
                TimeCell(
                    value = SabrStrings.pad2(state.seconds, lang),
                    label = SabrStrings.t("সেকেন্ড", "Seconds", lang),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Next rank progress strip inside card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(palette.bg.copy(alpha = 0.65f), RoundedCornerShape(16.dp))
                    .border(1.dp, palette.lineSoft, RoundedCornerShape(16.dp))
                    .padding(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = SabrStrings.t("পরের র‍্যাঙ্ক", "Next rank", lang),
                        fontFamily = fonts.body,
                        fontSize = 12.sp,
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
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        color = palette.ink
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(palette.track)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(state.rankProgress.coerceIn(0.02f, 1f))
                            .height(5.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .background(palette.accent)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Today's line card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(20.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(20.dp))
                .padding(18.dp)
        ) {
            Text(
                text = SabrStrings.t("আজকের কথা", "TODAY'S LINE", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                letterSpacing = 0.6.sp,
                color = palette.accentInk
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = state.dailyQuote.textFor(lang),
                fontFamily = fonts.display,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                lineHeight = 25.sp,
                color = palette.ink
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Reset button
        OutlinedButton(
            onClick = { showResetDialog = true },
            shape = RoundedCornerShape(16.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, palette.dangerLine),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = palette.dangerWash,
                contentColor = palette.danger
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.RestartAlt,
                contentDescription = null
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = SabrStrings.t("স্ট্রিক রিসেট", "Reset streak", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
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
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Column(
        modifier = modifier
            .background(palette.surfaceRaised, RoundedCornerShape(14.dp))
            .border(1.dp, palette.lineSoft, RoundedCornerShape(14.dp))
            .padding(vertical = 10.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            color = palette.ink,
            textAlign = TextAlign.Center
        )
        Text(
            text = label,
            fontFamily = fonts.body,
            fontSize = 11.sp,
            color = palette.muted,
            textAlign = TextAlign.Center
        )
    }
}
