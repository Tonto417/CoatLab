package com.example.data.catalog

import com.example.data.model.CanonicalPigment as P
import com.example.data.model.FactoryPaintColor
import com.example.data.model.FinishType
import com.example.data.model.TonerComponent

private fun t(id: String, pigment: P, parts: Double) = TonerComponent(id = id, pigment = pigment, baseParts = parts)

internal val euroAndExoticColors: List<FactoryPaintColor> = listOf(
    // ===== PORSCHE =====
    FactoryPaintColor(
        id = "porsche_guards_red",
        manufacturerId = "porsche",
        oemCode = "G1 / 027 / 80K",
        name = "Guards Red (Indischrot)",
        years = "1974–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFD91E18, flopHex = 0xFF8C0D0A, highlightHex = 0xFFF54842,
        notableModels = "911 (930/964/993/992), 944, Cayman GT4",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("por_gr_or", P.ORGANIC_RED, 61.0),
            t("por_gr_ot", P.ORANGE_TONER, 24.0),
            t("por_gr_w", P.HIGH_STRENGTH_WHITE, 7.0),
            t("por_gr_ro", P.RED_OXIDE, 5.0),
            t("por_gr_mb", P.MIXING_BINDER, 3.0)
        ),
        boothNote = "Bright orange-leaning Porsche classic red. Spray over light grey-pink sealer."
    ),
    FactoryPaintColor(
        id = "porsche_gt_silver",
        manufacturerId = "porsche",
        oemCode = "M7Z / U2",
        name = "GT Silver Metallic",
        years = "2004–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFFAAB0B8, flopHex = 0xFF697078, highlightHex = 0xFFDCE2E8,
        notableModels = "Carrera GT, 911 GT3, 911 Turbo S, Spyder",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("por_m7z_fa", P.FINE_ALUMINUM, 54.0),
            t("por_m7z_ca", P.COARSE_ALUMINUM, 24.0),
            t("por_m7z_tb", P.TRACE_BLACK, 10.0),
            t("por_m7z_yo", P.YELLOW_OXIDE, 5.0),
            t("por_m7z_ib", P.INDO_BLUE, 4.0),
            t("por_m7z_mb", P.MIXING_BINDER, 3.0)
        ),
        boothNote = "Liquid-mercury Carrera GT signature silver; demands dead-even control drop coat."
    ),
    FactoryPaintColor(
        id = "porsche_aventurine_green",
        manufacturerId = "porsche",
        oemCode = "M6T / 39S",
        name = "Aventurine Green Metallic",
        years = "1994–2025",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF3E4D44, flopHex = 0xFF1A241E, highlightHex = 0xFF6B8074,
        notableModels = "911 (993 & 992), 968, Macan",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("por_m6t_jb", P.JET_BLACK, 34.0),
            t("por_m6t_fa", P.FINE_ALUMINUM, 26.0),
            t("por_m6t_pg", P.PHTHALO_GREEN, 18.0),
            t("por_m6t_yo", P.YELLOW_OXIDE, 12.0),
            t("por_m6t_gp", P.GREEN_PEARL, 10.0)
        ),
        boothNote = "Sophisticated olive-charcoal metallic; 993 code 39S leans slightly darker than modern M6T."
    ),
    FactoryPaintColor(
        id = "porsche_riviera_blue",
        manufacturerId = "porsche",
        oemCode = "39E / M5S",
        name = "Riviera Blue",
        years = "1994–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF0091D4, flopHex = 0xFF005C91, highlightHex = 0xFF47C2FA,
        notableModels = "911 Carrera RS (993), GT3 RS PTS",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("por_39e_cb", P.COBALT_BLUE, 46.0),
            t("por_39e_w", P.HIGH_STRENGTH_WHITE, 30.0),
            t("por_39e_pb", P.PHTHALO_BLUE, 15.0),
            t("por_39e_pg", P.PHTHALO_GREEN, 5.0),
            t("por_39e_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "One of Porsche's most coveted Paint-to-Sample solids; brighter blue than Miami Blue."
    ),
    FactoryPaintColor(
        id = "porsche_rubystar",
        manufacturerId = "porsche",
        oemCode = "82N",
        name = "Rubystar (Sternrubin)",
        years = "1991–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFA61C58, flopHex = 0xFF5C0A2E, highlightHex = 0xFFD93F82,
        notableModels = "911 Carrera RS (964), GT3 RS PTS",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("por_rs_mt", P.MAGENTA_TONER, 56.0),
            t("por_rs_vt", P.VIOLET_TONER, 16.0),
            t("por_rs_w", P.HIGH_STRENGTH_WHITE, 18.0),
            t("por_rs_or", P.ORGANIC_RED, 6.0),
            t("por_rs_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Legendary Paint-to-Sample hue; keep basecoat flash tight between coats."
    ),
    FactoryPaintColor(
        id = "porsche_miami_blue",
        manufacturerId = "porsche",
        oemCode = "M5C / J5",
        name = "Miami Blue",
        years = "2016–2020",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF009DB5, flopHex = 0xFF006478, highlightHex = 0xFF42CEE3,
        notableModels = "911 GT3, 718 Cayman GT4, Taycan",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("por_mb_cb", P.COBALT_BLUE, 38.0),
            t("por_mb_w", P.HIGH_STRENGTH_WHITE, 31.0),
            t("por_mb_pg", P.PHTHALO_GREEN, 20.0),
            t("por_mb_pb", P.PHTHALO_BLUE, 7.0),
            t("por_mb_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "High-chroma turquoise-cyan solid. Watch green toner ratio under warm shop bulbs."
    ),
    FactoryPaintColor(
        id = "porsche_chalk",
        manufacturerId = "porsche",
        oemCode = "M9A / 3H0",
        name = "Chalk / Crayon",
        years = "2017–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFC5C4BE, flopHex = 0xFF91908A, highlightHex = 0xFFE3E2DC,
        notableModels = "911 Turbo S, GT3 Touring, Macan GTS",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("por_ch_w", P.HIGH_STRENGTH_WHITE, 82.0),
            t("por_ch_jb", P.JET_BLACK, 8.5),
            t("por_ch_yo", P.YELLOW_OXIDE, 6.0),
            t("por_ch_ro", P.RED_OXIDE, 1.5),
            t("por_ch_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Warm stone off-white. Very sensitive to yellow oxide contamination—clean cup thoroughly."
    ),
    FactoryPaintColor(
        id = "porsche_irish_green",
        manufacturerId = "porsche",
        oemCode = "6406 / Y79",
        name = "Irish Green",
        years = "1964–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF0F4D2A, flopHex = 0xFF062413, highlightHex = 0xFF287547,
        notableModels = "911 Classic, 911 R, PTS GT3",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("por_ig_pg", P.PHTHALO_GREEN, 54.0),
            t("por_ig_yg", P.YELLOW_GREEN, 20.0),
            t("por_ig_jb", P.JET_BLACK, 16.0),
            t("por_ig_yo", P.YELLOW_OXIDE, 7.0),
            t("por_ig_mb", P.MIXING_BINDER, 3.0)
        ),
        boothNote = "Deep British-inspired forest solid famous on Ferry Porsche's personal 911s."
    ),

    // ===== BMW =====
    FactoryPaintColor(
        id = "bmw_alpine_white",
        manufacturerId = "bmw",
        oemCode = "300",
        name = "Alpine White III (Alpinweiß)",
        years = "1994–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF3F5F7, flopHex = 0xFFD6DCE2, highlightHex = 0xFFFFFFFF,
        notableModels = "E30/E36/E46/E92/F80/G80 M3, M4, X5",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("bmw_300_w", P.HIGH_STRENGTH_WHITE, 94.0),
            t("bmw_300_tb", P.TRACE_BLACK, 2.0),
            t("bmw_300_yo", P.YELLOW_OXIDE, 1.5),
            t("bmw_300_pb", P.PHTHALO_BLUE, 0.5),
            t("bmw_300_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "BMW's universal non-metallic motorsport white for over three decades."
    ),
    FactoryPaintColor(
        id = "bmw_black_sapphire",
        manufacturerId = "bmw",
        oemCode = "475",
        name = "Black Sapphire Metallic",
        years = "2001–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF121417, flopHex = 0xFF050608, highlightHex = 0xFF343B45,
        notableModels = "3 Series, M3/M4, M5, X3/X5/X7",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("bmw_475_jb", P.JET_BLACK, 78.0),
            t("bmw_475_fa", P.FINE_ALUMINUM, 12.0),
            t("bmw_475_ib", P.INDO_BLUE, 6.0),
            t("bmw_475_bp", P.BLUE_PEARL, 4.0)
        ),
        boothNote = "BMW's #1 volume metallic black; inspect fine silver sparkle density under LED sun-gun."
    ),
    FactoryPaintColor(
        id = "bmw_sunset_orange",
        manufacturerId = "bmw",
        oemCode = "C1X",
        name = "Sunset Orange Metallic",
        years = "2018–2024",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFFCC4B14, flopHex = 0xFF6B1E04, highlightHex = 0xFFFF8240,
        notableModels = "M2 Competition, 340i, Z4 M40i, 8 Series",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("bmw_c1x_ot", P.ORANGE_TONER, 42.0),
            t("bmw_c1x_ro", P.RED_OXIDE, 20.0),
            t("bmw_c1x_gp", P.GOLD_PEARL, 18.0),
            t("bmw_c1x_fa", P.FINE_ALUMINUM, 12.0),
            t("bmw_c1x_mr", P.MAROON_RED, 8.0)
        ),
        boothNote = "Rich copper-burnt metallic; requires warm light-grey sealer for uniform chroma."
    ),
    FactoryPaintColor(
        id = "bmw_estoril_blue",
        manufacturerId = "bmw",
        oemCode = "335",
        name = "Estoril Blue Metallic",
        years = "1994–2019",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF1F66A8, flopHex = 0xFF0D2E59, highlightHex = 0xFF5CA3E8,
        notableModels = "E36 M3, Z3 M Coupe, F30 340i",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("bmw_eb_fa", P.FINE_ALUMINUM, 41.0),
            t("bmw_eb_pb", P.PHTHALO_BLUE, 29.0),
            t("bmw_eb_vt", P.VIOLET_TONER, 12.0),
            t("bmw_eb_ib", P.INDO_BLUE, 10.0),
            t("bmw_eb_bp", P.BLUE_PEARL, 8.0)
        ),
        boothNote = "Apply final control mist coat at 10 in distance to ensure silky flop across door skin."
    ),
    FactoryPaintColor(
        id = "bmw_laguna_seca_blue",
        manufacturerId = "bmw",
        oemCode = "448",
        name = "Laguna Seca Blue",
        years = "2001–2006",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF0D7C96, flopHex = 0xFF054254, highlightHex = 0xFF3FB2CC,
        notableModels = "E46 M3, Z3 M Roadster",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("bmw_lsb_cb", P.COBALT_BLUE, 34.0),
            t("bmw_lsb_pg", P.PHTHALO_GREEN, 26.0),
            t("bmw_lsb_w", P.HIGH_STRENGTH_WHITE, 25.0),
            t("bmw_lsb_jb", P.JET_BLACK, 10.0),
            t("bmw_lsb_mb", P.MIXING_BINDER, 5.0)
        ),
        boothNote = "Cult-classic E46 M3 solid hue. Appears bright teal in sun and slate-blue in shade."
    ),
    FactoryPaintColor(
        id = "bmw_imola_red",
        manufacturerId = "bmw",
        oemCode = "405",
        name = "Imola Red II",
        years = "1998–2006",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFB8141C, flopHex = 0xFF6B080D, highlightHex = 0xFFE33941,
        notableModels = "E39 M5, E46 M3 ZHP, Z4 M",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("bmw_ir_or", P.ORGANIC_RED, 58.0),
            t("bmw_ir_mr", P.MAROON_RED, 20.0),
            t("bmw_ir_ro", P.RED_OXIDE, 12.0),
            t("bmw_ir_ot", P.ORANGE_TONER, 6.0),
            t("bmw_ir_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Deeper and less orange than Porsche Guards Red. Rich motorsport gloss finish."
    ),
    FactoryPaintColor(
        id = "bmw_dakar_yellow",
        manufacturerId = "bmw",
        oemCode = "267 / 337",
        name = "Dakar Yellow II",
        years = "1993–2005",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFE6C532, flopHex = 0xFFA68A12, highlightHex = 0xFFFFE46B,
        notableModels = "E36 M3, Z3 M, Individual M4",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("bmw_dy_ly", P.LEMON_YELLOW, 56.0),
            t("bmw_dy_w", P.HIGH_STRENGTH_WHITE, 31.0),
            t("bmw_dy_yo", P.YELLOW_OXIDE, 9.0),
            t("bmw_dy_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Slightly pastel creamy-lemon tone distinct from harsh primary yellows."
    ),
    FactoryPaintColor(
        id = "bmw_isle_of_man_green",
        manufacturerId = "bmw",
        oemCode = "C4G",
        name = "Isle of Man Green Metallic",
        years = "2021–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF0A5C46, flopHex = 0xFF04261C, highlightHex = 0xFF289C7A,
        notableModels = "G80 M3, G82 M4 Competition",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("bmw_iomg_pg", P.PHTHALO_GREEN, 34.0),
            t("bmw_iomg_gp", P.GREEN_PEARL, 24.0),
            t("bmw_iomg_fa", P.FINE_ALUMINUM, 18.0),
            t("bmw_iomg_yg", P.YELLOW_GREEN, 12.0),
            t("bmw_iomg_jb", P.JET_BLACK, 12.0)
        ),
        boothNote = "Intense modern emerald metallic; golden-green highlights emerge on crisp fender flares."
    ),

    // ===== MERCEDES-BENZ =====
    FactoryPaintColor(
        id = "mb_obsidian_black",
        manufacturerId = "mercedes",
        oemCode = "197 / 9197",
        name = "Obsidian Black Metallic",
        years = "1996–2025",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF101214, flopHex = 0xFF050607, highlightHex = 0xFF333940,
        notableModels = "S-Class, E63 AMG, G63, C-Class, SL",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("mbz_197_jb", P.JET_BLACK, 80.0),
            t("mbz_197_fa", P.FINE_ALUMINUM, 12.0),
            t("mbz_197_yo", P.YELLOW_OXIDE, 4.0),
            t("mbz_197_ib", P.INDO_BLUE, 4.0)
        ),
        boothNote = "Iconic Mercedes metallic black spanning 30+ years across AMG and luxury sedans."
    ),
    FactoryPaintColor(
        id = "mb_selenite_gray",
        manufacturerId = "mercedes",
        oemCode = "992",
        name = "Selenite Gray Metallic",
        years = "2015–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF63686E, flopHex = 0xFF33373C, highlightHex = 0xFF98A0A8,
        notableModels = "AMG GT, C63, E-Class, GLC, GLE",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("mbz_992_fa", P.FINE_ALUMINUM, 44.0),
            t("mbz_992_jb", P.JET_BLACK, 34.0),
            t("mbz_992_ca", P.COARSE_ALUMINUM, 12.0),
            t("mbz_992_pb", P.PHTHALO_BLUE, 6.0),
            t("mbz_992_yo", P.YELLOW_OXIDE, 4.0)
        ),
        boothNote = "High-demand modern Mercedes metallic grey; check Magno variant (297) if satin matte!"
    ),
    FactoryPaintColor(
        id = "mb_polar_white",
        manufacturerId = "mercedes",
        oemCode = "149 / 9149",
        name = "Polar White",
        years = "2012–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF4F6F9, flopHex = 0xFFD9DEE3, highlightHex = 0xFFFFFFFF,
        notableModels = "Sprinter, C-Class, E-Class, GLE, G-Class",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("mbz_149_w", P.HIGH_STRENGTH_WHITE, 94.0),
            t("mbz_149_tb", P.TRACE_BLACK, 2.0),
            t("mbz_149_pb", P.PHTHALO_BLUE, 1.0),
            t("mbz_149_yo", P.YELLOW_OXIDE, 1.0),
            t("mbz_149_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Crisp bright solid white; watch plastic bumper shade shift vs stamped aluminum hoods."
    ),
    FactoryPaintColor(
        id = "mb_brilliant_silver",
        manufacturerId = "mercedes",
        oemCode = "DB 744 / 744U",
        name = "Brilliant Silver Metallic",
        years = "1991–2008",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFFBCC4CC, flopHex = 0xFF7B858F, highlightHex = 0xFFE3E9F0,
        notableModels = "SL500 (R129), E55 AMG (W210/W211), CLK",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("mbz_744_fa", P.FINE_ALUMINUM, 58.0),
            t("mbz_744_ca", P.COARSE_ALUMINUM, 24.0),
            t("mbz_744_tw", P.TRANSPARENT_WHITE, 10.0),
            t("mbz_744_tb", P.TRACE_BLACK, 4.0),
            t("mbz_744_ib", P.INDO_BLUE, 4.0)
        ),
        boothNote = "Classic German Silver Arrow hue. Always drop-coat bright silvers to prevent tiger striping."
    ),
    FactoryPaintColor(
        id = "mb_signal_red",
        manufacturerId = "mercedes",
        oemCode = "DB 568",
        name = "Signal Red",
        years = "1972–1994",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFBF1E24, flopHex = 0xFF730E12, highlightHex = 0xFFE6454B,
        notableModels = "300SL, 560SL (R107), 190E 2.3-16",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("mbz_568_or", P.ORGANIC_RED, 59.0),
            t("mbz_568_ro", P.RED_OXIDE, 19.0),
            t("mbz_568_ot", P.ORANGE_TONER, 12.0),
            t("mbz_568_yo", P.YELLOW_OXIDE, 6.0),
            t("mbz_568_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Heritage warm red iconic on R107 convertibles; avoid cool blue-reds during tinting."
    ),
    FactoryPaintColor(
        id = "mb_green_hell_magno",
        manufacturerId = "mercedes",
        oemCode = "376",
        name = "AMG Green Hell Magno",
        years = "2018–2024",
        isClassic = false,
        finishType = FinishType.SATIN,
        faceHex = 0xFF39B54A, flopHex = 0xFF1A6B26, highlightHex = 0xFF73DB7F,
        notableModels = "AMG GT R, AMG G63",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "Matte Clear (40–50 GU)",
        components = listOf(
            t("mbz_ghm_yg", P.YELLOW_GREEN, 38.0),
            t("mbz_ghm_ly", P.LEMON_YELLOW, 24.0),
            t("mbz_ghm_gp", P.GREEN_PEARL, 16.0),
            t("mbz_ghm_fa", P.FINE_ALUMINUM, 12.0),
            t("mbz_ghm_mb", P.MIXING_BINDER, 10.0)
        ),
        boothNote = "Satin magno finish CANNOT be buffed/sanded after clearcoat. Spray completely dust-free."
    ),

    // ===== VOLKSWAGEN / AUDI =====
    FactoryPaintColor(
        id = "audi_nardo_grey",
        manufacturerId = "vag",
        oemCode = "LY7C / T3",
        name = "Nardo Grey",
        years = "2013–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF7C8082, flopHex = 0xFF4F5354, highlightHex = 0xFFA1A6A8,
        notableModels = "Audi RS6 Avant, RS3, R8, TT RS",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("vag_ng_w", P.HIGH_STRENGTH_WHITE, 68.0),
            t("vag_ng_jb", P.JET_BLACK, 24.5),
            t("vag_ng_yo", P.YELLOW_OXIDE, 3.0),
            t("vag_ng_pb", P.PHTHALO_BLUE, 2.5),
            t("vag_ng_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "The modern benchmark flat grey. Crisp high-gloss wet clear creates liquid-clay depth."
    ),
    FactoryPaintColor(
        id = "audi_nogaro_blue",
        manufacturerId = "vag",
        oemCode = "LZ5M",
        name = "Nogaro Blue Pearl",
        years = "1994–2024",
        isClassic = true,
        finishType = FinishType.PEARL,
        faceHex = 0xFF0A4EB8, flopHex = 0xFF052461, highlightHex = 0xFF458BFF,
        notableModels = "Audi RS2 Avant, B5 S4, RS6 Tribute",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("vag_lz5m_pb", P.PHTHALO_BLUE, 37.0),
            t("vag_lz5m_bp", P.BLUE_PEARL, 24.0),
            t("vag_lz5m_ib", P.INDO_BLUE, 17.0),
            t("vag_lz5m_vt", P.VIOLET_TONER, 12.0),
            t("vag_lz5m_fa", P.FINE_ALUMINUM, 10.0)
        ),
        boothNote = "Born on the Porsche-built Audi RS2; electric blue face with tight pearl flop."
    ),
    FactoryPaintColor(
        id = "audi_daytona_gray",
        manufacturerId = "vag",
        oemCode = "LZ7S",
        name = "Daytona Gray Pearl",
        years = "2006–2025",
        isClassic = false,
        finishType = FinishType.PEARL,
        faceHex = 0xFF52565C, flopHex = 0xFF282B30, highlightHex = 0xFF838994,
        notableModels = "Audi R8, RS7, S4, Q7, RS3",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 High-Solid Clear",
        components = listOf(
            t("vag_lz7s_jb", P.JET_BLACK, 42.0),
            t("vag_lz7s_fa", P.FINE_ALUMINUM, 32.0),
            t("vag_lz7s_bp", P.BLUE_PEARL, 10.0),
            t("vag_lz7s_ca", P.COARSE_ALUMINUM, 10.0),
            t("vag_lz7s_yo", P.YELLOW_OXIDE, 6.0)
        ),
        boothNote = "Clean charcoal pearl popular across modern Audi S and RS collision work."
    ),
    FactoryPaintColor(
        id = "vw_tornado_red",
        manufacturerId = "vag",
        oemCode = "LY3D",
        name = "Tornado Red",
        years = "1986–2021",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFC9161F, flopHex = 0xFF7D090E, highlightHex = 0xFFED3B45,
        notableModels = "Golf GTI Mk2–Mk7, Corrado, Jetta GLI",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Urethane Clear",
        components = listOf(
            t("vag_ly3d_or", P.ORGANIC_RED, 66.0),
            t("vag_ly3d_ot", P.ORANGE_TONER, 14.0),
            t("vag_ly3d_ro", P.RED_OXIDE, 11.0),
            t("vag_ly3d_mr", P.MAROON_RED, 5.0),
            t("vag_ly3d_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Classic Euro hot-hatch red; prone to UV fade on legacy single-stage restorations."
    ),
    FactoryPaintColor(
        id = "vw_harlequin_pistachio",
        manufacturerId = "vag",
        oemCode = "LD6D",
        name = "Pistachio Green",
        years = "1996",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF6BB59E, flopHex = 0xFF3E7866, highlightHex = 0xFF9AD6C3,
        notableModels = "Golf Harlequin, Polo Classic",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Urethane Clear",
        components = listOf(
            t("vag_ld6d_w", P.HIGH_STRENGTH_WHITE, 61.0),
            t("vag_ld6d_pg", P.PHTHALO_GREEN, 21.0),
            t("vag_ld6d_yg", P.YELLOW_GREEN, 10.0),
            t("vag_ld6d_pb", P.PHTHALO_BLUE, 5.0),
            t("vag_ld6d_mb", P.MIXING_BINDER, 3.0)
        ),
        boothNote = "Famous 90s Euro mint solid—bright light-grey sealer keeps hue fresh and clean."
    ),

    // ===== FERRARI =====
    FactoryPaintColor(
        id = "ferrari_rosso_corsa",
        manufacturerId = "ferrari",
        oemCode = "FER 300/12 / 322",
        name = "Rosso Corsa",
        years = "1950–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFD40000, flopHex = 0xFF8A0000, highlightHex = 0xFFFF3838,
        notableModels = "F40, 288 GTO, 458 Italia, F8 Tributo",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("fer_rc_or", P.ORGANIC_RED, 68.0),
            t("fer_rc_ot", P.ORANGE_TONER, 16.0),
            t("fer_rc_mr", P.MAROON_RED, 9.0),
            t("fer_rc_tw", P.TRANSPARENT_WHITE, 4.0),
            t("fer_rc_mb", P.MIXING_BINDER, 3.0)
        ),
        boothNote = "The benchmark Italian racing red. Verify PPG vs Glasurit variant cards for model year."
    ),
    FactoryPaintColor(
        id = "ferrari_blu_tdf",
        manufacturerId = "ferrari",
        oemCode = "FER 522",
        name = "Blu Tour de France Metallic",
        years = "1997–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF10347A, flopHex = 0xFF061538, highlightHex = 0xFF3368CC,
        notableModels = "550 Maranello, F12tdf, 812 Superfast, 296",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("fer_522_ib", P.INDO_BLUE, 44.0),
            t("fer_522_pb", P.PHTHALO_BLUE, 20.0),
            t("fer_522_fa", P.FINE_ALUMINUM, 18.0),
            t("fer_522_vt", P.VIOLET_TONER, 10.0),
            t("fer_522_bp", P.BLUE_PEARL, 8.0)
        ),
        boothNote = "Iconic Maranello deep sapphire metallic; apply light drop coat for smooth concours flop."
    ),
    FactoryPaintColor(
        id = "ferrari_nero_daytona",
        manufacturerId = "ferrari",
        oemCode = "FER 506 / 508",
        name = "Nero Daytona Metallic",
        years = "2000–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF121316, flopHex = 0xFF050608, highlightHex = 0xFF3B3F47,
        notableModels = "360 Modena, 458 Speciale, Purosangue",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("fer_506_jb", P.JET_BLACK, 80.0),
            t("fer_506_fa", P.FINE_ALUMINUM, 11.0),
            t("fer_506_ca", P.COARSE_ALUMINUM, 5.0),
            t("fer_506_ib", P.INDO_BLUE, 4.0)
        ),
        boothNote = "Deep shimmering obsidian; demands dust-free booth and 3-coat wet-sandable clear."
    ),
    FactoryPaintColor(
        id = "ferrari_giallo_modena",
        manufacturerId = "ferrari",
        oemCode = "FER 430",
        name = "Giallo Modena",
        years = "1995–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF7CE00, flopHex = 0xFFB89600, highlightHex = 0xFFFFE55C,
        notableModels = "360 Modena, 430 Scuderia, LaFerrari",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("fer_gmod_ly", P.LEMON_YELLOW, 74.0),
            t("fer_gmod_w", P.HIGH_STRENGTH_WHITE, 14.0),
            t("fer_gmod_yo", P.YELLOW_OXIDE, 8.0),
            t("fer_gmod_ot", P.ORANGE_TONER, 4.0)
        ),
        boothNote = "Requires crisp white ground coat; spray 4 thin medium-wet passes for deep glow."
    ),
    FactoryPaintColor(
        id = "ferrari_azzurro_dino",
        manufacturerId = "ferrari",
        oemCode = "20-A-357",
        name = "Azzurro Dino",
        years = "1968–1976",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF3E8EDE, flopHex = 0xFF1F5A9E, highlightHex = 0xFF7CB8F2,
        notableModels = "Dino 246 GT, 365 GTB/4 Daytona, Tailor Made",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("fer_ad_w", P.HIGH_STRENGTH_WHITE, 46.0),
            t("fer_ad_cb", P.COBALT_BLUE, 34.0),
            t("fer_ad_pb", P.PHTHALO_BLUE, 13.0),
            t("fer_ad_vt", P.VIOLET_TONER, 3.0),
            t("fer_ad_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Classic Riviera sky-blue solid frequently revived through Ferrari Tailor Made."
    ),
    FactoryPaintColor(
        id = "ferrari_rosso_scuderia",
        manufacturerId = "ferrari",
        oemCode = "FER 323",
        name = "Rosso Scuderia",
        years = "2003–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFFF2400, flopHex = 0xFFB81700, highlightHex = 0xFFFF6647,
        notableModels = "Challenge Stradale, 488 Pista, SF90",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("fer_rsc_ot", P.ORANGE_TONER, 48.0),
            t("fer_rsc_or", P.ORGANIC_RED, 41.0),
            t("fer_rsc_ly", P.LEMON_YELLOW, 7.0),
            t("fer_rsc_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Brighter, more orange-shifted than Rosso Corsa to mimic F1 TV camera color balance."
    ),

    // ===== LAMBORGHINI =====
    FactoryPaintColor(
        id = "lambo_verde_ithaca",
        manufacturerId = "lamborghini",
        oemCode = "0059 / L.0E1",
        name = "Verde Ithaca Pearl",
        years = "2001–2024",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFF66CC00, flopHex = 0xFF287300, highlightHex = 0xFFB5FF42,
        notableModels = "Murciélago LP640, Gallardo, Aventador",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Ground + Mid", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("lmb_vi_yg", P.YELLOW_GREEN, 32.0),
            t("lmb_vi_ly", P.LEMON_YELLOW, 24.0),
            t("lmb_vi_gp", P.GREEN_PEARL, 24.0),
            t("lmb_vi_fa", P.FINE_ALUMINUM, 8.0),
            t("lmb_vi_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "Acid-lime Lamborghini signature pearl. Spray white/bright-yellow basecoat first."
    ),
    FactoryPaintColor(
        id = "lambo_arancio_atlas",
        manufacturerId = "lamborghini",
        oemCode = "0109 / L.0E2",
        name = "Arancio Atlas Pearl",
        years = "2001–2024",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFFF6600, flopHex = 0xFFA63400, highlightHex = 0xFFFFA64D,
        notableModels = "Murciélago, Gallardo, Huracán EVO",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Ground + Mid", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("lmb_aa_ot", P.ORANGE_TONER, 42.0),
            t("lmb_aa_gp", P.GOLD_PEARL, 26.0),
            t("lmb_aa_ly", P.LEMON_YELLOW, 12.0),
            t("lmb_aa_or", P.ORGANIC_RED, 8.0),
            t("lmb_aa_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "Intense golden-orange pearl flop; do a 3-step spray-out test card before panel blending."
    ),
    FactoryPaintColor(
        id = "lambo_giallo_orion",
        manufacturerId = "lamborghini",
        oemCode = "0057 / L.0G2",
        name = "Giallo Orion Pearl",
        years = "2001–2024",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFFFD900, flopHex = 0xFFAD8C00, highlightHex = 0xFFFFF066,
        notableModels = "Diablo VT 6.0, Murciélago, Aventador SVJ",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Ground + Mid", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("lmb_go_ly", P.LEMON_YELLOW, 48.0),
            t("lmb_go_gp", P.GOLD_PEARL, 28.0),
            t("lmb_go_wp", P.WHITE_PEARL, 12.0),
            t("lmb_go_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "Luminous pearlescent yellow. Keep flake/pearl fully suspended with frequent agitation."
    ),
    FactoryPaintColor(
        id = "lambo_grigio_telesto",
        manufacturerId = "lamborghini",
        oemCode = "0124",
        name = "Grigio Telesto Pearl",
        years = "2010–2025",
        isClassic = false,
        finishType = FinishType.PEARL,
        faceHex = 0xFF565A5E, flopHex = 0xFF2D3135, highlightHex = 0xFF838A91,
        notableModels = "Aventador, Huracán, Urus, BMW Individual",
        reducerPartsPerBase = 0.5, reducerRatioLabel = "2:1 Base : Reducer", clearcoatRatioLabel = "2:1 Concours Clear",
        components = listOf(
            t("lmb_gt_w", P.HIGH_STRENGTH_WHITE, 46.0),
            t("lmb_gt_jb", P.JET_BLACK, 38.0),
            t("lmb_gt_bp", P.BLUE_PEARL, 6.0),
            t("lmb_gt_yo", P.YELLOW_OXIDE, 5.0),
            t("lmb_gt_mb", P.MIXING_BINDER, 5.0)
        ),
        boothNote = "Deep glossy battleship grey heavily requested for custom restomods & BMW PTS builds."
    )
)
