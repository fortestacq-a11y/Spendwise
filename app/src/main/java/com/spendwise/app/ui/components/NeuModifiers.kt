package com.spendwise.app.ui.components

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import com.spendwise.app.ui.theme.StoneBase
import com.spendwise.app.ui.theme.StoneShadow
import com.spendwise.app.ui.theme.StoneHighlight

/**
 * Neumorphic RAISED modifier — replicates the HTML CSS:
 *   box-shadow: 6px 6px 12px #E2D9C2, -6px -6px 12px #FFFFFF;
 *
 * Uses BlurMaskFilter via drawBehind to cast soft dual shadows:
 *  - bottom-right dark shadow (stone shadow color)
 *  - top-left light shadow (white highlight)
 */
fun Modifier.neuRaised(
    cornerRadius: Dp = 24.dp,
    elevation: Dp = 6.dp,
    blurRadius: Dp = 12.dp,
    backgroundColor: Color = StoneBase,
    darkShadowColor: Color = StoneShadow,
    lightShadowColor: Color = StoneHighlight,
): Modifier = this
    .drawBehind {
        val cr = cornerRadius.toPx()
        val offset = elevation.toPx()
        val blur = blurRadius.toPx()

        // Dark shadow (bottom-right)
        drawIntoCanvas { canvas ->
            val darkPaint = Paint().also {
                it.asFrameworkPaint().apply {
                    isAntiAlias = true
                    color = android.graphics.Color.TRANSPARENT
                    setShadowLayer(blur, offset, offset, darkShadowColor.toArgb())
                }
            }
            canvas.drawRoundRect(0f, 0f, size.width, size.height, cr, cr, darkPaint)
        }
        // Light shadow (top-left)
        drawIntoCanvas { canvas ->
            val lightPaint = Paint().also {
                it.asFrameworkPaint().apply {
                    isAntiAlias = true
                    color = android.graphics.Color.TRANSPARENT
                    setShadowLayer(blur, -offset, -offset, lightShadowColor.copy(alpha = 0.85f).toArgb())
                }
            }
            canvas.drawRoundRect(0f, 0f, size.width, size.height, cr, cr, lightPaint)
        }
    }
    .clip(RoundedCornerShape(cornerRadius))
    .background(backgroundColor)

/**
 * Neumorphic RECESSED modifier — replicates the HTML CSS:
 *   box-shadow: inset 6px 6px 12px #E2D9C2, inset -6px -6px 12px #FFFFFF;
 *
 * Simulates inset shadow using a gradient overlay that darkens bottom-right
 * and lightens top-left, giving the pressed/recessed feel.
 */
fun Modifier.neuRecessed(
    cornerRadius: Dp = 24.dp,
    backgroundColor: Color = Color(0xFFEDE8D2), // slightly darker than StoneBase
): Modifier = this
    .clip(RoundedCornerShape(cornerRadius))
    .background(backgroundColor)
    .drawBehind {
        val cr = cornerRadius.toPx()
        // Inner dark edge (bottom-right simulation) — draw a thin gradient rect
        drawIntoCanvas { canvas ->
            val insetPaint = Paint().also {
                it.asFrameworkPaint().apply {
                    isAntiAlias = true
                    color = android.graphics.Color.TRANSPARENT
                    setShadowLayer(10f, 5f, 5f, Color(0xFF000000).copy(alpha = 0.06f).toArgb())
                }
            }
            canvas.drawRoundRect(4f, 4f, size.width - 4f, size.height - 4f, cr, cr, insetPaint)
        }
    }

/**
 * Pill button shape raised neumorphic — for the full-width pebble buttons.
 *   box-shadow: 10px 10px 20px #E2D9C2, -10px -10px 20px #FFFFFF;
 */
fun Modifier.neuPill(
    backgroundColor: Color = StoneBase,
    darkShadowColor: Color = StoneShadow,
    lightShadowColor: Color = StoneHighlight,
): Modifier = neuRaised(
    cornerRadius = 50.dp,
    elevation = 10.dp,
    blurRadius = 20.dp,
    backgroundColor = backgroundColor,
    darkShadowColor = darkShadowColor,
    lightShadowColor = lightShadowColor,
)

/**
 * Social button (Google) raised shape.
 */
fun Modifier.neuSocial(
    backgroundColor: Color = StoneBase,
): Modifier = neuRaised(
    cornerRadius = 50.dp,
    elevation = 6.dp,
    blurRadius = 14.dp,
    backgroundColor = backgroundColor,
)

/**
 * Circular recessed — for OTP slots, nav icons.
 */
fun Modifier.neuCircleRecessed(
    backgroundColor: Color = Color(0xFFEDE8D2),
): Modifier = this
    .clip(RoundedCornerShape(50.dp))
    .background(backgroundColor)
    .drawBehind {
        drawIntoCanvas { canvas ->
            val p = Paint().also {
                it.asFrameworkPaint().apply {
                    isAntiAlias = true
                    color = android.graphics.Color.TRANSPARENT
                    setShadowLayer(8f, 4f, 4f, Color(0xFF000000).copy(alpha = 0.07f).toArgb())
                }
            }
            val r = size.minDimension / 2f
            canvas.drawCircle(androidx.compose.ui.geometry.Offset(r, r), r - 2f, p)
        }
    }

/**
 * Circular raised — for active nav items, profile avatar background.
 */
fun Modifier.neuCircleRaised(
    backgroundColor: Color = StoneBase,
    elevation: Dp = 6.dp,
): Modifier = neuRaised(
    cornerRadius = 50.dp,
    elevation = elevation,
    blurRadius = 14.dp,
    backgroundColor = backgroundColor,
)
