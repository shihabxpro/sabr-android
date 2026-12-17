@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package com.shihab.sabr.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shihab.sabr.SabrUiState
import com.shihab.sabr.i18n.SabrStrings
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.model.HistoryFilter
import com.shihab.sabr.model.SabrCatalog
import com.shihab.sabr.ui.components.AmbientMorphIconBadge
import com.shihab.sabr.ui.components.ShapeIconBadge
import com.shihab.sabr.ui.components.rankShape
import com.shihab.sabr.ui.components.sabrPressShapes
import com.shihab.sabr.ui.theme.LocalSabrFonts
import com.shihab.sabr.ui.theme.LocalSabrPalette

@Composable
fun HistoryScreen(
    state: SabrUiState,
    onSelectFilter: (HistoryFilter) -> Unit,
    onClearHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val lang = state.lang
    var showClearDialog by remember { mutableStateOf(false) }

    val showActive = state.historyFilter == HistoryFilter.ALL || state.historyFilter == HistoryFilter.ACTIVE
    val showResets = state.historyFilter == HistoryFilter.ALL || state.historyFilter == HistoryFilter.RESET

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = SabrStrings.t("হিস্টরি", "History", lang),
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.Black,
                    fontSize = if (lang == AppLang.BN) 42.sp else 34.sp,
                    lineHeight = if (lang == AppLang.BN) 50.sp else 38.sp,
                    color = palette.ink
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = SabrStrings.t(
                        "আপনার প্রতিটি স্ট্রিকের হিসাব ও অগ্রগতি।",
                        "Every streak, its days and progress.",
                        lang
                    ),
                    fontFamily = fonts.body,
                    fontSize = 14.sp,
                    color = palette.muted
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            AmbientMorphIconBadge(
                from = MaterialShapes.Cookie9Sided,
                to = MaterialShapes.SoftBurst,
                container = palette.accent,
                contentColor = palette.onAccent,
                icon = Icons.Outlined.RestartAlt,
                size = 50.dp,
                iconSize = 24.dp,
                durationMillis = 5600,
                rotate = true,
                borderColor = palette.goldLine
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Summary row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SummaryStatCard(
                label = SabrStrings.t("মোট রিসেট", "Total resets", lang),
                value = SabrStrings.num(state.runs.size, lang),
                shape = MaterialShapes.Cookie4Sided,
                icon = Icons.Outlined.RestartAlt,
                container = palette.dangerWash,
                content = palette.danger,
                border = palette.dangerLine,
                modifier = Modifier.weight(1f)
            )
            SummaryStatCard(
                label = SabrStrings.t("দীর্ঘতম স্ট্রিক", "Longest streak", lang),
                value = SabrStrings.daysText(state.longestStreakDays, lang),
                shape = MaterialShapes.Sunny,
                icon = Icons.Outlined.EmojiEvents,
                container = palette.goldWash,
                content = palette.gold,
                border = palette.goldLine,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Filter segments
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            val filters = listOf(
                HistoryFilter.ALL to SabrStrings.t("সব", "All", lang),
                HistoryFilter.ACTIVE to SabrStrings.t("সক্রিয়", "Active", lang),
                HistoryFilter.RESET to SabrStrings.t("রিসেট", "Reset", lang)
            )
            filters.forEachIndexed { index, (filter, label) ->
                SegmentedButton(
                    selected = state.historyFilter == filter,
                    onClick = { onSelectFilter(filter) },
                    shape = SegmentedButtonDefaults.itemShape(index, filters.size),
                    label = {
                        Text(
                            text = label,
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                            maxLines = 1
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Active run card
        if (showActive) {
            val activeNumber = state.runs.size + 1
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(palette.statusOkWash, RoundedCornerShape(26.dp))
                    .border(1.dp, palette.statusOkLine, RoundedCornerShape(26.dp))
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        ShapeIconBadge(
                            shape = rankShape(state.currentRankIndex),
                            icon = Icons.Outlined.Check,
                            container = palette.statusOk,
                            contentColor = palette.surface,
                            size = 34.dp,
                            iconSize = 17.dp
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "#${SabrStrings.num(activeNumber, lang)} · ${state.currentRank.nameFor(lang)}",
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = palette.statusOk
                        )
                    }
                    Box(
                        modifier = Modifier
                            .background(palette.surface, RoundedCornerShape(999.dp))
                            .border(1.dp, palette.statusOkLine, RoundedCornerShape(999.dp))
                            .padding(horizontal = 11.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = SabrStrings.t("সক্রিয়", "Active", lang),
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = palette.statusOk
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = SabrStrings.daysText(state.days, lang),
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.Black,
                    fontSize = 28.sp,
                    color = palette.ink
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${SabrStrings.t("শুরু", "Start", lang)}: ${SabrStrings.formatDate(state.startedAt, lang)} — ${SabrStrings.t("চলমান", "Ongoing", lang)}",
                    fontFamily = fonts.body,
                    fontSize = 12.sp,
                    color = palette.muted
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        // Archived reset cards
        if (showResets) {
            if (state.runs.isEmpty()) {
                if (state.historyFilter == HistoryFilter.RESET) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(palette.surface, RoundedCornerShape(26.dp))
                            .border(1.dp, palette.lineSoft, RoundedCornerShape(26.dp))
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            ShapeIconBadge(
                                shape = MaterialShapes.Cookie9Sided,
                                icon = Icons.Outlined.RestartAlt,
                                container = palette.track,
                                contentColor = palette.muted,
                                size = 42.dp,
                                iconSize = 20.dp
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = SabrStrings.t("এখনো কোনো হিস্টরি নেই", "No history yet", lang),
                                fontFamily = fonts.body,
                                fontWeight = FontWeight.Medium,
                                fontSize = 14.sp,
                                color = palette.muted
                            )
                        }
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    state.runs.forEachIndexed { idx, run ->
                        val number = state.runs.size - idx
                        val rank = SabrCatalog.RANKS.getOrElse(run.rankIndex) { SabrCatalog.RANKS.first() }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(palette.dangerWash, RoundedCornerShape(26.dp))
                                .border(1.dp, palette.dangerLine, RoundedCornerShape(26.dp))
                                .padding(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    ShapeIconBadge(
                                        shape = rankShape(run.rankIndex),
                                        icon = Icons.Outlined.RestartAlt,
                                        container = palette.dangerWashStrong,
                                        contentColor = palette.danger,
                                        borderColor = palette.dangerLine,
                                        size = 34.dp,
                                        iconSize = 17.dp
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = "#${SabrStrings.num(number, lang)} · ${rank.nameFor(lang)}",
                                        fontFamily = fonts.body,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = palette.danger
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .background(palette.surface, RoundedCornerShape(999.dp))
                                        .border(1.dp, palette.dangerLine, RoundedCornerShape(999.dp))
                                        .padding(horizontal = 11.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = SabrStrings.t("রিসেট", "Reset", lang),
                                        fontFamily = fonts.body,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        color = palette.danger
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = SabrStrings.daysText(run.days, lang),
                                fontFamily = fonts.display,
                                fontWeight = FontWeight.Black,
                                fontSize = 26.sp,
                                color = palette.ink
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${SabrStrings.formatDate(run.startedAt, lang)} — ${SabrStrings.formatDate(run.endedAt, lang)}",
                                fontFamily = fonts.body,
                                fontSize = 12.sp,
                                color = palette.muted
                            )
                            if (run.reason.isNotBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = run.reason,
                                    fontFamily = fonts.body,
                                    fontSize = 13.sp,
                                    color = palette.ink
                                )
                            }
                        }
                    }
                }
            }
        }

        if (state.runs.isNotEmpty()) {
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedButton(
                onClick = { showClearDialog = true },
                shapes = sabrPressShapes(corner = 24.dp, pressedCorner = 14.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, palette.dangerLine),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = palette.dangerWash,
                    contentColor = palette.danger
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Text(
                    text = SabrStrings.t("সব হিস্টরি মুছুন", "Clear all history", lang),
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            containerColor = palette.surfaceRaised,
            title = {
                Text(
                    text = SabrStrings.t("সব হিস্টরি মুছবেন?", "Clear all history?", lang),
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.Bold,
                    color = palette.ink
                )
            },
            text = {
                Text(
                    text = SabrStrings.t(
                        "পুরোনো স্ট্রিকগুলো তারিখ ও কারণসহ এই ডিভাইস থেকে মুছে যাবে। চলমান স্ট্রিক চলতেই থাকবে। এটি আর ফিরিয়ে আনা যাবে না।",
                        "Saved streaks, with their dates and reasons, will be removed from this device. Your current streak keeps running. This can't be undone.",
                        lang
                    ),
                    fontFamily = fonts.body,
                    color = palette.muted
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearDialog = false
                        onClearHistory()
                    }
                ) {
                    Text(
                        text = SabrStrings.t("মুছুন", "Clear", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.Bold,
                        color = palette.danger
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text(
                        text = SabrStrings.t("বাতিল", "Cancel", lang),
                        fontFamily = fonts.body,
                        color = palette.ink
                    )
                }
            }
        )
    }
}

@Composable
private fun SummaryStatCard(
    label: String,
    value: String,
    shape: androidx.graphics.shapes.RoundedPolygon,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    container: androidx.compose.ui.graphics.Color,
    content: androidx.compose.ui.graphics.Color,
    border: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Column(
        modifier = modifier
            .background(palette.surface, RoundedCornerShape(28.dp))
            .border(1.dp, palette.lineSoft, RoundedCornerShape(28.dp))
            .padding(14.dp)
    ) {
        ShapeIconBadge(
            shape = shape,
            icon = icon,
            container = container,
            contentColor = content,
            borderColor = border,
            size = 34.dp,
            iconSize = 17.dp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            fontFamily = fonts.body,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            color = palette.muted
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            fontFamily = fonts.display,
            fontWeight = FontWeight.Black,
            fontSize = 26.sp,
            lineHeight = 30.sp,
            color = palette.ink
        )
    }
}

@Composable
private fun FilterChipItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (selected) palette.accent else palette.surface)
            .border(1.dp, if (selected) palette.accent else palette.line, RoundedCornerShape(999.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 7.dp)
    ) {
        Text(
            text = label,
            fontFamily = fonts.body,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            color = if (selected) palette.onAccent else palette.ink
        )
    }
}
