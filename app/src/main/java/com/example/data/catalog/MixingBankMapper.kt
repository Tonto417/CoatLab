package com.example.data.catalog

import com.example.data.model.CanonicalPigment
import com.example.data.model.MixingBank

/**
 * Translates canonical pigment roles into authentic manufacturer toner numbering formats
 * across PPG Deltron (DMD), Axalta Cromax (WB/XP), BASF Glasurit (Axxx), and Sherwin-Williams (U7xxx).
 */
object MixingBankMapper {

    fun codeFor(bank: MixingBank, pigment: CanonicalPigment): String {
        return when (bank) {
            MixingBank.PPG_DMD -> ppgDmdCodes[pigment] ?: "DMD1699"
            MixingBank.AXALTA_CRX -> axaltaCromaxCodes[pigment] ?: "WB99"
            MixingBank.GLASURIT_A -> glasuritACodes[pigment] ?: "A990"
            MixingBank.SW_U7000 -> swU7000Codes[pigment] ?: "U7990"
        }
    }

    private val ppgDmdCodes = mapOf(
        CanonicalPigment.HIGH_STRENGTH_WHITE to "DMD1684",
        CanonicalPigment.TRANSPARENT_WHITE to "DMD646",
        CanonicalPigment.JET_BLACK to "DMD1647",
        CanonicalPigment.TRACE_BLACK to "DMD648",
        CanonicalPigment.COARSE_ALUMINUM to "DMD1672",
        CanonicalPigment.FINE_ALUMINUM to "DMD1683",
        CanonicalPigment.DOLLAR_FLAKE to "DMD1678",
        CanonicalPigment.ORGANIC_RED to "DMD1605",
        CanonicalPigment.MAROON_RED to "DMD1620",
        CanonicalPigment.RED_OXIDE to "DMD1635",
        CanonicalPigment.MAGENTA_TONER to "DMD1616",
        CanonicalPigment.ORANGE_TONER to "DMD1628",
        CanonicalPigment.LEMON_YELLOW to "DMD1662",
        CanonicalPigment.YELLOW_OXIDE to "DMD1668",
        CanonicalPigment.PHTHALO_BLUE to "DMD1652",
        CanonicalPigment.INDO_BLUE to "DMD1656",
        CanonicalPigment.COBALT_BLUE to "DMD1659",
        CanonicalPigment.VIOLET_TONER to "DMD1631",
        CanonicalPigment.PHTHALO_GREEN to "DMD1641",
        CanonicalPigment.YELLOW_GREEN to "DMD1644",
        CanonicalPigment.WHITE_PEARL to "DMD1690",
        CanonicalPigment.BLUE_PEARL to "DMD1692",
        CanonicalPigment.GOLD_PEARL to "DMD1694",
        CanonicalPigment.RED_XIRALLIC to "DMD1697",
        CanonicalPigment.GREEN_PEARL to "DMD1693",
        CanonicalPigment.MIXING_BINDER to "DBC500"
    )

    private val axaltaCromaxCodes = mapOf(
        CanonicalPigment.HIGH_STRENGTH_WHITE to "WB02",
        CanonicalPigment.TRANSPARENT_WHITE to "WB03",
        CanonicalPigment.JET_BLACK to "WB05",
        CanonicalPigment.TRACE_BLACK to "WB07",
        CanonicalPigment.COARSE_ALUMINUM to "XP138",
        CanonicalPigment.FINE_ALUMINUM to "WB1020",
        CanonicalPigment.DOLLAR_FLAKE to "XP142",
        CanonicalPigment.ORGANIC_RED to "WB41",
        CanonicalPigment.MAROON_RED to "WB47",
        CanonicalPigment.RED_OXIDE to "WB44",
        CanonicalPigment.MAGENTA_TONER to "WB52",
        CanonicalPigment.ORANGE_TONER to "WB34",
        CanonicalPigment.LEMON_YELLOW to "WB18",
        CanonicalPigment.YELLOW_OXIDE to "WB21",
        CanonicalPigment.PHTHALO_BLUE to "WB27",
        CanonicalPigment.INDO_BLUE to "WB29",
        CanonicalPigment.COBALT_BLUE to "WB31",
        CanonicalPigment.VIOLET_TONER to "WB55",
        CanonicalPigment.PHTHALO_GREEN to "WB61",
        CanonicalPigment.YELLOW_GREEN to "WB64",
        CanonicalPigment.WHITE_PEARL to "WB1002",
        CanonicalPigment.BLUE_PEARL to "WB1015",
        CanonicalPigment.GOLD_PEARL to "WB1012",
        CanonicalPigment.RED_XIRALLIC to "WB1032",
        CanonicalPigment.GREEN_PEARL to "WB1018",
        CanonicalPigment.MIXING_BINDER to "WB2040"
    )

