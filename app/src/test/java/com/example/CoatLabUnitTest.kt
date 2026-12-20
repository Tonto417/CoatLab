package com.example

import com.example.data.catalog.CustomEffectsCatalog
import com.example.data.catalog.FactoryPaintCatalog
import com.example.data.catalog.MixingBankMapper
import com.example.data.model.BATCH_MAX_GRAMS
import com.example.data.model.BATCH_MIN_GRAMS
import com.example.data.model.CanonicalPigment
import com.example.data.model.CustomCategory
import com.example.data.model.MixUnit
import com.example.data.model.MixingBank
import com.example.domain.MixingCalculatorEngine
import com.example.domain.ProAccessPolicy
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CoatLabUnitTest {

    @Test
    fun catalogsHaveUniqueIdsAndValidComponents() {
        val mfgIds = FactoryPaintCatalog.manufacturers.map { it.id }
        assertEquals("Duplicate manufacturer IDs found", mfgIds.size, mfgIds.toSet().size)
        assertTrue(mfgIds.size >= 24)

        val colorIds = FactoryPaintCatalog.colors.map { it.id }
        assertEquals("Duplicate factory color IDs found", colorIds.size, colorIds.toSet().size)
        assertTrue(colorIds.size >= 132)

        val recipeIds = CustomEffectsCatalog.recipes.map { it.id }
        assertEquals("Duplicate custom FX recipe IDs found", recipeIds.size, recipeIds.toSet().size)
        assertTrue(recipeIds.size >= 24)

        val mfgSet = mfgIds.toSet()
        val allTonerIds = mutableListOf<String>()

        FactoryPaintCatalog.colors.forEach { color ->
            assertTrue("Unknown manufacturerId: ${color.manufacturerId}", mfgSet.contains(color.manufacturerId))
            assertTrue("Color ${color.id} has no components", color.components.isNotEmpty())
            color.components.forEach { comp ->
                assertTrue("Non-positive baseParts in ${comp.id}", comp.baseParts > 0.0)
                allTonerIds.add(comp.id)
            }
        }

        CustomEffectsCatalog.recipes.forEach { recipe ->
            assertTrue("Recipe ${recipe.id} has no components", recipe.components.isNotEmpty())
            assertTrue("Recipe ${recipe.id} has no layer stack", recipe.layerStack.isNotEmpty())
            recipe.components.forEach { comp ->
                assertTrue("Non-positive baseParts in ${comp.id}", comp.baseParts > 0.0)
                allTonerIds.add(comp.id)
            }
        }

        assertEquals(
            "Duplicate toner component IDs found across catalogs",
            allTonerIds.size,
            allTonerIds.toSet().size
        )
    }

    @Test
    fun mixingBanksHaveDistinctCodesAndAxaltaBinderDiffersFromReducer() {
        MixingBank.entries.forEach { bank ->
            val codes = CanonicalPigment.entries.map { MixingBankMapper.codeFor(bank, it) }
            assertEquals("Duplicate pigment code in bank ${bank.name}", codes.size, codes.toSet().size)
            val binderCode = MixingBankMapper.codeFor(bank, CanonicalPigment.MIXING_BINDER)
            assertNotEquals(
                "Binder code must differ from reducer code in ${bank.name}",
                bank.reducerCode,
                binderCode
            )
        }
        assertEquals("WB1010", MixingBankMapper.codeFor(MixingBank.AXALTA_CRX, CanonicalPigment.MIXING_BINDER))
    }

    @Test
    fun calculatorScalesProportionallyAndTracksCumulativeTotals() {
        val color = FactoryPaintCatalog.colors.first()
        val batchGrams = 473.0
        val summary = MixingCalculatorEngine.compute(
            components = color.components,
            bank = MixingBank.PPG_DMD,
            batchGrams = batchGrams,
            tweakMultipliers = emptyMap(),
            reducerPartsPerBase = color.reducerPartsPerBase,
            hardenerPartsPerBase = 0.0,
            baseFaceHex = color.faceHex,
            baseFlopHex = color.flopHex,
            baseHighlightHex = color.highlightHex,
            useBankCodes = true
        )

        assertFalse(summary.isModified)
        assertEquals(batchGrams, summary.rows.sumOf { it.weightGrams }, 0.01)
        assertEquals(batchGrams, summary.rows.last().cumulativeGrams, 0.01)
        assertEquals(100.0, summary.rows.sumOf { it.effectivePercent }, 0.01)
        assertEquals(batchGrams * (1.0 + color.reducerPartsPerBase), summary.readyToSprayTotalGrams, 0.01)
    }

    @Test
    fun calculatorClampsToUnifiedTouchUpToGallonRange() {
        val color = FactoryPaintCatalog.colors.first()
        val tiny = MixingCalculatorEngine.compute(
            color.components, MixingBank.PPG_DMD, 5.0, emptyMap(),
            color.reducerPartsPerBase, 0.0, color.faceHex, color.flopHex, color.highlightHex, true
        )
        assertEquals(BATCH_MIN_GRAMS, tiny.baseTotalGrams, 0.001)

        val huge = MixingCalculatorEngine.compute(
            color.components, MixingBank.PPG_DMD, 9999.0, emptyMap(),
            color.reducerPartsPerBase, 0.0, color.faceHex, color.flopHex, color.highlightHex, true
        )
        assertEquals(BATCH_MAX_GRAMS, huge.baseTotalGrams, 0.001)
    }

    @Test
    fun tweakSerializationIsLocaleSafeAndRoundTrips() {
        val originalLocale = Locale.getDefault()
        try {
            Locale.setDefault(Locale.GERMANY)
            val firstId = FactoryPaintCatalog.colors.first().components.first().id
            val raw = MixingCalculatorEngine.serializeTweaks(mapOf(firstId to 1.25))
            assertTrue("Serialized tweak must use dot decimal: $raw", raw.contains("1.25"))
            val parsed = MixingCalculatorEngine.deserializeTweaks(raw)
            assertEquals(1.25, parsed[firstId] ?: 0.0, 0.001)
            // Also safely parse legacy comma decimals
            val legacyParsed = MixingCalculatorEngine.deserializeTweaks("$firstId=1,35")
            assertEquals(1.35, legacyParsed[firstId] ?: 0.0, 0.001)
        } finally {
            Locale.setDefault(originalLocale)
        }
    }

    @Test
    fun customShareTextIncludesTweaksAndReductionDetails() {
        val recipe = CustomEffectsCatalog.recipes.first()
        val compId = recipe.components.first().id
        val summary = MixingCalculatorEngine.compute(
            components = recipe.components,
            bank = MixingBank.PPG_DMD,
            batchGrams = 100.0,
            tweakMultipliers = mapOf(compId to 1.2),
            reducerPartsPerBase = recipe.reducerPartsPerBase,
            hardenerPartsPerBase = recipe.hardenerPartsPerBase,
            baseFaceHex = recipe.faceHex,
            baseFlopHex = recipe.flopHex,
            baseHighlightHex = recipe.highlightHex,
            useBankCodes = false
        )
        val sheet = MixingCalculatorEngine.buildCustomShareText(recipe, MixUnit.GRAMS, summary)
        assertTrue(summary.isModified)
        assertTrue(sheet.contains("CUSTOM TWEAKED FORMULA"))
        assertTrue(sheet.contains("(+20%)"))
        assertTrue(sheet.contains("REDUCTION & ACTIVATOR SPECS"))
        assertTrue(sheet.contains("spray-out"))
    }

    @Test
    fun flashWindowParserHandlesValidAndNonTimedLabels() {
        assertEquals(300, MixingCalculatorEngine.parseFlashSeconds("5–10 min"))
        assertEquals(600, MixingCalculatorEngine.parseFlashSeconds("10 min"))
        assertEquals(90, MixingCalculatorEngine.parseFlashSeconds("90 sec"))
        assertNull(MixingCalculatorEngine.parseFlashSeconds("Overnight cure"))
        assertNull(MixingCalculatorEngine.parseFlashSeconds("Final coat"))
        assertEquals("05:00", MixingCalculatorEngine.formatCountdown(300))
    }

    @Test
    fun customSystemCodesMatchBrandFamily() {
        val hok = MixingCalculatorEngine.customSystemCodes("House of Kolor", CustomCategory.HOK_KANDY)
        assertEquals("RU311", hok.reducerCode)
        val roth = MixingCalculatorEngine.customSystemCodes("Roth Metal Flake", CustomCategory.METAL_FLAKE)
        assertTrue(roth.clearcoatCode.contains("Flow Clear"))
    }

    @Test
    fun proAccessPolicyGatesFreeTierAndUnlocksPro() {
        val freeRecipes = CustomEffectsCatalog.recipes.filter {
            ProAccessPolicy.isRecipeUnlocked(it, isPro = false)
        }
        assertEquals(ProAccessPolicy.FREE_CUSTOM_RECIPE_IDS.size, freeRecipes.size)
        val categoriesCovered = freeRecipes.map { it.category }.toSet()
        assertTrue(categoriesCovered.contains(CustomCategory.HOK_KANDY))
        assertTrue(categoriesCovered.contains(CustomCategory.METAL_FLAKE))
        assertTrue(categoriesCovered.contains(CustomCategory.COLOR_SHIFT))
        assertTrue(categoriesCovered.contains(CustomCategory.TECHNIQUE))

        assertTrue(ProAccessPolicy.isBankUnlocked(MixingBank.PPG_DMD, isPro = false))
        assertFalse(ProAccessPolicy.isBankUnlocked(MixingBank.AXALTA_CRX, isPro = false))
        assertTrue(ProAccessPolicy.isBankUnlocked(MixingBank.AXALTA_CRX, isPro = true))

        assertTrue(ProAccessPolicy.isBatchAllowed(100.0, isPro = false))
        assertFalse(ProAccessPolicy.isBatchAllowed(473.0, isPro = false))
        assertTrue(ProAccessPolicy.isBatchAllowed(BATCH_MAX_GRAMS, isPro = true))

        assertTrue(ProAccessPolicy.canSaveNewMix(2, isPro = false))
        assertFalse(ProAccessPolicy.canSaveNewMix(3, isPro = false))
        assertTrue(ProAccessPolicy.canSaveNewMix(99, isPro = true))
    }
}
