@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package com.shihab.sabr.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonShapes
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.graphics.shapes.Morph
import androidx.graphics.shapes.RoundedPolygon
import com.shihab.sabr.ui.theme.LocalSabrFonts
import com.shihab.sabr.ui.theme.LocalSabrPalette
import com.shihab.sabr.ui.theme.LocalSabrReducedMotion

/**
 * Expressive button shapes that morph between a calm rounded container and a tighter pressed
 * container while the finger is down.
 */
@Composable
fun sabrPressShapes(corner: Dp = 26.dp, pressedCorner: Dp = 14.dp): ButtonShapes =
    ButtonDefaults.shapes(
        shape = RoundedCornerShape(corner),
        pressedShape = RoundedCornerShape(pressedCorner)
    )

/**
 * Endless 0..1 loop for shape morphs. Frozen when reduced motion is requested so previews and
 * screenshot tests stay still.
 */
@Composable
fun rememberLoopProgress(
    durationMillis: Int = 5200,
    reverse: Boolean = true
): State<Float> {
    if (LocalSabrReducedMotion.current) {
        return remember { mutableFloatStateOf(0.34f) }
    }
    val transition = rememberInfiniteTransition(label = "morph-loop")
    return transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMillis, easing = FastOutSlowInEasing),
            repeatMode = if (reverse) RepeatMode.Reverse else RepeatMode.Restart
        ),
        label = "morph-progress"
    )
}

@Composable
fun rememberLoopAngle(durationMillis: Int = 42000): State<Float> {
    if (LocalSabrReducedMotion.current) {
        return remember { mutableFloatStateOf(14f) }
    }
    val transition = rememberInfiniteTransition(label = "spin-loop")
    return transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "spin-angle"
    )
}

private fun buildMorphPath(morph: Morph, progress: Float, size: Size): Path {
    val path = Path()
    val cubics = morph.asCubics(progress.coerceIn(-0.2f, 1.2f))
    var first = true
    for (c in cubics) {
        if (first) {
            path.moveTo(c.anchor0X, c.anchor0Y)
            first = false
        }
        path.cubicTo(
            c.control0X,
            c.control0Y,
            c.control1X,
            c.control1Y,
            c.anchor1X,
            c.anchor1Y
        )
    }
    path.close()
    val scale = minOf(size.width, size.height)
    if (scale <= 0f) return path
    val scaleMatrix = Matrix().apply { scale(x = scale, y = scale) }
    path.transform(scaleMatrix)
    val bounds = path.getBounds()
    path.translate(
        Offset(
            (size.width - bounds.width) / 2f - bounds.left,
            (size.height - bounds.height) / 2f - bounds.top
        )
    )
    return path
}

private fun DrawScope.drawMorphInternal(
    morph: Morph,
    progress: Float,
    color: Color,
    rotationDeg: Float,
    alpha: Float,
    style: androidx.compose.ui.graphics.drawscope.DrawStyle
) {
    if (size.minDimension <= 0f) return
    val path = buildMorphPath(morph, progress, size)
    rotate(rotationDeg) {
        drawPath(path = path, color = color, alpha = alpha, style = style)
    }
}

/**
 * Draws a morphing Material shape with its progress read in the draw phase.
 */
@Composable
fun MorphShapeCanvas(
    from: RoundedPolygon,
    to: RoundedPolygon,
    progress: State<Float>,
    color: Color,
    modifier: Modifier = Modifier,
    rotation: State<Float>? = null,
    borderColor: Color? = null,
    borderWidth: Dp = 1.dp,
    alpha: Float = 1f
) {
    val morph = remember(from, to) { Morph(from.normalized(), to.normalized()) }
    Canvas(modifier) {
        val p = progress.value
        drawMorphInternal(morph, p, color, rotation?.value ?: 0f, alpha, Fill)
        if (borderColor != null) {
            drawMorphInternal(
                morph = morph,
                progress = p,
                color = borderColor,
                rotationDeg = rotation?.value ?: 0f,
                alpha = 1f,
                style = Stroke(width = borderWidth.toPx())
            )
        }
    }
}

/**
 * Ambient, gently breathing morph used for decorative accents and icon containers.
 */
