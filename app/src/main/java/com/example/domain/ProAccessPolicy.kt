package com.example.domain

import com.example.data.model.BATCH_MAX_GRAMS
import com.example.data.model.CustomEffectRecipe
import com.example.data.model.MixingBank

enum class ProFeatureReason(
    val headline: String,
    val subtitle: String
) {
    GENERAL(
        headline = "Unlock the Full Booth.",
        subtitle = "One-time purchase. No subscriptions, no ads, and works 100% offline once unlocked."
    ),
    CUSTOM_FX(
        headline = "Unlock All 24 Custom FX Recipes",
        subtitle = "Get every House of Kolor kandy, Roth Metal Flake, ColorShift, and lowrider show stack."
    ),
    LARGE_BATCH(
        headline = "Scale Batches Up to a Gallon",
        subtitle = "Free tier covers touch-up panels up to 100g. Pro unlocks Pint, Quart, Half Gal, and 3,785g Gallon scaling."
    ),
    MIXING_BANKS(
        headline = "Convert Across All 4 Mixing Banks",
        subtitle = "Switch instantly between PPG DMD, Axalta Cromax WB, Glasurit A, and Sherwin-Williams U7000."
    ),
    TONER_TWEAKS(
        headline = "Fine-Tune Individual Toner Ratios",
        subtitle = "Adjust every pigment slider from 50% to 200% with live split-swatch previews and ±1% nudge controls."
    ),
    UNLIMITED_SAVES(
        headline = "Unlimited Offline Booth Vault",
        subtitle = "Free tier stores up to 3 saved mixes. Pro removes the limit so every customer job and tweak stays on file."
    )
}

object ProAccessPolicy {
    const val PRO_PRODUCT_ID = "coatlab_pro"
    const val DISPLAY_FALLBACK_PRICE = "$9.99"

    const val FREE_MAX_BATCH_GRAMS = 100.0
    const val FREE_MAX_SAVED_MIXES = 3

    /**
     * One signature recipe from each Custom FX category stays unlocked on the free tier
     * so painters can experience multi-stage layer stacks and flash timers before upgrading.
     */
    val FREE_CUSTOM_RECIPE_IDS: Set<String> = setOf(
        "hok_brandywine",
        "roth_baby_silver",
        "tg_nebula_pulse",
        "tech_marbleizer"
    )

    val FREE_MIXING_BANKS: Set<MixingBank> = setOf(
        MixingBank.PPG_DMD
    )

    fun isRecipeUnlocked(recipeId: String, isPro: Boolean): Boolean {
        return isPro || FREE_CUSTOM_RECIPE_IDS.contains(recipeId)
    }

    fun isRecipeUnlocked(recipe: CustomEffectRecipe, isPro: Boolean): Boolean {
        return isRecipeUnlocked(recipe.id, isPro)
    }

    fun isBankUnlocked(bank: MixingBank, isPro: Boolean): Boolean {
        return isPro || FREE_MIXING_BANKS.contains(bank)
    }

    fun isBatchAllowed(grams: Double, isPro: Boolean): Boolean {
        return isPro || grams <= FREE_MAX_BATCH_GRAMS + 0.01
    }

    fun maxBatchGrams(isPro: Boolean): Double {
        return if (isPro) BATCH_MAX_GRAMS else FREE_MAX_BATCH_GRAMS
    }

    fun canSaveNewMix(currentSavedCount: Int, isPro: Boolean): Boolean {
        return isPro || currentSavedCount < FREE_MAX_SAVED_MIXES
    }
}
