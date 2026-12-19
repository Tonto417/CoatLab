package com.example.data.catalog

import com.example.data.model.CanonicalPigment as P
import com.example.data.model.CustomCategory
import com.example.data.model.CustomEffectRecipe
import com.example.data.model.FinishType
import com.example.data.model.LayerStackStep
import com.example.data.model.TonerComponent
import com.example.data.model.TonerOpacity

private fun ct(
    id: String,
    code: String,
    name: String,
    parts: Double,
    hex: Long,
    opacity: TonerOpacity,
    fallbackPigment: P = P.MIXING_BINDER
) = TonerComponent(
    id = id,
    pigment = fallbackPigment,
    baseParts = parts,
    customCodeOverride = code,
    customNameOverride = name,
    customHexOverride = hex,
    customOpacityOverride = opacity
)

object CustomEffectsCatalog {
    val recipes: List<CustomEffectRecipe> = listOf(
        // ===== HOUSE OF KOLOR KANDIES (Official UK/KK/KBC Series) =====
        CustomEffectRecipe(
            id = "hok_brandywine",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK01 / KK01",
            name = "Brandywine Kandy",
            subtitle = "Deep wine-burgundy translucent urethane over Orion SilverMax",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFF7D0A24, flopHex = 0xFF2B020B, highlightHex = 0xFFC7264B,
            groundCoatNote = "S2-BC02 Orion SilverMax (bright metallic) or S2-BC01 Solar Gold for warmer wine.",
            mixStageTitle = "KK01 Kandy Intercoat / Mid-Coat Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : RU311 Reducer",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Sealer", "KD3001 / KD3000", "4:1:1 w/ KU152", "2 medium coats", "15–20 min", "1.4 mm · 26 PSI", "Use light grey or black sealer for uniform panel value."),
                LayerStackStep(2, "Metallic Foundation", "S2-BC02 Orion SilverMax", "2:1 w/ RU311", "2–3 medium coats", "15–30 min", "1.3 mm · 28 PSI", "Orient aluminum flake evenly; zero dry stripes."),
                LayerStackStep(3, "Intercoat Lock (Optional)", "S2-SG100 Intercoat", "2:1 w/ RU311", "2 wet coats", "15 min", "1.3 mm · 26 PSI", "Locks down silver before tape work or artwork."),
                LayerStackStep(4, "Kandy Stage", "UK01 (or SG100 + KK01)", "10:1 Base:KK01 · 50% red.", "4–6 even coats", "10–15 min", "1.3 mm · 26 PSI", "Cross-coat/75% overlap; build depth slowly—stop before dark."),
                LayerStackStep(5, "Show Topcoat Clear", "USC01 Urethane Klear", "2:1:1 w/ KU152 & RU311", "3–4 flow coats", "15 min", "1.3 mm · 29 PSI", "Wet-sand 1500→3000 after 48 hr cure for glass depth.")
            ),
            components = listOf(
                ct("bw_sg", "S2-SG100", "Intercoat Clear Base", 58.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("bw_kk", "KK01", "Brandywine Koncentrate", 9.0, 0xFF8A0B2B, TonerOpacity.TRANSPARENT),
                ct("bw_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("bw_fx", "PB103", "Micro Wine Pearl (opt.)", 3.0, 0xFFC7264B, TonerOpacity.PEARL)
            ),
            proTips = "Always paint full panel or complete car in one continuous session. Match coat count verbatim—even one extra pass shifts Brandywine dramatically darker."
        ),
        CustomEffectRecipe(
            id = "hok_wild_cherry",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK03 / KK03",
            name = "Wild Cherry Kandy",
            subtitle = "Deep ruby-cherry candy gloss bridging Apple Red & Brandywine",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFF960E22, flopHex = 0xFF3B030B, highlightHex = 0xFFE02B46,
            groundCoatNote = "S2-BC02 Orion SilverMax for bright ruby cherry, or S2-BC04 Galaxy Grey for dark wine.",
            mixStageTitle = "KK03 Wild Cherry Intercoat Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 w/ RU311",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Metallic Ground", "S2-BC02 Orion SilverMax", "2:1 w/ RU311", "3 medium coats", "20 min", "1.3 mm · 28 PSI", "Uniform silver orientation prevents dark clouding."),
                LayerStackStep(2, "Wild Cherry Stage", "UK03 / KK03 + SG100", "10:1 Base:KK03 · 50% red.", "4–5 even coats", "12 min", "1.3 mm · 26 PSI", "Maintain 75% fan overlap across long side panels."),
                LayerStackStep(3, "Show Clear", "USC01 Urethane Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Seals ruby depth with maximum UV protection.")
            ),
            components = listOf(
                ct("wc_sg", "S2-SG100", "Intercoat Clear Base", 57.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("wc_kk", "KK03", "Wild Cherry Koncentrate", 10.0, 0xFFA30D24, TonerOpacity.TRANSPARENT),
                ct("wc_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("wc_pr", "PBC31", "Ruby Dry Pearl Dust", 3.0, 0xFFEF4444, TonerOpacity.PEARL)
            ),
            proTips = "Wild Cherry sits directly between bright Apple Red (UK11) and moody Brandywine (UK01)—spray a 4-coat test panel over Galaxy Grey for modern dark cherry."
        ),
        CustomEffectRecipe(
            id = "hok_apple_red",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK11 / KK11",
            name = "Apple Red Kandy",
            subtitle = "Classic bright candy-apple depth over Solar Gold or Orion Silver",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFFBA0C18, flopHex = 0xFF520208, highlightHex = 0xFFFF3846,
            groundCoatNote = "S2-BC02 Orion SilverMax for cherry red, or S2-BC01 Solar Gold for glowing ember red.",
            mixStageTitle = "KK11 Apple Red Koncentrate Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 (or max 1:1 intercoat)",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Ground Coat", "S2-BC02 Orion SilverMax", "2:1 w/ RU311", "3 medium coats", "20 min", "1.3 mm · 28 PSI", "Inspect under bright sun-gun for uniform sparkle."),
                LayerStackStep(2, "Kandy Mid-Coat", "UK11 / KK11 + SG100", "2:1:1 (SG100:RU:KK)", "3–5 even coats", "10–15 min", "1.3 mm · 26 PSI", "Keep gun dead perpendicular; do not arc at edges."),
                LayerStackStep(3, "UV Clearcoat", "USC01 Urethane Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Extra UV film build prevents candy dye fade.")
            ),
            components = listOf(
                ct("ar_sg", "S2-SG100", "Intercoat Clear Base", 56.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("ar_kk", "KK11", "Apple Red Koncentrate", 11.0, 0xFFD91424, TonerOpacity.TRANSPARENT),
                ct("ar_ru", "RU311", "Medium Temp Reducer", 31.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("ar_kk8", "KK08", "Tangerine Shift Drop", 2.0, 0xFFFF6600, TonerOpacity.TRANSPARENT)
            ),
            proTips = "Add 1–2% KK08 Tangerine to warm up Apple Red over silver so it never pulls blue-burgundy at steep angles."
        ),
        CustomEffectRecipe(
            id = "hok_tangerine",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK08 / KK08",
            name = "Tangerine Kandy",
            subtitle = "Electric liquid copper-orange show finish",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFFEB5E00, flopHex = 0xFF7D2500, highlightHex = 0xFFFF9E3D,
            groundCoatNote = "S2-BC01 Solar Gold or S2-BC02 Orion SilverMax.",
            mixStageTitle = "KK08 Tangerine Intercoat Formula",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 w/ RU310–313",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Metallic Base", "S2-BC01 Solar Gold", "2:1 w/ RU311", "2–3 medium coats", "20 min", "1.3 mm · 28 PSI", "Gold foundation eliminates pale yellow-edge halos."),
                LayerStackStep(2, "Tangerine Kandy", "UK08 or KK08 Blend", "10:1 Base:KK08 · 50% red.", "4 even coats", "10–15 min", "1.3 mm · 26 PSI", "Count passes per panel; keep fan width locked."),
                LayerStackStep(3, "Clear Topcoat", "USC01 Show Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Add flow-coat after 24 hr scuff for mirror orange.")
            ),
            components = listOf(
                ct("tg_sg", "S2-SG100", "Intercoat Clear Base", 55.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("tg_kk", "KK08", "Tangerine Koncentrate", 12.0, 0xFFFF6600, TonerOpacity.TRANSPARENT),
                ct("tg_ru", "RU312", "Slow Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("tg_gp", "PB105", "Solar Gold Dry Pearl", 3.0, 0xFFFBBF24, TonerOpacity.PEARL)
            ),
            proTips = "Slow reducer (RU312) keeps wet edges open during wide panels like hoods and roofs."
        ),
        CustomEffectRecipe(
            id = "hok_pagan_gold",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK12 / KK12",
            name = "Pagan Gold Kandy",
            subtitle = "Legendary warm antique greenish-gold lowrider kandy",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFFB88A00, flopHex = 0xFF594000, highlightHex = 0xFFFFD633,
            groundCoatNote = "S2-BC01 Solar Gold (deep rich gold) or S2-BC02 Orion SilverMax (bright green-gold flop).",
            mixStageTitle = "KK12 Pagan Gold Intercoat Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 w/ RU311",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Gold/Silver Base", "S2-BC01 Solar Gold", "2:1 w/ RU311", "3 medium coats", "20 min", "1.3 mm · 28 PSI", "Solar Gold foundation eliminates blotchy greenish edges."),
                LayerStackStep(2, "Pagan Gold Stage", "UK12 / KK12 + SG100", "10:1 Base:KK12 · 50% red.", "4 even coats", "12 min", "1.3 mm · 26 PSI", "Build color gently; over-applying pulls amber-brown."),
                LayerStackStep(3, "Show Clear", "USC01 Urethane Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Ideal base over flake for 60s Impala roof art.")
            ),
            components = listOf(
                ct("pg_sg", "S2-SG100", "Intercoat Clear Base", 56.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("pg_kk", "KK12", "Pagan Gold Koncentrate", 11.0, 0xFFD9A600, TonerOpacity.TRANSPARENT),
                ct("pg_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("pg_gp", "PB105", "Fine Gold Spark Pearl", 3.0, 0xFFFDE047, TonerOpacity.PEARL)
            ),
            proTips = "Pair with Roth .015 Gold Flake underneath for the quintessential Southern California lowrider roof."
        ),
        CustomEffectRecipe(
            id = "hok_organic_green",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK09 / KK09",
            name = "Organic Green Kandy",
            subtitle = "Lush emerald-jade kandy radiating deep jewel tones",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFF0A8A3E, flopHex = 0xFF033818, highlightHex = 0xFF42D67B,
            groundCoatNote = "S2-BC02 Orion SilverMax (bright emerald) or S2-BC01 Solar Gold (classic lime-jade).",
            mixStageTitle = "KK09 Organic Green Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 w/ RU311",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Metallic Ground", "S2-BC02 Orion SilverMax", "2:1 w/ RU311", "3 coats", "20 min", "1.3 mm · 28 PSI", "Fine bright sparkle creates glowing emerald highlight."),
                LayerStackStep(2, "Organic Green Stage", "UK09 / KK09 + SG100", "10:1 Base:KK09 · 50% red.", "4–5 even coats", "12 min", "1.3 mm · 26 PSI", "Maintain consistent gun distance to prevent banding."),
                LayerStackStep(3, "Show Clear", "USC01 Urethane Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Seals vibrant translucent organic dye.")
            ),
            components = listOf(
                ct("og_sg", "S2-SG100", "Intercoat Clear Base", 57.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("og_kk", "KK09", "Organic Green Koncentrate", 10.0, 0xFF05963F, TonerOpacity.TRANSPARENT),
                ct("og_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("og_lg", "KK02", "Lime Gold Warm Drop", 3.0, 0xFFA3B800, TonerOpacity.TRANSPARENT)
            ),
            proTips = "Add KK02 Lime Gold drops to push Organic Green toward bright 70s Kandy Lime Gold!"
        ),
        CustomEffectRecipe(
            id = "hok_oriental_blue",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK04 / KK04",
            name = "Oriental Blue Kandy",
            subtitle = "Iconic cobalt sapphire kandy for lowriders & street rods",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFF0055B8, flopHex = 0xFF001C4D, highlightHex = 0xFF3DA2FF,
            groundCoatNote = "S2-BC02 Orion SilverMax for bright sapphire, or S2-BC04 Galaxy Grey for moody midnight.",
            mixStageTitle = "KK04 Oriental Blue Intercoat Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 w/ RU311",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Metallic Base", "S2-BC02 Orion SilverMax", "2:1 w/ RU311", "3 medium coats", "20 min", "1.3 mm · 28 PSI", "Drop coat lightly to level coarse silver sparkle."),
                LayerStackStep(2, "Oriental Blue Stage", "UK04 / KK04 + SG100", "10:1 Base:KK04 · 50% red.", "4–5 even coats", "12 min", "1.3 mm · 26 PSI", "Overlaps must stay exact 75% to avoid dark stripes."),
                LayerStackStep(3, "Clear Topcoat", "USC01 Show Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Lock down immediately within recoat window.")
            ),
            components = listOf(
                ct("ob_sg", "S2-SG100", "Intercoat Clear Base", 57.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("ob_kk", "KK04", "Oriental Blue Koncentrate", 10.0, 0xFF0066CC, TonerOpacity.TRANSPARENT),
                ct("ob_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("ob_bp", "PB108", "Cyan Micro Pearl", 3.0, 0xFF38BDF8, TonerOpacity.PEARL)
            ),
            proTips = "Pair with KK05 Cobalt Blue drops if you want deeper indigo shadow transitions along curves."
        ),
        CustomEffectRecipe(
            id = "hok_cobalt_blue",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK05 / KK05",
            name = "Cobalt Blue Kandy",
            subtitle = "Rich deep indigo-violet tinted candy blue over bright silver",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFF1A2EA8, flopHex = 0xFF080E42, highlightHex = 0xFF5270FF,
            groundCoatNote = "S2-BC02 Orion SilverMax for bright royal cobalt, or Galaxy Grey for dark midnight.",
            mixStageTitle = "KK05 Cobalt Blue Intercoat Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 w/ RU311",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Metallic Base", "S2-BC02 Orion SilverMax", "2:1 w/ RU311", "3 coats", "20 min", "1.3 mm · 28 PSI", "Avoid heavy mottling—shows immediately through Cobalt."),
                LayerStackStep(2, "Cobalt Kandy", "UK05 / KK05 + SG100", "10:1 Base:KK05 · 50% red.", "4 even coats", "12 min", "1.3 mm · 26 PSI", "Overlapping edges turn deep indigo-black fast."),
                LayerStackStep(3, "Show Clear", "USC01 Urethane Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Deep mirror polish brings out violet edge shift.")
            ),
            components = listOf(
                ct("cb_sg", "S2-SG100", "Intercoat Clear Base", 58.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("cb_kk", "KK05", "Cobalt Blue Koncentrate", 9.0, 0xFF1E3A8A, TonerOpacity.TRANSPARENT),
                ct("cb_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("cb_bp", "PBC42", "Blue Violet Pearl", 3.0, 0xFF6366F1, TonerOpacity.PEARL)
            ),
            proTips = "Noticeably warmer/more violet than UK04 Oriental Blue—an absolute stunner on classic Chevy trucks."
        ),
        CustomEffectRecipe(
            id = "hok_root_beer",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK07 / KK07",
            name = "Root Beer Kandy",
            subtitle = "Smoked amber-mahogany brown kandy glowing gold in sunlight",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFF5C280E, flopHex = 0xFF1F0B02, highlightHex = 0xFFB86328,
            groundCoatNote = "S2-BC01 Solar Gold for glowing root-beer amber, or S2-BC05 Pagan Copper.",
            mixStageTitle = "KK07 Root Beer Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 w/ RU311",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Gold/Copper Base", "S2-BC01 Solar Gold", "2:1 w/ RU311", "3 medium coats", "20 min", "1.3 mm · 28 PSI", "Gold base makes brown glow warm mahogany under sun."),
                LayerStackStep(2, "Root Beer Stage", "UK07 / KK07 + SG100", "10:1 Base:KK07 · 50% red.", "4–5 coats", "12 min", "1.3 mm · 26 PSI", "Darkens rapidly after coat #4—inspect in sunlight."),
                LayerStackStep(3, "Show Clear", "USC01 Urethane Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Liquid espresso depth on curved fenders.")
            ),
            components = listOf(
                ct("rb_sg", "S2-SG100", "Intercoat Clear Base", 58.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("rb_kk", "KK07", "Root Beer Koncentrate", 9.0, 0xFF6E300F, TonerOpacity.TRANSPARENT),
                ct("rb_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("rb_gp", "PB105", "Amber Gold Pearl", 3.0, 0xFFD97706, TonerOpacity.PEARL)
            ),
            proTips = "Massive favorite on custom baggers, café racers, and classic air-cooled Porsches."
        ),
        CustomEffectRecipe(
            id = "hok_purple_kk10",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK10 / KK10",
            name = "Passion Purple Kandy",
            subtitle = "Deep royal grape kandy popping bright violet over silver flake",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFF5D129E, flopHex = 0xFF21043B, highlightHex = 0xFFB04CFF,
            groundCoatNote = "S2-BC02 Orion SilverMax or S2-BC04 Galaxy Grey.",
            mixStageTitle = "KK10 Purple Intercoat Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 w/ RU311",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Metallic Base", "S2-BC02 Orion SilverMax", "2:1 w/ RU311", "3 coats", "20 min", "1.3 mm · 28 PSI", "Fine bright sparkle amplifies royal violet highlight."),
                LayerStackStep(2, "Purple Kandy Stage", "UK10 / KK10 + SG100", "10:1 Base:KK10 · 50% red.", "4 coats", "12 min", "1.3 mm · 26 PSI", "Add KK16 drop for warmer magenta grape twist."),
                LayerStackStep(3, "Show Clear", "USC01 Urethane Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Double UV clear keeps violet dyes vivid for years.")
            ),
            components = listOf(
                ct("pp_sg", "S2-SG100", "Intercoat Clear Base", 57.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("pp_kk", "KK10", "Purple Koncentrate", 10.0, 0xFF6D28D9, TonerOpacity.TRANSPARENT),
                ct("pp_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("pp_mg", "KK16", "Magenta Spark Drop", 3.0, 0xFFC2185B, TonerOpacity.TRANSPARENT)
            ),
            proTips = "UK10 reads true grape purple; use UK13 Burple if you want a blue-leaning indigo purple."
        ),
        CustomEffectRecipe(
            id = "hok_teal_uk15",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "UK15 / KK15",
            name = "Teal Kandy",
            subtitle = "Rich aquatic turquoise-emerald candy favored on 90s minis & rods",
            difficulty = "Advanced · 3-Stage",
            finishType = FinishType.KANDY,
            faceHex = 0xFF067A82, flopHex = 0xFF023136, highlightHex = 0xFF28D6E0,
            groundCoatNote = "S2-BC02 Orion SilverMax for bright lagoon teal.",
            mixStageTitle = "KK15 Teal Intercoat Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 w/ RU311",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Metallic Base", "S2-BC02 Orion SilverMax", "2:1 w/ RU311", "3 coats", "20 min", "1.3 mm · 28 PSI", "Orient aluminum flake completely flat."),
                LayerStackStep(2, "Teal Kandy Stage", "UK15 / KK15 + SG100", "10:1 Base:KK15 · 50% red.", "4 even coats", "12 min", "1.3 mm · 26 PSI", "Count passes evenly so doors match quarters."),
                LayerStackStep(3, "Show Clear", "USC01 Urethane Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Wet-sand and polish for liquid ocean depth.")
            ),
            components = listOf(
                ct("tl_sg", "S2-SG100", "Intercoat Clear Base", 57.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("tl_kk", "KK15", "Teal Koncentrate", 10.0, 0xFF0891B2, TonerOpacity.TRANSPARENT),
                ct("tl_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("tl_gp", "PBC43", "Aqua Dry Pearl", 3.0, 0xFF2DD4BF, TonerOpacity.PEARL)
            ),
            proTips = "Try shooting UK15 Teal over Orion Silver faded into UK04 Oriental Blue along lower rocker lines."
        ),
        CustomEffectRecipe(
            id = "hok_kbc_shimrin",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "KBC Series / S2-BC02",
            name = "Shimrin2 KBC Factory Pack",
            subtitle = "Repairable candy-look basecoat system over metallic ground",
            difficulty = "Intermediate · Base/Clear",
            finishType = FinishType.KANDY,
            faceHex = 0xFF0A7D56, flopHex = 0xFF023020, highlightHex = 0xFF34D399,
            groundCoatNote = "S2-BC02 Orion SilverMax (brightest pop) or S2-BC25 Jet Black (deep emerald stealth).",
            mixStageTitle = "KBC Ready-to-Reduce Factory Pack",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 (KBC : RU310–313)",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 / UFC35",
            layerStack = listOf(
                LayerStackStep(1, "Sealer", "KD3000 Series", "4:1:1 w/ KU152", "1–2 coats", "15 min", "1.4 mm · 26 PSI", "Eliminates substrate bleed and sands smooth."),
                LayerStackStep(2, "KBC Basecoat", "S2-KBC / C2C-KBC", "2:1 w/ RU311 (or RU300 LV)", "3 medium coats", "15 min", "1.3 mm · 28 PSI", "Much easier to spot-repair than true urethane UK."),
                LayerStackStep(3, "Clearcoat", "USC01 Show Klear", "2:1:1 w/ KU152", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Final high-solids gloss.")
            ),
            components = listOf(
                ct("kbc_base", "S2-KBC09", "Shimrin2 KBC Emerald Base", 62.0, 0xFF059669, TonerOpacity.METALLIC),
                ct("kbc_ru", "RU311", "National Rule Reducer", 31.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("kbc_sg", "S2-SG100", "Flow Extender / Blender", 7.0, 0xFF64748B, TonerOpacity.BINDER)
            ),
            proTips = "In Low-VOC 3.5 lb/gal areas, swap RU311 for LV exempt reducer RU300 or RU301."
        ),
        CustomEffectRecipe(
            id = "hok_magenta_kk16",
            category = CustomCategory.HOK_KANDY,
            brand = "House of Kolor",
            productCode = "KK16 / S2-SG100",
            name = "Wild Magenta Intercoat",
            subtitle = "Vivid pink-violet kandy glaze for custom fades & panels",
            difficulty = "Advanced · Custom Blend",
            finishType = FinishType.KANDY,
            faceHex = 0xFFB81270, flopHex = 0xFF4F042E, highlightHex = 0xFFFF4DA6,
            groundCoatNote = "S2-BC02 Orion SilverMax or bright white pearl ground coat.",
            mixStageTitle = "KK16 Koncentrate Tint Formula",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 (max 1:1 over-reduce)",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 Show Klear",
            layerStack = listOf(
                LayerStackStep(1, "Silver Ground", "S2-BC02 Orion SilverMax", "2:1 w/ RU311", "2–3 coats", "20 min", "1.3 mm · 28 PSI", "Fine bright sparkle amplifies neon magenta pop."),
                LayerStackStep(2, "Tinted Intercoat", "S2-SG100 + KK16", "10:1 Base:KK16 · 50% red.", "3–5 coats", "10–15 min", "1.3 mm · 25 PSI", "Lower fan pressure slightly for graphic fades."),
                LayerStackStep(3, "Show Clear", "USC01 Urethane Klear", "2:1:1 w/ KU152", "3–4 coats", "15 min", "1.3 mm · 29 PSI", "Seals dye pigment behind thick UV protection.")
            ),
            components = listOf(
                ct("mg_sg", "S2-SG100", "Intercoat Clear Base", 58.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("mg_kk", "KK16", "Magenta Koncentrate", 10.0, 0xFFC2185B, TonerOpacity.TRANSPARENT),
                ct("mg_ru", "RU311", "Medium Temp Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("mg_vt", "KK10", "Purple Shading Drop", 2.0, 0xFF7C3AED, TonerOpacity.TRANSPARENT)
            ),
            proTips = "KK16 is a koncentrate—never apply straight without SG100 intercoat or Kosmic Klear carrier."
        ),

        // ===== ROTH METAL FLAKE =====
        CustomEffectRecipe(
            id = "roth_baby_silver",
            category = CustomCategory.METAL_FLAKE,
            brand = "Roth Metal Flake",
            productCode = "BABY .004 / SLV",
            name = "Baby Silver .004 Base Flake",
            subtitle = "Fine brilliant diamond-sparkle foundation under any Kandy",
            difficulty = "Intermediate · Flake",
            finishType = FinishType.METAL_FLAKE,
            faceHex = 0xFFCBD5E1, flopHex = 0xFF64748B, highlightHex = 0xFFFFFFFF,
            groundCoatNote = "Clean silver metallic basecoat (e.g., S2-BC02 Orion SilverMax).",
            mixStageTitle = "Baby .004 Carrier Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Carrier : Reducer",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "4:1:1 Clear (4 coats)",
            layerStack = listOf(
                LayerStackStep(1, "Silver Ground", "S2-BC02 Orion Silver", "2:1 w/ RU311", "2–3 coats", "15 min", "1.3 mm · 28 PSI", "Eliminates grey dead spots between micro flakes."),
                LayerStackStep(2, "Baby Flake Coat", "SG100 + .004 Baby Silver", "1.5–2 tbsp / qt", "2–3 medium coats", "10 min", "1.4 mm · 28 PSI", "Sprays easily through a standard 1.4 mm tip!"),
                LayerStackStep(3, "Clear or Kandy Top", "USC01 or UK Kandy", "Per TDS", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Buries smoothly with zero heavy orange peel.")
            ),
            components = listOf(
                ct("bs_ic", "S2-SG100", "Intercoat Clear Carrier", 59.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("bs_ru", "RU311", "Medium Reducer", 32.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("bs_fl", "ROTH-.004", "Baby Silver .004 Flake", 9.0, 0xFFE2E8F0, TonerOpacity.METALLIC)
            ),
            proTips = "Best choice for painters shooting flake the first time—minimal blocking required to bury flat."
        ),
        CustomEffectRecipe(
            id = "roth_kandy_apple_flake",
            category = CustomCategory.METAL_FLAKE,
            brand = "Roth Metal Flake",
            productCode = "STD .015 / KAR",
            name = "Kandy Apple Red .015 Flake",
            subtitle = "Iconic 60s bass-boat sparkle buried deep under glass clear",
            difficulty = "Advanced · Heavy Flake",
            finishType = FinishType.METAL_FLAKE,
            faceHex = 0xFFC91224, flopHex = 0xFF47030A, highlightHex = 0xFFFF5964,
            groundCoatNote = "Matched bright red metallic basecoat so gaps between flakes never show silver.",
            mixStageTitle = "Intercoat Flake Carrier Suspension",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Carrier : Reducer",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "4:1:1 High-Build Clear (6+ coats)",
            layerStack = listOf(
                LayerStackStep(1, "Matched Base", "Crimson Metallic Base", "1:1 w/ Reducer", "2–3 coats", "15 min", "1.3 mm · 26 PSI", "Color-match ground coat directly to flake shade."),
                LayerStackStep(2, "Flake Suspension", "SG100 + .015 Roth Flake", "2–3 tbsp flake / spray qt", "3–4 swirling coats", "10 min", "1.8–2.0 mm · 32 PSI", "Shake cup constantly every 2 passes! No mesh strainer."),
                LayerStackStep(3, "Bury Clear (Round 1)", "High-Build Urethane Clear", "4:1:1 w/ Slow Hardener", "3–4 wet coats", "15 min", "1.4 mm · 28 PSI", "Cure 48 hr, block-sand flat with 600–800 wet."),
                LayerStackStep(4, "Flow Clear (Round 2)", "High-Gloss Show Clear", "4:1:1", "2–3 flow coats", "15 min", "1.3 mm · 29 PSI", "Creates smooth liquid glass feel with zero grit.")
            ),
            components = listOf(
                ct("rf_ic", "S2-SG100", "Intercoat Clear Carrier", 56.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("rf_ru", "RU311", "Slow/Med Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("rf_fl", "ROTH-.015", "Kandy Apple Red .015 Flake", 11.0, 0xFFE11D48, TonerOpacity.METALLIC),
                ct("rf_kk", "KK11", "Red Tinting Booster", 3.0, 0xFF9F1239, TonerOpacity.TRANSPARENT)
            ),
            proTips = "Remove gun cup filter screen before spraying .015 or .025 flakes—otherwise the nozzle clogs instantly."
        ),
        CustomEffectRecipe(
            id = "roth_groovy_grape_holo",
            category = CustomCategory.METAL_FLAKE,
            brand = "Roth Metal Flake",
            productCode = "LIL .008 / TRIPPIN'",
            name = "Groovy Grape Holographic",
            subtitle = "Rainbow prismatic .008 flake over deep royal purple base",
            difficulty = "Intermediate · Flake",
            finishType = FinishType.METAL_FLAKE,
            faceHex = 0xFF6B21A8, flopHex = 0xFF230738, highlightHex = 0xFFD946EF,
            groundCoatNote = "Deep jet black or vivid royal violet basecoat.",
            mixStageTitle = "Trippin' Holo Flake Mix",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Carrier : Reducer",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "4:1:1 High-Build Clear",
            layerStack = listOf(
                LayerStackStep(1, "Dark Violet Base", "Jet Black / Royal Violet", "1:1 w/ Reducer", "2–3 coats", "15 min", "1.3 mm · 26 PSI", "Dark ground makes holographic rainbow fire jump."),
                LayerStackStep(2, "Holo Flake Coat", "SG100 + .008 Trippin'", "2 tbsp / qt carrier", "3 coats", "10 min", "1.7 mm · 30 PSI", "Cross-hatch pass pattern eliminates striping."),
                LayerStackStep(3, "Encapsulation Clear", "High-Build Clear", "4:1:1", "4 coats (block + flow)", "15 min", "1.4 mm · 28 PSI", "Avoid sanding into flake tips—stop if silver appears.")
            ),
            components = listOf(
                ct("gg_ic", "S2-SG100", "Intercoat Clear Carrier", 59.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("gg_ru", "RU311", "Medium Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("gg_fl", "TRIP-.008", "Groovy Grape Holo .008", 9.0, 0xFFA855F7, TonerOpacity.PEARL),
                ct("gg_tr", "KK16", "Magenta Depth Drop", 2.0, 0xFFD946EF, TonerOpacity.TRANSPARENT)
            ),
            proTips = "Lil' .008 flakes bury noticeably faster than .015 and pass effortlessly through a 1.7 mm primer tip."
        ),
        CustomEffectRecipe(
            id = "roth_monster_gold",
            category = CustomCategory.METAL_FLAKE,
            brand = "Roth Metal Flake",
            productCode = "MNSTR .025 / GLD",
            name = "Monster Gold .025 Show Flake",
            subtitle = "Mega-chunky lowrider roof & motorcycle tank gold flake",
            difficulty = "Expert · Dry/Wet Gun",
            finishType = FinishType.METAL_FLAKE,
            faceHex = 0xFFD4920B, flopHex = 0xFF5C3A02, highlightHex = 0xFFFFD84D,
            groundCoatNote = "Matched warm gold metallic basecoat.",
            mixStageTitle = "Monster .025 Carrier Mix",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Carrier : Reducer",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "4:1:1 High-Build Clear (6–8 coats)",
            layerStack = listOf(
                LayerStackStep(1, "Gold Base", "Solar Gold / Rich Gold", "2:1 w/ Reducer", "3 coats", "20 min", "1.3 mm · 28 PSI", "Uniform gold base prevents patchy roofs."),
                LayerStackStep(2, "Mega Flake Stage", "Binder + .025 Monster", "3–4 tbsp / qt", "2–3 heavy coats", "15 min", "2.0–2.5 mm · 35 PSI", "Spray upward or agitate every 30 seconds."),
                LayerStackStep(3, "Clear Encapsulation", "High-Solids Build Clear", "4:1:1", "4 coats → 400/600 block → 3 coats", "15 min", "1.4 mm · 28 PSI", "Use slow hardener so trapped solvent escapes cleanly.")
            ),
            components = listOf(
                ct("mg2_ic", "S2-SG100", "Thick Intercoat Carrier", 54.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("mg2_ru", "RU312", "Slow Temp Reducer", 28.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("mg2_fl", "ROTH-.025", "Monster Gold .025 Flake", 15.0, 0xFFF59E0B, TonerOpacity.METALLIC),
                ct("mg2_gp", "PB105", "Fine Gold Spark Pearl", 3.0, 0xFFFDE047, TonerOpacity.PEARL)
            ),
            proTips = "Consider adding a light dust of Pagan Gold (UK12) kandy over the buried flake to fuse depth together."
        ),

        // ===== CHAMELEON & COLORSHIFT =====
        CustomEffectRecipe(
            id = "tg_nebula_pulse",
            category = CustomCategory.COLOR_SHIFT,
            brand = "Tropical Glitz",
            productCode = "OS-NEBULA",
            name = "Orbit Shift: Nebula Pulse",
            subtitle = "Multi-axis emerald → electric blue → violet pearl flip",
            difficulty = "Intermediate · Tri-Stage",
            finishType = FinishType.COLOR_SHIFT,
            faceHex = 0xFF0E7490, flopHex = 0xFF581C87, highlightHex = 0xFF10B981,
            groundCoatNote = "Abyss Black / Jet Black sealer + basecoat required for maximum shift.",
            mixStageTitle = "Orbit Shift Pearl Carrier",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "4:1:1 High-Gloss UV Clear",
            layerStack = listOf(
                LayerStackStep(1, "Black Foundation", "Abyss Black / BC25", "1:1 w/ Reducer", "2–3 solid coats", "15 min", "1.3 mm · 26 PSI", "Must be completely opaque—any grey dulls the flip."),
                LayerStackStep(2, "ColorShift Mid-Coat", "SG100 + Nebula Pulse", "15g–25g pearl / qt", "3–4 light-med coats", "10 min", "1.3 mm · 25 PSI", "Mist evenly; do NOT flood wet or pearl sinks flat."),
                LayerStackStep(3, "Show Clearcoat", "High-Gloss 2K Clear", "4:1:1", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Sharp reflections amplify the multi-axis bend.")
            ),
            components = listOf(
                ct("np_ic", "S2-SG100", "Intercoat Clear Base", 58.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("np_ru", "RU311", "Medium Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("np_p1", "OS-NEB", "Nebula Pulse Shift Pearl", 9.0, 0xFF06B6D4, TonerOpacity.PEARL),
                ct("np_p2", "FX-V1", "Violet Edge Flip Pearl", 3.0, 0xFF8B5CF6, TonerOpacity.PEARL)
            ),
            proTips = "Shoot a black speed-shape first! 3 coats shows moody black-to-color flip; 5 coats saturates completely."
        ),
        CustomEffectRecipe(
            id = "tg_martian_sunset",
            category = CustomCategory.COLOR_SHIFT,
            brand = "Tropical Glitz",
            productCode = "OS-MARTIAN",
            name = "Orbit Shift: Martian Sunset",
            subtitle = "Fiery crimson → molten copper → golden-lime optical flip",
            difficulty = "Intermediate · Tri-Stage",
            finishType = FinishType.COLOR_SHIFT,
            faceHex = 0xFFC2320A, flopHex = 0xFF5C0A24, highlightHex = 0xFFFFB703,
            groundCoatNote = "Abyss Black / Jet Black ground coat mandatory for vivid red-copper fire.",
            mixStageTitle = "Martian Sunset Shift Mix",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "4:1:1 Show Clear",
            layerStack = listOf(
                LayerStackStep(1, "Black Base", "Abyss Black / BC25", "1:1 w/ Reducer", "2–3 coats", "15 min", "1.3 mm · 26 PSI", "Verify full black coverage under sun-gun."),
                LayerStackStep(2, "Shift Mid-Coat", "SG100 + Martian Sunset", "20g pearl / qt", "3–4 light coats", "10 min", "1.3 mm · 25 PSI", "Overlap 75% to avoid patchy dark stripes."),
                LayerStackStep(3, "Show Clear", "2K High-Gloss Clear", "4:1:1", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Wet-sand orange peel flat for hyper-real fire flip.")
            ),
            components = listOf(
                ct("ms_ic", "S2-SG100", "Intercoat Clear Base", 58.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("ms_ru", "RU311", "Medium Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("ms_p1", "OS-MART", "Martian Sunset Pearl", 9.0, 0xFFF97316, TonerOpacity.PEARL),
                ct("ms_p2", "FX-G2", "Amber Gold Flip Pearl", 3.0, 0xFFFACC15, TonerOpacity.PEARL)
            ),
            proTips = "Looks explosive on sharp angular bodywork and deep-dish wheel lips."
        ),
        CustomEffectRecipe(
            id = "kp_kameleon_sunset",
            category = CustomCategory.COLOR_SHIFT,
            brand = "KP Kameleon",
            productCode = "KP-4AXIS",
            name = "Kameleon Copper–Magenta–Gold",
            subtitle = "Prismatic 4-axis flip over mirror obsidian base",
            difficulty = "Advanced · Optical Flip",
            finishType = FinishType.COLOR_SHIFT,
            faceHex = 0xFFBE185D, flopHex = 0xFF9A3412, highlightHex = 0xFFF59E0B,
            groundCoatNote = "Pure jet black (zero metallic flake inside ground coat).",
            mixStageTitle = "Prismatic Flip Suspension",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 (Carrier : Reducer)",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 Show Clear",
            layerStack = listOf(
                LayerStackStep(1, "Mirror Black Base", "S2-BC25 Jet Black", "2:1 w/ RU311", "2–3 coats", "15 min", "1.3 mm · 26 PSI", "Verify zero dust nibs before pearl stage."),
                LayerStackStep(2, "Prismatic Pearl", "KP-4AXIS Blend", "2:1 w/ RU311", "3–4 medium-dry coats", "12 min", "1.3 mm · 26 PSI", "Keep spray distance locked at 6–8 in throughout."),
                LayerStackStep(3, "Clear Topcoat", "Show Urethane Clear", "2:1:1", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Wait full cure before cut & buff.")
            ),
            components = listOf(
                ct("kp_ic", "DBC500", "Clear Blending Base", 60.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("kp_ru", "DT870", "Medium Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("kp_pr", "KP-4AXIS", "Copper/Magenta/Gold Flake", 10.0, 0xFFF59E0B, TonerOpacity.PEARL)
            ),
            proTips = "Never try to spot-blend prismatic chameleon finishes—plan edge-to-edge full panel refinishing."
        ),

        // ===== SHOW & LOWRIDER TECHNIQUES =====
        CustomEffectRecipe(
            id = "tech_marbleizer",
            category = CustomCategory.TECHNIQUE,
            brand = "House of Kolor",
            productCode = "MB01 / MB02",
            name = "Marbleizer Intercoat Layout",
            subtitle = "Organic veined stone/smoke texture over black under transparent kandy",
            difficulty = "Advanced · Custom FX",
            finishType = FinishType.KANDY,
            faceHex = 0xFF334155, flopHex = 0xFF0B0F17, highlightHex = 0xFF94A3B8,
            groundCoatNote = "S2-BC25 Jet Black sealed flat for stark organic silver veining.",
            mixStageTitle = "MB01 Marbleizer Carrier Blend",
            reducerPartsPerBase = 0.5, reducerRatioLabel = "Ready-to-Spray / Slight Slow Red.",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "2:1:1 USC01 over Kandy",
            layerStack = listOf(
                LayerStackStep(1, "Black Base", "S2-BC25 Jet Black", "2:1 w/ RU311", "2–3 coats", "20 min", "1.3 mm · 26 PSI", "Mask crisp graphic panel boundaries with fine-line tape."),
                LayerStackStep(2, "Marbleizer Coat", "MB01 Silver Marbleizer", "1 wet coat per zone", "Pull w/ plastic wrap", "Flash 15 min", "1.3 mm · 26 PSI", "Press crinkled Visqueen/cling-film & lift straight up!"),
                LayerStackStep(3, "Kandy Glaze", "KK01 / KK04 / KK12 + SG100", "10:1 Base:KK", "3–4 even coats", "12 min", "1.3 mm · 26 PSI", "Tints bright silver marble veins into glowing jewels."),
                LayerStackStep(4, "Buried Clear", "USC01 Urethane Klear", "2:1:1", "4 coats (block + flow)", "15 min", "1.3 mm · 29 PSI", "Levels textured pull ridges perfectly glass-smooth.")
            ),
            components = listOf(
                ct("mb_m1", "MB01", "Silver Marbleizer Paste", 55.0, 0xFFCBD5E1, TonerOpacity.METALLIC),
                ct("mb_ru", "RU312", "Slow Retarder Reducer", 30.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("mb_sg", "S2-SG100", "Intercoat Extender", 15.0, 0xFF64748B, TonerOpacity.BINDER)
            ),
            proTips = "Work ONE graphic panel at a time so Marbleizer stays wet enough to pull clean crisp veins."
        ),
        CustomEffectRecipe(
            id = "tech_lowrider_lace",
            category = CustomCategory.TECHNIQUE,
            brand = "Lowrider Show",
            productCode = "FX-LACE / SG100",
            name = "Classic Lace & Panel Fade",
            subtitle = "Crisp shadowed lace patterns over Orion Silver + Kandy haze",
            difficulty = "Advanced · Graphics",
            finishType = FinishType.KANDY,
            faceHex = 0xFF1E293B, flopHex = 0xFF0B1120, highlightHex = 0xFF64748B,
            groundCoatNote = "Bright silver metallic base locked under 2 coats of SG100 Intercoat.",
            mixStageTitle = "Fogging / Shadow Tint Mix",
            reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Over-Reduced Mist",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "4:1:1 High-Build Clear",
            layerStack = listOf(
                LayerStackStep(1, "Silver + Intercoat", "BC02 + SG100", "2:1 w/ RU311", "3 base + 2 intercoat", "20 min", "1.3 mm · 28 PSI", "Let intercoat flash completely so tape never tracks."),
                LayerStackStep(2, "Lace Masking", "Cotton / Bridal Lace", "Dry taped tight", "Flat contact", "—", "—", "Tension fabric smooth with low-tack 3M blue tape."),
                LayerStackStep(3, "Fog / Pattern Coat", "Over-reduced Black/Kandy", "1:1 w/ RU311", "2–3 light mist coats", "5 min", "1.0 mm · 18 PSI", "Drop pressure to 18 PSI; mist diagonally from edges."),
                LayerStackStep(4, "Buried Show Clear", "High-Solids Clear", "4:1:1", "4 coats → block → 2 coats", "15 min", "1.3 mm · 29 PSI", "Seals tape edges completely flat to the touch.")
            ),
            components = listOf(
                ct("lc_sg", "S2-SG100", "Intercoat Clear Carrier", 46.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("lc_ru", "RU311", "Fast/Med Reducer", 44.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("lc_bk", "S2-BC25", "Deep Black Tint", 6.0, 0xFF14171A, TonerOpacity.TRANSPARENT),
                ct("lc_pr", "PB101", "Subtle Silver Micro Pearl", 4.0, 0xFFCBD5E1, TonerOpacity.PEARL)
            ),
            proTips = "Pull lace strictly straight up—dragging sideways smears uncured fog pigment into crisp silver."
        ),
        CustomEffectRecipe(
            id = "tech_ghost_pearl",
            category = CustomCategory.TECHNIQUE,
            brand = "Custom Studio",
            productCode = "FX-GHOST",
            name = "Ice Ghost Pearl Over White",
            subtitle = "Pure stealth white in shade, electric cyan pearl in sunlight",
            difficulty = "Intermediate · Tri-Coat",
            finishType = FinishType.TRI_COAT,
            faceHex = 0xFFE2EDF5, flopHex = 0xFF9FB8CC, highlightHex = 0xFF7DD3FC,
            groundCoatNote = "Clean high-strength solid white (e.g., Toyota 040 or HOK Snow White).",
            mixStageTitle = "Ghost Pearl Mid-Coat Mix",
            reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Intercoat : Reducer",
            hardenerPartsPerBase = 0.0, clearcoatRatioLabel = "4:1:1 Crystal UV Clear",
            layerStack = listOf(
                LayerStackStep(1, "Pure White Base", "Snow White Solid", "1:1 w/ Reducer", "3 coats", "15 min", "1.3 mm · 26 PSI", "Must reach 100% hiding before pearl stage."),
                LayerStackStep(2, "Ghost Mid-Coat", "SG100 + Cyan Ghost Pearl", "5g–8g pearl / qt", "2–3 whisper coats", "10 min", "1.3 mm · 24 PSI", "Stop as soon as angle shift pops under sun-gun."),
                LayerStackStep(3, "Crystal Clear", "Water-Clear UV Clear", "4:1:1", "3 wet coats", "15 min", "1.3 mm · 29 PSI", "Avoid amber-tinted clears—they yellow ghost white.")
            ),
            components = listOf(
                ct("gp_ic", "DBC500", "Colorless Intercoat", 48.0, 0xFFE2E8F0, TonerOpacity.BINDER),
                ct("gp_ru", "DT870", "Medium Reducer", 45.0, 0xFF94A3B8, TonerOpacity.TRANSPARENT),
                ct("gp_bp", "P-CYAN", "Cyan Interference Ghost", 5.0, 0xFF38BDF8, TonerOpacity.PEARL),
                ct("gp_wp", "P-SATIN", "White Satin Pearl", 2.0, 0xFFF8FAFC, TonerOpacity.PEARL)
            ),
            proTips = "Less is more with ghost pearls—over-applying creates a milky overcast tint instead of pure stealth flip."
        ),
        CustomEffectRecipe(
            id = "tech_satin_stealth",
            category = CustomCategory.TECHNIQUE,
            brand = "Custom Studio",
            productCode = "FX-SATIN-25GU",
            name = "Stealth Satin / Matte Clear",
            subtitle = "Controlled 20–30 GU velvety hot-rod / OEM frozen sheen",
            difficulty = "Intermediate · Non-Buff",
            finishType = FinishType.SATIN,
            faceHex = 0xFF28303B, flopHex = 0xFF14181F, highlightHex = 0xFF475569,
            groundCoatNote = "Works over any cured solid, metallic, or kandy basecoat.",
            mixStageTitle = "Flattener Ratio (Sheen Dial)",
            reducerPartsPerBase = 0.25, reducerRatioLabel = "4:1 Clear : Hardener + Flattener",
            hardenerPartsPerBase = 0.25, clearcoatRatioLabel = "Zero Buff / Non-Sandable Topcoat",
            layerStack = listOf(
                LayerStackStep(1, "Basecoat", "Desired Color Base", "Per TDS", "2–3 coats", "20 min", "1.3 mm · 26 PSI", "Verify zero dust—matte clears amplify trash specks."),
                LayerStackStep(2, "Satin Topcoat", "Clear + Flattener + Hardener", "4:1:1 + 25–35% Flat.", "2 uniform wet coats", "12 min", "1.3 mm · 26 PSI", "Spray every panel in identical wet-edge rhythm.")
            ),
            components = listOf(
                ct("st_cl", "CC-GLOSS", "Urethane Clear Base", 50.0, 0xFF64748B, TonerOpacity.BINDER),
                ct("st_fl", "DX685", "Flattening Additive", 22.0, 0xFF94A3B8, TonerOpacity.OPAQUE),
                ct("st_hd", "DCX61", "Clear Hardener", 14.0, 0xFF475569, TonerOpacity.TRANSPARENT),
                ct("st_ru", "DT870", "Medium Reducer", 14.0, 0xFFCBD5E1, TonerOpacity.TRANSPARENT)
            ),
            proTips = "Adjust the Flattener slider up for dead-flat matte (10–15 GU) or down for silky eggshell satin (35–45 GU). Stir continuously!"
        )
    )
}
