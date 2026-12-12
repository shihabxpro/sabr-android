package com.shihab.sabr.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shihab.sabr.i18n.SabrStrings
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.ui.theme.LocalSabrFonts
import com.shihab.sabr.ui.theme.LocalSabrPalette
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun StreakDial(
    days: Int,
    seconds: Int,
    rankProgress: Float,
    rankName: String,
    lang: AppLang,
    modifier: Modifier = Modifier
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current

    Box(
        modifier = modifier.size(236.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val strokePx = 7.dp.toPx()
            val dotRingRadius = size.minDimension / 2f - 6.dp.toPx()
            val arcInset = 20.dp.toPx()
            val center = Offset(size.width / 2f, size.height / 2f)

            // 60 second dots around the outer ring
            for (i in 0 until 60) {
                val angleRad = (-90.0 + i * 6.0) * PI / 180.0
                val x = center.x + (dotRingRadius * cos(angleRad)).toFloat()
                val y = center.y + (dotRingRadius * sin(angleRad)).toFloat()
                val active = i <= seconds
                val dotRadius = if (i % 5 == 0) 2.5.dp.toPx() else 1.7.dp.toPx()
                drawCircle(
                    color = if (active) palette.accent else palette.track,
                    radius = dotRadius,
                    center = Offset(x, y)
                )
            }

            // Rank progress track
            val arcSize = Size(size.width - arcInset * 2f, size.height - arcInset * 2f)
            val arcTopLeft = Offset(arcInset, arcInset)
            drawArc(
                color = palette.track,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = arcTopLeft,
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )

            // Rank progress fill
            val sweep = (rankProgress.coerceIn(0f, 1f) * 360f).coerceAtLeast(if (rankProgress > 0f) 4f else 0f)
            if (sweep > 0f) {
                drawArc(
                    color = palette.accent,
                    startAngle = -90f,
                    sweepAngle = sweep,
                    useCenter = false,
                    topLeft = arcTopLeft,
                    size = arcSize,
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = SabrStrings.num(days, lang),
                fontFamily = fonts.display,
                fontWeight = FontWeight.Bold,
                fontSize = 54.sp,
                lineHeight = 56.sp,
                color = palette.ink
            )
            Text(
                text = SabrStrings.t("দিন", if (days == 1) "day" else "days", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                color = palette.muted
            )
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .background(palette.accentWash, RoundedCornerShape(999.dp))
                    .border(1.dp, palette.accentLine, RoundedCornerShape(999.dp))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    text = rankName,
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp,
                    color = palette.accentInk
                )
            }
        }
    }
}
