@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package com.shihab.sabr.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.SelfImprovement
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shihab.sabr.i18n.SabrStrings
import com.shihab.sabr.ui.components.AmbientMorph
import com.shihab.sabr.ui.components.AmbientMorphIconBadge
import com.shihab.sabr.ui.components.MorphShapeCanvas
import com.shihab.sabr.ui.components.SabrWavyProgress
import com.shihab.sabr.ui.components.sabrPressShapes
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.ui.theme.LocalSabrFonts
import com.shihab.sabr.ui.theme.LocalSabrPalette
import kotlinx.coroutines.delay

private enum class SosPhase {
    INTRO,
    STEP_1_BREATHE,
    STEP_2_BODY,
    STEP_3_DUA,
    STEP_4_GROUND,
    STEP_5_ACTION,
    END
}

@Composable
fun SosScreen(
    lang: AppLang,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    var phase by remember { mutableStateOf(SosPhase.INTRO) }

    val stepNumber = when (phase) {
        SosPhase.STEP_1_BREATHE -> 1
        SosPhase.STEP_2_BODY -> 2
        SosPhase.STEP_3_DUA -> 3
        SosPhase.STEP_4_GROUND -> 4
        SosPhase.STEP_5_ACTION -> 5
        else -> 0
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.bg)
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        // Top header bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (stepNumber > 0) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    for (i in 1..5) {
                        val dotColor = when {
                            i < stepNumber -> palette.accent
                            i == stepNumber -> palette.accentInk
                            else -> palette.track
                        }
                        Box(
                            modifier = Modifier
                                .size(if (i == stepNumber) 10.dp else 8.dp)
                                .clip(CircleShape)
                                .background(dotColor)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${SabrStrings.t("ধাপ", "Step", lang)} ${SabrStrings.num(stepNumber, lang)} / ${SabrStrings.num(5, lang)}",
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        color = palette.muted
                    )
                }
            } else {
                Text(
                    text = "SOS",
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = palette.danger
                )
            }

            IconButton(onClick = onClose) {
                Icon(
                    imageVector = Icons.Outlined.Close,
                    contentDescription = SabrStrings.t("বন্ধ", "Close", lang),
                    tint = palette.ink
                )
            }
        }

        if (stepNumber > 0) {
            Spacer(modifier = Modifier.height(10.dp))
            SabrWavyProgress(
                progress = stepNumber / 5f,
                modifier = Modifier.fillMaxWidth(),
                color = palette.accent,
                trackColor = palette.track,
                amplitude = 0.3f,
                wavelength = 20.dp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when (phase) {
                SosPhase.INTRO -> SosIntro(
                    lang = lang,
                    onStart = { phase = SosPhase.STEP_1_BREATHE }
                )

                SosPhase.STEP_1_BREATHE -> SosStepBreathe(
                    lang = lang,
                    onNext = { phase = SosPhase.STEP_2_BODY }
                )

                SosPhase.STEP_2_BODY -> SosStepBody(
                    lang = lang,
                    onNext = { phase = SosPhase.STEP_3_DUA }
                )

                SosPhase.STEP_3_DUA -> SosStepDua(
                    lang = lang,
                    onNext = { phase = SosPhase.STEP_4_GROUND }
                )

                SosPhase.STEP_4_GROUND -> SosStepGround(
                    lang = lang,
                    onNext = { phase = SosPhase.STEP_5_ACTION }
                )

                SosPhase.STEP_5_ACTION -> SosStepAction(
                    lang = lang,
                    onNext = { phase = SosPhase.END }
                )

                SosPhase.END -> SosEnd(
                    lang = lang,
                    onDone = onClose,
                    onRestart = { phase = SosPhase.STEP_1_BREATHE }
                )
            }
        }
    }
}

