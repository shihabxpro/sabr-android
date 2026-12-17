@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package com.shihab.sabr.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.shihab.sabr.i18n.SabrStrings
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.model.SabrCatalog
import com.shihab.sabr.ui.theme.LocalSabrFonts
import com.shihab.sabr.ui.theme.LocalSabrPalette

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResetStreakDialog(
    lang: AppLang,
    onDismiss: () -> Unit,
    onConfirmReset: (String) -> Unit
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    var reason by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(32.dp),
            color = palette.surfaceRaised,
            tonalElevation = 0.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, palette.line, RoundedCornerShape(32.dp))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ShapeIconBadge(
                        shape = MaterialShapes.Boom,
                        icon = Icons.Outlined.RestartAlt,
                        container = palette.dangerWashStrong,
                        contentColor = palette.danger,
                        borderColor = palette.dangerLine,
                        size = 40.dp,
                        iconSize = 20.dp
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = SabrStrings.t("কাউন্ট রিসেট করবেন?", "Reset the count?", lang),
                        fontFamily = fonts.display,
                        fontWeight = FontWeight.Bold,
                        fontSize = if (lang == AppLang.BN) 27.sp else 24.sp,
                        lineHeight = if (lang == AppLang.BN) 34.sp else 30.sp,
                        color = palette.ink
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = SabrStrings.t(
                        "আপনার বর্তমান স্ট্রিক শূন্যে নেমে যাবে। এই পরিবর্তন আর ফিরিয়ে নেওয়া যাবে না।",
                        "Your current streak will drop to zero. This can't be undone.",
                        lang
                    ),
                    fontFamily = fonts.body,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = palette.muted
                )
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = SabrStrings.t("স্ট্রিক ভাঙার কারণ", "Why the streak broke", lang),
                        fontFamily = fonts.body,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        color = palette.ink
                    )
                    Text(
                        text = SabrStrings.t("ঐচ্ছিক", "Optional", lang),
                        fontFamily = fonts.body,
                        fontSize = 12.sp,
                        color = palette.muted
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = reason,
                    onValueChange = { if (it.length <= SabrCatalog.MAX_REASON_LENGTH) reason = it },
                    placeholder = {
                        Text(
                            text = SabrStrings.t(
                                "কী কারণে ভাঙল লিখতে পারেন…",
                                "Write what triggered it…",
                                lang
                            ),
                            fontFamily = fonts.body,
                            fontSize = 14.sp,
                            color = palette.muted
                        )
                    },
                    minLines = 2,
                    maxLines = 4,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = palette.accent,
                        unfocusedBorderColor = palette.line,
                        focusedTextColor = palette.ink,
                        unfocusedTextColor = palette.ink,
                        cursorColor = palette.accent
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = SabrStrings.t("দ্রুত যোগ", "Quick add", lang),
                    fontFamily = fonts.body,
                    fontSize = 12.sp,
                    color = palette.muted
                )
                Spacer(modifier = Modifier.height(6.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SabrCatalog.QUICK_CHIPS.forEach { chip ->
                        val label = chip.labelFor(lang)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .background(palette.surface)
                                .border(1.dp, palette.line, RoundedCornerShape(999.dp))
                                .clickable {
                                    reason = if (reason.isBlank()) {
                                        label
                                    } else if (reason.contains(label, ignoreCase = true)) {
                                        reason
                                    } else {
                                        "$reason, $label".take(SabrCatalog.MAX_REASON_LENGTH)
                                    }
                                }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = label,
                                fontFamily = fonts.body,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = palette.ink
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shapes = sabrPressShapes(corner = 20.dp, pressedCorner = 12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = SabrStrings.t("বাতিল", "Cancel", lang),
                            fontFamily = fonts.body,
                            color = palette.ink
                        )
                    }
                    Button(
                        onClick = { onConfirmReset(reason) },
                        shapes = sabrPressShapes(corner = 20.dp, pressedCorner = 12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = palette.danger,
                            contentColor = palette.onAccent
                        ),
                        modifier = Modifier.weight(1.3f)
                    ) {
                        Text(
                            text = SabrStrings.t("রিসেট করে শুরু করুন", "Reset & start", lang),
                            fontFamily = fonts.body,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
