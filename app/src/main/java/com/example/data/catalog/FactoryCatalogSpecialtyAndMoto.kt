package com.example.data.catalog

import com.example.data.model.CanonicalPigment as P
import com.example.data.model.FactoryPaintColor
import com.example.data.model.FinishType
import com.example.data.model.TonerComponent

private fun t(id: String, pigment: P, parts: Double) = TonerComponent(id = id, pigment = pigment, baseParts = parts)

internal val specialtyAndMotoColors: List<FactoryPaintColor> = listOf(
    // ===== ALFA ROMEO =====
    FactoryPaintColor(
        id = "alfa_rosso_alfa",
        manufacturerId = "alfa",
        oemCode = "130 / 289",
        name = "Rosso Alfa (Alfa Red)",
        years = "1968–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFC4141C, flopHex = 0xFF7A080E, highlightHex = 0xFFED3B44,
        notableModels = "Giulia Quadrifoglio, 4C, Spider, GTV",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("alf_130_or", P.ORGANIC_RED, 65.0),
            t("alf_130_ro", P.RED_OXIDE, 14.0),
            t("alf_130_ot", P.ORANGE_TONER, 11.0),
            t("alf_130_mr", P.MAROON_RED, 6.0),
            t("alf_130_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Pure Italian sports sedan heritage red; slightly deeper than Ferrari Rosso Corsa."
    ),
    FactoryPaintColor(
        id = "alfa_competizione_red",
        manufacturerId = "alfa",
        oemCode = "361",
        name = "Rosso Competizione Tricoat",
        years = "2007–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFF9E1020, flopHex = 0xFF42040B, highlightHex = 0xFFE32D3F,
        notableModels = "8C Competizione, Giulia QV, Stelvio QV",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Ground + Tint Mid", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("alf_361_mr", P.MAROON_RED, 34.0),
            t("alf_361_or", P.ORGANIC_RED, 24.0),
            t("alf_361_rx", P.RED_XIRALLIC, 16.0),
            t("alf_361_ca", P.COARSE_ALUMINUM, 14.0),
            t("alf_361_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "Ultra-liquid candy-like factory tri-coat; always spray a 3-step let-down card."
    ),
    FactoryPaintColor(
        id = "alfa_verde_montreal",
        manufacturerId = "alfa",
        oemCode = "415",
        name = "Verde Montreal Tricoat",
        years = "2020–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFF0A6638, flopHex = 0xFF042614, highlightHex = 0xFF39B56A,
        notableModels = "Giulia GTAm, Quadrifoglio, Tonale",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Ground + Mid", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("alf_415_pg", P.PHTHALO_GREEN, 32.0),
            t("alf_415_yg", P.YELLOW_GREEN, 20.0),
            t("alf_415_gp", P.GREEN_PEARL, 24.0),
            t("alf_415_fa", P.FINE_ALUMINUM, 12.0),
            t("alf_415_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "Show-stopping modern Italian tri-coat paying homage to the 1970 Alfa Montreal."
    ),

    // ===== MCLAREN =====
    FactoryPaintColor(
        id = "mclaren_papaya_spark",
        manufacturerId = "mclaren",
        oemCode = "1452 / MSO",
        name = "Papaya Spark Metallic",
        years = "2018–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFFF7A00, flopHex = 0xFFB84200, highlightHex = 0xFFFFB547,
        notableModels = "720S, 765LT, Artura, F1 Livery",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Ground + Pearl", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("mcl_1452_ot", P.ORANGE_TONER, 46.0),
            t("mcl_1452_gp", P.GOLD_PEARL, 26.0),
            t("mcl_1452_ly", P.LEMON_YELLOW, 12.0),
            t("mcl_1452_fa", P.FINE_ALUMINUM, 6.0),
            t("mcl_1452_mb", P.MIXING_BINDER, 10.0)
        ),
        boothNote = "Modernized Bruce McLaren racing papaya with luminous gold metallic interference sparkle."
    ),
    FactoryPaintColor(
        id = "mclaren_volcano_orange",
        manufacturerId = "mclaren",
        oemCode = "1109",
        name = "Volcano Orange Pearl",
        years = "2011–2020",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFE3420A, flopHex = 0xFF7A1700, highlightHex = 0xFFFF9038,
        notableModels = "MP4-12C, P1, 650S, 570S",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Ground + Mid", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("mcl_1109_ot", P.ORANGE_TONER, 42.0),
            t("mcl_1109_or", P.ORGANIC_RED, 16.0),
            t("mcl_1109_gp", P.GOLD_PEARL, 22.0),
            t("mcl_1109_rx", P.RED_XIRALLIC, 8.0),
            t("mcl_1109_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "Deep red-shifted molten orange; requires glass-flat clearcoat for dramatic curves."
    ),
    FactoryPaintColor(
        id = "mclaren_chicane_effect",
        manufacturerId = "mclaren",
        oemCode = "1352",
        name = "Chicane Effect Grey",
        years = "2016–2025",
        isClassic = false,
        finishType = FinishType.COLOR_SHIFT,
        faceHex = 0xFF4F5559, flopHex = 0xFF282D30, highlightHex = 0xFF9AA3AB,
        notableModels = "675LT, 720S, 600LT",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("mcl_1352_jb", P.JET_BLACK, 38.0),
            t("mcl_1352_fa", P.FINE_ALUMINUM, 28.0),
            t("mcl_1352_bp", P.BLUE_PEARL, 12.0),
            t("mcl_1352_gp", P.GREEN_PEARL, 8.0),
            t("mcl_1352_yo", P.YELLOW_OXIDE, 6.0),
            t("mcl_1352_mb", P.MIXING_BINDER, 8.0)
        ),
        boothNote = "Signature McLaren smoked grey shifting cool slate-blue to olive-gold in sun."
    ),

    // ===== VOLVO =====
    FactoryPaintColor(
        id = "volvo_bursting_blue",
        manufacturerId = "volvo",
        oemCode = "720",
        name = "Bursting Blue Metallic",
        years = "2017–2022",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF0A52B8, flopHex = 0xFF04255C, highlightHex = 0xFF4C96FF,
        notableModels = "V60/XC60/XC90 R-Design, Polestar",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("vlv_720_pb", P.PHTHALO_BLUE, 38.0),
            t("vlv_720_fa", P.FINE_ALUMINUM, 26.0),
            t("vlv_720_bp", P.BLUE_PEARL, 18.0),
            t("vlv_720_ib", P.INDO_BLUE, 12.0),
            t("vlv_720_mb", P.MIXING_BINDER, 6.0)
        ),
        boothNote = "Clean Scandinavian performance blue metallic; lay smooth even mist coat."
    ),
    FactoryPaintColor(
        id = "volvo_fusion_red",
        manufacturerId = "volvo",
        oemCode = "725",
        name = "Fusion Red Metallic",
        years = "2018–2024",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF9E1B24, flopHex = 0xFF4F090E, highlightHex = 0xFFD93F4A,
        notableModels = "XC40, V60, S60, XC90",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("vlv_725_mr", P.MAROON_RED, 34.0),
            t("vlv_725_or", P.ORGANIC_RED, 28.0),
            t("vlv_725_fa", P.FINE_ALUMINUM, 18.0),
            t("vlv_725_rx", P.RED_XIRALLIC, 12.0),
            t("vlv_725_mb", P.MIXING_BINDER, 8.0)
        ),
        boothNote = "Deep rich metallic ruby red with subtle Xirallic pop on shoulder lines."
    ),
    FactoryPaintColor(
        id = "volvo_crystal_white",
        manufacturerId = "volvo",
        oemCode = "707",
        name = "Crystal White Pearl",
        years = "2014–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFF2F3F0, flopHex = 0xFFD1D4CE, highlightHex = 0xFFFFFFFF,
        notableModels = "XC90, XC60, S60, EX90",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Ground + Pearl", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("vlv_707_w", P.HIGH_STRENGTH_WHITE, 68.0),
            t("vlv_707_wp", P.WHITE_PEARL, 22.0),
            t("vlv_707_gp", P.GOLD_PEARL, 3.0),
            t("vlv_707_mb", P.MIXING_BINDER, 7.0)
        ),
        boothNote = "Clean European tri-coat pearl white; check blend panel under 5000K + overcast daylight."
    ),

    // ===== LAND ROVER / JAGUAR / ASTON MARTIN =====
    FactoryPaintColor(
        id = "lr_santorini_black",
        manufacturerId = "british",
        oemCode = "820 / AGW",
        name = "Santorini Black Metallic",
        years = "2008–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF101216, flopHex = 0xFF040507, highlightHex = 0xFF343B45,
        notableModels = "Range Rover, Defender, Jaguar F-PACE",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("gbr_820_jb", P.JET_BLACK, 82.0),
            t("gbr_820_fa", P.FINE_ALUMINUM, 10.0),
            t("gbr_820_bp", P.BLUE_PEARL, 4.0),
            t("gbr_820_ib", P.INDO_BLUE, 4.0)
        ),
        boothNote = "Shared JLR flagship metallic black across Defender, Range Rover, and Jaguar."
    ),
    FactoryPaintColor(
        id = "lr_fuji_white",
        manufacturerId = "british",
        oemCode = "867 / NER",
        name = "Fuji White",
        years = "2010–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF4F5F7, flopHex = 0xFFD9DCE0, highlightHex = 0xFFFFFFFF,
        notableModels = "Defender 110, Range Rover Sport, F-Type",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("gbr_867_w", P.HIGH_STRENGTH_WHITE, 93.0),
            t("gbr_867_tb", P.TRACE_BLACK, 2.5),
            t("gbr_867_yo", P.YELLOW_OXIDE, 2.0),
            t("gbr_867_pb", P.PHTHALO_BLUE, 0.5),
            t("gbr_867_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Most sprayed modern Range Rover solid white; fast coverage over bright white sealer."
    ),
    FactoryPaintColor(
        id = "lr_pangea_green",
        manufacturerId = "british",
        oemCode = "1DN",
        name = "Pangea Green Metallic",
        years = "2020–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF566B5E, flopHex = 0xFF2E3B33, highlightHex = 0xFF839C8C,
        notableModels = "Land Rover Defender 90 / 110 / 130",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("gbr_1dn_fa", P.FINE_ALUMINUM, 38.0),
            t("gbr_1dn_w", P.HIGH_STRENGTH_WHITE, 20.0),
            t("gbr_1dn_pg", P.PHTHALO_GREEN, 16.0),
            t("gbr_1dn_jb", P.JET_BLACK, 14.0),
            t("gbr_1dn_yo", P.YELLOW_OXIDE, 12.0)
        ),
        boothNote = "Modern overland icon often paired with Fuji White contrast roof."
    ),
    FactoryPaintColor(
        id = "jag_brg",
        manufacturerId = "british",
        oemCode = "HGD / 1753",
        name = "British Racing Green",
        years = "1953–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF0A4228, flopHex = 0xFF031C10, highlightHex = 0xFF1F6E47,
        notableModels = "E-Type Series 1, D-Type, Aston DB5, F-Type",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("gbr_brg_pg", P.PHTHALO_GREEN, 50.0),
            t("gbr_brg_jb", P.JET_BLACK, 24.0),
            t("gbr_brg_yg", P.YELLOW_GREEN, 16.0),
            t("gbr_brg_yo", P.YELLOW_OXIDE, 7.0),
            t("gbr_brg_mb", P.MIXING_BINDER, 3.0)
        ),
        boothNote = "Deep aristocrat green—never substitute bright kelly green; yellow oxide tempers hue."
    ),
    FactoryPaintColor(
        id = "aston_silver_birch",
        manufacturerId = "british",
        oemCode = "DB5 / 5000",
        name = "Silver Birch Metallic",
        years = "1963–2025",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFFB0B7B8, flopHex = 0xFF707878, highlightHex = 0xFFDDE3E3,
        notableModels = "Aston Martin DB5, DB4 GT, Vantage",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("gbr_sbm_fa", P.FINE_ALUMINUM, 52.0),
            t("gbr_sbm_ca", P.COARSE_ALUMINUM, 22.0),
            t("gbr_sbm_yo", P.YELLOW_OXIDE, 8.0),
            t("gbr_sbm_tb", P.TRACE_BLACK, 10.0),
            t("gbr_sbm_pb", P.PHTHALO_BLUE, 4.0),
            t("gbr_sbm_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Iconic 007 cinema metallic. Warm pewter undertone sets it apart from modern cool silvers."
    ),

    // ===== HARLEY-DAVIDSON & DUCATI (MOTORCYCLES) =====
    FactoryPaintColor(
        id = "hd_vivid_black",
        manufacturerId = "harley",
        oemCode = "9850 / DH",
        name = "Vivid Black",
        years = "1985–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF0F1114, flopHex = 0xFF050608, highlightHex = 0xFF2C3138,
        notableModels = "Road Glide, Street Glide, Sportster, Softail",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Show Clear",
        components = listOf(
            t("hd_jb", P.JET_BLACK, 92.0),
            t("hd_ib", P.INDO_BLUE, 3.0),
            t("hd_mb", P.MIXING_BINDER, 5.0)
        ),
        boothNote = "Deep pitch-black with slight blue cast to eliminate brown haze under direct sun."
    ),
    FactoryPaintColor(
        id = "hd_mirage_orange",
        manufacturerId = "harley",
        oemCode = "BNG",
        name = "Mirage Orange Pearl",
        years = "2006–2024",
        isClassic = false,
        finishType = FinishType.PEARL,
        faceHex = 0xFFE35205, flopHex = 0xFF8C2A00, highlightHex = 0xFFFF8838,
        notableModels = "CVO Street Glide, Sportster S, Fat Boy",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("hdm_ot", P.ORANGE_TONER, 46.0),
            t("hdm_gp", P.GOLD_PEARL, 24.0),
            t("hdm_or", P.ORGANIC_RED, 16.0),
            t("hdm_ca", P.COARSE_ALUMINUM, 8.0),
            t("hdm_mb", P.MIXING_BINDER, 6.0)
        ),
        boothNote = "Warm signature motorcycle orange; apply 2 extra coats of clear to bury heavy pearl."
    ),
    FactoryPaintColor(
        id = "ducati_rosso",
        manufacturerId = "ducati",
        oemCode = "473.101",
        name = "Rosso Ducati",
        years = "1994–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFD91414, flopHex = 0xFF870606, highlightHex = 0xFFFF4242,
        notableModels = "916, 1098, Panigale V4, Monster, Multistrada",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Gloss Clear",
        components = listOf(
            t("duc_473_or", P.ORGANIC_RED, 66.0),
            t("duc_473_ot", P.ORANGE_TONER, 18.0),
            t("duc_473_mr", P.MAROON_RED, 8.0),
            t("duc_473_tw", P.TRANSPARENT_WHITE, 4.0),
            t("duc_473_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Use recommended warm pink-grey primer (PPG 929.901 equivalent) so fairings match tanks."
    ),
    FactoryPaintColor(
        id = "ducati_dark_stealth",
        manufacturerId = "ducati",
        oemCode = "291.501",
        name = "Dark Stealth Matte",
        years = "2012–2025",
        isClassic = false,
        finishType = FinishType.SATIN,
        faceHex = 0xFF1F2329, flopHex = 0xFF0E1014, highlightHex = 0xFF3E4550,
        notableModels = "Monster Dark, Streetfighter V4, Scrambler",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "Dead Matte Clear (15–20 GU)",
        components = listOf(
            t("duc_ds_jb", P.JET_BLACK, 82.0),
            t("duc_ds_tw", P.TRANSPARENT_WHITE, 6.0),
            t("duc_ds_ib", P.INDO_BLUE, 4.0),
            t("duc_ds_mb", P.MIXING_BINDER, 8.0)
        ),
        boothNote = "Non-sandable dead-flat motorcycle black. Clean tank/fairings meticulously before spraying."
    )
)