    private val glasuritACodes = mapOf(
        CanonicalPigment.HIGH_STRENGTH_WHITE to "A125",
        CanonicalPigment.TRANSPARENT_WHITE to "A098",
        CanonicalPigment.JET_BLACK to "A929",
        CanonicalPigment.TRACE_BLACK to "A974",
        CanonicalPigment.COARSE_ALUMINUM to "A985",
        CanonicalPigment.FINE_ALUMINUM to "A981",
        CanonicalPigment.DOLLAR_FLAKE to "A989",
        CanonicalPigment.ORGANIC_RED to "A324",
        CanonicalPigment.MAROON_RED to "A340",
        CanonicalPigment.RED_OXIDE to "A307",
        CanonicalPigment.MAGENTA_TONER to "A353",
        CanonicalPigment.ORANGE_TONER to "A143",
        CanonicalPigment.LEMON_YELLOW to "A136",
        CanonicalPigment.YELLOW_OXIDE to "A172",
        CanonicalPigment.PHTHALO_BLUE to "A556",
        CanonicalPigment.INDO_BLUE to "A532",
        CanonicalPigment.COBALT_BLUE to "A562",
        CanonicalPigment.VIOLET_TONER to "A423",
        CanonicalPigment.PHTHALO_GREEN to "A640",
        CanonicalPigment.YELLOW_GREEN to "A697",
        CanonicalPigment.WHITE_PEARL to "A901",
        CanonicalPigment.BLUE_PEARL to "A914",
        CanonicalPigment.GOLD_PEARL to "A911",
        CanonicalPigment.RED_XIRALLIC to "A938",
        CanonicalPigment.GREEN_PEARL to "A916",
        CanonicalPigment.MIXING_BINDER to "90-M4"
    )

    private val swU7000Codes = mapOf(
        CanonicalPigment.HIGH_STRENGTH_WHITE to "U7001",
        CanonicalPigment.TRANSPARENT_WHITE to "U7008",
        CanonicalPigment.JET_BLACK to "U7281",
        CanonicalPigment.TRACE_BLACK to "U7285",
        CanonicalPigment.COARSE_ALUMINUM to "U7155",
        CanonicalPigment.FINE_ALUMINUM to "U7150",
        CanonicalPigment.DOLLAR_FLAKE to "U7162",
        CanonicalPigment.ORGANIC_RED to "U7030",
        CanonicalPigment.MAROON_RED to "U7038",
        CanonicalPigment.RED_OXIDE to "U7042",
        CanonicalPigment.MAGENTA_TONER to "U7054",
        CanonicalPigment.ORANGE_TONER to "U7092",
        CanonicalPigment.LEMON_YELLOW to "U7107",
        CanonicalPigment.YELLOW_OXIDE to "U7114",
        CanonicalPigment.PHTHALO_BLUE to "U7412",
        CanonicalPigment.INDO_BLUE to "U7428",
        CanonicalPigment.COBALT_BLUE to "U7435",
        CanonicalPigment.VIOLET_TONER to "U7480",
        CanonicalPigment.PHTHALO_GREEN to "U7520",
        CanonicalPigment.YELLOW_GREEN to "U7532",
        CanonicalPigment.WHITE_PEARL to "U7604",
        CanonicalPigment.BLUE_PEARL to "U7612",
        CanonicalPigment.GOLD_PEARL to "U7609",
        CanonicalPigment.RED_XIRALLIC to "U7628",
        CanonicalPigment.GREEN_PEARL to "U7615",
        CanonicalPigment.MIXING_BINDER to "U7900"
    )
}
