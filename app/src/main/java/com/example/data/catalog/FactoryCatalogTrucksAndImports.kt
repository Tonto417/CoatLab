package com.example.data.catalog

import com.example.data.model.CanonicalPigment as P
import com.example.data.model.FactoryPaintColor
import com.example.data.model.FinishType
import com.example.data.model.TonerComponent

private fun t(id: String, pigment: P, parts: Double) = TonerComponent(id = id, pigment = pigment, baseParts = parts)

internal val japaneseColors: List<FactoryPaintColor> = listOf(
    // ===== TOYOTA / LEXUS =====
    FactoryPaintColor(
        id = "toyota_super_white",
        manufacturerId = "toyota",
        oemCode = "040",
        name = "Super White II",
        years = "1986–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF5F7FA, flopHex = 0xFFDDE2E8, highlightHex = 0xFFFFFFFF,
        notableModels = "AE86 Sprinter Trueno, Mk4 Supra, Tacoma",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("tyt_sw_w", P.HIGH_STRENGTH_WHITE, 93.0),
            t("tyt_sw_tb", P.TRACE_BLACK, 2.0),
            t("tyt_sw_yo", P.YELLOW_OXIDE, 2.0),
            t("tyt_sw_pb", P.PHTHALO_BLUE, 1.0),
            t("tyt_sw_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "High-opacity fleet and enthusiast standard; keep flash times full to avoid solvent pop."
    ),
    FactoryPaintColor(
        id = "toyota_blizzard_pearl",
        manufacturerId = "toyota",
        oemCode = "070",
        name = "Blizzard Pearl (White Crystal Shine)",
        years = "2006–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFF2F3F0, flopHex = 0xFFD1D4CE, highlightHex = 0xFFFFFFFF,
        notableModels = "4Runner, Tacoma, Highlander, Camry, Prius",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Ground + Pearl", clearcoatRatioLabel = "4:1:1 UV Clear",
        components = listOf(
            t("tyt_070_w", P.HIGH_STRENGTH_WHITE, 64.0),
            t("tyt_070_wp", P.WHITE_PEARL, 24.0),
            t("tyt_070_gp", P.GOLD_PEARL, 4.0),
            t("tyt_070_tb", P.TRACE_BLACK, 1.0),
            t("tyt_070_mb", P.MIXING_BINDER, 7.0)
        ),
        boothNote = "One of the most common collision tri-coats worldwide. Spray 2–3 pearl coats over pure white."
    ),
    FactoryPaintColor(
        id = "toyota_magnetic_gray",
        manufacturerId = "toyota",
        oemCode = "1G3",
        name = "Magnetic Gray Metallic",
        years = "2007–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF52585E, flopHex = 0xFF282D33, highlightHex = 0xFF838C94,
        notableModels = "Tacoma, Tundra, Camry, Corolla, Supra",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("tyt_1g3_jb", P.JET_BLACK, 42.0),
            t("tyt_1g3_fa", P.FINE_ALUMINUM, 35.0),
            t("tyt_1g3_ca", P.COARSE_ALUMINUM, 12.0),
            t("tyt_1g3_pb", P.PHTHALO_BLUE, 6.0),
            t("tyt_1g3_yo", P.YELLOW_OXIDE, 5.0)
        ),
        boothNote = "Daily Toyota collision staple; check bluish vs greenish variance across Japan/US plants."
    ),
    FactoryPaintColor(
        id = "toyota_midnight_black",
        manufacturerId = "toyota",
        oemCode = "218",
        name = "Midnight Black Metallic (Attitude)",
        years = "2012–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF141821, flopHex = 0xFF07090D, highlightHex = 0xFF39455C,
        notableModels = "Tacoma, RAV4, Camry, Tundra, GR Corolla",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("tyt_218_jb", P.JET_BLACK, 74.0),
            t("tyt_218_bp", P.BLUE_PEARL, 12.0),
            t("tyt_218_fa", P.FINE_ALUMINUM, 8.0),
            t("tyt_218_ib", P.INDO_BLUE, 6.0)
        ),
        boothNote = "Blue sparkle pops hard under direct booth LED; lay smooth to avoid dull flop."
    ),
    FactoryPaintColor(
        id = "toyota_renaissance_red",
        manufacturerId = "toyota",
        oemCode = "3L2",
        name = "Renaissance Red",
        years = "1993–1998",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFC4141F, flopHex = 0xFF7D0910, highlightHex = 0xFFEB3B46,
        notableModels = "Supra Mk4 (A80), MR2, Celica GT-Four",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("tyt_3l2_or", P.ORGANIC_RED, 60.0),
            t("tyt_3l2_mr", P.MAROON_RED, 16.0),
            t("tyt_3l2_ot", P.ORANGE_TONER, 12.0),
            t("tyt_3l2_ro", P.RED_OXIDE, 8.0),
            t("tyt_3l2_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Signature A80 Supra red. Spray over light red-oxide sealer for rich deep hue."
    ),
    FactoryPaintColor(
        id = "toyota_royal_sapphire_pearl",
        manufacturerId = "toyota",
        oemCode = "8L5",
        name = "Royal Sapphire Pearl",
        years = "1995–1998",
        isClassic = true,
        finishType = FinishType.PEARL,
        faceHex = 0xFF0A4396, flopHex = 0xFF061B4A, highlightHex = 0xFF3378E0,
        notableModels = "Supra Mk4 (RSP), SC300",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Premium Clear",
        components = listOf(
            t("tyt_rsp_pb", P.PHTHALO_BLUE, 34.0),
            t("tyt_rsp_ib", P.INDO_BLUE, 26.0),
            t("tyt_rsp_bp", P.BLUE_PEARL, 21.0),
            t("tyt_rsp_vt", P.VIOLET_TONER, 10.0),
            t("tyt_rsp_fa", P.FINE_ALUMINUM, 9.0)
        ),
        boothNote = "Rare collectors' JDM code. Violet toner gives crisp twilight flop under halogen lights."
    ),
    FactoryPaintColor(
        id = "toyota_lunar_rock",
        manufacturerId = "toyota",
        oemCode = "6X3",
        name = "Lunar Rock",
        years = "2020–2024",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF96A69E, flopHex = 0xFF697870, highlightHex = 0xFFB8C7BF,
        notableModels = "Tacoma TRD Pro, 4Runner, Tundra, RAV4",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("tyt_lr_w", P.HIGH_STRENGTH_WHITE, 64.0),
            t("tyt_lr_jb", P.JET_BLACK, 18.0),
            t("tyt_lr_pg", P.PHTHALO_GREEN, 9.0),
            t("tyt_lr_yo", P.YELLOW_OXIDE, 6.0),
            t("tyt_lr_mb", P.MIXING_BINDER, 3.0)
        ),
        boothNote = "De-saturated sage grey that shifts green under overcast skies and stone-grey in sun."
    ),
    FactoryPaintColor(
        id = "toyota_speedway_blue",
        manufacturerId = "toyota",
        oemCode = "8R3",
        name = "Speedway Blue Metallic",
        years = "2005–2015",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF145DA0, flopHex = 0xFF0A2E57, highlightHex = 0xFF479AE8,
        notableModels = "Tacoma X-Runner, FJ Cruiser, Corolla XRS",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("tyt_8r3_pb", P.PHTHALO_BLUE, 34.0),
            t("tyt_8r3_fa", P.FINE_ALUMINUM, 26.0),
            t("tyt_8r3_bp", P.BLUE_PEARL, 20.0),
            t("tyt_8r3_cb", P.COBALT_BLUE, 14.0),
            t("tyt_8r3_mb", P.MIXING_BINDER, 6.0)
        ),
        boothNote = "Vivid mid-blue metallic; keep air pressure at 26 PSI to maintain bright face flop."
    ),
    FactoryPaintColor(
        id = "lexus_structural_blue",
        manufacturerId = "toyota",
        oemCode = "8Y0",
        name = "Structural Blue",
        years = "2018–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFF0055C4, flopHex = 0xFF001C52, highlightHex = 0xFF3DA2FF,
        notableModels = "Lexus LC 500 Inspiration Series",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base + Pearl Mid", clearcoatRatioLabel = "4:1:1 Show Clear",
        components = listOf(
            t("tyt_sb_bp", P.BLUE_PEARL, 40.0),
            t("tyt_sb_pb", P.PHTHALO_BLUE, 24.0),
            t("tyt_sb_cb", P.COBALT_BLUE, 14.0),
            t("tyt_sb_fa", P.FINE_ALUMINUM, 10.0),
            t("tyt_sb_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "Morpho-butterfly inspired optical blue. Demands ultra-even air pressure (24 PSI)."
    ),

    // ===== HONDA / ACURA =====
    FactoryPaintColor(
        id = "honda_championship_white",
        manufacturerId = "honda",
        oemCode = "NH-0",
        name = "Championship White",
        years = "1992–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFECE9DA, flopHex = 0xFFCFCBB8, highlightHex = 0xFFF7F5EB,
        notableModels = "NSX Type R, Integra Type R, Civic Type R FL5",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("hnd_nh0_w", P.HIGH_STRENGTH_WHITE, 84.5),
            t("hnd_nh0_yo", P.YELLOW_OXIDE, 9.5),
            t("hnd_nh0_ly", P.LEMON_YELLOW, 2.5),
            t("hnd_nh0_tb", P.TRACE_BLACK, 1.5),
            t("hnd_nh0_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Heritage 1965 RA272 F1 ivory-white. Slightly warmer than Ford Wimbledon White."
    ),
    FactoryPaintColor(
        id = "honda_berlina_black",
        manufacturerId = "honda",
        oemCode = "NH-547",
        name = "Berlina Black",
        years = "1991–2009",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF0E1014, flopHex = 0xFF050608, highlightHex = 0xFF2B2F36,
        notableModels = "S2000 AP1/AP2, NSX NA1/NA2, Civic Si",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("hnd_547_jb", P.JET_BLACK, 94.0),
            t("hnd_547_ib", P.INDO_BLUE, 2.0),
            t("hnd_547_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Classic deep glossy Honda solid black; watch soft clearcoat swirl sensitivity when buffing."
    ),
    FactoryPaintColor(
        id = "honda_rallye_red",
        manufacturerId = "honda",
        oemCode = "R-513",
        name = "Rallye Red",
        years = "2006–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFCC1820, flopHex = 0xFF820A10, highlightHex = 0xFFF23F47,
        notableModels = "Civic Type R, Civic Si, Accord Sport",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 UV Clear",
        components = listOf(
            t("hnd_513_or", P.ORGANIC_RED, 64.0),
            t("hnd_513_ot", P.ORANGE_TONER, 14.0),
            t("hnd_513_mr", P.MAROON_RED, 10.0),
            t("hnd_513_ro", P.RED_OXIDE, 8.0),
            t("hnd_513_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "High-chroma collision standard red; spray light grey-pink sealer underneath."
    ),
    FactoryPaintColor(
        id = "honda_midnight_pearl",
        manufacturerId = "honda",
        oemCode = "PB-73P",
        name = "Midnight Pearl",
        years = "1995–1996",
        isClassic = true,
        finishType = FinishType.PEARL,
        faceHex = 0xFF281A3D, flopHex = 0xFF0D0814, highlightHex = 0xFF6B4799,
        notableModels = "Acura NSX, Honda Civic EK, S2000 JDM",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("hnd_pb73_jb", P.JET_BLACK, 44.0),
            t("hnd_pb73_vt", P.VIOLET_TONER, 28.0),
            t("hnd_pb73_mt", P.MAGENTA_TONER, 10.0),
            t("hnd_pb73_bp", P.BLUE_PEARL, 10.0),
            t("hnd_pb73_fa", P.FINE_ALUMINUM, 8.0)
        ),
        boothNote = "Rare collector NSX pearl that reads deep obsidian in overcast light and royal violet in sun."
    ),
    FactoryPaintColor(
        id = "honda_phoenix_yellow",
        manufacturerId = "honda",
        oemCode = "Y-56",
        name = "Phoenix Yellow",
        years = "2000–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFE6C200, flopHex = 0xFFA68600, highlightHex = 0xFFFFE042,
        notableModels = "Integra Type R DC2, Civic Type R FK8 LE",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 UV Clear",
        components = listOf(
            t("hnd_y56_ly", P.LEMON_YELLOW, 62.0),
            t("hnd_y56_yo", P.YELLOW_OXIDE, 20.0),
            t("hnd_y56_w", P.HIGH_STRENGTH_WHITE, 12.0),
            t("hnd_y56_yg", P.YELLOW_GREEN, 2.5),
            t("hnd_y56_mb", P.MIXING_BINDER, 3.5)
        ),
        boothNote = "Spray bright white sealer under Y-56; yellows lose brightness quickly over grey primer."
    ),
    FactoryPaintColor(
        id = "honda_electron_blue",
        manufacturerId = "honda",
        oemCode = "B-95P",
        name = "Electron Blue Pearl",
        years = "1999–2001",
        isClassic = true,
        finishType = FinishType.PEARL,
        faceHex = 0xFF0A66C2, flopHex = 0xFF052E6E, highlightHex = 0xFF4CA3FF,
        notableModels = "Civic Si EM1, Prelude SH",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("hnd_ebp_pb", P.PHTHALO_BLUE, 38.0),
            t("hnd_ebp_bp", P.BLUE_PEARL, 24.0),
            t("hnd_ebp_cb", P.COBALT_BLUE, 18.0),
            t("hnd_ebp_vt", P.VIOLET_TONER, 10.0),
            t("hnd_ebp_fa", P.FINE_ALUMINUM, 10.0)
        ),
        boothNote = "Iconic 90s JDM pearl blue. Use a soft orientation drop coat to eliminate mottling."
    ),
    FactoryPaintColor(
        id = "honda_sonic_gray_pearl",
        manufacturerId = "honda",
        oemCode = "NH-877P",
        name = "Sonic Gray Pearl",
        years = "2017–2025",
        isClassic = false,
        finishType = FinishType.PEARL,
        faceHex = 0xFF707D82, flopHex = 0xFF424B50, highlightHex = 0xFF9EB5BD,
        notableModels = "Civic Type R, Civic Hatchback, Accord",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("hnd_sgp_w", P.HIGH_STRENGTH_WHITE, 52.0),
            t("hnd_sgp_jb", P.JET_BLACK, 23.0),
            t("hnd_sgp_gp", P.GREEN_PEARL, 11.0),
            t("hnd_sgp_bp", P.BLUE_PEARL, 8.0),
            t("hnd_sgp_pg", P.PHTHALO_GREEN, 6.0)
        ),
        boothNote = "Subtle green/teal pearl sparkles in direct sunlight over a cool industrial grey."
    ),
    FactoryPaintColor(
        id = "acura_long_beach_blue",
        manufacturerId = "honda",
        oemCode = "B-510P",
        name = "Long Beach Blue Pearl",
        years = "2002–2022",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFF007EA7, flopHex = 0xFF003B59, highlightHex = 0xFF33B8DE,
        notableModels = "Acura NSX NA2 & NC1 Type S",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base + Pearl", clearcoatRatioLabel = "4:1:1 Show Clear",
        components = listOf(
            t("hnd_lbb_pb", P.PHTHALO_BLUE, 34.0),
            t("hnd_lbb_pg", P.PHTHALO_GREEN, 16.0),
            t("hnd_lbb_bp", P.BLUE_PEARL, 24.0),
            t("hnd_lbb_fa", P.FINE_ALUMINUM, 14.0),
            t("hnd_lbb_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "High-chroma teal-blue NSX halo finish; keep gun distance consistent at 6 inches."
    ),

    // ===== NISSAN / DATSUN =====
    FactoryPaintColor(
        id = "nissan_bayside_blue",
        manufacturerId = "nissan",
        oemCode = "TV2",
        name = "Bayside Blue Metallic",
        years = "1999–2025",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF0B5EB8, flopHex = 0xFF04265C, highlightHex = 0xFF4CA2FF,
        notableModels = "Skyline GT-R R34, R35 GT-R 50th",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("nsn_tv2_pb", P.PHTHALO_BLUE, 36.0),
            t("nsn_tv2_bp", P.BLUE_PEARL, 24.0),
            t("nsn_tv2_fa", P.FINE_ALUMINUM, 20.0),
            t("nsn_tv2_ib", P.INDO_BLUE, 12.0),
            t("nsn_tv2_mb", P.MIXING_BINDER, 8.0)
        ),
        boothNote = "One of JDM's most famous blues. Bright metallic flop pops on crisp body creases."
    ),
    FactoryPaintColor(
        id = "nissan_midnight_purple_ii",
        manufacturerId = "nissan",
        oemCode = "LV4",
        name = "Midnight Purple II",
        years = "1999–2000",
        isClassic = true,
        finishType = FinishType.COLOR_SHIFT,
        faceHex = 0xFF3E1E5C, flopHex = 0xFF142E2E, highlightHex = 0xFF9C4D8C,
        notableModels = "Skyline GT-R R34 V-Spec",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Show Clear",
        components = listOf(
            t("nsn_lv4_vt", P.VIOLET_TONER, 28.0),
            t("nsn_lv4_gp", P.GREEN_PEARL, 21.0),
            t("nsn_lv4_rx", P.RED_XIRALLIC, 16.0),
            t("nsn_lv4_jb", P.JET_BLACK, 18.0),
            t("nsn_lv4_mb", P.MIXING_BINDER, 17.0)
        ),
        boothNote = "Multi-pigment chromaflip over deep black sealer. Blend entire panel edges cleanly."
    ),
    FactoryPaintColor(
        id = "nissan_millennium_jade",
        manufacturerId = "nissan",
        oemCode = "JW0",
        name = "Millennium Jade Metallic",
        years = "2002",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF7B856E, flopHex = 0xFF424A38, highlightHex = 0xFFA4B094,
        notableModels = "R34 GT-R V-Spec II Nür, R35 T-Spec",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("nsn_jw0_fa", P.FINE_ALUMINUM, 42.0),
            t("nsn_jw0_gp", P.GREEN_PEARL, 18.0),
            t("nsn_jw0_yo", P.YELLOW_OXIDE, 16.0),
            t("nsn_jw0_pg", P.PHTHALO_GREEN, 12.0),
            t("nsn_jw0_jb", P.JET_BLACK, 12.0)
        ),
        boothNote = "Ultra-refined olive-champagne metallic. Keep metallic orientation dead-flat."
    ),
    FactoryPaintColor(
        id = "nissan_gun_metallic",
        manufacturerId = "nissan",
        oemCode = "KAD",
        name = "Gun Metallic",
        years = "2010–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF4D5258, flopHex = 0xFF23272B, highlightHex = 0xFF818A94,
        notableModels = "GT-R R35, 370Z, Frontier, Altima, Z",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("nsn_kad_jb", P.JET_BLACK, 44.0),
            t("nsn_kad_fa", P.FINE_ALUMINUM, 34.0),
            t("nsn_kad_ca", P.COARSE_ALUMINUM, 12.0),
            t("nsn_kad_ib", P.INDO_BLUE, 6.0),
            t("nsn_kad_yo", P.YELLOW_OXIDE, 4.0)
        ),
        boothNote = "Nissan's highest-volume dark grey metallic; double-check variant chip for flake coarseness."
    ),
    FactoryPaintColor(
        id = "nissan_super_black",
        manufacturerId = "nissan",
        oemCode = "KH3",
        name = "Super Black / Black Obsidian",
        years = "1989–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF0C0E11, flopHex = 0xFF030406, highlightHex = 0xFF292E36,
        notableModels = "300ZX, 240SX, Skyline, 350Z, Infiniti G35",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("nsn_kh3_jb", P.JET_BLACK, 96.0),
            t("nsn_kh3_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Pure jet-black non-metallic used across 35+ years of Nissan & Infiniti."
    ),
    FactoryPaintColor(
        id = "nissan_lemans_sunset",
        manufacturerId = "nissan",
        oemCode = "A17 / EY0",
        name = "Le Mans Sunset Metallic",
        years = "2003–2007",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFFD96B1C, flopHex = 0xFF7D3404, highlightHex = 0xFFFFAA52,
        notableModels = "350Z (Z33), Murano, Rogue",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("nsn_a17_ot", P.ORANGE_TONER, 44.0),
            t("nsn_a17_gp", P.GOLD_PEARL, 24.0),
            t("nsn_a17_fa", P.FINE_ALUMINUM, 18.0),
            t("nsn_a17_ro", P.RED_OXIDE, 9.0),
            t("nsn_a17_mb", P.MIXING_BINDER, 5.0)
        ),
        boothNote = "Signature 350Z launch burnt copper-orange; spray wet even overlap over G4 sealer."
    ),
    FactoryPaintColor(
        id = "nissan_safari_gold",
        manufacturerId = "nissan",
        oemCode = "920",
        name = "Safari Gold Metallic",
        years = "1970–1973",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFFC79B32, flopHex = 0xFF7A560B, highlightHex = 0xFFEDCA6B,
        notableModels = "Datsun 240Z (Fairlady Z S30)",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("nsn_sg_fa", P.COARSE_ALUMINUM, 38.0),
            t("nsn_sg_yo", P.YELLOW_OXIDE, 32.0),
            t("nsn_sg_ly", P.LEMON_YELLOW, 14.0),
            t("nsn_sg_ro", P.RED_OXIDE, 9.0),
            t("nsn_sg_jb", P.JET_BLACK, 7.0)
        ),
        boothNote = "Vintage rally Z-car classic. Warm golden-amber flop under late afternoon light."
    ),

    // ===== MITSUBISHI =====
    FactoryPaintColor(
        id = "mitsu_octane_blue",
        manufacturerId = "mitsubishi",
        oemCode = "T70",
        name = "Octane Blue Pearl",
        years = "2008–2015",
        isClassic = false,
        finishType = FinishType.PEARL,
        faceHex = 0xFF0A4EA8, flopHex = 0xFF042252, highlightHex = 0xFF4292FF,
        notableModels = "Lancer Evolution X, Ralliart",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("mit_t70_pb", P.PHTHALO_BLUE, 38.0),
            t("mit_t70_bp", P.BLUE_PEARL, 24.0),
            t("mit_t70_ib", P.INDO_BLUE, 16.0),
            t("mit_t70_fa", P.FINE_ALUMINUM, 14.0),
            t("mit_t70_vt", P.VIOLET_TONER, 8.0)
        ),
        boothNote = "Evo X signature pearl; slightly deeper and less teal than Subaru WR Blue."
    ),
    FactoryPaintColor(
        id = "mitsu_rally_red",
        manufacturerId = "mitsubishi",
        oemCode = "P26 / P85",
        name = "Rally Red Metallic",
        years = "2003–2015",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFCC141B, flopHex = 0xFF7A080C, highlightHex = 0xFFF23B42,
        notableModels = "Lancer Evo VIII / IX / X, Eclipse",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("mit_p26_or", P.ORGANIC_RED, 64.0),
            t("mit_p26_ot", P.ORANGE_TONER, 16.0),
            t("mit_p26_mr", P.MAROON_RED, 10.0),
            t("mit_p26_ro", P.RED_OXIDE, 6.0),
            t("mit_p26_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "P26 is vivid non-metallic; P85 adds slight deep metallic cast on Evo VIII."
    ),
    FactoryPaintColor(
        id = "mitsu_wicked_white",
        manufacturerId = "mitsubishi",
        oemCode = "W37",
        name = "Wicked White",
        years = "2003–2015",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF4F6F9, flopHex = 0xFFD9DEE6, highlightHex = 0xFFFFFFFF,
        notableModels = "Lancer Evo VIII / IX / X",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("mit_w37_w", P.HIGH_STRENGTH_WHITE, 94.0),
            t("mit_w37_tb", P.TRACE_BLACK, 2.0),
            t("mit_w37_pb", P.PHTHALO_BLUE, 1.0),
            t("mit_w37_yo", P.YELLOW_OXIDE, 1.0),
            t("mit_w37_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Clean cool JDM white. Inspect older bumper plastics carefully for UV yellowing."
    ),
    FactoryPaintColor(
        id = "mitsu_apex_silver",
        manufacturerId = "mitsubishi",
        oemCode = "A31",
        name = "Apex Silver Metallic",
        years = "2003–2015",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFFB8BFC7, flopHex = 0xFF7A828C, highlightHex = 0xFFE3E8EE,
        notableModels = "Lancer Evo VIII / IX / X, Outlander",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("mit_a31_fa", P.FINE_ALUMINUM, 56.0),
            t("mit_a31_ca", P.COARSE_ALUMINUM, 24.0),
            t("mit_a31_tw", P.TRANSPARENT_WHITE, 10.0),
            t("mit_a31_tb", P.TRACE_BLACK, 6.0),
            t("mit_a31_ib", P.INDO_BLUE, 4.0)
        ),
        boothNote = "Clean cool bright silver. Requires orientation mist drop coat on broad hoods."
    ),

    // ===== SUBARU =====
    FactoryPaintColor(
        id = "subaru_wr_blue",
        manufacturerId = "subaru",
        oemCode = "02C / K7X",
        name = "World Rally Blue Pearl",
        years = "2001–2025",
        isClassic = true,
        finishType = FinishType.PEARL,
        faceHex = 0xFF0E4FA8, flopHex = 0xFF07235C, highlightHex = 0xFF428BF5,
        notableModels = "Impreza WRX / STI, BRZ",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("sub_02c_pb", P.PHTHALO_BLUE, 38.0),
            t("sub_02c_ib", P.INDO_BLUE, 21.0),
            t("sub_02c_bp", P.BLUE_PEARL, 20.0),
            t("sub_02c_fa", P.FINE_ALUMINUM, 14.0),
            t("sub_02c_vt", P.VIOLET_TONER, 7.0)
        ),
        boothNote = "Iconic WRC heritage finish. Modern K7X runs slightly brighter than 2002–2014 02C."
    ),
    FactoryPaintColor(
        id = "subaru_sonic_yellow",
        manufacturerId = "subaru",
        oemCode = "14L",
        name = "Sonic Yellow",
        years = "2003",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF2C900, flopHex = 0xFFB08D00, highlightHex = 0xFFFFE559,
        notableModels = "Impreza WRX Bugeye",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("sub_sy_ly", P.LEMON_YELLOW, 70.0),
            t("sub_sy_w", P.HIGH_STRENGTH_WHITE, 18.0),
            t("sub_sy_yo", P.YELLOW_OXIDE, 9.0),
            t("sub_sy_mb", P.MIXING_BINDER, 3.0)
        ),
        boothNote = "High-visibility solid yellow requiring pure white sealer for uniform panel tone."
    ),
    FactoryPaintColor(
        id = "subaru_cool_gray_khaki",
        manufacturerId = "subaru",
        oemCode = "PAF",
        name = "Cool Gray Khaki",
        years = "2018–2023",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF7B9AA8, flopHex = 0xFF4F6975, highlightHex = 0xFFA2BEC9,
        notableModels = "Crosstrek, WRX Series.Gray",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("sub_cgk_w", P.HIGH_STRENGTH_WHITE, 64.0),
            t("sub_cgk_pb", P.PHTHALO_BLUE, 16.0),
            t("sub_cgk_jb", P.JET_BLACK, 13.0),
            t("sub_cgk_yo", P.YELLOW_OXIDE, 4.0),
            t("sub_cgk_mb", P.MIXING_BINDER, 3.0)
        ),
        boothNote = "Pastel glacier blue-grey solid. Blend adjacent fenders under neutral 5000K booth LED."
    ),

    // ===== MAZDA =====
    FactoryPaintColor(
        id = "mazda_soul_red_crystal",
        manufacturerId = "mazda",
        oemCode = "46V",
        name = "Soul Red Crystal Metallic",
        years = "2017–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFAB0D1E, flopHex = 0xFF3E030A, highlightHex = 0xFFF2293C,
        notableModels = "MX-5 Miata ND, Mazda3, CX-5, RX-Vision",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Ground + Trans Red", clearcoatRatioLabel = "4:1:1 Ultra-Gloss Clear",
        components = listOf(
            t("mzd_46v_ca", P.COARSE_ALUMINUM, 26.0),
            t("mzd_46v_mr", P.MAROON_RED, 28.0),
            t("mzd_46v_or", P.ORGANIC_RED, 20.0),
            t("mzd_46v_rx", P.RED_XIRALLIC, 14.0),
            t("mzd_46v_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "Takuminuri 3-stage effect: translucent red-tinted clear over ultra-bright aluminum base."
    ),
    FactoryPaintColor(
        id = "mazda_sunburst_yellow",
        manufacturerId = "mazda",
        oemCode = "HZ",
        name = "Sunburst Yellow",
        years = "1992–1993",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFFFD000, flopHex = 0xFFBA9200, highlightHex = 0xFFFFE666,
        notableModels = "MX-5 Miata NA, RX-7 FD3S",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("mzd_hz_ly", P.LEMON_YELLOW, 72.0),
            t("mzd_hz_yo", P.YELLOW_OXIDE, 12.0),
            t("mzd_hz_w", P.HIGH_STRENGTH_WHITE, 12.0),
            t("mzd_hz_ot", P.ORANGE_TONER, 4.0)
        ),
        boothNote = "Iconic FD RX-7 yellow; keep base thin and even over white primer to prevent striping."
    ),
    FactoryPaintColor(
        id = "mazda_montego_blue",
        manufacturerId = "mazda",
        oemCode = "M8",
        name = "Montego Blue Mica",
        years = "1993–1996",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF0A4D5E, flopHex = 0xFF031F29, highlightHex = 0xFF288FA3,
        notableModels = "RX-7 FD3S, MX-5 Miata",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("mzd_m8_pg", P.PHTHALO_GREEN, 30.0),
            t("mzd_m8_pb", P.PHTHALO_BLUE, 28.0),
            t("mzd_m8_fa", P.FINE_ALUMINUM, 20.0),
            t("mzd_m8_gp", P.GREEN_PEARL, 12.0),
            t("mzd_m8_jb", P.JET_BLACK, 10.0)
        ),
        boothNote = "Classic 90s emerald-teal mica; swings sharply from dark navy to rich sea-green."
    ),

    // ===== HYUNDAI / KIA / GENESIS =====
    FactoryPaintColor(
        id = "hyundai_perf_blue",
        manufacturerId = "hyundai",
        oemCode = "SNG / NGTF",
        name = "Performance Blue (N-Line)",
        years = "2018–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF6DA6D6, flopHex = 0xFF3E709C, highlightHex = 0xFF9AC9F2,
        notableModels = "Elantra N, Veloster N, Ioniq 5 N",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("hyu_sng_w", P.HIGH_STRENGTH_WHITE, 52.0),
            t("hyu_sng_cb", P.COBALT_BLUE, 34.0),
            t("hyu_sng_pb", P.PHTHALO_BLUE, 9.0),
            t("hyu_sng_mb", P.MIXING_BINDER, 5.0)
        ),
        boothNote = "Signature Hyundai N division pastel powder blue solid. Spray over white sealer."
    ),
    FactoryPaintColor(
        id = "hyundai_cyber_gray",
        manufacturerId = "hyundai",
        oemCode = "C5G",
        name = "Cyber Gray Metallic",
        years = "2021–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF8C9298, flopHex = 0xFF565B61, highlightHex = 0xFFBDC4CC,
        notableModels = "Ioniq 5, Elantra N, Sonata N-Line",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("hyu_c5g_fa", P.FINE_ALUMINUM, 46.0),
            t("hyu_c5g_w", P.HIGH_STRENGTH_WHITE, 26.0),
            t("hyu_c5g_jb", P.JET_BLACK, 20.0),
            t("hyu_c5g_pb", P.PHTHALO_BLUE, 4.0),
            t("hyu_c5g_yo", P.YELLOW_OXIDE, 4.0)
        ),
        boothNote = "Bright silver-primer modern metallic; avoid dry spots on large sculpted doors."
    ),
    FactoryPaintColor(
        id = "genesis_uyuni_white",
        manufacturerId = "hyundai",
        oemCode = "UYH",
        name = "Uyuni White Pearl",
        years = "2019–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFF2F3F2, flopHex = 0xFFCFD2CF, highlightHex = 0xFFFFFFFF,
        notableModels = "Genesis GV70, GV80, G70, G90",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base + Pearl", clearcoatRatioLabel = "4:1:1 UV Clear",
        components = listOf(
            t("gen_uyh_w", P.HIGH_STRENGTH_WHITE, 68.0),
            t("gen_uyh_wp", P.WHITE_PEARL, 22.0),
            t("gen_uyh_gp", P.GOLD_PEARL, 3.0),
            t("gen_uyh_mb", P.MIXING_BINDER, 7.0)
        ),
        boothNote = "Clean luxury salt-flat white pearl; shoot a spray-out card at 2 vs 3 pearl passes."
    )
)
