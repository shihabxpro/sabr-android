@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package com.shihab.sabr.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shihab.sabr.SabrUiState
import com.shihab.sabr.i18n.SabrStrings
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.model.RankInfo
import com.shihab.sabr.model.SabrCatalog
import com.shihab.sabr.ui.components.AmbientMorphIconBadge
import com.shihab.sabr.ui.components.MorphIconBadge
import com.shihab.sabr.ui.components.SabrWavyProgress
import com.shihab.sabr.ui.components.ShapeIconBadge
import com.shihab.sabr.ui.components.rankShape
import com.shihab.sabr.ui.theme.LocalSabrFonts
import com.shihab.sabr.ui.theme.LocalSabrPalette

@Composable
fun RankScreen(
    state: SabrUiState,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val lang = state.lang
    val idx = state.currentRankIndex
    val prevRank = SabrCatalog.RANKS.getOrNull(idx - 1)
    val nowRank = state.currentRank
    val nextRank = state.nextRank
    val animatedRank = animateFloatAsState(
        targetValue = state.rankProgress.coerceIn(0f, 1f),
        animationSpec = MaterialTheme.motionScheme.slowEffectsSpec(),
        label = "rank-progress"
    )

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
                    text = SabrStrings.t("পদযাত্রা", "Journey", lang),
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.Black,
                    fontSize = if (lang == AppLang.BN) 42.sp else 34.sp,
                    lineHeight = if (lang == AppLang.BN) 50.sp else 38.sp,
                    color = palette.ink
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = SabrStrings.t(
                        "এক দিন বাদ পড়লে কিছু হারায় না। আবার শুরু করলেই হবে।",
                        "Missing a day loses nothing. Just start again.",
                        lang
                    ),
                    fontFamily = fonts.body,
                    fontSize = 14.sp,
                    color = palette.muted
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            AmbientMorphIconBadge(
                from = MaterialShapes.Sunny,
                to = MaterialShapes.SoftBurst,
                container = palette.accent,
                contentColor = palette.onAccent,
                icon = Icons.Outlined.EmojiEvents,
                size = 52.dp,
                iconSize = 25.dp,
                durationMillis = 6000,
                rotate = true,
                borderColor = palette.goldLine
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Hero current rank card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(listOf(palette.surfaceRaised, palette.surface)),
                    shape = RoundedCornerShape(34.dp)
                )
                .border(1.dp, palette.lineSoft, RoundedCornerShape(34.dp))
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                MorphIconBadge(
                    from = rankShape(idx),
                    to = rankShape(idx + 1),
                    progress = animatedRank,
                    container = palette.accent,
                    contentColor = palette.onAccent,
                    borderColor = palette.goldLine,
                    icon = Icons.Outlined.EmojiEvents,
                    size = 62.dp,
                    iconSize = 28.dp
                )
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = SabrStrings.t("বর্তমান র‍্যাঙ্ক", "CURRENT RANK", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        letterSpacing = 0.9.sp,
                        color = palette.accentInk
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = nowRank.nameFor(lang),
                        fontFamily = fonts.display,
                        fontWeight = FontWeight.Black,
                        fontSize = if (lang == AppLang.BN) 36.sp else 31.sp,
                        lineHeight = if (lang == AppLang.BN) 42.sp else 35.sp,
                        color = palette.ink
                    )
                    if (lang == AppLang.EN) {
                        Text(
                            text = nowRank.bn,
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.Medium,
                            fontSize = 13.sp,
                            color = palette.muted
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = SabrStrings.daysText(state.days, lang),
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.Black,
                    fontSize = 26.sp,
                    color = palette.accent
                )
                Text(
                    text = "${SabrStrings.t("শুরু", "Start", lang)}: ${SabrStrings.formatDate(state.startedAt, lang)}",
                    fontFamily = fonts.body,
                    fontSize = 12.sp,
                    color = palette.muted
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            SabrWavyProgress(
                progress = animatedRank.value.coerceIn(0.02f, 1f),
                modifier = Modifier.fillMaxWidth(),
                color = palette.accent,
                trackColor = palette.track,
                amplitude = 0.34f,
                wavelength = 22.dp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                ShapeIconBadge(
                    shape = rankShape(idx + 1),
                    icon = Icons.Outlined.Flag,
                    container = palette.goldWash,
                    contentColor = palette.gold,
                    borderColor = palette.goldLine,
                    size = 26.dp,
                    iconSize = 13.dp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (nextRank != null) {
                        "${SabrStrings.t("পরের", "Next", lang)}: ${nextRank.nameFor(lang)} — ${SabrStrings.daysText(state.daysToNextRank, lang)} ${SabrStrings.t("বাকি", "left", lang)}"
                    } else {
                        SabrStrings.t("শীর্ষে আছেন", "At the top", lang)
                    },
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp,
                    color = palette.muted
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Path stages (Previous, Now, Next)
        Text(
            text = SabrStrings.t("পথের ধাপ", "Path stages", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 19.sp,
            color = palette.ink
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StageMiniCard(
                label = SabrStrings.t("আগের", "Previous", lang),
                rank = prevRank,
                isCurrent = false,
                shapeIndex = idx - 1,
                icon = Icons.Outlined.Check,
                lang = lang,
                modifier = Modifier.weight(1f)
            )
            StageMiniCard(
                label = SabrStrings.t("এখন", "Now", lang),
                rank = nowRank,
                isCurrent = true,
                shapeIndex = idx,
                icon = Icons.Outlined.EmojiEvents,
                lang = lang,
                modifier = Modifier.weight(1f)
            )
            StageMiniCard(
                label = SabrStrings.t("পরের", "Next", lang),
                rank = nextRank,
                isCurrent = false,
                shapeIndex = idx + 1,
                icon = Icons.Outlined.Flag,
                lang = lang,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // All 12 stages
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = SabrStrings.t("সব ধাপ", "All stages", lang),
                fontFamily = fonts.display,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp,
                color = palette.ink
            )
            Text(
                text = "${SabrStrings.num(idx + 1, lang)} / ${SabrStrings.num(SabrCatalog.RANKS.size, lang)} ${SabrStrings.t("আনলক", "Unlocked", lang)}",
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                color = palette.accentInk
            )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            SabrCatalog.RANKS.forEachIndexed { i, rank ->
                val unlocked = i <= idx
                val isCurrent = i == idx
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (isCurrent) palette.accentWash else palette.surface,
                            RoundedCornerShape(26.dp)
                        )
                        .border(
                            1.dp,
                            if (isCurrent) palette.accentLine else palette.lineSoft,
                            RoundedCornerShape(26.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ShapeIconBadge(
                        shape = rankShape(i),
                        icon = if (unlocked) Icons.Outlined.Check else Icons.Outlined.Lock,
                        container = when {
                            isCurrent -> palette.accent
                            unlocked -> palette.accentWash
                            else -> palette.track
                        },
                        contentColor = when {
                            isCurrent -> palette.onAccent
                            unlocked -> palette.accentInk
                            else -> palette.muted
                        },
                        borderColor = when {
                            isCurrent -> palette.accent
                            unlocked -> palette.accentLine
                            else -> palette.lineSoft
                        },
                        size = 38.dp,
                        iconSize = 18.dp
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = rank.nameFor(lang),
                            fontFamily = fonts.body,
                            fontWeight = if (isCurrent) FontWeight.ExtraBold else FontWeight.SemiBold,
                            fontSize = 15.sp,
                            color = if (unlocked) palette.ink else palette.muted
                        )
                        Text(
                            text = if (lang == AppLang.EN) rank.bn else rank.en,
                            fontFamily = fonts.body,
                            fontSize = 12.sp,
                            color = palette.muted
                        )
                    }
                    Row(
                        modifier = Modifier
                            .background(
                                when {
                                    isCurrent -> palette.accent
                                    unlocked -> palette.surfaceRaised
                                    else -> palette.surfaceRaised
                                },
                                RoundedCornerShape(999.dp)
                            )
                            .border(
                                1.dp,
                                if (isCurrent) palette.accent else palette.lineSoft,
                                RoundedCornerShape(999.dp)
                            )
                            .padding(horizontal = 11.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (isCurrent) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                tint = palette.onAccent,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                        Text(
                            text = SabrStrings.daysText(rank.days, lang),
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = if (isCurrent) palette.onAccent else palette.muted
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
    }
}

@Composable
private fun StageMiniCard(
    label: String,
    rank: RankInfo?,
    isCurrent: Boolean,
    shapeIndex: Int,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    lang: AppLang,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val container = if (isCurrent) palette.accent else palette.surface
    val containerShape = RoundedCornerShape(26.dp)
    Column(
        modifier = modifier
            .background(container, containerShape)
            .border(
                1.dp,
                if (isCurrent) palette.accent else palette.lineSoft,
                containerShape
            )
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            ShapeIconBadge(
                shape = if (rank != null) rankShape(shapeIndex) else MaterialShapes.Circle,
                icon = icon,
                container = if (isCurrent) palette.onAccent.copy(alpha = 0.18f) else palette.accentWash,
                contentColor = if (isCurrent) palette.onAccent else palette.accentInk,
                borderColor = if (isCurrent) palette.onAccent.copy(alpha = 0.35f) else palette.accentLine,
                size = 26.dp,
                iconSize = 13.dp
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 11.sp,
                color = if (isCurrent) palette.onAccent.copy(alpha = 0.85f) else palette.muted
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = rank?.nameFor(lang) ?: "—",
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = when {
                isCurrent -> palette.onAccent
                rank != null -> palette.ink
                else -> palette.muted
            },
            maxLines = 1
        )
        Text(
            text = rank?.let { SabrStrings.daysText(it.days, lang) } ?: SabrStrings.t("সর্বোচ্চ", "Top", lang),
            fontFamily = fonts.body,
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp,
            color = if (isCurrent) palette.onAccent.copy(alpha = 0.78f) else palette.muted
        )
    }
}
