package com.shihab.sabr.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
    val animatedProgress by animateFloatAsState(
        targetValue = rankProgress.coerceIn(0f, 1f),
        animationSpec = MaterialTheme.motionScheme.slowEffectsSpec(),
        label = "rank-progress"
    )

    Box(
        modifier = modifier.size(248.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val outerRadius = size.minDimension / 2f
            val strokePx = 8.dp.toPx()
            val dotRingRadius = outerRadius - 6.dp.toPx()
            val arcInset = 22.dp.toPx()

            // Soft halo behind the count — depth without a heavy card.
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(palette.accentFaint, Color.Transparent),
                    center = center,
                    radius = outerRadius
                ),
                radius = outerRadius,
                center = center
            )

            // 60 second dots around the rim.
            for (i in 0 until 60) {
                val angleRad = (-90.0 + i * 6.0) * PI / 180.0
                val x = center.x + (dotRingRadius * cos(angleRad)).toFloat()
                val y = center.y + (dotRingRadius * sin(angleRad)).toFloat()
                val active = i <= seconds
                val dotRadius = if (i % 5 == 0) 2.6.dp.toPx() else 1.7.dp.toPx()
                drawCircle(
                    color = if (active) palette.accent else palette.track,
                    radius = dotRadius,
                    center = Offset(x, y)
                )
            }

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

            val sweep = (animatedProgress * 360f).coerceAtLeast(
                if (animatedProgress > 0f) 5f else 0f
            )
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

                // A tiny bead at the end of the arc, like a bead on a tasbih.
                val endRad = (-90.0 + sweep) * PI / 180.0
                val beadRadius = arcSize.width / 2f
                drawCircle(
                    color = palette.accent,
                    radius = strokePx / 2f,
                    center = Offset(
                        center.x + (beadRadius * cos(endRad)).toFloat(),
                        center.y + (beadRadius * sin(endRad)).toFloat()
                    )
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedContent(
                targetState = days,
                transitionSpec = {
                    (slideInVertically { it / 3 } + fadeIn()) togetherWith
                        (slideOutVertically { -it / 3 } + fadeOut())
                },
                label = "day-count"
            ) { value ->
                Text(
                    text = SabrStrings.num(value, lang),
                    fontFamily = fonts.display,
                    fontWeight = FontWeight.Bold,
                    fontSize = 64.sp,
                    lineHeight = 66.sp,
                    color = palette.ink
                )
            }
            Text(
                text = SabrStrings.t("দিন", if (days == 1) "day" else "days", lang),
                fontFamily = fonts.body,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                color = palette.muted
            )
            Spacer(modifier = Modifier.height(10.dp))
            Box(
                modifier = Modifier
                    .background(palette.accentWash, RoundedCornerShape(999.dp))
                    .border(1.dp, palette.accentLine, RoundedCornerShape(999.dp))
                    .padding(horizontal = 14.dp, vertical = 5.dp)
            ) {
                Text(
                    text = rankName,
                    fontFamily = fonts.body,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = palette.accentInk
                )
            }
        }
    }
}
