package com.shihab.sabr.ui.screens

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shihab.sabr.SabrUiState
import com.shihab.sabr.i18n.SabrStrings
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.model.RankInfo
import com.shihab.sabr.model.SabrCatalog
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
    val animatedRank by animateFloatAsState(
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
        Text(
            text = SabrStrings.t("পদযাত্রা", "Journey", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = palette.ink
        )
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

        Spacer(modifier = Modifier.height(14.dp))

        // Hero current rank card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(30.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(30.dp))
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = SabrStrings.t("বর্তমান র‍্যাঙ্ক", "CURRENT RANK", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.sp,
                        letterSpacing = 0.7.sp,
                        color = palette.accentInk
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = nowRank.nameFor(lang),
                        fontFamily = fonts.display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp,
                        color = palette.ink
                    )
                    if (lang == AppLang.EN) {
                        Text(
                            text = nowRank.bn,
                            fontFamily = fonts.body,
                            fontSize = 13.sp,
                            color = palette.muted
                        )
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = SabrStrings.daysText(state.days, lang),
                        fontFamily = fonts.display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = palette.accent
                    )
                    Text(
                        text = "${SabrStrings.t("শুরু", "Start", lang)}: ${SabrStrings.formatDate(state.startedAt, lang)}",
                        fontFamily = fonts.body,
                        fontSize = 12.sp,
                        color = palette.muted
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            LinearWavyProgressIndicator(
                progress = { animatedRank.coerceIn(0.02f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp),
                color = palette.accent,
                trackColor = palette.track,
                gapSize = 2.dp,
                amplitude = { 0.32f },
                wavelength = 22.dp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (nextRank != null) {
                    "${nextRank.nameFor(lang)} — ${SabrStrings.daysText(state.daysToNextRank, lang)} ${SabrStrings.t("বাকি", "left", lang)}"
                } else {
                    SabrStrings.t("শীর্ষে আছেন", "At the top", lang)
                },
                fontFamily = fonts.body,
                fontSize = 13.sp,
                color = palette.muted
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Path stages (Previous, Now, Next)
        Text(
            text = SabrStrings.t("পথের ধাপ", "Path stages", lang),
            fontFamily = fonts.body,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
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
                lang = lang,
                modifier = Modifier.weight(1f)
            )
            StageMiniCard(
                label = SabrStrings.t("এখন", "Now", lang),
                rank = nowRank,
                isCurrent = true,
                lang = lang,
                modifier = Modifier.weight(1f)
            )
            StageMiniCard(
                label = SabrStrings.t("পরের", "Next", lang),
                rank = nextRank,
                isCurrent = false,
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
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = palette.ink
            )
            Text(
                text = "${SabrStrings.num(idx + 1, lang)} / ${SabrStrings.num(SabrCatalog.RANKS.size, lang)} ${SabrStrings.t("আনলক", "Unlocked", lang)}",
                fontFamily = fonts.body,
                fontSize = 12.sp,
                color = palette.muted
            )
        }
        Spacer(modifier = Modifier.height(8.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SabrCatalog.RANKS.forEachIndexed { i, rank ->
                val unlocked = i <= idx
                val isCurrent = i == idx
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (isCurrent) palette.accentWash else palette.surface,
                            RoundedCornerShape(20.dp)
                        )
                        .border(
                            1.dp,
                            if (isCurrent) palette.accentLine else palette.lineSoft,
                            RoundedCornerShape(20.dp)
                        )
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (unlocked) Icons.Outlined.CheckCircle else Icons.Outlined.Lock,
                        contentDescription = null,
                        tint = if (unlocked) palette.accent else palette.muted,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = rank.nameFor(lang),
                            fontFamily = fonts.body,
                            fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.SemiBold,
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
                    Box(
                        modifier = Modifier
                            .background(
                                if (isCurrent) palette.accent else palette.surfaceRaised,
                                CircleShape
                            )
                            .border(
                                1.dp,
                                if (isCurrent) palette.accent else palette.lineSoft,
                                CircleShape
                            )
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = SabrStrings.daysText(rank.days, lang),
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.sp,
                            color = if (isCurrent) palette.onAccent else palette.muted
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun StageMiniCard(
    label: String,
    rank: RankInfo?,
    isCurrent: Boolean,
    lang: AppLang,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Column(
        modifier = modifier
            .background(
                if (isCurrent) palette.accentWash else palette.surface,
                RoundedCornerShape(20.dp)
            )
            .border(
                1.dp,
                if (isCurrent) palette.accentLine else palette.lineSoft,
                RoundedCornerShape(20.dp)
            )
            .padding(12.dp)
    ) {
        Text(
            text = label,
            fontFamily = fonts.body,
            fontSize = 11.sp,
            color = if (isCurrent) palette.accentInk else palette.muted
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = rank?.nameFor(lang) ?: "—",
            fontFamily = fonts.body,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = if (rank != null) palette.ink else palette.muted,
            maxLines = 1
        )
        Text(
            text = rank?.let { SabrStrings.daysText(it.days, lang) } ?: SabrStrings.t("সর্বোচ্চ", "Top", lang),
            fontFamily = fonts.body,
            fontSize = 11.sp,
            color = palette.muted
        )
    }
}
