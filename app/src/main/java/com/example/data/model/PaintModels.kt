package com.example.data.model

enum class WorkbenchMode(val label: String) {
    FACTORY("Factory OEM"),
    CUSTOM("Custom FX")
}

enum class PaintEra(val label: String) {
    ALL("All Eras"),
    CLASSIC("Classic"),
    MODERN("Modern"),
    TRICOAT("Tri-Coat / Special"),
    METALLIC("Metallic / Pearl")
}

enum class FinishType(val label: String) {
    SOLID("Solid"),
    METALLIC("Metallic"),
    PEARL("Pearl"),
    TRI_COAT("Tri-Coat Pearl"),
    COLOR_SHIFT("ColorShift"),
    KANDY("Kandy"),
    METAL_FLAKE("Metal Flake"),
    SATIN("Satin / Matte")
}

enum class MixingBank(
    val shortLabel: String,
    val fullName: String,
    val systemLine: String,
    val reducerCode: String,
    val balancerCode: String,
    val clearcoatCode: String,
    val hardenerCode: String,
    val defaultReductionLabel: String,
    val gunSetup: String
) {
    PPG_DMD(
        shortLabel = "PPG DMD",
        fullName = "PPG Deltron NXT",
        systemLine = "Solventborne Basecoat",
        reducerCode = "DT870",
        balancerCode = "DBC500",
        clearcoatCode = "DC4000",
        hardenerCode = "DCX61",
        defaultReductionLabel = "1:1 (Base : Reducer)",
        gunSetup = "1.3 mm HVLP · 26–29 PSI"
    ),
    AXALTA_CRX(
        shortLabel = "Axalta WB",
        fullName = "Axalta Cromax Pro",
        systemLine = "Waterborne / XP Hybrid",
        reducerCode = "WB2040",
        balancerCode = "WB1010",
        clearcoatCode = "CC6750",
        hardenerCode = "CH6720",
        defaultReductionLabel = "10:1 (Base : Activator/De-ion)",
        gunSetup = "1.3 mm RP · 22–26 PSI"
    ),
    GLASURIT_A(
        shortLabel = "Glasurit A",
        fullName = "BASF Glasurit 55 / 90",
        systemLine = "High-Solid Tint System",
        reducerCode = "352-91",
        balancerCode = "90-M4",
        clearcoatCode = "923-255",
        hardenerCode = "929-91",
        defaultReductionLabel = "2:1 (Base : Reducer)",
        gunSetup = "1.3 mm HVLP · 24–28 PSI"
    ),
    SW_U7000(
        shortLabel = "SW U7000",
        fullName = "Sherwin-Williams U7000",
        systemLine = "Ultra 7000 Basecoat",
        reducerCode = "UR70",
        balancerCode = "U7900",
        clearcoatCode = "CC950",
        hardenerCode = "UH95",
        defaultReductionLabel = "1:1 (Base : Reducer)",
        gunSetup = "1.3–1.4 mm · 25–29 PSI"
    )
}

enum class MixUnit(val symbol: String, val displayLabel: String, val gramsPerUnit: Double) {
    GRAMS("g", "g", 1.0),
    OUNCES("oz", "oz", 28.3495),
    MILLILITERS("mL", "mL", 1.04) // Typical automotive basecoat specific gravity ~1.04 g/mL
}

enum class TonerOpacity(val badge: String) {
    OPAQUE("O"),
    TRANSPARENT("T"),
    METALLIC("M"),
    PEARL("P"),
    BINDER("B")
}

enum class CanonicalPigment(
    val displayName: String,
    val swatchHex: Long,
    val opacity: TonerOpacity
) {
    HIGH_STRENGTH_WHITE("High-Strength White", 0xFFF4F6F8, TonerOpacity.OPAQUE),
    TRANSPARENT_WHITE("Transparent White", 0xFFE5EAF0, TonerOpacity.TRANSPARENT),
    JET_BLACK("Jet Black", 0xFF14171A, TonerOpacity.OPAQUE),
    TRACE_BLACK("Trace / Shading Black", 0xFF282D33, TonerOpacity.TRANSPARENT),
    COARSE_ALUMINUM("Coarse Metallic Aluminum", 0xFFB7C0C9, TonerOpacity.METALLIC),
    FINE_ALUMINUM("Extra-Fine Bright Silver", 0xFFD5DCE4, TonerOpacity.METALLIC),
    DOLLAR_FLAKE("Sparkle Dollar Flake", 0xFFCBD5E1, TonerOpacity.METALLIC),
    ORGANIC_RED("Organic Bright Red", 0xFFD62828, TonerOpacity.OPAQUE),
    MAROON_RED("Transparent Maroon", 0xFF7B112C, TonerOpacity.TRANSPARENT),
    RED_OXIDE("Iron Red Oxide", 0xFF9E3A26, TonerOpacity.OPAQUE),
    MAGENTA_TONER("Quinacridone Magenta", 0xFFC2185B, TonerOpacity.TRANSPARENT),
    ORANGE_TONER("Vibrant Organic Orange", 0xFFEF6C00, TonerOpacity.TRANSPARENT),
    LEMON_YELLOW("Lemon Yellow", 0xFFF4C430, TonerOpacity.OPAQUE),
    YELLOW_OXIDE("Trans-Oxide Gold Yellow", 0xFFC88A14, TonerOpacity.TRANSPARENT),
    PHTHALO_BLUE("Phthalo Green-Shade Blue", 0xFF0057A8, TonerOpacity.TRANSPARENT),
    INDO_BLUE("Indo Red-Shade Blue", 0xFF1E3A8A, TonerOpacity.TRANSPARENT),
    COBALT_BLUE("High-Chroma Blue", 0xFF0284C7, TonerOpacity.OPAQUE),
    VIOLET_TONER("Carbazone Violet", 0xFF6D28D9, TonerOpacity.TRANSPARENT),
    PHTHALO_GREEN("Phthalo Blue-Green", 0xFF047857, TonerOpacity.TRANSPARENT),
    YELLOW_GREEN("Organic Yellow Green", 0xFF4D7C0F, TonerOpacity.TRANSPARENT),
    WHITE_PEARL("Satin White Pearl", 0xFFF8FAFC, TonerOpacity.PEARL),
    BLUE_PEARL("Interference Blue Pearl", 0xFF38BDF8, TonerOpacity.PEARL),
    GOLD_PEARL("Interference Gold Pearl", 0xFFFBBF24, TonerOpacity.PEARL),
    RED_XIRALLIC("Ruby Xirallic Spark", 0xFFF43F5E, TonerOpacity.PEARL),
    GREEN_PEARL("Emerald Interference Pearl", 0xFF10B981, TonerOpacity.PEARL),
    MIXING_BINDER("Orientation Binder / Balancer", 0xFF475569, TonerOpacity.BINDER)
}

