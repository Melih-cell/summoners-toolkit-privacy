package com.myproject.summonerstoolkit.data.local

import com.myproject.summonerstoolkit.domain.model.SkinTier

/**
 * Gerçek skin fiyatları veritabanı
 * Key: "championId_skinNum" örn: "Ahri_1"
 * Value: Pair(SkinTier, RP Price)
 */
object SkinPriceData {

    private val skinPrices: Map<String, Pair<SkinTier, Int>> = mapOf(
        // ========== AHRI ==========
        "Ahri_0" to Pair(SkinTier.DEFAULT, 0),
        "Ahri_1" to Pair(SkinTier.STANDARD, 975),      // Dynasty Ahri
        "Ahri_2" to Pair(SkinTier.STANDARD, 975),      // Midnight Ahri
        "Ahri_3" to Pair(SkinTier.LEGENDARY, 1820),    // Foxfire Ahri
        "Ahri_4" to Pair(SkinTier.EPIC, 1350),         // Popstar Ahri
        "Ahri_5" to Pair(SkinTier.EPIC, 1350),         // Challenger Ahri
        "Ahri_6" to Pair(SkinTier.EPIC, 1350),         // Academy Ahri
        "Ahri_7" to Pair(SkinTier.EPIC, 1350),         // Arcade Ahri
        "Ahri_8" to Pair(SkinTier.EPIC, 1350),         // Star Guardian Ahri
        "Ahri_9" to Pair(SkinTier.EPIC, 1350),         // K/DA Ahri
        "Ahri_10" to Pair(SkinTier.MYTHIC, 0),         // K/DA Ahri Prestige
        "Ahri_11" to Pair(SkinTier.EPIC, 1350),        // Elderwood Ahri
        "Ahri_12" to Pair(SkinTier.LEGENDARY, 1820),   // Spirit Blossom Ahri
        "Ahri_13" to Pair(SkinTier.EPIC, 1350),        // K/DA ALL OUT Ahri
        "Ahri_14" to Pair(SkinTier.EPIC, 1350),        // Coven Ahri
        "Ahri_15" to Pair(SkinTier.MYTHIC, 0),         // Coven Ahri Prestige
        "Ahri_16" to Pair(SkinTier.EPIC, 1350),        // Star Guardian Ahri 2022

        // ========== YASUO ==========
        "Yasuo_0" to Pair(SkinTier.DEFAULT, 0),
        "Yasuo_1" to Pair(SkinTier.EPIC, 1350),        // High Noon Yasuo
        "Yasuo_2" to Pair(SkinTier.EPIC, 1350),        // PROJECT: Yasuo
        "Yasuo_3" to Pair(SkinTier.EPIC, 1350),        // Blood Moon Yasuo
        "Yasuo_4" to Pair(SkinTier.LEGENDARY, 1820),   // Nightbringer Yasuo
        "Yasuo_5" to Pair(SkinTier.EPIC, 1350),        // Odyssey Yasuo
        "Yasuo_6" to Pair(SkinTier.EPIC, 1350),        // Battle Boss Yasuo
        "Yasuo_7" to Pair(SkinTier.EPIC, 1350),        // True Damage Yasuo
        "Yasuo_8" to Pair(SkinTier.MYTHIC, 0),         // True Damage Yasuo Prestige
        "Yasuo_9" to Pair(SkinTier.LEGENDARY, 1820),   // Spirit Blossom Yasuo
        "Yasuo_10" to Pair(SkinTier.EPIC, 1350),       // Dream Dragon Yasuo
        "Yasuo_11" to Pair(SkinTier.EPIC, 1350),       // Ocean Song Yasuo
        "Yasuo_12" to Pair(SkinTier.LEGENDARY, 1820),  // Foreseen Yasuo

        // ========== LUX ==========
        "Lux_0" to Pair(SkinTier.DEFAULT, 0),
        "Lux_1" to Pair(SkinTier.BUDGET, 520),         // Sorceress Lux
        "Lux_2" to Pair(SkinTier.BUDGET, 520),         // Spellthief Lux
        "Lux_3" to Pair(SkinTier.STANDARD, 750),       // Commando Lux
        "Lux_4" to Pair(SkinTier.STANDARD, 975),       // Imperial Lux
        "Lux_5" to Pair(SkinTier.LEGENDARY, 1820),     // Steel Legion Lux
        "Lux_6" to Pair(SkinTier.EPIC, 1350),          // Star Guardian Lux
        "Lux_7" to Pair(SkinTier.ULTIMATE, 3250),      // Elementalist Lux
        "Lux_8" to Pair(SkinTier.EPIC, 1350),          // Lunar Empress Lux
        "Lux_9" to Pair(SkinTier.EPIC, 1350),          // Pajama Guardian Lux
        "Lux_10" to Pair(SkinTier.EPIC, 1350),         // Battle Academia Lux
        "Lux_11" to Pair(SkinTier.MYTHIC, 0),          // Battle Academia Lux Prestige
        "Lux_12" to Pair(SkinTier.LEGENDARY, 1820),    // Dark Cosmic Lux
        "Lux_13" to Pair(SkinTier.LEGENDARY, 1820),    // Cosmic Lux
        "Lux_14" to Pair(SkinTier.EPIC, 1350),         // Space Groove Lux
        "Lux_15" to Pair(SkinTier.EPIC, 1350),         // Porcelain Lux
        "Lux_16" to Pair(SkinTier.MYTHIC, 0),          // Porcelain Lux Prestige
        "Lux_17" to Pair(SkinTier.EPIC, 1350),         // Crystal Rose Lux
        "Lux_18" to Pair(SkinTier.EPIC, 1350),         // Faerie Court Lux

        // ========== JINX ==========
        "Jinx_0" to Pair(SkinTier.DEFAULT, 0),
        "Jinx_1" to Pair(SkinTier.STANDARD, 975),      // Mafia Jinx
        "Jinx_2" to Pair(SkinTier.EPIC, 1350),         // Firecracker Jinx
        "Jinx_3" to Pair(SkinTier.LEGENDARY, 1820),    // Star Guardian Jinx
        "Jinx_4" to Pair(SkinTier.EPIC, 1350),         // Slayer Jinx
        "Jinx_5" to Pair(SkinTier.EPIC, 1350),         // Ambitious Elf Jinx
        "Jinx_6" to Pair(SkinTier.EPIC, 1350),         // Odyssey Jinx
        "Jinx_7" to Pair(SkinTier.EPIC, 1350),         // PROJECT: Jinx
        "Jinx_8" to Pair(SkinTier.EPIC, 1350),         // Heartseeker Jinx
        "Jinx_9" to Pair(SkinTier.EPIC, 1350),         // Arcane Jinx
        "Jinx_10" to Pair(SkinTier.EPIC, 1350),        // Cafe Cuties Jinx
        "Jinx_11" to Pair(SkinTier.EPIC, 1350),        // Battle Cat Jinx
        "Jinx_12" to Pair(SkinTier.MYTHIC, 0),         // Battle Cat Jinx Prestige

        // ========== EZREAL ==========
        "Ezreal_0" to Pair(SkinTier.DEFAULT, 0),
        "Ezreal_1" to Pair(SkinTier.BUDGET, 520),      // Nottingham Ezreal
        "Ezreal_2" to Pair(SkinTier.BUDGET, 520),      // Striker Ezreal
        "Ezreal_3" to Pair(SkinTier.STANDARD, 750),    // Frosted Ezreal
        "Ezreal_4" to Pair(SkinTier.STANDARD, 975),    // Explorer Ezreal
        "Ezreal_5" to Pair(SkinTier.ULTIMATE, 3250),   // Pulsefire Ezreal
        "Ezreal_6" to Pair(SkinTier.BUDGET, 750),      // TPA Ezreal
        "Ezreal_7" to Pair(SkinTier.STANDARD, 750),    // Debonair Ezreal
        "Ezreal_8" to Pair(SkinTier.EPIC, 1350),       // Ace of Spades Ezreal
        "Ezreal_9" to Pair(SkinTier.EPIC, 1350),       // Arcade Ezreal
        "Ezreal_10" to Pair(SkinTier.EPIC, 1350),      // Star Guardian Ezreal
        "Ezreal_11" to Pair(SkinTier.EPIC, 1350),      // SSG Ezreal
        "Ezreal_12" to Pair(SkinTier.EPIC, 1350),      // Pajama Guardian Ezreal
        "Ezreal_13" to Pair(SkinTier.EPIC, 1350),      // Battle Academia Ezreal
        "Ezreal_14" to Pair(SkinTier.MYTHIC, 0),       // Battle Academia Ezreal Prestige
        "Ezreal_15" to Pair(SkinTier.EPIC, 1350),      // PsyOps Ezreal
        "Ezreal_16" to Pair(SkinTier.MYTHIC, 0),       // PsyOps Ezreal Prestige
        "Ezreal_17" to Pair(SkinTier.EPIC, 1350),      // Porcelain Ezreal
        "Ezreal_18" to Pair(SkinTier.LEGENDARY, 1820), // Faerie Court Ezreal

        // ========== THRESH ==========
        "Thresh_0" to Pair(SkinTier.DEFAULT, 0),
        "Thresh_1" to Pair(SkinTier.STANDARD, 975),    // Deep Terror Thresh
        "Thresh_2" to Pair(SkinTier.LEGENDARY, 1820),  // Championship Thresh
        "Thresh_3" to Pair(SkinTier.EPIC, 1350),       // Blood Moon Thresh
        "Thresh_4" to Pair(SkinTier.LEGENDARY, 1820),  // Dark Star Thresh
        "Thresh_5" to Pair(SkinTier.BUDGET, 520),      // SSW Thresh
        "Thresh_6" to Pair(SkinTier.LEGENDARY, 1820),  // High Noon Thresh
        "Thresh_7" to Pair(SkinTier.EPIC, 1350),       // Pulsefire Thresh
        "Thresh_8" to Pair(SkinTier.MYTHIC, 0),        // Pulsefire Thresh Prestige
        "Thresh_9" to Pair(SkinTier.LEGENDARY, 1820),  // Spirit Blossom Thresh
        "Thresh_10" to Pair(SkinTier.EPIC, 1350),      // FPX Thresh
        "Thresh_11" to Pair(SkinTier.EPIC, 1350),      // Unbound Thresh
        "Thresh_12" to Pair(SkinTier.EPIC, 1350),      // Steel Dragon Thresh

        // ========== LEE SIN ==========
        "LeeSin_0" to Pair(SkinTier.DEFAULT, 0),
        "LeeSin_1" to Pair(SkinTier.STANDARD, 975),    // Traditional Lee Sin
        "LeeSin_2" to Pair(SkinTier.STANDARD, 975),    // Acolyte Lee Sin
        "LeeSin_3" to Pair(SkinTier.EPIC, 1350),       // Dragon Fist Lee Sin
        "LeeSin_4" to Pair(SkinTier.EPIC, 1350),       // Muay Thai Lee Sin
        "LeeSin_5" to Pair(SkinTier.STANDARD, 750),    // Pool Party Lee Sin
        "LeeSin_6" to Pair(SkinTier.BUDGET, 750),      // SKT T1 Lee Sin
        "LeeSin_7" to Pair(SkinTier.EPIC, 1350),       // Knockout Lee Sin
        "LeeSin_8" to Pair(SkinTier.LEGENDARY, 1820),  // God Fist Lee Sin
        "LeeSin_9" to Pair(SkinTier.EPIC, 1350),       // Playmaker Lee Sin
        "LeeSin_10" to Pair(SkinTier.LEGENDARY, 1820), // Nightbringer Lee Sin
        "LeeSin_11" to Pair(SkinTier.MYTHIC, 0),       // Nightbringer Lee Sin Prestige
        "LeeSin_12" to Pair(SkinTier.EPIC, 1350),      // FPX Lee Sin
        "LeeSin_13" to Pair(SkinTier.LEGENDARY, 1820), // Storm Dragon Lee Sin
        "LeeSin_14" to Pair(SkinTier.EPIC, 1350),      // Zenith Games Lee Sin

        // ========== KAISA ==========
        "Kaisa_0" to Pair(SkinTier.DEFAULT, 0),
        "Kaisa_1" to Pair(SkinTier.EPIC, 1350),        // Bullet Angel Kai'Sa
        "Kaisa_2" to Pair(SkinTier.EPIC, 1350),        // K/DA Kai'Sa
        "Kaisa_3" to Pair(SkinTier.MYTHIC, 0),         // K/DA Kai'Sa Prestige
        "Kaisa_4" to Pair(SkinTier.EPIC, 1350),        // iG Kai'Sa
        "Kaisa_5" to Pair(SkinTier.EPIC, 1350),        // Arcade Kai'Sa
        "Kaisa_6" to Pair(SkinTier.EPIC, 1350),        // K/DA ALL OUT Kai'Sa
        "Kaisa_7" to Pair(SkinTier.MYTHIC, 0),         // K/DA ALL OUT Kai'Sa Prestige
        "Kaisa_8" to Pair(SkinTier.EPIC, 1350),        // Lagoon Dragon Kai'Sa
        "Kaisa_9" to Pair(SkinTier.LEGENDARY, 1820),   // Star Guardian Kai'Sa
        "Kaisa_10" to Pair(SkinTier.MYTHIC, 0),        // Star Guardian Kai'Sa Prestige

        // ========== VAYNE ==========
        "Vayne_0" to Pair(SkinTier.DEFAULT, 0),
        "Vayne_1" to Pair(SkinTier.BUDGET, 520),       // Vindicator Vayne
        "Vayne_2" to Pair(SkinTier.STANDARD, 975),     // Aristocrat Vayne
        "Vayne_3" to Pair(SkinTier.STANDARD, 975),     // Dragonslayer Vayne
        "Vayne_4" to Pair(SkinTier.STANDARD, 975),     // Heartseeker Vayne
        "Vayne_5" to Pair(SkinTier.BUDGET, 750),       // SKT T1 Vayne
        "Vayne_6" to Pair(SkinTier.EPIC, 1350),        // Arclight Vayne
        "Vayne_7" to Pair(SkinTier.EPIC, 1350),        // Soulstealer Vayne
        "Vayne_8" to Pair(SkinTier.EPIC, 1350),        // PROJECT: Vayne
        "Vayne_9" to Pair(SkinTier.MYTHIC, 0),         // PROJECT: Vayne Prestige
        "Vayne_10" to Pair(SkinTier.EPIC, 1350),       // Firecracker Vayne
        "Vayne_11" to Pair(SkinTier.MYTHIC, 0),        // Firecracker Vayne Prestige
        "Vayne_12" to Pair(SkinTier.LEGENDARY, 1820),  // Spirit Blossom Vayne
        "Vayne_13" to Pair(SkinTier.EPIC, 1350),       // Sentinel Vayne
        "Vayne_14" to Pair(SkinTier.LEGENDARY, 1820),  // DRX Vayne

        // ========== CAITLYN ==========
        "Caitlyn_0" to Pair(SkinTier.DEFAULT, 0),
        "Caitlyn_1" to Pair(SkinTier.BUDGET, 520),     // Resistance Caitlyn
        "Caitlyn_2" to Pair(SkinTier.BUDGET, 520),     // Sheriff Caitlyn
        "Caitlyn_3" to Pair(SkinTier.STANDARD, 975),   // Safari Caitlyn
        "Caitlyn_4" to Pair(SkinTier.STANDARD, 975),   // Arctic Warfare Caitlyn
        "Caitlyn_5" to Pair(SkinTier.STANDARD, 975),   // Officer Caitlyn
        "Caitlyn_6" to Pair(SkinTier.EPIC, 1350),      // Headhunter Caitlyn
        "Caitlyn_7" to Pair(SkinTier.LEGENDARY, 1820), // Lunar Wraith Caitlyn
        "Caitlyn_8" to Pair(SkinTier.EPIC, 1350),      // Pool Party Caitlyn
        "Caitlyn_9" to Pair(SkinTier.EPIC, 1350),      // Pulsefire Caitlyn
        "Caitlyn_10" to Pair(SkinTier.MYTHIC, 0),      // Pulsefire Caitlyn Prestige
        "Caitlyn_11" to Pair(SkinTier.EPIC, 1350),     // Arcade Caitlyn
        "Caitlyn_12" to Pair(SkinTier.EPIC, 1350),     // Battle Academia Caitlyn
        "Caitlyn_13" to Pair(SkinTier.EPIC, 1350),     // Arcane Caitlyn
        "Caitlyn_14" to Pair(SkinTier.EPIC, 1350),     // Snow Moon Caitlyn
        "Caitlyn_15" to Pair(SkinTier.LEGENDARY, 1820),// DRX Caitlyn
        "Caitlyn_16" to Pair(SkinTier.EPIC, 1350),     // Peacemaker Caitlyn

        // ========== GAREN ==========
        "Garen_0" to Pair(SkinTier.DEFAULT, 0),
        "Garen_1" to Pair(SkinTier.BUDGET, 520),       // Sanguine Garen
        "Garen_2" to Pair(SkinTier.BUDGET, 520),       // Desert Trooper Garen
        "Garen_3" to Pair(SkinTier.STANDARD, 750),     // Commando Garen
        "Garen_4" to Pair(SkinTier.LEGENDARY, 1820),   // Dreadknight Garen
        "Garen_5" to Pair(SkinTier.STANDARD, 975),     // Rugged Garen
        "Garen_6" to Pair(SkinTier.EPIC, 1350),        // Steel Legion Garen
        "Garen_7" to Pair(SkinTier.STANDARD, 750),     // Rogue Admiral Garen
        "Garen_8" to Pair(SkinTier.EPIC, 1350),        // Warring Kingdoms Garen
        "Garen_9" to Pair(SkinTier.LEGENDARY, 1820),   // God-King Garen
        "Garen_10" to Pair(SkinTier.EPIC, 1350),       // Demacia Vice Garen
        "Garen_11" to Pair(SkinTier.EPIC, 1350),       // Mecha Kingdoms Garen
        "Garen_12" to Pair(SkinTier.EPIC, 1350),       // Battle Academia Garen
        "Garen_13" to Pair(SkinTier.MYTHIC, 0),        // Mythmaker Garen Prestige

        // ========== DARIUS ==========
        "Darius_0" to Pair(SkinTier.DEFAULT, 0),
        "Darius_1" to Pair(SkinTier.STANDARD, 975),    // Lord Darius
        "Darius_2" to Pair(SkinTier.STANDARD, 975),    // Bioforge Darius
        "Darius_3" to Pair(SkinTier.EPIC, 1350),       // Woad King Darius
        "Darius_4" to Pair(SkinTier.LEGENDARY, 1820),  // Dunkmaster Darius
        "Darius_5" to Pair(SkinTier.STANDARD, 750),    // Academy Darius
        "Darius_6" to Pair(SkinTier.EPIC, 1350),       // Dreadnova Darius
        "Darius_7" to Pair(SkinTier.LEGENDARY, 1820),  // God-King Darius
        "Darius_8" to Pair(SkinTier.EPIC, 1350),       // High Noon Darius
        "Darius_9" to Pair(SkinTier.EPIC, 1350),       // Lunar Beast Darius
        "Darius_10" to Pair(SkinTier.EPIC, 1350),      // Crime City Nightmare Darius
        "Darius_11" to Pair(SkinTier.EPIC, 1350),      // Soul Fighter Darius

        // ========== YONE ==========
        "Yone_0" to Pair(SkinTier.DEFAULT, 0),
        "Yone_1" to Pair(SkinTier.EPIC, 1350),         // Spirit Blossom Yone
        "Yone_2" to Pair(SkinTier.EPIC, 1350),         // Battle Academia Yone
        "Yone_3" to Pair(SkinTier.EPIC, 1350),         // Dawnbringer Yone
        "Yone_4" to Pair(SkinTier.MYTHIC, 0),          // Dawnbringer Yone Prestige
        "Yone_5" to Pair(SkinTier.EPIC, 1350),         // Ocean Song Yone
        "Yone_6" to Pair(SkinTier.LEGENDARY, 1820),    // Snow Moon Yone
        "Yone_7" to Pair(SkinTier.EPIC, 1350),         // Inkshadow Yone

        // ========== ZED ==========
        "Zed_0" to Pair(SkinTier.DEFAULT, 0),
        "Zed_1" to Pair(SkinTier.STANDARD, 975),       // Shockblade Zed
        "Zed_2" to Pair(SkinTier.BUDGET, 750),         // SKT T1 Zed
        "Zed_3" to Pair(SkinTier.EPIC, 1350),          // PROJECT: Zed
        "Zed_4" to Pair(SkinTier.LEGENDARY, 1820),     // Championship Zed
        "Zed_5" to Pair(SkinTier.EPIC, 1350),          // Death Sworn Zed
        "Zed_6" to Pair(SkinTier.LEGENDARY, 1820),     // Galaxy Slayer Zed
        "Zed_7" to Pair(SkinTier.EPIC, 1350),          // PsyOps Zed
        "Zed_8" to Pair(SkinTier.MYTHIC, 0),           // PsyOps Zed Prestige
        "Zed_9" to Pair(SkinTier.EPIC, 1350),          // Debonair Zed
        "Zed_10" to Pair(SkinTier.EPIC, 1350),         // Withered Rose Zed
        "Zed_11" to Pair(SkinTier.LEGENDARY, 1820),    // Empyrean Zed

        // ========== KATARINA ==========
        "Katarina_0" to Pair(SkinTier.DEFAULT, 0),
        "Katarina_1" to Pair(SkinTier.BUDGET, 460),    // Mercenary Katarina
        "Katarina_2" to Pair(SkinTier.BUDGET, 520),    // Red Card Katarina
        "Katarina_3" to Pair(SkinTier.BUDGET, 520),    // Bilgewater Katarina
        "Katarina_4" to Pair(SkinTier.STANDARD, 750),  // Kitty Cat Katarina
        "Katarina_5" to Pair(SkinTier.STANDARD, 975),  // High Command Katarina
        "Katarina_6" to Pair(SkinTier.STANDARD, 975),  // Sandstorm Katarina
        "Katarina_7" to Pair(SkinTier.STANDARD, 975),  // Slay Belle Katarina
        "Katarina_8" to Pair(SkinTier.EPIC, 1350),     // Warring Kingdoms Katarina
        "Katarina_9" to Pair(SkinTier.EPIC, 1350),     // PROJECT: Katarina
        "Katarina_10" to Pair(SkinTier.EPIC, 1350),    // Death Sworn Katarina
        "Katarina_11" to Pair(SkinTier.EPIC, 1350),    // Battle Academia Katarina
        "Katarina_12" to Pair(SkinTier.MYTHIC, 0),     // Battle Queen Katarina Prestige
        "Katarina_13" to Pair(SkinTier.LEGENDARY, 1820), // Battle Queen Katarina

        // ========== SYLAS ==========
        "Sylas_0" to Pair(SkinTier.DEFAULT, 0),
        "Sylas_1" to Pair(SkinTier.EPIC, 1350),        // Lunar Wraith Sylas
        "Sylas_2" to Pair(SkinTier.EPIC, 1350),        // Freljord Sylas
        "Sylas_3" to Pair(SkinTier.EPIC, 1350),        // PROJECT: Sylas
        "Sylas_4" to Pair(SkinTier.MYTHIC, 0),         // Prestige PROJECT: Sylas
        "Sylas_5" to Pair(SkinTier.EPIC, 1350),        // Graceful Phoenix Sylas

        // ========== IRELIA ==========
        "Irelia_0" to Pair(SkinTier.DEFAULT, 0),
        "Irelia_1" to Pair(SkinTier.BUDGET, 520),      // Nightblade Irelia
        "Irelia_2" to Pair(SkinTier.BUDGET, 520),      // Aviator Irelia
        "Irelia_3" to Pair(SkinTier.STANDARD, 975),    // Infiltrator Irelia
        "Irelia_4" to Pair(SkinTier.STANDARD, 975),    // Frostblade Irelia
        "Irelia_5" to Pair(SkinTier.STANDARD, 975),    // Order of the Lotus Irelia
        "Irelia_6" to Pair(SkinTier.EPIC, 1350),       // Divine Sword Irelia
        "Irelia_7" to Pair(SkinTier.EPIC, 1350),       // iG Irelia
        "Irelia_8" to Pair(SkinTier.EPIC, 1350),       // PROJECT: Irelia
        "Irelia_9" to Pair(SkinTier.MYTHIC, 0),        // PROJECT: Irelia Prestige
        "Irelia_10" to Pair(SkinTier.EPIC, 1350),      // High Noon Irelia
        "Irelia_11" to Pair(SkinTier.EPIC, 1350),      // Sentinel Irelia
        "Irelia_12" to Pair(SkinTier.LEGENDARY, 1820), // Mythmaker Irelia

        // ========== AKALI ==========
        "Akali_0" to Pair(SkinTier.DEFAULT, 0),
        "Akali_1" to Pair(SkinTier.BUDGET, 520),       // Stinger Akali
        "Akali_2" to Pair(SkinTier.BUDGET, 520),       // Crimson Akali
        "Akali_3" to Pair(SkinTier.STANDARD, 975),     // All-Star Akali
        "Akali_4" to Pair(SkinTier.STANDARD, 975),     // Nurse Akali
        "Akali_5" to Pair(SkinTier.STANDARD, 975),     // Blood Moon Akali
        "Akali_6" to Pair(SkinTier.STANDARD, 975),     // Silverfang Akali
        "Akali_7" to Pair(SkinTier.EPIC, 1350),        // Headhunter Akali
        "Akali_8" to Pair(SkinTier.BUDGET, 750),       // Sashimi Akali
        "Akali_9" to Pair(SkinTier.EPIC, 1350),        // K/DA Akali
        "Akali_10" to Pair(SkinTier.MYTHIC, 0),        // K/DA Akali Prestige
        "Akali_11" to Pair(SkinTier.EPIC, 1350),       // PROJECT: Akali
        "Akali_12" to Pair(SkinTier.EPIC, 1350),       // True Damage Akali
        "Akali_13" to Pair(SkinTier.EPIC, 1350),       // K/DA ALL OUT Akali
        "Akali_14" to Pair(SkinTier.EPIC, 1350),       // Crime City Nightmare Akali
        "Akali_15" to Pair(SkinTier.EPIC, 1350),       // Star Guardian Akali
        "Akali_16" to Pair(SkinTier.LEGENDARY, 1820),  // DRX Akali

        // ========== SENNA ==========
        "Senna_0" to Pair(SkinTier.DEFAULT, 0),
        "Senna_1" to Pair(SkinTier.EPIC, 1350),        // True Damage Senna
        "Senna_2" to Pair(SkinTier.MYTHIC, 0),         // True Damage Senna Prestige
        "Senna_3" to Pair(SkinTier.EPIC, 1350),        // High Noon Senna
        "Senna_4" to Pair(SkinTier.LEGENDARY, 1820),   // PROJECT: Senna
        "Senna_5" to Pair(SkinTier.MYTHIC, 0),         // Prestige PROJECT: Senna
        "Senna_6" to Pair(SkinTier.EPIC, 1350),        // Lunar Eclipse Senna
        "Senna_7" to Pair(SkinTier.EPIC, 1350),        // Phoenix Senna
        "Senna_8" to Pair(SkinTier.EPIC, 1350),        // Star Guardian Senna

        // ========== LEONA ==========
        "Leona_0" to Pair(SkinTier.DEFAULT, 0),
        "Leona_1" to Pair(SkinTier.BUDGET, 520),       // Valkyrie Leona
        "Leona_2" to Pair(SkinTier.STANDARD, 975),     // Defender Leona
        "Leona_3" to Pair(SkinTier.STANDARD, 975),     // Iron Solari Leona
        "Leona_4" to Pair(SkinTier.EPIC, 1350),        // Pool Party Leona
        "Leona_5" to Pair(SkinTier.EPIC, 1350),        // PROJECT: Leona
        "Leona_6" to Pair(SkinTier.EPIC, 1350),        // Barbecue Leona
        "Leona_7" to Pair(SkinTier.LEGENDARY, 1820),   // Lunar Eclipse Leona
        "Leona_8" to Pair(SkinTier.LEGENDARY, 1820),   // Solar Eclipse Leona
        "Leona_9" to Pair(SkinTier.EPIC, 1350),        // Battle Academia Leona
        "Leona_10" to Pair(SkinTier.MYTHIC, 0),        // Debonair Leona Prestige
        "Leona_11" to Pair(SkinTier.EPIC, 1350),       // Debonair Leona
        "Leona_12" to Pair(SkinTier.EPIC, 1350),       // High Noon Leona

        // ========== MISS FORTUNE ==========
        "MissFortune_0" to Pair(SkinTier.DEFAULT, 0),
        "MissFortune_1" to Pair(SkinTier.BUDGET, 520), // Cowgirl Miss Fortune
        "MissFortune_2" to Pair(SkinTier.BUDGET, 520), // Waterloo Miss Fortune
        "MissFortune_3" to Pair(SkinTier.BUDGET, 520), // Secret Agent Miss Fortune
        "MissFortune_4" to Pair(SkinTier.STANDARD, 975), // Candy Cane Miss Fortune
        "MissFortune_5" to Pair(SkinTier.STANDARD, 975), // Road Warrior Miss Fortune
        "MissFortune_6" to Pair(SkinTier.STANDARD, 975), // Mafia Miss Fortune
        "MissFortune_7" to Pair(SkinTier.EPIC, 1350),  // Arcade Miss Fortune
        "MissFortune_8" to Pair(SkinTier.STANDARD, 975), // Captain Fortune
        "MissFortune_9" to Pair(SkinTier.EPIC, 1350),  // Pool Party Miss Fortune
        "MissFortune_10" to Pair(SkinTier.EPIC, 1350), // Star Guardian Miss Fortune
        "MissFortune_11" to Pair(SkinTier.ULTIMATE, 3250), // Gun Goddess Miss Fortune
        "MissFortune_12" to Pair(SkinTier.EPIC, 1350), // Pajama Guardian Miss Fortune
        "MissFortune_13" to Pair(SkinTier.EPIC, 1350), // Bewitching Miss Fortune
        "MissFortune_14" to Pair(SkinTier.MYTHIC, 0),  // Bewitching Miss Fortune Prestige
        "MissFortune_15" to Pair(SkinTier.EPIC, 1350), // Ruined Miss Fortune
        "MissFortune_16" to Pair(SkinTier.EPIC, 1350), // Porcelain Miss Fortune
        "MissFortune_17" to Pair(SkinTier.EPIC, 1350), // Battle Bunny Miss Fortune

        // ========== RIVEN ==========
        "Riven_0" to Pair(SkinTier.DEFAULT, 0),
        "Riven_1" to Pair(SkinTier.STANDARD, 975),     // Redeemed Riven
        "Riven_2" to Pair(SkinTier.STANDARD, 975),     // Crimson Elite Riven
        "Riven_3" to Pair(SkinTier.STANDARD, 975),     // Battle Bunny Riven
        "Riven_4" to Pair(SkinTier.STANDARD, 975),     // Championship Riven
        "Riven_5" to Pair(SkinTier.EPIC, 1350),        // Dragonblade Riven
        "Riven_6" to Pair(SkinTier.EPIC, 1350),        // Arcade Riven
        "Riven_7" to Pair(SkinTier.LEGENDARY, 1820),   // Dawnbringer Riven
        "Riven_8" to Pair(SkinTier.EPIC, 1350),        // Pulsefire Riven
        "Riven_9" to Pair(SkinTier.EPIC, 1350),        // Valiant Sword Riven
        "Riven_10" to Pair(SkinTier.MYTHIC, 0),        // Valiant Sword Riven Prestige
        "Riven_11" to Pair(SkinTier.EPIC, 1350),       // Spirit Blossom Riven
        "Riven_12" to Pair(SkinTier.EPIC, 1350),       // Sentinel Riven
        "Riven_13" to Pair(SkinTier.LEGENDARY, 1820),  // Broken Covenant Riven

        // ========== CAMILLE ==========
        "Camille_0" to Pair(SkinTier.DEFAULT, 0),
        "Camille_1" to Pair(SkinTier.EPIC, 1350),      // Program Camille
        "Camille_2" to Pair(SkinTier.EPIC, 1350),      // Coven Camille
        "Camille_3" to Pair(SkinTier.MYTHIC, 0),       // Coven Camille Prestige
        "Camille_4" to Pair(SkinTier.EPIC, 1350),      // Arcana Camille
        "Camille_5" to Pair(SkinTier.EPIC, 1350),      // Strike Paladin Camille

        // ========== FIORA ==========
        "Fiora_0" to Pair(SkinTier.DEFAULT, 0),
        "Fiora_1" to Pair(SkinTier.BUDGET, 520),       // Royal Guard Fiora
        "Fiora_2" to Pair(SkinTier.STANDARD, 975),     // Nightraven Fiora
        "Fiora_3" to Pair(SkinTier.STANDARD, 975),     // Headmistress Fiora
        "Fiora_4" to Pair(SkinTier.EPIC, 1350),        // PROJECT: Fiora
        "Fiora_5" to Pair(SkinTier.EPIC, 1350),        // Pool Party Fiora
        "Fiora_6" to Pair(SkinTier.EPIC, 1350),        // Soaring Sword Fiora
        "Fiora_7" to Pair(SkinTier.MYTHIC, 0),         // Soaring Sword Fiora Prestige
        "Fiora_8" to Pair(SkinTier.LEGENDARY, 1820),   // iG Fiora
        "Fiora_9" to Pair(SkinTier.EPIC, 1350),        // Heartpiercer Fiora
        "Fiora_10" to Pair(SkinTier.EPIC, 1350),       // Lunar Beast Fiora
        "Fiora_11" to Pair(SkinTier.EPIC, 1350),       // Bewitching Fiora

        // ========== VIEGO ==========
        "Viego_0" to Pair(SkinTier.DEFAULT, 0),
        "Viego_1" to Pair(SkinTier.EPIC, 1350),        // Lunar Beast Viego
        "Viego_2" to Pair(SkinTier.EPIC, 1350),        // Pentakill III: Lost Chapter Viego
        "Viego_3" to Pair(SkinTier.LEGENDARY, 1820),   // EDG Viego
        "Viego_4" to Pair(SkinTier.EPIC, 1350),        // Soul Fighter Viego

        // ========== KAYN ==========
        "Kayn_0" to Pair(SkinTier.DEFAULT, 0),
        "Kayn_1" to Pair(SkinTier.EPIC, 1350),         // Soulhunter Kayn
        "Kayn_2" to Pair(SkinTier.LEGENDARY, 1820),    // Odyssey Kayn
        "Kayn_3" to Pair(SkinTier.EPIC, 1350),         // Nightbringer Kayn
        "Kayn_4" to Pair(SkinTier.MYTHIC, 0),          // Nightbringer Kayn Prestige
        "Kayn_5" to Pair(SkinTier.EPIC, 1350),         // Snow Moon Kayn
        "Kayn_6" to Pair(SkinTier.LEGENDARY, 1820),    // Soul Fighter Kayn

        // ========== RENEKTON ==========
        "Renekton_0" to Pair(SkinTier.DEFAULT, 0),
        "Renekton_1" to Pair(SkinTier.BUDGET, 520),    // Galactic Renekton
        "Renekton_2" to Pair(SkinTier.BUDGET, 520),    // Outback Renekton
        "Renekton_3" to Pair(SkinTier.STANDARD, 975),  // Bloodfury Renekton
        "Renekton_4" to Pair(SkinTier.STANDARD, 750),  // Rune Wars Renekton
        "Renekton_5" to Pair(SkinTier.EPIC, 1350),     // Scorched Earth Renekton
        "Renekton_6" to Pair(SkinTier.STANDARD, 750),  // Pool Party Renekton
        "Renekton_7" to Pair(SkinTier.LEGENDARY, 1820), // Prehistoric Renekton
        "Renekton_8" to Pair(SkinTier.BUDGET, 750),    // SKT T1 Renekton
        "Renekton_9" to Pair(SkinTier.EPIC, 1350),     // Renektoy
        "Renekton_10" to Pair(SkinTier.EPIC, 1350),    // Hextech Renekton
        "Renekton_11" to Pair(SkinTier.EPIC, 1350),    // Blackfrost Renekton
        "Renekton_12" to Pair(SkinTier.EPIC, 1350),    // PROJECT: Renekton
        "Renekton_13" to Pair(SkinTier.EPIC, 1350)     // Worlds 2022 Renekton
    )

    /**
     * Skin fiyatını ve tier'ını döndürür
     * @param championId Şampiyon ID'si (örn: "Ahri")
     * @param skinNum Skin numarası (0 = default)
     * @return Pair(SkinTier, RP Price) veya null
     */
    fun getSkinPrice(championId: String, skinNum: Int): Pair<SkinTier, Int>? {
        val key = "${championId}_${skinNum}"
        return skinPrices[key]
    }

    /**
     * Şampiyonun tüm skin fiyatlarını döndürür
     */
    fun getAllSkinPrices(championId: String): Map<Int, Pair<SkinTier, Int>> {
        return skinPrices
            .filterKeys { it.startsWith("${championId}_") }
            .mapKeys { it.key.substringAfter("_").toInt() }
    }
}