@Composable
fun AmbientMorph(
    from: RoundedPolygon,
    to: RoundedPolygon,
    color: Color,
    modifier: Modifier = Modifier,
    durationMillis: Int = 5200,
    rotate: Boolean = false,
    borderColor: Color? = null,
    alpha: Float = 1f
) {
    val progress = rememberLoopProgress(durationMillis = durationMillis)
    val angle = if (rotate) rememberLoopAngle(durationMillis * 3) else null
    MorphShapeCanvas(
        from = from,
        to = to,
        progress = progress,
        color = color,
        modifier = modifier,
        rotation = angle,
        borderColor = borderColor,
        alpha = alpha
    )
}

/**
 * Static Material shape icon badge: a shape filled with a tone and an icon centered inside.
 */
@Composable
fun ShapeIconBadge(
    shape: RoundedPolygon,
    icon: ImageVector,
    container: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    iconSize: Dp = 20.dp,
    borderColor: Color? = null
) {
    val shapeObj = shape.toShape()
    Box(
        modifier = modifier
            .size(size)
            .background(container, shapeObj)
            .then(
                if (borderColor != null) {
                    Modifier.border(1.dp, borderColor, shapeObj)
                } else {
                    Modifier
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(iconSize)
        )
    }
}

/**
 * Morphing shape icon badge: the container itself animates between two Material shapes while the
 * icon stays upright in the center.
 */
@Composable
fun MorphIconBadge(
    from: RoundedPolygon,
    to: RoundedPolygon,
    progress: State<Float>,
    container: Color,
    contentColor: Color,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    iconSize: Dp = 20.dp,
    rotation: State<Float>? = null,
    borderColor: Color? = null
) {
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        MorphShapeCanvas(
            from = from,
            to = to,
            progress = progress,
            color = container,
            rotation = rotation,
            borderColor = borderColor,
            modifier = Modifier.matchParentSize()
        )
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(iconSize)
        )
    }
}

/**
 * Looping morph badge: the shape keeps breathing between [from] and [to], optionally rotating.
 */
@Composable
fun AmbientMorphIconBadge(
    from: RoundedPolygon,
    to: RoundedPolygon,
    container: Color,
    contentColor: Color,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    iconSize: Dp = 20.dp,
    durationMillis: Int = 5200,
    rotate: Boolean = false,
    borderColor: Color? = null
) {
    val progress = rememberLoopProgress(durationMillis = durationMillis)
    val angle = if (rotate) rememberLoopAngle(durationMillis * 3) else null
    MorphIconBadge(
        from = from,
        to = to,
        progress = progress,
        container = container,
        contentColor = contentColor,
        icon = icon,
        modifier = modifier,
        size = size,
        iconSize = iconSize,
        rotation = angle,
        borderColor = borderColor
    )
}

/**
 * The animated Sabr brand mark: layered flowers that slowly morph and rotate around ص.
 */
@Composable
fun ExpressiveBrandMark(
    modifier: Modifier = Modifier,
    size: Dp = 46.dp
) {
    val palette = LocalSabrPalette.current
    val fonts = LocalSabrFonts.current
    val progress = rememberLoopProgress(durationMillis = 6200)
    val angle = rememberLoopAngle(durationMillis = 18000)

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        MorphShapeCanvas(
            from = MaterialShapes.Sunny,
            to = MaterialShapes.Cookie9Sided,
            progress = progress,
            color = palette.goldWash,
            rotation = angle,
            borderColor = palette.goldLine,
            modifier = Modifier.matchParentSize()
        )
        MorphShapeCanvas(
            from = MaterialShapes.SoftBurst,
            to = MaterialShapes.Cookie9Sided,
            progress = progress,
            color = palette.accent,
            rotation = angle,
            modifier = Modifier
                .matchParentSize()
                .padding(4.dp)
        )
        Text(
            text = "ص",
            fontFamily = fonts.display,
            fontWeight = FontWeight.Black,
            fontSize = 19.sp,
            color = palette.onAccent
        )
    }
}

/**
 * Each of the 12 ranks has its own Material shape icon so progress reads as a visual ladder.
 */
fun rankShape(index: Int): RoundedPolygon {
    return when (Math.floorMod(index, 12)) {
        0 -> MaterialShapes.Circle
        1 -> MaterialShapes.Cookie4Sided
        2 -> MaterialShapes.Triangle
        3 -> MaterialShapes.Pentagon
        4 -> MaterialShapes.Cookie6Sided
        5 -> MaterialShapes.Gem
        6 -> MaterialShapes.Sunny
        7 -> MaterialShapes.Cookie9Sided
        8 -> MaterialShapes.Heart
        9 -> MaterialShapes.Diamond
        10 -> MaterialShapes.Boom
        else -> MaterialShapes.SoftBurst
    }
}
