@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package com.shihab.sabr.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.Icons
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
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
import com.shihab.sabr.ui.components.AmbientMorphIconBadge
import com.shihab.sabr.ui.components.ShapeIconBadge
import com.shihab.sabr.ui.components.sabrPressShapes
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
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = SabrStrings.t("সেটিংস", "Settings", lang),
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.Black,
                    fontSize = if (lang == AppLang.BN) 42.sp else 34.sp,
                    lineHeight = if (lang == AppLang.BN) 50.sp else 38.sp,
                    color = palette.ink
                )
                Spacer(modifier = Modifier.height(4.dp))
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
            }
            Spacer(modifier = Modifier.width(10.dp))
            AmbientMorphIconBadge(
                from = MaterialShapes.Cookie4Sided,
                to = MaterialShapes.Sunny,
                container = palette.accent,
                contentColor = palette.onAccent,
                icon = Icons.Outlined.Palette,
                size = 50.dp,
                iconSize = 24.dp,
                durationMillis = 5800,
                rotate = true,
                borderColor = palette.goldLine
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Start time card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(30.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(30.dp))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AmbientMorphIconBadge(
                        from = MaterialShapes.Sunny,
                        to = MaterialShapes.Cookie9Sided,
                        container = palette.accentWash,
                        contentColor = palette.accentInk,
                        borderColor = palette.accentLine,
                        icon = Icons.Outlined.Schedule,
                        size = 40.dp,
                        iconSize = 19.dp,
                        durationMillis = 5200
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = SabrStrings.t("শুরুর সময়", "Start time", lang),
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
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
                }
                OutlinedButton(
                    onClick = { showDatePicker = true },
                    shapes = sabrPressShapes(corner = 22.dp, pressedCorner = 12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, palette.accentLine),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = palette.accentWash,
                        contentColor = palette.accentInk
                    ),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = SabrStrings.t("বদলান", "Change", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Language selector
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(30.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(30.dp))
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                ShapeIconBadge(
                    shape = MaterialShapes.Cookie6Sided,
                    icon = Icons.Outlined.Language,
                    container = palette.accentWash,
                    contentColor = palette.accentInk,
                    borderColor = palette.accentLine,
                    size = 30.dp,
                    iconSize = 15.dp
                )
                Spacer(modifier = Modifier.width(9.dp))
                Text(
                    text = SabrStrings.t("ভাষা", "Language", lang),
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = palette.ink
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = lang == AppLang.BN,
                    onClick = { onSelectLang(AppLang.BN) },
                    shape = SegmentedButtonDefaults.itemShape(0, 2),
                    label = {
                        Text(
                            text = "বাংলা",
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp
                        )
                    }
                )
                SegmentedButton(
                    selected = lang == AppLang.EN,
                    onClick = { onSelectLang(AppLang.EN) },
                    shape = SegmentedButtonDefaults.itemShape(1, 2),
                    label = {
                        Text(
                            text = "English",
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Theme selector
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(30.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(30.dp))
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                ShapeIconBadge(
                    shape = MaterialShapes.Sunny,
                    icon = Icons.Outlined.Palette,
                    container = palette.goldWash,
                    contentColor = palette.gold,
                    borderColor = palette.goldLine,
                    size = 30.dp,
                    iconSize = 15.dp
                )
                Spacer(modifier = Modifier.width(9.dp))
                Text(
                    text = SabrStrings.t("থিম", "Theme", lang),
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = palette.ink
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                val themes = listOf(
                    ThemeMode.SYSTEM to SabrStrings.t("সিস্টেম", "System", lang),
                    ThemeMode.LIGHT to SabrStrings.t("লাইট", "Light", lang),
                    ThemeMode.DARK to SabrStrings.t("ডার্ক", "Dark", lang)
                )
                themes.forEachIndexed { index, (mode, label) ->
                    SegmentedButton(
                        selected = state.themeMode == mode,
                        onClick = { onSelectTheme(mode) },
                        shape = SegmentedButtonDefaults.itemShape(index, themes.size),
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
        }

        Spacer(modifier = Modifier.height(12.dp))

        // How it works & Your data
        InfoCard(
            title = SabrStrings.t("কীভাবে কাজ করে", "How it works", lang),
            body = SabrStrings.t(
                "কাউন্টার আপনার শুরুর সময় ধরে হিসাব রাখে। অ্যাপ বন্ধ থাকলেও সময় এগোয়, আবার খুললেই সঠিক দিন দেখাবে। ইন্টারনেট বা অ্যাকাউন্টের দরকার নেই।",
                "The counter counts from your start time. Time keeps moving while the app is closed, and the right day shows when you return. No internet or account needed.",
                lang
            ),
            shape = MaterialShapes.Cookie4Sided,
            icon = Icons.Outlined.Info,
            container = palette.accentWash,
            content = palette.accentInk,
            border = palette.accentLine
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = SabrStrings.t("আপনার ডেটা", "Your data", lang),
            body = SabrStrings.t(
                "দিনের হিসাব, র‍্যাঙ্ক আর পুরো হিস্টরি শুধু আপনার ফোনেই জমা থাকে। কোনো সার্ভারে যায় না।",
                "Day count, rank and full history stay only on your phone. Nothing goes to any server.",
                lang
            ),
            shape = MaterialShapes.Cookie9Sided,
            icon = Icons.Outlined.Lock,
            container = palette.goldWash,
            content = palette.gold,
            border = palette.goldLine
        )

        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = SabrStrings.t(
                "সবর · সংস্করণ ১.১ · সব ডেটা আপনার ফোনে",
                "Sabr · version 1.1 · all data on your phone",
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
private fun InfoCard(
    title: String,
    body: String,
    shape: androidx.graphics.shapes.RoundedPolygon,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    container: androidx.compose.ui.graphics.Color,
    content: androidx.compose.ui.graphics.Color,
    border: androidx.compose.ui.graphics.Color
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(palette.surface, RoundedCornerShape(30.dp))
            .border(1.dp, palette.lineSoft, RoundedCornerShape(30.dp))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            ShapeIconBadge(
                shape = shape,
                icon = icon,
                container = container,
                contentColor = content,
                borderColor = border,
                size = 32.dp,
                iconSize = 16.dp
            )
            Spacer(modifier = Modifier.width(9.dp))
            Text(
                text = title,
                fontFamily = fonts.body,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = palette.ink
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = body,
            fontFamily = fonts.body,
            fontSize = 13.sp,
            lineHeight = 21.sp,
            color = palette.muted
        )
    }
}
