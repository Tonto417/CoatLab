package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.BATCH_MAX_GRAMS
import com.example.data.model.BATCH_MIN_GRAMS
import com.example.data.model.ComputedBatchSummary
import com.example.data.model.ComputedFormulaRow
import com.example.data.model.LayerStackStep
import com.example.data.model.MixUnit
import com.example.data.model.MixingBank
import com.example.domain.MixingCalculatorEngine
import com.example.ui.theme.MonoCodeBadgeStyle
import com.example.ui.theme.MonoScaleTotalStyle
import com.example.ui.theme.MonoValueStyle
import java.util.Locale
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.math.roundToInt

@Composable
fun TonerRowWithSlider(
    row: ComputedFormulaRow,
    unit: MixUnit,
    isAccentSecondary: Boolean,
    isPoured: Boolean,
    onTogglePoured: () -> Unit,
    onTweakChange: (Double) -> Unit,
    tweaksLocked: Boolean = false,
    onLockedTweakAttempt: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val activeAccent = if (isAccentSecondary) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
    val deltaPercent = ((row.tweakMultiplier - 1.0) * 100.0).roundToInt()
    val isTweaked = abs(row.tweakMultiplier - 1.0) > 0.005
    val rowBg = if (isPoured) MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.22f) else Color.Transparent

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(rowBg)
            .padding(start = 4.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Digital Scale Pour Checklist Toggle (48dp touch target)
            IconButton(
                onClick = onTogglePoured,
                modifier = Modifier.testTag("pour_check_${row.componentId}")
            ) {
                Icon(
                    imageVector = if (isPoured) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                    contentDescription = if (isPoured) "Mark ${row.name} unpoured" else "Mark ${row.name} poured",
                    tint = if (isPoured) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    modifier = Modifier.size(22.dp)
                )
            }

            // Pigment swatch dot
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(Color(row.swatchHex))
                    .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape)
            )
            Spacer(modifier = Modifier.width(10.dp))

            // Code + name + opacity badge
            Column(
                modifier = Modifier
                    .weight(1f)
                    .alpha(if (isPoured) 0.62f else 1f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = row.code,
                        style = MonoCodeBadgeStyle,
                        color = if (isPoured) MaterialTheme.colorScheme.tertiary else activeAccent
                    )
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh
                    ) {
                        Text(
                            text = row.opacity.badge,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                    if (isTweaked) {
                        Text(
                            text = if (deltaPercent > 0) "+$deltaPercent%" else "$deltaPercent%",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
                Text(
                    text = row.name,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    textDecoration = if (isPoured) TextDecoration.LineThrough else TextDecoration.None,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Individual pour weight + Cumulative scale readout
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.alpha(if (isPoured) 0.65f else 1f)
            ) {
                Text(
                    text = MixingCalculatorEngine.formatAmount(row.weightGrams, unit),
                    style = MonoValueStyle,
                    color = if (isPoured) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurface,
                    textDecoration = if (isPoured) TextDecoration.LineThrough else TextDecoration.None
                )
                Text(
                    text = "Σ ${MixingCalculatorEngine.formatAmount(row.cumulativeGrams, unit)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
        }

        // Precision Inline Ratio Tweak Slider + 1% Nudge Buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = String.format(Locale.US, "%.1f%%", row.effectivePercent),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.width(42.dp)
            )
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(28.dp)
                    .testTag("toner_minus_${row.componentId}")
                    .clickable {
                        if (tweaksLocked) onLockedTweakAttempt()
                        else onTweakChange((row.tweakMultiplier - 0.01).coerceIn(0.5, 2.0))
                    }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Remove,
                        contentDescription = "Decrease ${row.name} by 1%",
                        tint = if (tweaksLocked) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f) else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Slider(
                value = row.tweakMultiplier.toFloat(),
                onValueChange = {
                    if (tweaksLocked) onLockedTweakAttempt()
                    else onTweakChange(it.toDouble())
                },
                valueRange = 0.5f..2.0f,
                colors = SliderDefaults.colors(
                    thumbColor = when {
                        tweaksLocked -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                        isTweaked -> MaterialTheme.colorScheme.secondary
                        else -> activeAccent
                    },
                    activeTrackColor = when {
                        tweaksLocked -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f)
                        isTweaked -> MaterialTheme.colorScheme.secondary
                        else -> activeAccent
                    },
                    inactiveTrackColor = MaterialTheme.colorScheme.surfaceContainerHighest
                ),
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp)
                    .alpha(if (tweaksLocked) 0.65f else 1f)
                    .testTag("toner_slider_${row.componentId}")
            )
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(28.dp)
                    .testTag("toner_plus_${row.componentId}")
                    .clickable {
                        if (tweaksLocked) onLockedTweakAttempt()
                        else onTweakChange((row.tweakMultiplier + 0.01).coerceIn(0.5, 2.0))
                    }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = "Increase ${row.name} by 1%",
                        tint = if (tweaksLocked) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f) else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = String.format(Locale.US, "%.2fx", row.tweakMultiplier),
                style = MaterialTheme.typography.labelSmall,
                color = if (isTweaked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.width(36.dp)
            )
        }
    }
}