enum class CustomCategory(val label: String) {
    ALL("All FX"),
    HOK_KANDY("House of Kolor"),
    METAL_FLAKE("Roth Flake"),
    COLOR_SHIFT("ColorShift"),
    TECHNIQUE("Show & Lowrider")
}

enum class SortOption(val label: String) {
    DEFAULT("Featured"),
    CODE_ASC("Code A–Z"),
    NAME_ASC("Name A–Z"),
    CLASSIC_FIRST("Classic First"),
    MODERN_FIRST("Modern First")
}

data class Manufacturer(
    val id: String,
    val name: String,
    val shortCode: String,
    val region: String,
    val heritageTag: String,
    val codeLocationHint: String = "Driver door jamb or engine bay ID plate"
)

data class TonerComponent(
    val id: String,
    val pigment: CanonicalPigment,
    val baseParts: Double,
    val customCodeOverride: String? = null,
    val customNameOverride: String? = null,
    val customHexOverride: Long? = null,
    val customOpacityOverride: TonerOpacity? = null
)

data class FactoryPaintColor(
    val id: String,
    val manufacturerId: String,
    val oemCode: String,
    val name: String,
    val years: String,
    val isClassic: Boolean,
    val finishType: FinishType,
    val faceHex: Long,
    val flopHex: Long,
    val highlightHex: Long,
    val notableModels: String,
    val reducerPartsPerBase: Double, // e.g. 1.0 means 1:1, 0.5 means 2:1
    val reducerRatioLabel: String,
    val clearcoatRatioLabel: String,
    val components: List<TonerComponent>,
    val boothNote: String
)

data class LayerStackStep(
    val stepNumber: Int,
    val stageTitle: String,
    val productCode: String,
    val mixRatio: String,
    val coats: String,
    val flashWindow: String,
    val gunTipPsi: String,
    val notes: String
)

data class CustomEffectRecipe(
    val id: String,
    val category: CustomCategory,
    val brand: String,
    val productCode: String,
    val name: String,
    val subtitle: String,
    val difficulty: String,
    val finishType: FinishType,
    val faceHex: Long,
    val flopHex: Long,
    val highlightHex: Long,
    val groundCoatNote: String,
    val mixStageTitle: String,
    val reducerPartsPerBase: Double,
    val reducerRatioLabel: String,
    val hardenerPartsPerBase: Double,
    val clearcoatRatioLabel: String,
    val layerStack: List<LayerStackStep>,
    val components: List<TonerComponent>,
    val proTips: String
)

data class ComputedFormulaRow(
    val componentId: String,
    val code: String,
    val name: String,
    val swatchHex: Long,
    val opacity: TonerOpacity,
    val basePercent: Double,
    val effectivePercent: Double,
    val tweakMultiplier: Double,
    val weightGrams: Double,
    val cumulativeGrams: Double
)

data class ComputedBatchSummary(
    val rows: List<ComputedFormulaRow>,
    val baseTotalGrams: Double,
    val reducerGrams: Double,
    val hardenerGrams: Double,
    val readyToSprayTotalGrams: Double,
    val isModified: Boolean,
    val previewFaceHex: Long,
    val previewFlopHex: Long,
    val previewHighlightHex: Long
)

data class BatchPreset(
    val label: String,
    val grams: Double
)

const val BATCH_MIN_GRAMS = 25.0
const val BATCH_MAX_GRAMS = 3785.0

val STANDARD_BATCH_PRESETS = listOf(
    BatchPreset("25g Chip", 25.0),
    BatchPreset("50g Panel", 50.0),
    BatchPreset("100g Test", 100.0),
    BatchPreset("Pint", 473.0),
    BatchPreset("Quart", 946.0),
    BatchPreset("Half Gal", 1892.0),
    BatchPreset("Gallon", 3785.0)
)
