package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.model.ComputedFormulaRow
import com.example.data.model.FinishType
import com.example.data.model.WorkbenchMode
import kotlin.random.Random

private data class FlakeParticle(
    val nx: Float,
    val ny: Float,
    val radius: Float,
    val alpha: Float,
    val tinted: Boolean
)

/**
 * Renders a realistic glossy automotive clearcoat paint swatch with face/flop gradient,
 * booth strip light specular highlight, and metallic/pearl/flake sparkle particles.
 */
@Composable
fun ClearcoatSwatch(
    faceHex: Long,
    flopHex: Long,
    highlightHex: Long,
    finishType: FinishType,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 10.dp,
    sparkleSeed: Int = 42
) {
    val faceColor by animateColorAsState(Color(faceHex), animationSpec = spring(), label = "face")
    val flopColor by animateColorAsState(Color(flopHex), animationSpec = spring(), label = "flop")
    val highlightColor by animateColorAsState(Color(highlightHex), animationSpec = spring(), label = "hl")

    val hasMetallicOrPearl = finishType != FinishType.SOLID && finishType != FinishType.SATIN
    val isHeavyFlake = finishType == FinishType.METAL_FLAKE
    val isSatin = finishType == FinishType.SATIN
    val particles = remember(sparkleSeed, isHeavyFlake, hasMetallicOrPearl) {
        if (!hasMetallicOrPearl) {
            emptyList()
        } else {
            val rng = Random(sparkleSeed)
            val count = if (isHeavyFlake) 110 else 55
            List(count) { i ->
                FlakeParticle(
                    nx = rng.nextFloat(),
                    ny = rng.nextFloat(),
                    radius = if (isHeavyFlake) rng.nextFloat() * 2.1f + 0.8f else rng.nextFloat() * 1.1f + 0.35f,
                    alpha = if (isHeavyFlake) rng.nextFloat() * 0.72f + 0.22f else rng.nextFloat() * 0.42f + 0.1f,
                    tinted = isHeavyFlake && i % 3 == 0
                )
            }
        }
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.65f),
                shape = RoundedCornerShape(cornerRadius)
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Curved panel base gradient (flop shadow -> face -> bright angle)
            drawRoundRect(
                brush = Brush.linearGradient(
                    colors = listOf(flopColor, faceColor, highlightColor, faceColor, flopColor),
                    start = Offset(0f, h),
                    end = Offset(w, 0f)
                ),
                cornerRadius = CornerRadius(cornerRadius.toPx())
            )

            // Cached metallic / pearl / heavy flake sparkle stippling
            particles.forEach { p ->
                val flakeColor = if (p.tinted) {
                    highlightColor.copy(alpha = p.alpha)
                } else {
                    Color.White.copy(alpha = p.alpha)
                }
                drawCircle(
                    color = flakeColor,
                    radius = p.radius,
                    center = Offset(p.nx * w, p.ny * h)
                )
            }

            // Overhead spray booth clearcoat specular ribbon
            val sheenAlpha = if (isSatin) 0.14f else 0.42f
            val ribbonPath = Path().apply {
                moveTo(w * 0.12f, 0f)
                lineTo(w * 0.36f, 0f)
                lineTo(w * 0.16f, h)
                lineTo(-w * 0.02f, h)
                close()
            }
            drawPath(
                path = ribbonPath,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = sheenAlpha),
                        Color.White.copy(alpha = sheenAlpha * 0.25f),
                        Color.Transparent
                    )
                )
            )

            if (!isSatin) {
                val sharpStrip = Path().apply {
                    moveTo(w * 0.58f, 0f)
                    lineTo(w * 0.64f, 0f)
                    lineTo(w * 0.44f, h)
                    lineTo(w * 0.39f, h)
                    close()
                }
                drawPath(
                    path = sharpStrip,
                    color = Color.White.copy(alpha = 0.26f)
                )
            }
        }
    }
}

@Composable
fun FormulaProportionBar(
    rows: List<ComputedFormulaRow>,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(12.dp),
        shape = RoundedCornerShape(6.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            rows.forEachIndexed { idx, row ->
                val animatedWeight by animateFloatAsState(
                    targetValue = row.effectivePercent.toFloat().coerceAtLeast(0.5f),
                    animationSpec = spring(stiffness = 500f),
                    label = "seg_${row.componentId}"
                )
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(animatedWeight)
                        .background(Color(row.swatchHex))
                )
                if (idx < rows.lastIndex) {
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.85f))
                    )
                }
            }
        }
    }
}

@Composable
fun WorkbenchModeSelector(
    selectedMode: WorkbenchMode,
    onSelectMode: (WorkbenchMode) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.88f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
            .padding(4.dp)
    ) {
        val segmentWidth = maxWidth / 2
        val indicatorOffset by animateDpAsState(
            targetValue = if (selectedMode == WorkbenchMode.FACTORY) 0.dp else segmentWidth,
            animationSpec = spring(dampingRatio = 0.82f, stiffness = 500f),
            label = "mode_pill"
        )
        val activeColor by animateColorAsState(
            targetValue = if (selectedMode == WorkbenchMode.FACTORY) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.secondary
            },
            label = "mode_color"
        )

        // Sliding active pill
        Box(
            modifier = Modifier
                .offset(x = indicatorOffset)
                .width(segmentWidth)
                .fillMaxHeight()
                .clip(RoundedCornerShape(9.dp))
                .background(activeColor)
        )

        Row(modifier = Modifier.fillMaxSize()) {
            WorkbenchMode.entries.forEach { mode ->
                val isSelected = mode == selectedMode
                val textColor by animateColorAsState(
                    targetValue = if (isSelected) {
                        if (mode == WorkbenchMode.FACTORY) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.onSecondary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    label = "mode_text"
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(9.dp))
                        .testTag(if (mode == WorkbenchMode.FACTORY) "mode_factory_tab" else "mode_custom_tab")
                        .clickable { onSelectMode(mode) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = mode.label.uppercase(),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = textColor
                    )
                }
            }
        }
    }
}

@Composable
fun FinishBadgeChip(
    label: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(6.dp),
        color = accentColor.copy(alpha = 0.14f),
        border = BorderStroke(0.75.dp, accentColor.copy(alpha = 0.38f))
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = accentColor,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
            maxLines = 1
        )
    }
}