@Composable
fun RtsCalculatorCard(
    summary: ComputedBatchSummary,
    unit: MixUnit,
    reducerCode: String,
    reducerRatioLabel: String,
    clearcoatCode: String,
    hardenerCode: String,
    clearcoatRatioLabel: String,
    gunSetup: String,
    boothNote: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "READY-TO-SPRAY (RTS) YIELD",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                    Text(
                        text = MixingCalculatorEngine.formatAmount(summary.readyToSprayTotalGrams, unit),
                        style = MonoScaleTotalStyle,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer
                ) {
                    Text(
                        text = reducerRatioLabel,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                MetricPill(
                    label = "Base Total",
                    value = MixingCalculatorEngine.formatAmount(summary.baseTotalGrams, unit)
                )
                MetricPill(
                    label = "Reducer ($reducerCode)",
                    value = MixingCalculatorEngine.formatAmount(summary.reducerGrams, unit)
                )
                if (summary.hardenerGrams > 0.0) {
                    MetricPill(
                        label = "Hardener",
                        value = MixingCalculatorEngine.formatAmount(summary.hardenerGrams, unit)
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Air,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "Gun: $gunSetup",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Text(
                        text = "Topcoat: $clearcoatCode + $hardenerCode ($clearcoatRatioLabel)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Booth technical note
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(top = 1.dp)
                        .size(16.dp)
                )
                Text(
                    text = boothNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Spray-out disclaimer
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                border = BorderStroke(0.75.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.WarningAmber,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = stringResource(R.string.spray_out_disclaimer),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}

@Composable
private fun MetricPill(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MonoValueStyle,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun LayerStackTimelineCard(
    steps: List<LayerStackStep>,
    groundCoatNote: String,
    proTips: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Layers,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "BOOTH LAYER STACK TIMELINE",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            Text(
                text = "Foundation: $groundCoatNote",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            steps.forEachIndexed { idx, step ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .border(1.dp, MaterialTheme.colorScheme.secondary, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = step.stepNumber.toString(),
                                style = MonoCodeBadgeStyle,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        if (idx < steps.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .width(1.5.dp)
                                    .height(54.dp)
                                    .background(MaterialTheme.colorScheme.outlineVariant)
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = step.stageTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = step.coats,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                            }
                            Text(
                                text = "${step.productCode}  ·  ${step.mixRatio}",
                                style = MonoCodeBadgeStyle,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Schedule,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Text(
                                        text = "Flash: ${step.flashWindow}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = step.gunTipPsi,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = step.notes,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            val flashSecs = remember(step.flashWindow) {
                                MixingCalculatorEngine.parseFlashSeconds(step.flashWindow)
                            }
                            if (flashSecs != null) {
                                FlashTimerChip(
                                    stepNumber = step.stepNumber,
                                    durationSeconds = flashSecs
                                )
                            }
                        }
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Pro Tip: $proTips",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}

@Composable
private fun FlashTimerChip(
    stepNumber: Int,
    durationSeconds: Int
) {
    var remainingSeconds by remember(stepNumber, durationSeconds) { mutableIntStateOf(durationSeconds) }
    var isRunning by remember(stepNumber, durationSeconds) { mutableStateOf(false) }
    val isDone = remainingSeconds == 0

    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds -= 1
            if (remainingSeconds == 0) {
                isRunning = false
            }
        }
    }

    val chipBg = when {
        isDone -> MaterialTheme.colorScheme.tertiaryContainer
        isRunning -> MaterialTheme.colorScheme.secondaryContainer
        else -> MaterialTheme.colorScheme.surfaceContainerHigh
    }
    val chipAccent = when {
        isDone -> MaterialTheme.colorScheme.tertiary
        isRunning -> MaterialTheme.colorScheme.secondary
        else -> MaterialTheme.colorScheme.onSurface
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier.padding(top = 4.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = chipBg,
            border = BorderStroke(1.dp, chipAccent.copy(alpha = 0.45f)),
            modifier = Modifier
                .minimumInteractiveComponentSize()
                .height(34.dp)
                .testTag("flash_timer_toggle_$stepNumber")
                .clickable {
                    if (isDone) {
                        remainingSeconds = durationSeconds
                        isRunning = true
                    } else {
                        isRunning = !isRunning
                    }
                }
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                modifier = Modifier.padding(horizontal = 10.dp)
            ) {
                Icon(
                    imageVector = when {
                        isDone -> Icons.Rounded.Check
                        isRunning -> Icons.Rounded.Pause
                        else -> Icons.Rounded.PlayArrow
                    },
                    contentDescription = when {
                        isDone -> "Restart flash timer"
                        isRunning -> "Pause flash timer"
                        else -> "Start flash timer"
                    },
                    tint = chipAccent,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = if (isDone) {
                        "FLASH READY"
                    } else {
                        "Timer ${MixingCalculatorEngine.formatCountdown(remainingSeconds)}"
                    },
                    style = MonoCodeBadgeStyle,
                    color = chipAccent
                )
            }
        }

        if (remainingSeconds != durationSeconds) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(34.dp)
                    .testTag("flash_timer_reset_$stepNumber")
                    .clickable {
                        isRunning = false
                        remainingSeconds = durationSeconds
                    }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Outlined.RestartAlt,
                        contentDescription = "Reset flash timer",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ResetTweaksHeader(
    isModified: Boolean,
    pouredCount: Int,
    totalCount: Int,
    onReset: () -> Unit,
    onClearPoured: () -> Unit,
    tweaksLocked: Boolean = false,
    onUnlockTweaks: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "POUR ORDER & LIVE RATIO SLIDERS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = when {
                        tweaksLocked -> "Check off toners as poured · Pro unlocks ratio tweaks"
                        isModified -> "Custom Tweaked · Watch Σ Cumulative Scale"
                        else -> "Baseline Ratio · Check off toners as poured"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isModified) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.tertiary
                )
            }
            if (tweaksLocked) {
                ProLockChip(
                    label = "PRO TWEAK",
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clickable(onClick = onUnlockTweaks)
                )
            } else {
                TextButton(
                    onClick = onReset,
                    enabled = isModified,
                    modifier = Modifier.testTag("reset_tweaks_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.RestartAlt,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(stringResource(R.string.reset_tweaks))
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val complete = pouredCount == totalCount && totalCount > 0
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = if (complete) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Text(
                    text = if (complete) "ALL $totalCount/$totalCount POURED" else "$pouredCount / $totalCount POURED",
                    style = MonoCodeBadgeStyle,
                    color = if (complete) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
            if (pouredCount > 0) {
                TextButton(
                    onClick = onClearPoured,
                    modifier = Modifier.testTag("clear_poured_button")
                ) {
                    Text(
                        text = "Clear checks",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun ExactBatchVolumeDialog(
    currentGrams: Double,
    unit: MixUnit,
    onDismiss: () -> Unit,
    onApplyGrams: (Double) -> Unit,
    isPro: Boolean = true,
    onRequestPro: () -> Unit = {}
) {
    val maxGrams = if (isPro) BATCH_MAX_GRAMS else com.example.domain.ProAccessPolicy.FREE_MAX_BATCH_GRAMS
    val initialDisplay = remember(currentGrams, unit) {
        MixingCalculatorEngine.formatNumberOnly(currentGrams, unit)
    }
    var textValue by remember { mutableStateOf(initialDisplay) }
    val minInUnit = BATCH_MIN_GRAMS / unit.gramsPerUnit
    val maxInUnit = maxGrams / unit.gramsPerUnit
    val parsed = textValue.trim().replace(',', '.').toDoubleOrNull()
    val valid = parsed != null && parsed >= minInUnit && parsed <= maxInUnit
    val exceedsFreeLimit = !isPro && parsed != null && parsed > maxInUnit && parsed <= (BATCH_MAX_GRAMS / unit.gramsPerUnit)

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = RoundedCornerShape(18.dp),
        title = {
            Text(
                text = "Exact Batch Base Volume",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = if (isPro) {
                        "Enter target basecoat weight/volume in ${unit.displayLabel} (range ${String.format(Locale.US, "%.1f", minInUnit)}–${String.format(Locale.US, "%.1f", maxInUnit)} ${unit.symbol})."
                    } else {
                        "Free limit: ${String.format(Locale.US, "%.1f", minInUnit)}–${String.format(Locale.US, "%.1f", maxInUnit)} ${unit.symbol}. Upgrade to CoatLab Pro for Pint, Quart, and Gallon scaling."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = textValue,
                    onValueChange = { textValue = it },
                    singleLine = true,
                    suffix = { Text(unit.symbol, style = MonoCodeBadgeStyle) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    isError = textValue.isNotBlank() && !valid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("exact_batch_input")
                )
                if (exceedsFreeLimit) {
                    TextButton(onClick = {
                        onDismiss()
                        onRequestPro()
                    }) {
                        Text(
                            text = "Unlock CoatLab Pro for larger batches",
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                enabled = valid,
                onClick = {
                    if (parsed != null) {
                        onApplyGrams((parsed * unit.gramsPerUnit).coerceIn(BATCH_MIN_GRAMS, maxGrams))
                    }
                },
                modifier = Modifier.testTag("exact_batch_confirm")
            ) {
                Text("Set Volume")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun MixingBankChip(
    bank: MixingBank,
    selected: Boolean,
    onClick: () -> Unit,
    isLocked: Boolean = false,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .height(48.dp)
            .testTag("bank_chip_${bank.name}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = when {
                selected -> MaterialTheme.colorScheme.primary
                isLocked -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)
                else -> MaterialTheme.colorScheme.outlineVariant
            }
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (isLocked) {
                Icon(
                    imageVector = Icons.Rounded.Lock,
                    contentDescription = "Pro mixing bank",
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(3.dp))
            }
            Text(
                text = bank.shortLabel,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = when {
                    selected -> MaterialTheme.colorScheme.primary
                    isLocked -> MaterialTheme.colorScheme.onSurfaceVariant
                    else -> MaterialTheme.colorScheme.onSurface
                },
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
