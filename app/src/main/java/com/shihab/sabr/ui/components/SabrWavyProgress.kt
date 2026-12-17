package com.shihab.sabr.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.shihab.sabr.ui.theme.LocalSabrReducedMotion
import kotlin.math.PI
import kotlin.math.sin

/**
 * The Material 3 Expressive wavy progress line used for rank progress and SOS steps.
 *
 * When reduced motion is requested (for example in still screenshots) the same wave is drawn
 * as a static stroke so the layout is identical without the endless wave scroll.
 */
@Composable
fun SabrWavyProgress(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color,
    trackColor: Color,
    amplitude: Float = 0.32f,
    wavelength: Dp = 22.dp
) {
    val clamped = progress.coerceIn(0f, 1f)
    if (!LocalSabrReducedMotion.current) {
        LinearWavyProgressIndicator(
            progress = { clamped },
            modifier = modifier,
            color = color,
            trackColor = trackColor,
            gapSize = 2.dp,
            amplitude = { amplitude },
            wavelength = wavelength
        )
    } else {
        Canvas(modifier = modifier.height(12.dp)) {
            val strokePx = 4.dp.toPx()
            val cy = size.height / 2f
            val inset = strokePx / 2f
            drawLine(
                color = trackColor,
                start = Offset(inset, cy),
                end = Offset(size.width - inset, cy),
                strokeWidth = strokePx,
                cap = StrokeCap.Round
            )

            val endX = (size.width * clamped).coerceAtLeast(inset + strokePx * 2f)
            val waveAmp = size.height * amplitude * 0.6f
            val waveLen = wavelength.toPx()
            val path = Path()
            var x = inset
            path.moveTo(x, cy)
            val step = 1.dp.toPx()
            while (x <= endX) {
                val theta = ((x - inset) / waveLen) * 2f * PI.toFloat()
                path.lineTo(x, cy + waveAmp * sin(theta))
                x += step
            }
            path.lineTo(endX, cy + waveAmp * sin(((endX - inset) / waveLen) * 2f * PI.toFloat()))
            drawPath(
                path = path,
                color = color,
                style = Stroke(
                    width = strokePx,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }
    }
}
