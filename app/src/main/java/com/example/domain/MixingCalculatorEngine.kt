package com.example.domain

import com.example.data.catalog.MixingBankMapper
import com.example.data.model.ComputedBatchSummary
import com.example.data.model.ComputedFormulaRow
import com.example.data.model.CustomEffectRecipe
import com.example.data.model.FactoryPaintColor
import com.example.data.model.MixUnit
import com.example.data.model.MixingBank
import com.example.data.model.TonerComponent
import kotlin.math.abs
import kotlin.math.roundToInt

object MixingCalculatorEngine {

    fun compute(
        components: List<TonerComponent>,
        bank: MixingBank,
        batchGrams: Double,
        tweakMultipliers: Map<String, Double>,
        reducerPartsPerBase: Double,
        hardenerPartsPerBase: Double,
        baseFaceHex: Long,
        baseFlopHex: Long,
        baseHighlightHex: Long,
        useBankCodes: Boolean
    ): ComputedBatchSummary {
        val safeBatch = batchGrams.coerceIn(25.0, 5000.0)
        val totalBaseParts = components.sumOf { it.baseParts }.coerceAtLeast(0.001)

        val effectivePartsList = components.map { comp ->
            val mult = (tweakMultipliers[comp.id] ?: 1.0).coerceIn(0.5, 2.0)
            comp.baseParts * mult
        }
        val totalEffectiveParts = effectivePartsList.sum().coerceAtLeast(0.001)

        var runningTotal = 0.0
        val rows = components.mapIndexed { idx, comp ->
            val mult = (tweakMultipliers[comp.id] ?: 1.0).coerceIn(0.5, 2.0)
            val effectiveParts = effectivePartsList[idx]
            val basePercent = (comp.baseParts / totalBaseParts) * 100.0
            val effectivePercent = (effectiveParts / totalEffectiveParts) * 100.0
            val weightGrams = safeBatch * (effectiveParts / totalEffectiveParts)
            runningTotal += weightGrams

            val resolvedCode = if (useBankCodes && comp.customCodeOverride == null) {
                MixingBankMapper.codeFor(bank, comp.pigment)
            } else {
                comp.customCodeOverride ?: MixingBankMapper.codeFor(bank, comp.pigment)
            }

            ComputedFormulaRow(
                componentId = comp.id,
                code = resolvedCode,
                name = comp.customNameOverride ?: comp.pigment.displayName,
                swatchHex = comp.customHexOverride ?: comp.pigment.swatchHex,
                opacity = comp.customOpacityOverride ?: comp.pigment.opacity,
                basePercent = basePercent,
                effectivePercent = effectivePercent,
                tweakMultiplier = mult,
                weightGrams = weightGrams,
                cumulativeGrams = runningTotal
            )
        }

        val reducerGrams = safeBatch * reducerPartsPerBase
        val hardenerGrams = safeBatch * hardenerPartsPerBase
        val rtsTotal = safeBatch + reducerGrams + hardenerGrams
        val isModified = components.any { abs((tweakMultipliers[it.id] ?: 1.0) - 1.0) > 0.005 }

        // Blend subtle live tint shift when toners are pushed away from 1.0x baseline
        val shiftedFace = applyTonerShift(baseFaceHex, components, tweakMultipliers)
        val shiftedFlop = applyTonerShift(baseFlopHex, components, tweakMultipliers)
        val shiftedHighlight = applyTonerShift(baseHighlightHex, components, tweakMultipliers)

        return ComputedBatchSummary(
            rows = rows,
            baseTotalGrams = safeBatch,
            reducerGrams = reducerGrams,
            hardenerGrams = hardenerGrams,
            readyToSprayTotalGrams = rtsTotal,
            isModified = isModified,
            previewFaceHex = shiftedFace,
            previewFlopHex = shiftedFlop,
            previewHighlightHex = shiftedHighlight
        )
    }

    private fun applyTonerShift(
        baseHex: Long,
        components: List<TonerComponent>,
        tweaks: Map<String, Double>
    ): Long {
        var baseR = ((baseHex shr 16) and 0xFF).toDouble()
        var baseG = ((baseHex shr 8) and 0xFF).toDouble()
        var baseB = (baseHex and 0xFF).toDouble()

        components.forEach { comp ->
            val mult = (tweaks[comp.id] ?: 1.0).coerceIn(0.5, 2.0)
            val delta = mult - 1.0
            if (abs(delta) > 0.01) {
                val pHex = comp.customHexOverride ?: comp.pigment.swatchHex
                val pR = ((pHex shr 16) and 0xFF).toDouble()
                val pG = ((pHex shr 8) and 0xFF).toDouble()
                val pB = (pHex and 0xFF).toDouble()
                // Subtle, realistic shift proportional to component weight share and slider delta
                val weightFactor = (comp.baseParts / 100.0).coerceIn(0.04, 0.35)
                val strength = (delta * weightFactor * 0.65).coerceIn(-0.35, 0.35)
                baseR += (pR - baseR) * strength
                baseG += (pG - baseG) * strength
                baseB += (pB - baseB) * strength
            }
        }

        val r = baseR.roundToInt().coerceIn(0, 255)
        val g = baseG.roundToInt().coerceIn(0, 255)
        val b = baseB.roundToInt().coerceIn(0, 255)
        return (0xFFL shl 24) or (r.toLong() shl 16) or (g.toLong() shl 8) or b.toLong()
    }