@Composable
private fun SosIntro(lang: AppLang, onStart: () -> Unit) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(178.dp),
            contentAlignment = Alignment.Center
        ) {
            AmbientMorph(
                from = MaterialShapes.SoftBurst,
                to = MaterialShapes.Cookie9Sided,
                color = palette.goldWash,
                durationMillis = 6800,
                rotate = true,
                modifier = Modifier.size(176.dp)
            )
            AmbientMorph(
                from = MaterialShapes.Sunny,
                to = MaterialShapes.Cookie4Sided,
                color = palette.accentFaint,
                durationMillis = 5600,
                rotate = true,
                modifier = Modifier.size(140.dp)
            )
            AmbientMorphIconBadge(
                from = MaterialShapes.Cookie9Sided,
                to = MaterialShapes.SoftBurst,
                container = palette.accentWash,
                contentColor = palette.accentInk,
                icon = Icons.Outlined.SelfImprovement,
                size = 106.dp,
                iconSize = 46.dp,
                durationMillis = 6200,
                rotate = true,
                borderColor = palette.accentLine
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = SabrStrings.t(
                "SOS — উত্তেজনা এলে শান্ত হওয়ার গাইড",
                "SOS — a guide to calm down when urges hit",
                lang
            ),
            fontFamily = fonts.body,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            color = palette.danger,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = SabrStrings.t("এক মুহূর্ত থামুন", "Pause for a moment", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Black,
            fontSize = if (lang == AppLang.BN) 36.sp else 30.sp,
            lineHeight = if (lang == AppLang.BN) 44.sp else 36.sp,
            color = palette.ink,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = SabrStrings.t(
                "উত্তেজনা এলে শরীর আর মন একসাথে দ্রুত হয়ে ওঠে। পাঁচটি ছোট ধাপে নিজেকে থামান — একবারে একটা কাজ।",
                "When an urge hits, body and mind speed up together. Stop yourself in five small steps — one thing at a time.",
                lang
            ),
            fontFamily = fonts.body,
            fontSize = 15.sp,
            lineHeight = 24.sp,
            color = palette.muted,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))
        Box(
            modifier = Modifier
                .background(palette.accentWash, RoundedCornerShape(999.dp))
                .border(1.dp, palette.accentLine, RoundedCornerShape(999.dp))
                .padding(horizontal = 14.dp, vertical = 7.dp)
        ) {
            Text(
                text = SabrStrings.t(
                    "৩ মিনিট · যেকোনো সময় বন্ধ · স্ট্রিক অক্ষত",
                    "3 minutes · stop anytime · streak stays intact",
                    lang
                ),
                fontFamily = fonts.body,
                fontSize = 12.sp,
                color = palette.accentInk,
                textAlign = TextAlign.Center
            )
        }
        Spacer(modifier = Modifier.height(28.dp))
        Button(
            onClick = onStart,
            shapes = sabrPressShapes(corner = 28.dp, pressedCorner = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = palette.accent,
                contentColor = palette.onAccent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Text(
                text = SabrStrings.t("শুরু করুন", "Start", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
private fun SosStepBreathe(lang: AppLang, onNext: () -> Unit) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    var started by remember { mutableStateOf(false) }
    var leadIn by remember { mutableIntStateOf(0) }
    var round by remember { mutableIntStateOf(1) }
    var subLabel by remember { mutableStateOf("") }
    var subSeconds by remember { mutableIntStateOf(0) }
    var targetScale by remember { mutableStateOf(0.75f) }
    var finished by remember { mutableStateOf(false) }

    val animScaleState = animateFloatAsState(
        targetValue = targetScale,
        animationSpec = tween(durationMillis = 900),
        label = "breatheScale"
    )
    val animScale by animScaleState
    val breatheMorph = remember {
        derivedStateOf {
            ((animScaleState.value - 0.72f) / 0.28f).coerceIn(0f, 1f)
        }
    }

    LaunchedEffect(started) {
        if (!started) return@LaunchedEffect
        finished = false
        for (c in 3 downTo 1) {
            leadIn = c
            subLabel = SabrStrings.t("প্রস্তুত", "Ready", lang)
            subSeconds = c
            delay(1000L)
        }
        leadIn = 0
        val segments = listOf(
            Triple(SabrStrings.t("শ্বাস নিন", "Breathe in", lang), 4, 1.0f),
            Triple(SabrStrings.t("ধরে রাখুন", "Hold", lang), 4, 1.0f),
            Triple(SabrStrings.t("ছেড়ে দিন", "Breathe out", lang), 6, 0.72f)
        )
        for (r in 1..3) {
            round = r
            for ((label, sec, scale) in segments) {
                subLabel = label
                targetScale = scale
                for (s in sec downTo 1) {
                    subSeconds = s
                    delay(1000L)
                }
            }
        }
        finished = true
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = SabrStrings.t("থামুন", "Stop", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = palette.ink,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = SabrStrings.t(
                "ফোনটা নিচে রাখুন। বৃত্ত বড় হলে শ্বাস নিন, ছোট হলে ছাড়ুন।",
                "Put the phone down. Breathe in as the circle grows, out as it shrinks.",
                lang
            ),
            fontFamily = fonts.body,
            fontSize = 15.sp,
            color = palette.muted,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = SabrStrings.t("৩ রাউন্ড · ৪২ সেকেন্ড", "3 rounds · 42 seconds", lang),
            fontFamily = fonts.body,
            fontSize = 12.sp,
            color = palette.accentInk,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .size(210.dp)
                .scale(animScale),
            contentAlignment = Alignment.Center
        ) {
            MorphShapeCanvas(
                from = MaterialShapes.SoftBurst,
                to = MaterialShapes.Sunny,
                progress = breatheMorph,
                color = palette.accentWash,
                borderColor = palette.accentLine,
                borderWidth = 2.dp,
                modifier = Modifier.matchParentSize()
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (!started) {
                    Text(
                        text = SabrStrings.t("প্রস্তুত", "Ready", lang),
                        fontFamily = fonts.display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = palette.accentInk
                    )
                } else if (finished) {
                    Text(
                        text = SabrStrings.t("সম্পন্ন", "Done", lang),
                        fontFamily = fonts.display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = palette.statusOk
                    )
                } else {
                    Text(
                        text = subLabel,
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        color = palette.accentInk
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = SabrStrings.num(subSeconds, lang),
                        fontFamily = fonts.display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 36.sp,
                        color = palette.ink
                    )
                    if (leadIn == 0) {
                        Text(
                            text = "${SabrStrings.t("রাউন্ড", "Round", lang)} ${SabrStrings.num(round, lang)} / ${SabrStrings.num(3, lang)}",
                            fontFamily = fonts.body,
                            fontSize = 12.sp,
                            color = palette.muted
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        if (!started) {
            Button(
                onClick = { started = true },
                shapes = sabrPressShapes(corner = 28.dp, pressedCorner = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = palette.accent,
                    contentColor = palette.onAccent
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(
                    text = SabrStrings.t("শ্বাস শুরু করুন", "Start breathing", lang),
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        OutlinedButton(
            onClick = onNext,
            shapes = sabrPressShapes(corner = 28.dp, pressedCorner = 16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text(
                text = SabrStrings.t("পরের ধাপ", "Next step", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                color = palette.ink
            )
        }
    }
}

@Composable
private fun SosStepBody(lang: AppLang, onNext: () -> Unit) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val items = remember(lang) {
        listOf(
            SabrStrings.t("উঠে দাঁড়ান", "Stand up", lang),
            SabrStrings.t("ঘরে ২০ কদম হাঁটুন", "Walk 20 steps around the room", lang),
            SabrStrings.t("এক গ্লাস পানি পান করুন", "Drink a glass of water", lang),
            SabrStrings.t("ঠান্ডা পানি দিয়ে মুখ ধুয়ে নিন", "Wash your face with cold water", lang)
        )
    }
    val checked = remember { mutableStateListOf(false, false, false, false) }
    var secondsLeft by remember { mutableIntStateOf(60) }

    LaunchedEffect(Unit) {
        while (secondsLeft > 0) {
            delay(1000L)
            secondsLeft -= 1
        }
    }

    val mm = SabrStrings.pad2(secondsLeft / 60, lang)
    val ss = SabrStrings.pad2(secondsLeft % 60, lang)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = SabrStrings.t("শরীর", "Body", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = palette.ink
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = SabrStrings.t(
                "শরীর নাড়ালে মনের গতি কমে। একটা একটা করে করুন।",
                "Moving the body slows the mind. Do them one at a time.",
                lang
            ),
            fontFamily = fonts.body,
            fontSize = 15.sp,
            color = palette.muted
        )
        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(26.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(26.dp))
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$mm:$ss",
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.Bold,
                    fontSize = 32.sp,
                    color = palette.accent
                )
                Text(
                    text = SabrStrings.t("বাকি সময়", "Time left", lang),
                    fontFamily = fonts.body,
                    fontSize = 12.sp,
                    color = palette.muted
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items.forEachIndexed { idx, label ->
                val isChecked = checked[idx]
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .background(if (isChecked) palette.accentWash else palette.surface)
                        .border(
                            1.dp,
                            if (isChecked) palette.accentLine else palette.lineSoft,
                            RoundedCornerShape(28.dp)
                        )
                        .clickable { checked[idx] = !isChecked }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isChecked) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                        contentDescription = null,
                        tint = if (isChecked) palette.accent else palette.muted
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = label,
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.Medium,
                        fontSize = 15.sp,
                        color = palette.ink
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onNext,
            shapes = sabrPressShapes(corner = 28.dp, pressedCorner = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = palette.accent,
                contentColor = palette.onAccent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = SabrStrings.t("পরের ধাপ", "Next step", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun SosStepDua(lang: AppLang, onNext: () -> Unit) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    var reciteCount by remember { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = SabrStrings.t("মুখ ও দোয়া", "Face and dua", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = palette.ink
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = SabrStrings.t("আস্তে করে তিনবার পড়ুন।", "Recite it slowly three times.", lang),
            fontFamily = fonts.body,
            fontSize = 15.sp,
            color = palette.muted
        )
        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(28.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(28.dp))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "رَبِّ أَعُوذُ بِكَ مِنْ هَمَزَاتِ الشَّيَاطِينِ",
                fontSize = 24.sp,
                lineHeight = 38.sp,
                fontWeight = FontWeight.Bold,
                color = palette.ink,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "রাব্বি আউযুবিকা মিন হামাযাতিশ শায়াতীন",
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = palette.accentInk,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = SabrStrings.t(
                    "“হে আমার রব, শয়তানের কুমন্ত্রণা থেকে আপনার আশ্রয় চাই।”",
                    "“My Lord, I seek refuge in You from the whisperings of Satan.”",
                    lang
                ),
                fontFamily = fonts.body,
                fontSize = 14.sp,
                lineHeight = 22.sp,
                color = palette.muted,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { if (reciteCount < 3) reciteCount += 1 },
            shapes = sabrPressShapes(corner = 28.dp, pressedCorner = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (reciteCount >= 3) palette.statusOk else palette.accent,
                contentColor = palette.onAccent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = "${SabrStrings.t("পড়েছি", "Recited", lang)} (${SabrStrings.num(reciteCount, lang)} / ${SabrStrings.num(3, lang)})",
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onNext) {
                Text(
                    text = SabrStrings.t("দোয়া এড়িয়ে যান", "Skip the dua", lang),
                    fontFamily = fonts.body,
                    color = palette.muted
                )
            }
            OutlinedButton(
                onClick = onNext,
                shapes = sabrPressShapes(corner = 18.dp, pressedCorner = 10.dp)
            ) {
                Text(
                    text = SabrStrings.t("পরের ধাপ", "Next step", lang),
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.ink
                )
            }
        }
    }
}

@Composable
private fun SosStepGround(lang: AppLang, onNext: () -> Unit) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val prompts = remember(lang) {
        listOf(
            5 to SabrStrings.t("৫টি জিনিস দেখুন", "Notice 5 things", lang),
            4 to SabrStrings.t("৪টি জিনিস স্পর্শ করুন", "Touch 4 things", lang),
            3 to SabrStrings.t("৩টি শব্দ শুনুন", "Hear 3 sounds", lang),
            2 to SabrStrings.t("২টি গন্ধ খুঁজুন", "Find 2 smells", lang),
            1 to SabrStrings.t("১টি স্বাদ মনে করুন", "Recall 1 taste", lang)
        )
    }
    var index by remember { mutableIntStateOf(0) }
    var secondsLeft by remember { mutableIntStateOf(15) }

    LaunchedEffect(index) {
        secondsLeft = 15
        while (secondsLeft > 0) {
            delay(1000L)
            secondsLeft -= 1
        }
        if (index < prompts.lastIndex) {
            index += 1
        }
    }

    val (countNum, text) = prompts[index]
    val progress = (15 - secondsLeft) / 15f

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = SabrStrings.t("মন সরান", "Shift your mind", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = palette.ink
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = SabrStrings.t(
                "চোখ-কান-হাতকে কাজে লাগান। প্রতিটি ধাপে ১৫ সেকেন্ড।",
                "Use your eyes, ears and hands. 15 seconds for each step.",
                lang
            ),
            fontFamily = fonts.body,
            fontSize = 15.sp,
            color = palette.muted
        )

        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(palette.surface, RoundedCornerShape(30.dp))
                .border(1.dp, palette.lineSoft, RoundedCornerShape(30.dp))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = SabrStrings.num(countNum, lang),
                fontFamily = fonts.display,
                fontWeight = FontWeight.Bold,
                fontSize = 54.sp,
                color = palette.accent
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = text,
                fontFamily = fonts.display,
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                color = palette.ink,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            SabrWavyProgress(
                progress = progress.coerceIn(0.03f, 1f),
                modifier = Modifier.fillMaxWidth(),
                color = palette.accent,
                trackColor = palette.track,
                amplitude = 0.3f,
                wavelength = 20.dp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${SabrStrings.num(index + 1, lang)} / ${SabrStrings.num(5, lang)} · ${SabrStrings.num(secondsLeft, lang)}s",
                fontFamily = fonts.body,
                fontSize = 12.sp,
                color = palette.muted
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                if (index < prompts.lastIndex) index += 1 else onNext()
            },
            shapes = sabrPressShapes(corner = 28.dp, pressedCorner = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = palette.accent,
                contentColor = palette.onAccent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = SabrStrings.t("পরের ধাপ", "Next step", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun SosStepAction(lang: AppLang, onNext: () -> Unit) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val choices = remember(lang) {
        listOf(
            SabrStrings.t("ফোনটা অন্য ঘরে রেখে আসব", "I'll leave my phone in another room", lang),
            SabrStrings.t("কাউকে ফোন করে বলব", "I'll call someone and tell them", lang),
            SabrStrings.t("৫ মিনিটের জন্য বাইরে হাঁটব", "I'll walk outside for 5 minutes", lang)
        )
    }
    var selectedIdx by remember { mutableIntStateOf(-1) }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = SabrStrings.t("একটা কাজ করুন", "Do one small thing", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = palette.ink
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = SabrStrings.t(
                "এখনই ছোট একটা কাজ করুন — মনের পুরোনো পথটা ভাঙবে।",
                "Do one small task right now — it breaks the old mental path.",
                lang
            ),
            fontFamily = fonts.body,
            fontSize = 15.sp,
            color = palette.muted
        )
        Spacer(modifier = Modifier.height(20.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            choices.forEachIndexed { idx, label ->
                val selected = selectedIdx == idx
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .background(if (selected) palette.accentWash else palette.surface)
                        .border(
                            1.dp,
                            if (selected) palette.accent else palette.lineSoft,
                            RoundedCornerShape(28.dp)
                        )
                        .clickable { selectedIdx = idx }
                        .padding(18.dp)
                ) {
                    Text(
                        text = label,
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp,
                        color = palette.ink
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onNext,
            shapes = sabrPressShapes(corner = 28.dp, pressedCorner = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = palette.accent,
                contentColor = palette.onAccent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = SabrStrings.t("পরের ধাপ", "Next step", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun SosEnd(lang: AppLang, onDone: () -> Unit, onRestart: () -> Unit) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = SabrStrings.t("উত্তেজনা কমেছে?", "Has the urge eased?", lang),
            fontFamily = fonts.display,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            color = palette.ink
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = SabrStrings.t(
                "একটা ধাপ শেষ করাই যথেষ্ট। বাকিটা সময় নেবে।",
                "Finishing one step is enough. The rest takes time.",
                lang
            ),
            fontFamily = fonts.body,
            fontSize = 16.sp,
            color = palette.muted
        )
        Spacer(modifier = Modifier.height(28.dp))
        Button(
            onClick = onDone,
            shapes = sabrPressShapes(corner = 28.dp, pressedCorner = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = palette.accent,
                contentColor = palette.onAccent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(
                text = SabrStrings.t("হ্যাঁ, ভালো আছি", "Yes, I'm okay", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedButton(
            onClick = onRestart,
            shapes = sabrPressShapes(corner = 28.dp, pressedCorner = 16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text(
                text = SabrStrings.t("না, আবার শুরু", "No, start again", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.SemiBold,
                color = palette.ink
            )
        }
    }
}
