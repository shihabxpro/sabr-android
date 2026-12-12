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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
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
import com.shihab.sabr.model.ThemeMode
import com.shihab.sabr.ui.theme.LocalSabrFonts
import com.shihab.sabr.ui.theme.LocalSabrPalette
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    state: SabrUiState,
    onUpdateStartTime: (Long) -> Unit,
    onSelectLang: (AppLang) -> Unit,
    onSelectTheme: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val lang = state.lang

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    var pickedDateMillis by remember { mutableStateOf(state.startedAt) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Text(
            text = SabrStrings.t("সেটিংস", "Settings", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = palette.ink
        )
        Text(
            text = SabrStrings.t(
                "শুরুর সময়, ভাষা, থিম ও ডেটা — সব এক জায়গায়।",
                "Start time, language, theme and data — all here.",
                lang
            ),
            fontFamily = fonts.body,
            fontSize = 14.sp,
            color = palette.muted
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Start time card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(18.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(18.dp))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = SabrStrings.t("শুরুর সময়", "Start time", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp,
                        color = palette.ink
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = SabrStrings.formatDateTime(state.startedAt, lang),
                        fontFamily = fonts.body,
                        fontSize = 13.sp,
                        color = palette.muted
                    )
                }
                OutlinedButton(
                    onClick = { showDatePicker = true },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = SabrStrings.t("বদলান", "Change", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.accentInk
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Language selector
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(18.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(18.dp))
                .padding(16.dp)
        ) {
            Text(
                text = SabrStrings.t("ভাষা", "Language", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                color = palette.ink
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SegmentOption(
                    label = "বাংলা",
                    selected = lang == AppLang.BN,
                    onClick = { onSelectLang(AppLang.BN) },
                    modifier = Modifier.weight(1f)
                )
                SegmentOption(
                    label = "English",
                    selected = lang == AppLang.EN,
                    onClick = { onSelectLang(AppLang.EN) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Theme selector
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(18.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(18.dp))
                .padding(16.dp)
        ) {
            Text(
                text = SabrStrings.t("থিম", "Theme", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                color = palette.ink
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SegmentOption(
                    label = SabrStrings.t("সিস্টেম", "System", lang),
                    selected = state.themeMode == ThemeMode.SYSTEM,
                    onClick = { onSelectTheme(ThemeMode.SYSTEM) },
                    modifier = Modifier.weight(1f)
                )
                SegmentOption(
                    label = SabrStrings.t("লাইট", "Light", lang),
                    selected = state.themeMode == ThemeMode.LIGHT,
                    onClick = { onSelectTheme(ThemeMode.LIGHT) },
                    modifier = Modifier.weight(1f)
                )
                SegmentOption(
                    label = SabrStrings.t("ডার্ক", "Dark", lang),
                    selected = state.themeMode == ThemeMode.DARK,
                    onClick = { onSelectTheme(ThemeMode.DARK) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // How it works & Your data
        InfoCard(
            title = SabrStrings.t("কীভাবে কাজ করে", "How it works", lang),
            body = SabrStrings.t(
                "কাউন্টার আপনার শুরুর সময় ধরে হিসাব রাখে। অ্যাপ বন্ধ থাকলেও সময় এগোয়, আবার খুললেই সঠিক দিন দেখাবে। ইন্টারনেট বা অ্যাকাউন্টের দরকার নেই।",
                "The counter counts from your start time. Time keeps moving while the app is closed, and the right day shows when you return. No internet or account needed.",
                lang
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = SabrStrings.t("আপনার ডেটা", "Your data", lang),
            body = SabrStrings.t(
                "দিনের হিসাব, র‍্যাঙ্ক আর পুরো হিস্টরি শুধু আপনার ফোনেই জমা থাকে। কোনো সার্ভারে যায় না।",
                "Day count, rank and full history stay only on your phone. Nothing goes to any server.",
                lang
            )
        )

        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = SabrStrings.t(
                "সবর · সংস্করণ ১.০ · সব ডেটা আপনার ফোনে",
                "Sabr · version 1.0 · all data on your phone",
                lang
            ),
            fontFamily = fonts.body,
            fontSize = 12.sp,
            color = palette.muted,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
    }

    if (showDatePicker) {
        val nowMs = System.currentTimeMillis()
        val min2000Ms = 946_684_800_000L
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = state.startedAt,
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    return utcTimeMillis in min2000Ms..nowMs
                }
            }
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        pickedDateMillis = datePickerState.selectedDateMillis ?: state.startedAt
                        showDatePicker = false
                        showTimePicker = true
                    }
                ) {
                    Text(SabrStrings.t("পরবর্তী", "Next", lang))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(SabrStrings.t("বাতিল", "Cancel", lang))
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        val currentDt = Instant.ofEpochMilli(state.startedAt).atZone(ZoneId.systemDefault())
        val timePickerState = rememberTimePickerState(
            initialHour = currentDt.hour,
            initialMinute = currentDt.minute,
            is24Hour = false
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            containerColor = palette.surfaceRaised,
            title = {
                Text(
                    text = SabrStrings.t("সময় বেছে নিন", "Pick time", lang),
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.Bold,
                    color = palette.ink
                )
            },
            text = {
                TimePicker(state = timePickerState)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val zone = ZoneId.systemDefault()
                        val date = Instant.ofEpochMilli(pickedDateMillis)
                            .atZone(ZoneId.of("UTC"))
                            .toLocalDate()
                        val time = LocalTime.of(timePickerState.hour, timePickerState.minute)
                        val combined = ZonedDateTime.of(date, time, zone).toInstant().toEpochMilli()
                        showTimePicker = false
                        onUpdateStartTime(combined)
                    }
                ) {
                    Text(
                        text = SabrStrings.t("সংরক্ষণ", "Save", lang),
                        fontWeight = FontWeight.Bold,
                        color = palette.accent
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text(SabrStrings.t("বাতিল", "Cancel", lang), color = palette.ink)
                }
            }
        )
    }
}

@Composable
private fun SegmentOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (selected) palette.accent else palette.surfaceRaised)
            .border(1.dp, if (selected) palette.accent else palette.line, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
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

@Composable
private fun InfoCard(
    title: String,
    body: String
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(palette.surface, RoundedCornerShape(18.dp))
            .border(1.dp, palette.lineSoft, RoundedCornerShape(18.dp))
            .padding(16.dp)
    ) {
        Text(
            text = title,
            fontFamily = fonts.body,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = palette.ink
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = body,
            fontFamily = fonts.body,
            fontSize = 13.sp,
            lineHeight = 20.sp,
            color = palette.muted
        )
    }
}
