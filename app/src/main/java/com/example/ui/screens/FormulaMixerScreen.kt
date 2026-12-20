package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.BATCH_MAX_GRAMS
import com.example.data.model.BATCH_MIN_GRAMS
import com.example.data.model.ComputedBatchSummary
import com.example.data.model.FinishType
import com.example.data.model.MixUnit
import com.example.data.model.MixingBank
import com.example.data.model.STANDARD_BATCH_PRESETS
import com.example.domain.MixingCalculatorEngine
import com.example.domain.ProAccessPolicy
import com.example.domain.ProFeatureReason
import com.example.ui.ActiveFormula
import com.example.ui.CoatLabUiState
import com.example.ui.components.ClearcoatSwatch
import com.example.ui.components.FinishBadgeChip
import com.example.ui.components.FormulaProportionBar
import com.example.ui.theme.MonoCodeBadgeStyle
import com.example.ui.theme.MonoScaleTotalStyle
import kotlin.math.abs

@Composable
fun FormulaMixerScreen(
    formula: ActiveFormula,
    uiState: CoatLabUiState,
    summary: ComputedBatchSummary,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onSelectBank: (MixingBank) -> Unit,
    onBatchGramsChange: (Double) -> Unit,
    onSelectUnit: (MixUnit) -> Unit,
    onTweakChange: (String, Double) -> Unit,
    onResetTweaks: () -> Unit,
    onTogglePoured: (String) -> Unit,
    onClearPoured: () -> Unit,
    onToggleFavorite: () -> Unit,
    onOpenSaveDialog: () -> Unit,
    onCopyFormula: () -> Unit,
    onShareFormula: () -> Unit,
    isPro: Boolean = false,
    onOpenProSheet: (ProFeatureReason) -> Unit = {},
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val haptics = LocalHapticFeedback.current
    var showExactBatchDialog by remember { mutableStateOf(false) }

    val isCustom = formula is ActiveFormula.Custom
    val primaryAccent = if (isCustom) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary

    val title: String
    val subtitle: String
    val codeBadge: String
    val finishType: FinishType
    val finishLabel: String
    val mixStageTitle: String
    val reducerRatioLabel: String
    val clearcoatRatioLabel: String
    val gunSetup: String
    val boothNote: String
    val reducerCode: String
    val clearcoatCode: String
    val hardenerCode: String

    when (formula) {
        is ActiveFormula.Factory -> {
            title = formula.color.name
            subtitle = "${formula.manufacturer.name} · ${formula.color.years} · ${formula.color.notableModels}"
            codeBadge = formula.color.oemCode
            finishType = formula.color.finishType
            finishLabel = formula.color.finishType.label
            mixStageTitle = "Factory Basecoat Formula"
            reducerRatioLabel = formula.color.reducerRatioLabel
            clearcoatRatioLabel = formula.color.clearcoatRatioLabel
            gunSetup = uiState.selectedBank.gunSetup
            boothNote = formula.color.boothNote
            reducerCode = uiState.selectedBank.reducerCode
            clearcoatCode = uiState.selectedBank.clearcoatCode
            hardenerCode = uiState.selectedBank.hardenerCode
        }
        is ActiveFormula.Custom -> {
            val sysCodes = MixingCalculatorEngine.customSystemCodes(formula.recipe.brand, formula.recipe.category)
            title = formula.recipe.name
            subtitle = "${formula.recipe.brand} · ${formula.recipe.difficulty}"
            codeBadge = formula.recipe.productCode
            finishType = formula.recipe.finishType
            finishLabel = formula.recipe.finishType.label
            mixStageTitle = formula.recipe.mixStageTitle
            reducerRatioLabel = formula.recipe.reducerRatioLabel
            clearcoatRatioLabel = formula.recipe.clearcoatRatioLabel
            gunSetup = formula.recipe.layerStack.firstOrNull { it.gunTipPsi.contains("mm") }?.gunTipPsi ?: "1.3 mm HVLP · 26 PSI"
            boothNote = formula.recipe.proTips
            reducerCode = sysCodes.reducerCode
            clearcoatCode = sysCodes.clearcoatCode
            hardenerCode = sysCodes.hardenerCode
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .widthIn(max = 840.dp)
                .padding(bottom = 84.dp),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            // Dynamic Live Clearcoat Swatch Hero Header
            item(key = "mixer_hero") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(216.dp)
                ) {
                    val origFaceHex = when (formula) {
                        is ActiveFormula.Factory -> formula.color.faceHex
                        is ActiveFormula.Custom -> formula.recipe.faceHex
                    }
                    val origFlopHex = when (formula) {
                        is ActiveFormula.Factory -> formula.color.flopHex
                        is ActiveFormula.Custom -> formula.recipe.flopHex
                    }
                    val origHighlightHex = when (formula) {
                        is ActiveFormula.Factory -> formula.color.highlightHex
                        is ActiveFormula.Custom -> formula.recipe.highlightHex
                    }

                    if (summary.isModified) {
                        Row(modifier = Modifier.fillMaxSize()) {
                            Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                                ClearcoatSwatch(
                                    faceHex = origFaceHex,
                                    flopHex = origFlopHex,
                                    highlightHex = origHighlightHex,
                                    finishType = finishType,
                                    cornerRadius = 0.dp,
                                    sparkleSeed = codeBadge.hashCode(),
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .width(1.5.dp)
                                    .fillMaxSize()
                                    .background(Color.White.copy(alpha = 0.65f))
                            )
                            Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                                ClearcoatSwatch(
                                    faceHex = summary.previewFaceHex,
                                    flopHex = summary.previewFlopHex,
                                    highlightHex = summary.previewHighlightHex,
                                    finishType = finishType,
                                    cornerRadius = 0.dp,
                                    sparkleSeed = codeBadge.hashCode(),
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                    } else {
                        ClearcoatSwatch(
                            faceHex = summary.previewFaceHex,
                            flopHex = summary.previewFlopHex,
                            highlightHex = summary.previewHighlightHex,
                            finishType = finishType,
                            cornerRadius = 0.dp,
                            sparkleSeed = codeBadge.hashCode(),
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    // Top/bottom legibility gradient scrim
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0x990B0D10),
                                        Color(0x180B0D10),
                                        Color(0xF50B0D10)
                                    )
                                )
                            )
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0x990B0D10),
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f))
                            ) {
                                IconButton(
                                    onClick = onBack,
                                    modifier = Modifier.testTag("mixer_back_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                        contentDescription = stringResource(R.string.cd_back),
                                        tint = Color.White
                                    )
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (summary.isModified) {
                                    FinishBadgeChip(
                                        label = "ORIG | LIVE",
                                        accentColor = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.align(Alignment.CenterVertically)
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0x990B0D10),
                                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f))
                                ) {
                                    IconButton(
                                        onClick = onToggleFavorite,
                                        modifier = Modifier.testTag("mixer_favorite_button")
                                    ) {
                                        Icon(
                                            imageVector = if (isFavorite) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                            contentDescription = stringResource(
                                                if (isFavorite) R.string.cd_favorite_remove else R.string.cd_favorite_add
                                            ),
                                            tint = if (isFavorite) primaryAccent else Color.White
                                        )
                                    }
                                }
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp, vertical = 4.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = if (isCustom) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer
                                ) {
                                    Text(
                                        text = codeBadge,
                                        style = MonoCodeBadgeStyle,
                                        color = primaryAccent,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                FinishBadgeChip(
                                    label = finishLabel.uppercase(),
                                    accentColor = Color.White
                                )
                            }
                            Text(
                                text = title,
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // Multi-brand Mixing Bank Switcher (for Factory formulas)
            if (formula is ActiveFormula.Factory) {
                item(key = "bank_switcher") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "MIXING BANK SYSTEM",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = uiState.selectedBank.systemLine,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            MixingBank.entries.forEach { bank ->
                                val bankLocked = !ProAccessPolicy.isBankUnlocked(bank, isPro)
                                MixingBankChip(
                                    bank = bank,
                                    selected = bank == uiState.selectedBank,
                                    isLocked = bankLocked,
                                    onClick = {
                                        if (bankLocked) {
                                            onOpenProSheet(ProFeatureReason.MIXING_BANKS)
                                        } else {
                                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            onSelectBank(bank)
                                        }
                                    },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Info,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "OEM Tag Location: ${formula.manufacturer.codeLocationHint}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Batch Volume Slider + Unit Toggle + Presets
            item(key = "batch_volume_panel") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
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
                            Column(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("batch_volume_edit_trigger")
                                    .clickable { showExactBatchDialog = true }
                            ) {
                                Text(
                                    text = "BATCH BASE VOLUME (TAP TO EDIT)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = MixingCalculatorEngine.formatAmount(uiState.batchGrams, uiState.selectedUnit),
                                        style = MonoScaleTotalStyle,
                                        color = primaryAccent
                                    )
                                    Icon(
                                        imageVector = Icons.Outlined.Edit,
                                        contentDescription = "Enter exact batch volume",
                                        tint = primaryAccent.copy(alpha = 0.8f),
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            // Unit segmented buttons
                            Row(
                                modifier = Modifier
                                    .background(MaterialTheme.colorScheme.surfaceContainerLowest, RoundedCornerShape(8.dp))
                                    .padding(3.dp),
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                MixUnit.entries.forEach { unit ->
                                    val selected = unit == uiState.selectedUnit
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (selected) primaryAccent else Color.Transparent,
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .height(36.dp)
                                            .testTag("unit_${unit.symbol}")
                                            .clickable { onSelectUnit(unit) }
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.padding(horizontal = 12.dp)
                                        ) {
                                            Text(
                                                text = unit.displayLabel,
                                                style = MonoCodeBadgeStyle,
                                                color = if (selected) {
                                                    if (isCustom) MaterialTheme.colorScheme.onSecondary
                                                    else MaterialTheme.colorScheme.onPrimary
                                                } else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Continuous Batch Slider
                        val sliderMax = ProAccessPolicy.maxBatchGrams(isPro).toFloat()
                        Slider(
                            value = uiState.batchGrams.toFloat().coerceIn(BATCH_MIN_GRAMS.toFloat(), sliderMax),
                            onValueChange = { onBatchGramsChange(it.toDouble()) },
                            valueRange = BATCH_MIN_GRAMS.toFloat()..sliderMax,
                            colors = SliderDefaults.colors(
                                thumbColor = primaryAccent,
                                activeTrackColor = primaryAccent,
                                inactiveTrackColor = MaterialTheme.colorScheme.surfaceContainerHighest
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("batch_volume_slider")
                        )

                        // Preset Batch Chips
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(STANDARD_BATCH_PRESETS) { preset ->
                                val presetLocked = !ProAccessPolicy.isBatchAllowed(preset.grams, isPro)
                                val tol = if (preset.grams <= 100.0) 4.0 else 12.0
                                val isPresetActive = !presetLocked && abs(uiState.batchGrams - preset.grams) < tol
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isPresetActive) {
                                        if (isCustom) MaterialTheme.colorScheme.secondaryContainer
                                        else MaterialTheme.colorScheme.primaryContainer
                                    } else MaterialTheme.colorScheme.surfaceContainerLow,
                                    border = BorderStroke(
                                        1.dp,
                                        when {
                                            isPresetActive -> primaryAccent
                                            presetLocked -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)
                                            else -> MaterialTheme.colorScheme.outlineVariant
                                        }
                                    ),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .height(38.dp)
                                        .clickable {
                                            if (presetLocked) {
                                                onOpenProSheet(ProFeatureReason.LARGE_BATCH)
                                            } else {
                                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                                onBatchGramsChange(preset.grams)
                                            }
                                        }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        modifier = Modifier.padding(horizontal = 12.dp)
                                    ) {
                                        if (presetLocked) {
                                            Icon(
                                                imageVector = Icons.Rounded.Lock,
                                                contentDescription = "Pro batch size",
                                                tint = MaterialTheme.colorScheme.secondary,
                                                modifier = Modifier.size(12.dp)
                                            )
                                        }
                                        Text(
                                            text = preset.label,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = when {
                                                isPresetActive -> primaryAccent
                                                presetLocked -> MaterialTheme.colorScheme.onSurfaceVariant
                                                else -> MaterialTheme.colorScheme.onSurface
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Formula Proportion Bar + Interactive Toner Table
            item(key = "formula_table") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = mixStageTitle.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = primaryAccent
                            )
                            FormulaProportionBar(rows = summary.rows)
                        }

                        ResetTweaksHeader(
                            isModified = summary.isModified,
                            pouredCount = summary.rows.count { uiState.pouredComponentIds.contains(it.componentId) },
                            totalCount = summary.rows.size,
                            tweaksLocked = !isPro,
                            onUnlockTweaks = { onOpenProSheet(ProFeatureReason.TONER_TWEAKS) },
                            onReset = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onResetTweaks()
                            },
                            onClearPoured = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onClearPoured()
                            }
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        summary.rows.forEachIndexed { idx, row ->
                            TonerRowWithSlider(
                                row = row,
                                unit = uiState.selectedUnit,
                                isAccentSecondary = isCustom,
                                isPoured = uiState.pouredComponentIds.contains(row.componentId),
                                tweaksLocked = !isPro,
                                onLockedTweakAttempt = { onOpenProSheet(ProFeatureReason.TONER_TWEAKS) },
                                onTogglePoured = {
                                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onTogglePoured(row.componentId)
                                },
                                onTweakChange = { onTweakChange(row.componentId, it) }
                            )
                            if (idx < summary.rows.lastIndex) {
                                HorizontalDivider(
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                    modifier = Modifier.padding(horizontal = 12.dp)
                                )
                            }
                        }
                    }
                }
            }

            // RTS Reducer / Hardener / Gun Spec Card
            item(key = "rts_card") {
                RtsCalculatorCard(
                    summary = summary,
                    unit = uiState.selectedUnit,
                    reducerCode = reducerCode,
                    reducerRatioLabel = reducerRatioLabel,
                    clearcoatCode = clearcoatCode,
                    hardenerCode = hardenerCode,
                    clearcoatRatioLabel = clearcoatRatioLabel,
                    gunSetup = gunSetup,
                    boothNote = boothNote,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }

            // Layer Stack Timeline for Custom FX Recipes
            if (formula is ActiveFormula.Custom) {
                item(key = "layer_stack") {
                    LayerStackTimelineCard(
                        steps = formula.recipe.layerStack,
                        groundCoatNote = formula.recipe.groundCoatNote,
                        proTips = formula.recipe.proTips,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Pinned Precision Bottom Action Bar
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding(),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 840.dp)
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    IconButton(
                        onClick = onCopyFormula,
                        modifier = Modifier.testTag("copy_formula_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ContentCopy,
                            contentDescription = "Copy formula sheet",
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
                OutlinedButton(
                    onClick = onShareFormula,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("share_formula_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.share_formula))
                }
                Button(
                    onClick = onOpenSaveDialog,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = primaryAccent,
                        contentColor = if (isCustom) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("save_mix_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Save,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (summary.isModified) "Save Tweaked" else stringResource(R.string.save_mix),
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            }
        }
    }

    if (showExactBatchDialog) {
        ExactBatchVolumeDialog(
            currentGrams = uiState.batchGrams,
            unit = uiState.selectedUnit,
            isPro = isPro,
            onRequestPro = { onOpenProSheet(ProFeatureReason.LARGE_BATCH) },
            onDismiss = { showExactBatchDialog = false },
            onApplyGrams = { grams ->
                onBatchGramsChange(grams)
                showExactBatchDialog = false
            }
        )
    }
}
