package com.example.data.catalog

import com.example.data.model.FactoryPaintColor
import com.example.data.model.Manufacturer

object FactoryPaintCatalog {
    val manufacturers: List<Manufacturer> = listOf(
        Manufacturer("ford", "Ford", "FRD", "American", "1903–Present · Muscle & Truck", "Driver door jamb B-pillar sticker (EXT PNT)"),
        Manufacturer("gm", "Chevrolet / GM", "GM", "American", "1911–Present · Classic & Vette", "Glovebox / spare tire RPO sticker (BC/CC WA code)"),
        Manufacturer("mopar", "Dodge / Mopar", "MPR", "American", "High-Impact Classics & SRT", "Driver door jamb placard (PNT) or fender tag"),
        Manufacturer("cadillac", "Cadillac / GMC / Buick", "CGB", "American", "Luxury Tri-Coats & Denali", "Glovebox SPID sticker or driver jamb QR label"),
        Manufacturer("jeep", "Jeep / RAM", "JPR", "American", "Trail Icons & TRX / Trucks", "Driver door jamb sticker (PNT 3-letter code)"),
        Manufacturer("toyota", "Toyota / Lexus", "TYT", "Japanese", "JDM Legends & Modern TRD", "Driver door jamb (C/TR code, first 3 digits)"),
        Manufacturer("honda", "Honda / Acura", "HND", "Japanese", "Type R Heritage & NSX", "Driver door jamb sticker (above VIN barcode)"),
        Manufacturer("nissan", "Nissan / Datsun", "NSN", "Japanese", "Z-Car & Skyline GT-R", "Firewall aluminum plate or driver jamb (COLOR)"),
        Manufacturer("mitsubishi", "Mitsubishi", "MIT", "Japanese", "Lancer Evo & Eclipse", "Engine bay firewall ID plate (EXT code)"),
        Manufacturer("subaru", "Subaru", "SUB", "Japanese", "WRC Rally & Boxer Icons", "Passenger door jamb or driver strut tower plate"),
        Manufacturer("mazda", "Mazda", "MZD", "Japanese", "Rotary & Takuminuri Tri-Coat", "Driver door jamb placard (2–3 char code)"),
        Manufacturer("hyundai", "Hyundai / Kia / Genesis", "HKG", "Korean", "N Performance & Luxury", "Driver side B-pillar door jamb placard (PAINT)"),
        Manufacturer("porsche", "Porsche", "POR", "European", "Heritage & Paint-to-Sample", "Under front luggage hood or driver jamb sticker"),
        Manufacturer("bmw", "BMW", "BMW", "European", "M-Division Classics & Modern", "Driver strut tower plate or door jamb (3 digits)"),
        Manufacturer("mercedes", "Mercedes-Benz", "MBZ", "European", "Silver Arrow & AMG Magno", "Driver B-pillar jamb sticker (DB / 3 digits)"),
        Manufacturer("vag", "Volkswagen / Audi", "VAG", "European", "RS Pearls & Euro Icons", "Spare tire well data sticker (Lxxx paint code)"),
        Manufacturer("volvo", "Volvo", "VLV", "European", "Scandinavian Safety & R", "Passenger door pillar label (3-digit paint box)"),
        Manufacturer("alfa", "Alfa Romeo", "ALF", "Exotic", "Italian Heritage & QV", "Underside of trunk lid or hood silver sticker"),
        Manufacturer("ferrari", "Ferrari", "FER", "Exotic", "Maranello Racing & Tailor", "Underside of front hood / engine lid PPG tag"),
        Manufacturer("lamborghini", "Lamborghini", "LMB", "Exotic", "Ad Personam Tri-Coat Pearls", "Inside front trunk hood or engine bay placard"),
        Manufacturer("mclaren", "McLaren", "MCL", "Exotic", "Woking Supercars & MSO", "Front service hatch (frunk) or driver door jamb"),
        Manufacturer("british", "Land Rover / Jaguar / Aston", "GBR", "European", "Defender, F-Type & Concours", "Driver B-pillar plate or under-hood VIN tag"),
        Manufacturer("harley", "Harley-Davidson", "HD", "Moto", "Cruiser & CVO Pearl Line", "Frame downtube label / ColorRite dealer VIN ref"),
        Manufacturer("ducati", "Ducati", "DUC", "Moto", "Italian Superbike & Stealth", "Dealer VIN cross-reference / PPG moto chart")
    )

    val colors: List<FactoryPaintColor> =
        americanMuscleColors + japaneseColors + euroAndExoticColors + specialtyAndMotoColors
}
