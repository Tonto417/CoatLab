package com.example.data.catalog

import com.example.data.model.CanonicalPigment as P
import com.example.data.model.FactoryPaintColor
import com.example.data.model.FinishType
import com.example.data.model.TonerComponent

private fun t(id: String, pigment: P, parts: Double) = TonerComponent(id = id, pigment = pigment, baseParts = parts)

internal val americanMuscleColors: List<FactoryPaintColor> = listOf(
    // ===== FORD (Classic & Modern + Daily Collision) =====
    FactoryPaintColor(
        id = "ford_wimbledon_white",
        manufacturerId = "ford",
        oemCode = "M / 8310",
        name = "Wimbledon White",
        years = "1964–1973",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFEFECE0, flopHex = 0xFFD9D4C2, highlightHex = 0xFFFBF9F2,
        notableModels = "Mustang GT, Shelby GT350, Bronco",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("frd_ww_w", P.HIGH_STRENGTH_WHITE, 82.0),
            t("frd_ww_yo", P.YELLOW_OXIDE, 11.5),
            t("frd_ww_b", P.TRACE_BLACK, 3.0),
            t("frd_ww_ro", P.RED_OXIDE, 1.5),
            t("frd_ww_m", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Warm cream-white iconic on first-gen Shelbys. Do not tint with bright blue-white."
    ),
    FactoryPaintColor(
        id = "ford_oxford_white",
        manufacturerId = "ford",
        oemCode = "YZ / Z1",
        name = "Oxford White",
        years = "1990–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF2F4F7, flopHex = 0xFFD6DCE2, highlightHex = 0xFFFFFFFF,
        notableModels = "F-150, Mustang, Explorer, Transit",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("frd_yz_w", P.HIGH_STRENGTH_WHITE, 93.5),
            t("frd_yz_yo", P.YELLOW_OXIDE, 2.2),
            t("frd_yz_tb", P.TRACE_BLACK, 1.8),
            t("frd_yz_pb", P.PHTHALO_BLUE, 0.5),
            t("frd_yz_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Ford's #1 collision fleet white across 35+ years. Check yellow vs blue variant cards."
    ),
    FactoryPaintColor(
        id = "ford_shadow_black",
        manufacturerId = "ford",
        oemCode = "G1",
        name = "Shadow Black",
        years = "2016–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF0E1014, flopHex = 0xFF050608, highlightHex = 0xFF2B3038,
        notableModels = "Mustang GT, F-150, Bronco, Explorer",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("frd_g1_jb", P.JET_BLACK, 92.0),
            t("frd_g1_ib", P.INDO_BLUE, 3.0),
            t("frd_g1_tw", P.TRANSPARENT_WHITE, 1.0),
            t("frd_g1_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Deep non-metallic jet black. Seal with G6 dark grey sealer for fast 2-coat coverage."
    ),
    FactoryPaintColor(
        id = "ford_grabber_blue",
        manufacturerId = "ford",
        oemCode = "J / CI",
        name = "Grabber Blue",
        years = "1969–2024",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF00A3E0, flopHex = 0xFF0077B3, highlightHex = 0xFF53C9F5,
        notableModels = "Boss 302, Mach 1, Mustang GT",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("frd_gb_cb", P.COBALT_BLUE, 44.0),
            t("frd_gb_w", P.HIGH_STRENGTH_WHITE, 31.0),
            t("frd_gb_pb", P.PHTHALO_BLUE, 16.0),
            t("frd_gb_pg", P.PHTHALO_GREEN, 5.0),
            t("frd_gb_m", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "High-chroma opaque blue. Spray over light grey sealer (G3) for full coverage in 3 coats."
    ),
    FactoryPaintColor(
        id = "ford_grabber_orange",
        manufacturerId = "ford",
        oemCode = "U / U3 / M3659",
        name = "Grabber Orange",
        years = "1970–2009",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF26D1D, flopHex = 0xFFB84208, highlightHex = 0xFFFF9852,
        notableModels = "Boss 302, Mach 1, S197 Mustang GT",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("frd_go_ot", P.ORANGE_TONER, 54.0),
            t("frd_go_ly", P.LEMON_YELLOW, 25.0),
            t("frd_go_or", P.ORGANIC_RED, 11.0),
            t("frd_go_w", P.HIGH_STRENGTH_WHITE, 10.0)
        ),
        boothNote = "Bright warm school-bus orange. Use white sealer underneath to avoid dulling coverage."
    ),
    FactoryPaintColor(
        id = "ford_highland_green",
        manufacturerId = "ford",
        oemCode = "PX / M3067",
        name = "Dark Highland Green Metallic",
        years = "1968–2020",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF143B2E, flopHex = 0xFF071A14, highlightHex = 0xFF2B6B54,
        notableModels = "Mustang GT Bullitt (1968, 2001, 2008, 2019)",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("frd_hg_pg", P.PHTHALO_GREEN, 38.0),
            t("frd_hg_jb", P.JET_BLACK, 28.0),
            t("frd_hg_fa", P.FINE_ALUMINUM, 18.0),
            t("frd_hg_yg", P.YELLOW_GREEN, 10.0),
            t("frd_hg_yo", P.YELLOW_OXIDE, 6.0)
        ),
        boothNote = "Legendary Bullitt movie green. Modern PX carries crisper aluminum sparkle than 1968 M3067."
    ),
    FactoryPaintColor(
        id = "ford_velocity_blue",
        manufacturerId = "ford",
        oemCode = "E7",
        name = "Velocity Blue Metallic",
        years = "2019–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF0057B8, flopHex = 0xFF002961, highlightHex = 0xFF3396FF,
        notableModels = "F-150 Raptor, Mustang, Bronco, Ranger",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 UV Clear",
        components = listOf(
            t("frd_e7_pb", P.PHTHALO_BLUE, 38.0),
            t("frd_e7_fa", P.FINE_ALUMINUM, 24.0),
            t("frd_e7_bp", P.BLUE_PEARL, 18.0),
            t("frd_e7_cb", P.COBALT_BLUE, 14.0),
            t("frd_e7_mb", P.MIXING_BINDER, 6.0)
        ),
        boothNote = "Clean electric metallic blue; apply drop coat evenly to lock aluminum flop."
    ),
    FactoryPaintColor(
        id = "ford_mystichrome",
        manufacturerId = "ford",
        oemCode = "G6 / CY",
        name = "Mystichrome Metallic",
        years = "2004",
        isClassic = false,
        finishType = FinishType.COLOR_SHIFT,
        faceHex = 0xFF1F6B75, flopHex = 0xFF4B2870, highlightHex = 0xFF3FA38E,
        notableModels = "SVT Mustang Cobra Terminator",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("frd_mc_bp", P.BLUE_PEARL, 28.0),
            t("frd_mc_gp", P.GREEN_PEARL, 22.0),
            t("frd_mc_vt", P.VIOLET_TONER, 16.0),
            t("frd_mc_jb", P.JET_BLACK, 14.0),
            t("frd_mc_mb", P.MIXING_BINDER, 20.0)
        ),
        boothNote = "Apply strictly over jet-black ground coat. Overlap 75% to prevent zebra banding."
    ),
    FactoryPaintColor(
        id = "ford_kona_blue",
        manufacturerId = "ford",
        oemCode = "L6",
        name = "Kona Blue Metallic",
        years = "2010–2020",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF102A63, flopHex = 0xFF0A1433, highlightHex = 0xFF2855A8,
        notableModels = "Mustang GT, Shelby GT500, Taurus SHO",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("frd_kb_ib", P.INDO_BLUE, 42.0),
            t("frd_kb_vt", P.VIOLET_TONER, 18.0),
            t("frd_kb_fa", P.FINE_ALUMINUM, 17.0),
            t("frd_kb_bp", P.BLUE_PEARL, 11.0),
            t("frd_kb_jb", P.JET_BLACK, 12.0)
        ),
        boothNote = "Finish with a light mist drop coat at +3 PSI to orient fine aluminum and blue pearl."
    ),
    FactoryPaintColor(
        id = "ford_area_51",
        manufacturerId = "ford",
        oemCode = "KU",
        name = "Area 51",
        years = "2021–2024",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF5D7A8C, flopHex = 0xFF3E5663, highlightHex = 0xFF7B98A8,
        notableModels = "Bronco, Maverick, Bronco Sport",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("frd_a51_w", P.HIGH_STRENGTH_WHITE, 56.0),
            t("frd_a51_pb", P.PHTHALO_BLUE, 18.0),
            t("frd_a51_jb", P.JET_BLACK, 14.0),
            t("frd_a51_pg", P.PHTHALO_GREEN, 7.0),
            t("frd_a51_yo", P.YELLOW_OXIDE, 5.0)
        ),
        boothNote = "Muted slate-blue non-metallic. Watch yellow oxide balance carefully under daylight LED."
    ),
    FactoryPaintColor(
        id = "ford_lead_foot",
        manufacturerId = "ford",
        oemCode = "JX",
        name = "Lead Foot Gray",
        years = "2018–2021",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF5E666B, flopHex = 0xFF3B4145, highlightHex = 0xFF7F888F,
        notableModels = "F-150 Raptor, Mustang Mach 1 / GT350",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("frd_jx_w", P.HIGH_STRENGTH_WHITE, 54.0),
            t("frd_jx_jb", P.JET_BLACK, 34.0),
            t("frd_jx_yo", P.YELLOW_OXIDE, 6.0),
            t("frd_jx_pb", P.PHTHALO_BLUE, 4.0),
            t("frd_jx_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Dark tactical wet-primer grey; cooler and darker than Dodge Destroyer Grey."
    ),
    FactoryPaintColor(
        id = "ford_rapid_red",
        manufacturerId = "ford",
        oemCode = "D4",
        name = "Rapid Red Metallic Tinted Clear",
        years = "2020–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFF9E1324, flopHex = 0xFF4D0711, highlightHex = 0xFFD9263C,
        notableModels = "F-150, Mustang Mach-E, Explorer ST",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base & Mid-Coat", clearcoatRatioLabel = "4:1:1 UV Clear",
        components = listOf(
            t("frd_rr_or", P.ORGANIC_RED, 34.0),
            t("frd_rr_mr", P.MAROON_RED, 28.0),
            t("frd_rr_rx", P.RED_XIRALLIC, 14.0),
            t("frd_rr_ca", P.COARSE_ALUMINUM, 12.0),
            t("frd_rr_mb", P.MIXING_BINDER, 12.0)
        ),
        boothNote = "Tri-coat system: build a let-down card at 1, 2, and 3 mid-coats to lock edge blend."
    ),

    // ===== CHEVROLET / GM (Classic & Modern + Collision Standards) =====
    FactoryPaintColor(
        id = "gm_summit_white",
        manufacturerId = "gm",
        oemCode = "GAZ / WA8624",
        name = "Summit White / Olympic White",
        years = "1986–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF3F5F7, flopHex = 0xFFD9DFE5, highlightHex = 0xFFFFFFFF,
        notableModels = "Silverado, Camaro, Tahoe, Colorado",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("gm_gaz_w", P.HIGH_STRENGTH_WHITE, 94.0),
            t("gm_gaz_tb", P.TRACE_BLACK, 2.0),
            t("gm_gaz_yo", P.YELLOW_OXIDE, 1.5),
            t("gm_gaz_pb", P.PHTHALO_BLUE, 0.5),
            t("gm_gaz_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Most sprayed GM collision white in North America. Compare bright vs cream variants."
    ),
    FactoryPaintColor(
        id = "gm_black_wa8555",
        manufacturerId = "gm",
        oemCode = "GBA / WA8555",
        name = "Onyx Black / Universal Black",
        years = "1985–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF0C0E12, flopHex = 0xFF040507, highlightHex = 0xFF282D36,
        notableModels = "Camaro, Corvette, Silverado, Impala",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("gm_8555_jb", P.JET_BLACK, 95.0),
            t("gm_8555_ib", P.INDO_BLUE, 1.5),
            t("gm_8555_mb", P.MIXING_BINDER, 3.5)
        ),
        boothNote = "GM's universal non-metallic black across 40 years of cars, trucks, and SUVs."
    ),
    FactoryPaintColor(
        id = "gm_hugger_orange",
        manufacturerId = "gm",
        oemCode = "72 / 4637",
        name = "Hugger Orange",
        years = "1969",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFFF5A1F, flopHex = 0xFFC73808, highlightHex = 0xFFFF834D,
        notableModels = "Camaro SS/Z28, Chevelle, Nova",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("gm_ho_ot", P.ORANGE_TONER, 58.0),
            t("gm_ho_ly", P.LEMON_YELLOW, 21.0),
            t("gm_ho_or", P.ORGANIC_RED, 13.0),
            t("gm_ho_w", P.HIGH_STRENGTH_WHITE, 8.0)
        ),
        boothNote = "Transparent oranges hide slowly—spray white or bright pink-grey sealer underneath."
    ),
    FactoryPaintColor(
        id = "gm_lemans_blue",
        manufacturerId = "gm",
        oemCode = "71 / WA3962",
        name = "LeMans Blue Metallic",
        years = "1968–2007",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF14528E, flopHex = 0xFF08274D, highlightHex = 0xFF4790D6,
        notableModels = "Camaro SS, Chevelle, Corvette C6",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("gm_lm_fa", P.FINE_ALUMINUM, 38.0),
            t("gm_lm_pb", P.PHTHALO_BLUE, 29.0),
            t("gm_lm_ib", P.INDO_BLUE, 19.0),
            t("gm_lm_vt", P.VIOLET_TONER, 8.0),
            t("gm_lm_jb", P.JET_BLACK, 6.0)
        ),
        boothNote = "Iconic 60s Camaro/Chevelle metallic. Modern WA933L Corvette LeMans runs slightly deeper."
    ),
    FactoryPaintColor(
        id = "gm_electron_blue_c5",
        manufacturerId = "gm",
        oemCode = "21U / WA779J",
        name = "Electron Blue Metallic",
        years = "2002–2003",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF0A4DA6, flopHex = 0xFF042254, highlightHex = 0xFF428DF5,
        notableModels = "Corvette C5 Z06, Stingray Tribute",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("gm_eb_pb", P.PHTHALO_BLUE, 34.0),
            t("gm_eb_fa", P.FINE_ALUMINUM, 26.0),
            t("gm_eb_bp", P.BLUE_PEARL, 20.0),
            t("gm_eb_vt", P.VIOLET_TONER, 12.0),
            t("gm_eb_ib", P.INDO_BLUE, 8.0)
        ),
        boothNote = "Electric C5 Corvette metallic; finish with fine aluminum orientation mist coat."
    ),
    FactoryPaintColor(
        id = "gm_millennium_yellow",
        manufacturerId = "gm",
        oemCode = "79 / WA423G",
        name = "Millennium Yellow Tricoat",
        years = "2000–2005",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFF7D117, flopHex = 0xFFBA9600, highlightHex = 0xFFFFEA66,
        notableModels = "Corvette C5 / C6 Z06",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base + Pearl Mid", clearcoatRatioLabel = "4:1:1 UV Show Clear",
        components = listOf(
            t("gm_my_ly", P.LEMON_YELLOW, 58.0),
            t("gm_my_w", P.HIGH_STRENGTH_WHITE, 16.0),
            t("gm_my_gp", P.GOLD_PEARL, 14.0),
            t("gm_my_yo", P.YELLOW_OXIDE, 6.0),
            t("gm_my_mb", P.MIXING_BINDER, 6.0)
        ),
        boothNote = "Requires clean white sealer underneath. Subtle gold tint-clear drives sunlight glow."
    ),
    FactoryPaintColor(
        id = "gm_torch_red",
        manufacturerId = "gm",
        oemCode = "70 / WA9075",
        name = "Torch Red",
        years = "1955–2025",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFCC121E, flopHex = 0xFF8C0811, highlightHex = 0xFFF03742,
        notableModels = "Corvette C4/C5/C6/C7/C8, Thunderbird",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("gm_tr_or", P.ORGANIC_RED, 64.0),
            t("gm_tr_ot", P.ORANGE_TONER, 18.0),
            t("gm_tr_tw", P.TRANSPARENT_WHITE, 9.0),
            t("gm_tr_mr", P.MAROON_RED, 5.0),
            t("gm_tr_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Classic bright sports-car red with slight orange cast; check flop against adjacent fascia."
    ),
    FactoryPaintColor(
        id = "gm_marina_blue",
        manufacturerId = "gm",
        oemCode = "976 / WA3508",
        name = "Marina Blue Metallic",
        years = "1966–1967",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF1D6AA8, flopHex = 0xFF0E3E69, highlightHex = 0xFF4F9ED9,
        notableModels = "Corvette Sting Ray, Chevelle SS 396",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("gm_mar_fa", P.FINE_ALUMINUM, 44.0),
            t("gm_mar_pb", P.PHTHALO_BLUE, 29.0),
            t("gm_mar_ib", P.INDO_BLUE, 14.0),
            t("gm_mar_tw", P.TRANSPARENT_WHITE, 9.0),
            t("gm_mar_jb", P.JET_BLACK, 4.0)
        ),
        boothNote = "Use medium reducer (DT870) and uniform 50% overlap to keep period-correct metallic lay."
    ),
    FactoryPaintColor(
        id = "gm_rapid_blue",
        manufacturerId = "gm",
        oemCode = "WA632D / GMO",
        name = "Rapid Blue",
        years = "2020–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF009CE8, flopHex = 0xFF0064A6, highlightHex = 0xFF4AC2FF,
        notableModels = "Corvette C8 Z06, Camaro ZL1",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("gm_rb_cb", P.COBALT_BLUE, 50.0),
            t("gm_rb_w", P.HIGH_STRENGTH_WHITE, 29.0),
            t("gm_rb_pb", P.PHTHALO_BLUE, 13.0),
            t("gm_rb_vt", P.VIOLET_TONER, 3.0),
            t("gm_rb_mb", P.MIXING_BINDER, 5.0)
        ),
        boothNote = "Ultra-vivid solid cyan-blue. Requires crisp white ground coat for punchy color saturation."
    ),
    FactoryPaintColor(
        id = "gm_red_mist",
        manufacturerId = "gm",
        oemCode = "WA245F / GPH",
        name = "Red Mist Metallic Tintcoat",
        years = "2021–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFF8E1420, flopHex = 0xFF3E050C, highlightHex = 0xFFC72C3A,
        notableModels = "Corvette C8 Stingray, Z06",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base + Tintcoat", clearcoatRatioLabel = "4:1:1 Premium Clear",
        components = listOf(
            t("gm_rm_mr", P.MAROON_RED, 34.0),
            t("gm_rm_or", P.ORGANIC_RED, 22.0),
            t("gm_rm_ca", P.COARSE_ALUMINUM, 18.0),
            t("gm_rm_gp", P.GOLD_PEARL, 10.0),
            t("gm_rm_rx", P.RED_XIRALLIC, 8.0),
            t("gm_rm_mb", P.MIXING_BINDER, 8.0)
        ),
        boothNote = "Gold pearl gives warm ember highlight at direct sun angle; keep mid-coat wet but light."
    ),

    // ===== DODGE / MOPAR (Classic High-Impact & Modern SRT) =====
    FactoryPaintColor(
        id = "mopar_plum_crazy",
        manufacturerId = "mopar",
        oemCode = "FC7 / PHG",
        name = "Plum Crazy / In-Violet",
        years = "1970–2023",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF5A2D82, flopHex = 0xFF280E42, highlightHex = 0xFF8D55BF,
        notableModels = "Dodge Charger, Challenger R/T, Plymouth 'Cuda",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("mpr_pc_vt", P.VIOLET_TONER, 42.0),
            t("mpr_pc_mt", P.MAGENTA_TONER, 20.0),
            t("mpr_pc_fa", P.FINE_ALUMINUM, 19.0),
            t("mpr_pc_ib", P.INDO_BLUE, 10.0),
            t("mpr_pc_bp", P.BLUE_PEARL, 9.0)
        ),
        boothNote = "Iconic High-Impact purple. Modern variants add fine blue pearl over metallic violet base."
    ),
    FactoryPaintColor(
        id = "mopar_b5_blue",
        manufacturerId = "mopar",
        oemCode = "B5 / PQD / FQD",
        name = "B5 Blue (Bright Blue Metallic)",
        years = "1968–2023",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF147AC4, flopHex = 0xFF073E6E, highlightHex = 0xFF54B3F7,
        notableModels = "Dodge Charger R/T, Road Runner, Hellcat",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("mpr_b5_fa", P.FINE_ALUMINUM, 38.0),
            t("mpr_b5_pb", P.PHTHALO_BLUE, 29.0),
            t("mpr_b5_cb", P.COBALT_BLUE, 18.0),
            t("mpr_b5_bp", P.BLUE_PEARL, 10.0),
            t("mpr_b5_mb", P.MIXING_BINDER, 5.0)
        ),
        boothNote = "Signature Mopar muscle metallic blue. Verify flake size between classic 1969 B5 vs PQD."
    ),
    FactoryPaintColor(
        id = "mopar_torred",
        manufacturerId = "mopar",
        oemCode = "PR3 / HR3",
        name = "TorRed",
        years = "1970–2023",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFD6201A, flopHex = 0xFF8C0D09, highlightHex = 0xFFFF4D45,
        notableModels = "Challenger SRT Hellcat, Charger Daytona",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("mpr_pr3_or", P.ORGANIC_RED, 61.0),
            t("mpr_pr3_ot", P.ORANGE_TONER, 23.0),
            t("mpr_pr3_w", P.HIGH_STRENGTH_WHITE, 7.0),
            t("mpr_pr3_mr", P.MAROON_RED, 5.0),
            t("mpr_pr3_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "High-Impact vibrant tomato-red; spray over light grey sealer for even chroma."
    ),
    FactoryPaintColor(
        id = "mopar_sublime",
        manufacturerId = "mopar",
        oemCode = "FJ5 / PFB",
        name = "Sublime Green / Limelight",
        years = "1970–2023",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFF7CB518, flopHex = 0xFF477304, highlightHex = 0xFFB0E048,
        notableModels = "Challenger T/A, Super Bee, Duster",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("mpr_sl_ly", P.LEMON_YELLOW, 51.0),
            t("mpr_sl_yg", P.YELLOW_GREEN, 24.0),
            t("mpr_sl_w", P.HIGH_STRENGTH_WHITE, 16.0),
            t("mpr_sl_pg", P.PHTHALO_GREEN, 5.0),
            t("mpr_sl_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Always spray white sealer first; dark primer pulls FJ5 muddy and olive-toned."
    ),
    FactoryPaintColor(
        id = "mopar_panther_pink",
        manufacturerId = "mopar",
        oemCode = "FM3",
        name = "Panther Pink / Moulin Rouge",
        years = "1970",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFE64980, flopHex = 0xFFA61E4D, highlightHex = 0xFFFF7AA8,
        notableModels = "Challenger R/T, Plymouth 'Cuda AAR",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("mpr_pp_mt", P.MAGENTA_TONER, 48.0),
            t("mpr_pp_w", P.HIGH_STRENGTH_WHITE, 34.0),
            t("mpr_pp_or", P.ORGANIC_RED, 11.0),
            t("mpr_pp_vt", P.VIOLET_TONER, 3.0),
            t("mpr_pp_mb", P.MIXING_BINDER, 4.0)
        ),
        boothNote = "Authentic Mopar High-Impact magenta. UV clearcoat prevents vintage chalk-fade."
    ),
    FactoryPaintColor(
        id = "mopar_go_mango",
        manufacturerId = "mopar",
        oemCode = "EK2 / PVP",
        name = "Go Mango / Vitamin C",
        years = "1969–2023",
        isClassic = true,
        finishType = FinishType.SOLID,
        faceHex = 0xFFF25C19, flopHex = 0xFFAD3205, highlightHex = 0xFFFF8847,
        notableModels = "Charger Daytona, Road Runner, Hellcat",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("mpr_gm_ot2", P.ORANGE_TONER, 53.0),
            t("mpr_gm_or2", P.ORGANIC_RED, 18.0),
            t("mpr_gm_ly2", P.LEMON_YELLOW, 15.0),
            t("mpr_gm_gp2", P.GOLD_PEARL, 7.0),
            t("mpr_gm_w2", P.HIGH_STRENGTH_WHITE, 7.0)
        ),
        boothNote = "Classic EK2 is solid; modern PVP variants incorporate subtle gold pearl flake."
    ),
    FactoryPaintColor(
        id = "mopar_destroyer_grey",
        manufacturerId = "mopar",
        oemCode = "PDN",
        name = "Destroyer Grey",
        years = "2017–2023",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF6B7075, flopHex = 0xFF42464A, highlightHex = 0xFF8C9299,
        notableModels = "Challenger Hellcat, Charger Scat Pack",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("mpr_dg_w", P.HIGH_STRENGTH_WHITE, 61.0),
            t("mpr_dg_jb", P.JET_BLACK, 29.0),
            t("mpr_dg_yo", P.YELLOW_OXIDE, 5.5),
            t("mpr_dg_pb", P.PHTHALO_BLUE, 2.5),
            t("mpr_dg_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Neutral tactical grey; slight warm oxide undertone distinguishes it from Nardo Grey."
    ),

    // ===== CADILLAC / GMC / BUICK =====
    FactoryPaintColor(
        id = "cad_white_diamond",
        manufacturerId = "cadillac",
        oemCode = "GBN / WA800J",
        name = "White Diamond Tricoat",
        years = "1993–2016",
        isClassic = true,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFF2F0E8, flopHex = 0xFFCCC8BA, highlightHex = 0xFFFFFDF7,
        notableModels = "Escalade, CTS-V, DeVille, Yukon Denali",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Ground + Pearl", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("cad_wd_w", P.HIGH_STRENGTH_WHITE, 68.0),
            t("cad_wd_wp", P.WHITE_PEARL, 18.0),
            t("cad_wd_gp", P.GOLD_PEARL, 6.0),
            t("cad_wd_yo", P.YELLOW_OXIDE, 2.0),
            t("cad_wd_mb", P.MIXING_BINDER, 6.0)
        ),
        boothNote = "Iconic GM luxury tri-coat. Build a 3-panel let-down card—even 1 extra pearl coat yellows it."
    ),
    FactoryPaintColor(
        id = "cad_crystal_white_tric",
        manufacturerId = "cadillac",
        oemCode = "G1W / WA140X",
        name = "Crystal White / White Frost Tricoat",
        years = "2015–2025",
        isClassic = false,
        finishType = FinishType.TRI_COAT,
        faceHex = 0xFFF5F7F9, flopHex = 0xFFD2D8DE, highlightHex = 0xFFFFFFFF,
        notableModels = "CT5-V Blackwing, Escalade, Sierra Denali",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Ground + Pearl", clearcoatRatioLabel = "4:1:1 UV Clear",
        components = listOf(
            t("cad_g1w_w", P.HIGH_STRENGTH_WHITE, 66.0),
            t("cad_g1w_wp", P.WHITE_PEARL, 24.0),
            t("cad_g1w_bp", P.BLUE_PEARL, 3.0),
            t("cad_g1w_mb", P.MIXING_BINDER, 7.0)
        ),
        boothNote = "Cooler, crisper pearl sparkle than legacy White Diamond (WA800J)."
    ),
    FactoryPaintColor(
        id = "gmc_satin_steel",
        manufacturerId = "cadillac",
        oemCode = "G9K / WA464C",
        name = "Satin Steel Metallic",
        years = "2019–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF757D85, flopHex = 0xFF42484F, highlightHex = 0xFFA4AEB8,
        notableModels = "GMC Sierra, Acadia, Yukon, Buick Enclave",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("gmc_ss_fa", P.FINE_ALUMINUM, 48.0),
            t("gmc_ss_jb", P.JET_BLACK, 29.0),
            t("gmc_ss_ca", P.COARSE_ALUMINUM, 12.0),
            t("gmc_ss_pb", P.PHTHALO_BLUE, 6.0),
            t("gmc_ss_yo", P.YELLOW_OXIDE, 5.0)
        ),
        boothNote = "Clean mid-slate metallic truck finish. Always shoot a drop coat for seamless door blends."
    ),
    FactoryPaintColor(
        id = "cad_fire_frost_red",
        manufacturerId = "cadillac",
        oemCode = "98 / PPG 71347",
        name = "Fire-Frost Red Metallic",
        years = "1963",
        isClassic = true,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF8C1D24, flopHex = 0xFF420A0E, highlightHex = 0xFFC7464F,
        notableModels = "Cadillac Eldorado, Coupe DeVille",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Concours Clear",
        components = listOf(
            t("cad_ff_mr", P.MAROON_RED, 42.0),
            t("cad_ff_fa", P.FINE_ALUMINUM, 26.0),
            t("cad_ff_ro", P.RED_OXIDE, 16.0),
            t("cad_ff_or", P.ORGANIC_RED, 10.0),
            t("cad_ff_gp", P.GOLD_PEARL, 6.0)
        ),
        boothNote = "Vintage mid-century iridescent GM restoration classic with subtle warm copper flop."
    ),

    // ===== JEEP / RAM =====
    FactoryPaintColor(
        id = "jeep_sarge_green",
        manufacturerId = "jeep",
        oemCode = "PGG",
        name = "Sarge Green",
        years = "2020–2024",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF43523B, flopHex = 0xFF232E1E, highlightHex = 0xFF637858,
        notableModels = "Wrangler JL, Gladiator JT, Rubicon 392",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("jp_pgg_jb", P.JET_BLACK, 34.0),
            t("jp_pgg_yg", P.YELLOW_GREEN, 26.0),
            t("jp_pgg_yo", P.YELLOW_OXIDE, 20.0),
            t("jp_pgg_pg", P.PHTHALO_GREEN, 14.0),
            t("jp_pgg_w", P.HIGH_STRENGTH_WHITE, 6.0)
        ),
        boothNote = "Heritage military olive-drab gloss solid; very forgiving on touch-ups and trail panels."
    ),
    FactoryPaintColor(
        id = "jeep_hydro_blue",
        manufacturerId = "jeep",
        oemCode = "PBJ / MBJ",
        name = "Hydro Blue Pearl",
        years = "2014–2025",
        isClassic = false,
        finishType = FinishType.PEARL,
        faceHex = 0xFF0072BA, flopHex = 0xFF003B66, highlightHex = 0xFF38A9ED,
        notableModels = "Wrangler JL, Gladiator, RAM 1500 TRX",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("jp_pbj_pb", P.PHTHALO_BLUE, 38.0),
            t("jp_pbj_bp", P.BLUE_PEARL, 24.0),
            t("jp_pbj_cb", P.COBALT_BLUE, 18.0),
            t("jp_pbj_fa", P.FINE_ALUMINUM, 14.0),
            t("jp_pbj_mb", P.MIXING_BINDER, 6.0)
        ),
        boothNote = "Vivid water-blue pearl popular across Jeep & RAM Sport Appearance packages."
    ),
    FactoryPaintColor(
        id = "jeep_punkn",
        manufacturerId = "jeep",
        oemCode = "PE4 / CPU",
        name = "Punk'n Metallic",
        years = "2018–2023",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFFCC4B14, flopHex = 0xFF732504, highlightHex = 0xFFFF7A3B,
        notableModels = "Wrangler JL Rubicon, Gladiator JT",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 UV Clear",
        components = listOf(
            t("jp_pk_ot", P.ORANGE_TONER, 46.0),
            t("jp_pk_gp", P.GOLD_PEARL, 18.0),
            t("jp_pk_ro", P.RED_OXIDE, 16.0),
            t("jp_pk_ca", P.COARSE_ALUMINUM, 12.0),
            t("jp_pk_or", P.ORGANIC_RED, 8.0)
        ),
        boothNote = "Spray bright grey/white sealer underneath; metallic copper-orange shifts heavily by PSI."
    ),
    FactoryPaintColor(
        id = "jeep_mojave_sand",
        manufacturerId = "jeep",
        oemCode = "PTA",
        name = "Mojave Sand",
        years = "2016–2020",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFFC2B295, flopHex = 0xFF8C7E65, highlightHex = 0xFFE0D2B8,
        notableModels = "Wrangler JK/JL, Renegade, Cherokee",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("jp_pta_w", P.HIGH_STRENGTH_WHITE, 64.0),
            t("jp_pta_yo", P.YELLOW_OXIDE, 24.0),
            t("jp_pta_jb", P.JET_BLACK, 8.0),
            t("jp_pta_ro", P.RED_OXIDE, 4.0)
        ),
        boothNote = "Flat desert khaki solid; popular overland color matching cleanly over G4 sealer."
    ),
    FactoryPaintColor(
        id = "jeep_anvil",
        manufacturerId = "jeep",
        oemCode = "PDS",
        name = "Anvil Clearcoat",
        years = "2013–2025",
        isClassic = false,
        finishType = FinishType.SOLID,
        faceHex = 0xFF535F66, flopHex = 0xFF2E373D, highlightHex = 0xFF7B8A94,
        notableModels = "Wrangler 10th Anniv., Gladiator, RAM",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("jp_pds_w", P.HIGH_STRENGTH_WHITE, 48.0),
            t("jp_pds_jb", P.JET_BLACK, 34.0),
            t("jp_pds_pb", P.PHTHALO_BLUE, 12.0),
            t("jp_pds_yo", P.YELLOW_OXIDE, 4.0),
            t("jp_pds_mb", P.MIXING_BINDER, 2.0)
        ),
        boothNote = "Blue-leaning steel grey solid; cool undertone contrasts sharply with Destroyer Grey."
    ),
    FactoryPaintColor(
        id = "ram_billet_silver",
        manufacturerId = "jeep",
        oemCode = "PSC / JSC",
        name = "Billet Silver Metallic",
        years = "2013–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFFB0B7BD, flopHex = 0xFF727A82, highlightHex = 0xFFDDE3E8,
        notableModels = "RAM 1500/2500, Wrangler, Grand Cherokee",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 Urethane Clear",
        components = listOf(
            t("ram_psc_fa", P.FINE_ALUMINUM, 52.0),
            t("ram_psc_ca", P.COARSE_ALUMINUM, 28.0),
            t("ram_psc_tb", P.TRACE_BLACK, 9.0),
            t("ram_psc_tw", P.TRANSPARENT_WHITE, 8.0),
            t("ram_psc_ib", P.INDO_BLUE, 3.0)
        ),
        boothNote = "High-volume Stellantis collision silver. Always lay down a mist drop coat at +3 PSI."
    ),
    FactoryPaintColor(
        id = "ram_granite_crystal",
        manufacturerId = "jeep",
        oemCode = "PAU / LAU",
        name = "Granite Crystal Metallic",
        years = "2014–2025",
        isClassic = false,
        finishType = FinishType.METALLIC,
        faceHex = 0xFF4C5054, flopHex = 0xFF24272B, highlightHex = 0xFF7D838A,
        notableModels = "RAM 1500 TRX, Grand Cherokee, Charger",
        reducerPartsPerBase = 1.0, reducerRatioLabel = "1:1 Base : Reducer", clearcoatRatioLabel = "4:1:1 High-Gloss Clear",
        components = listOf(
            t("ram_pau_jb", P.JET_BLACK, 44.0),
            t("ram_pau_fa", P.FINE_ALUMINUM, 32.0),
            t("ram_pau_ca", P.COARSE_ALUMINUM, 14.0),
            t("ram_pau_yo", P.YELLOW_OXIDE, 5.0),
            t("ram_pau_ib", P.INDO_BLUE, 5.0)
        ),
        boothNote = "Deep charcoal metallic—verify warm vs blue variant chips before spot-blending."
    )
)