    fun formatAmount(grams: Double, unit: MixUnit): String {
        val converted = grams / unit.gramsPerUnit
        return when (unit) {
            MixUnit.GRAMS -> String.format("%.1f %s", converted, unit.symbol)
            MixUnit.OUNCES -> String.format("%.2f %s", converted, unit.symbol)
            MixUnit.MILLILITERS -> String.format("%.0f %s", converted, unit.symbol)
        }
    }

    fun formatNumberOnly(grams: Double, unit: MixUnit): String {
        val converted = grams / unit.gramsPerUnit
        return when (unit) {
            MixUnit.GRAMS -> String.format("%.1f", converted)
            MixUnit.OUNCES -> String.format("%.2f", converted)
            MixUnit.MILLILITERS -> String.format("%.0f", converted)
        }
    }

    fun serializeTweaks(tweaks: Map<String, Double>): String {
        return tweaks.entries
            .filter { abs(it.value - 1.0) > 0.005 }
            .joinToString(";") { "${it.key}=${String.format("%.2f", it.value)}" }
    }

    fun deserializeTweaks(raw: String): Map<String, Double> {
        if (raw.isBlank()) return emptyMap()
        return raw.split(";")
            .mapNotNull { entry ->
                val parts = entry.split("=")
                if (parts.size == 2) {
                    val value = parts[1].toDoubleOrNull()
                    if (value != null) parts[0] to value.coerceIn(0.5, 2.0) else null
                } else null
            }
            .toMap()
    }

    fun buildFactoryShareText(
        manufacturerName: String,
        color: FactoryPaintColor,
        bank: MixingBank,
        unit: MixUnit,
        summary: ComputedBatchSummary
    ): String = buildString {
        appendLine("COATLAB FORMULA SHEET — FACTORY OEM")
        appendLine("════════════════════════════════════")
        appendLine("$manufacturerName · ${color.name}")
        appendLine("OEM Code: ${color.oemCode}  |  Years: ${color.years}")
        appendLine("Finish: ${color.finishType.label}  |  Bank: ${bank.fullName}")
        appendLine("Batch Base: ${formatAmount(summary.baseTotalGrams, unit)}  |  RTS Yield: ${formatAmount(summary.readyToSprayTotalGrams, unit)}")
        if (summary.isModified) appendLine("Status: CUSTOM TWEAKED FORMULA")
        appendLine()
        appendLine("COMPONENT POUR ORDER (CUMULATIVE SCALE)")
        summary.rows.forEach { row ->
            val tweakNote = if (abs(row.tweakMultiplier - 1.0) > 0.005) {
                " (${String.format("%.0f", (row.tweakMultiplier - 1.0) * 100)}%)"
            } else ""
            appendLine(
                "${row.code.padEnd(9)} ${row.name.take(22).padEnd(23)} " +
                    "${formatAmount(row.weightGrams, unit).padStart(8)}  |  Total: ${formatAmount(row.cumulativeGrams, unit)}$tweakNote"
            )
        }
        appendLine()
        appendLine("REDUCTION & SPRAY SPECS")
        appendLine("Reducer (${bank.reducerCode}): ${formatAmount(summary.reducerGrams, unit)}  [${color.reducerRatioLabel}]")
        appendLine("Clearcoat: ${bank.clearcoatCode} / ${bank.hardenerCode}  [${color.clearcoatRatioLabel}]")
        appendLine("Gun Setup: ${bank.gunSetup}")
        appendLine()
        appendLine("Note: Verify match with a spray-out card before spraying.")
    }

    fun buildCustomShareText(
        recipe: CustomEffectRecipe,
        unit: MixUnit,
        summary: ComputedBatchSummary
    ): String = buildString {
        appendLine("COATLAB FORMULA SHEET — CUSTOM FX")
        appendLine("════════════════════════════════════")
        appendLine("${recipe.brand} · ${recipe.name}")
        appendLine("Code: ${recipe.productCode}  |  ${recipe.difficulty}")
        appendLine("Mix Stage: ${recipe.mixStageTitle}")
        appendLine("Batch Base: ${formatAmount(summary.baseTotalGrams, unit)}  |  RTS Yield: ${formatAmount(summary.readyToSprayTotalGrams, unit)}")
        appendLine()
        appendLine("COMPONENT POUR ORDER (CUMULATIVE SCALE)")
        summary.rows.forEach { row ->
            appendLine(
                "${row.code.padEnd(10)} ${row.name.take(22).padEnd(23)} " +
                    "${formatAmount(row.weightGrams, unit).padStart(8)}  |  Total: ${formatAmount(row.cumulativeGrams, unit)}"
            )
        }
        appendLine()
        appendLine("LAYER STACK")
        recipe.layerStack.forEach { step ->
            appendLine("${step.stepNumber}. ${step.stageTitle}: ${step.productCode} (${step.mixRatio}) · ${step.coats} · Flash ${step.flashWindow}")
        }
        appendLine()
        appendLine("Tip: ${recipe.proTips}")
    }
}
