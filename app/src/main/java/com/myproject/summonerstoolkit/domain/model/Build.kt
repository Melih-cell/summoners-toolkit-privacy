package com.myproject.summonerstoolkit.domain.model

data class ChampionBuild(
    val championId: String,
    val role: ChampionRole,
    val skillOrder: SkillOrder,
    val summonerSpells: SummonerSpells,
    val startingItems: List<String>,
    val coreItems: List<String>,
    val situationalItems: List<String>,
    val boots: List<String>,
    val runePageId: String,
    val primaryRune: String,
    val secondaryRune: String,
    val tips: List<String>,
    val difficulty: Difficulty,
    val winRate: Float,
    val pickRate: Float
)

data class SkillOrder(
    val maxOrder: List<SkillKey>, // Q, W, E sırası
    val firstThreeLevels: List<SkillKey>, // İlk 3 level
    val priority: String // "Q > W > E" formatında
)

enum class SkillKey(val displayName: String) {
    Q("Q"),
    W("W"),
    E("E"),
    R("R")
}

data class SummonerSpells(
    val spell1: String,
    val spell2: String
)

enum class ChampionRole(val displayName: String, val icon: String) {
    TOP("Top", "top"),
    JUNGLE("Orman", "jungle"),
    MID("Mid", "mid"),
    ADC("ADC", "adc"),
    SUPPORT("Destek", "support")
}

enum class Difficulty(val displayName: String, val level: Int) {
    EASY("Kolay", 1),
    MEDIUM("Orta", 2),
    HARD("Zor", 3)
}

data class CounterInfo(
    val championId: String,
    val strongAgainst: List<CounterPick>, // Bu şampiyon bunlara karşı güçlü
    val weakAgainst: List<CounterPick>, // Bu şampiyona karşı zayıf
    val evenMatchups: List<CounterPick> // Dengeli eşleşmeler
)

data class CounterPick(
    val championId: String,
    val championName: String,
    val winRate: Float,
    val difficulty: Difficulty,
    val tips: List<String>
)

data class ChampionCombo(
    val championId: String,
    val combos: List<Combo>
)

data class Combo(
    val name: String,
    val description: String,
    val sequence: List<String>, // ["Q", "Flash", "E", "R", "AA"]
    val difficulty: Difficulty,
    val damage: ComboDamage,
    val tips: String
)

enum class ComboDamage(val displayName: String) {
    LOW("Düşük Hasar"),
    MEDIUM("Orta Hasar"),
    HIGH("Yüksek Hasar"),
    BURST("Burst Hasar"),
    EXECUTE("Execute")
}

data class TierListEntry(
    val championId: String,
    val championName: String,
    val role: ChampionRole,
    val tier: Tier,
    val winRate: Float,
    val pickRate: Float,
    val banRate: Float,
    val trend: Trend
)

enum class Tier(val displayName: String, val color: Long) {
    S_PLUS("S+", 0xFFFF5722),
    S("S", 0xFFFF7043),
    A("A", 0xFFFFA726),
    B("B", 0xFFFFEE58),
    C("C", 0xFF66BB6A),
    D("D", 0xFF42A5F5)
}

enum class Trend(val displayName: String) {
    RISING("Yükseliyor"),
    STABLE("Stabil"),
    FALLING("Düşüyor")
}

// ==================== BOT LANE SYNERGY ====================

data class BotLaneSynergy(
    val championId: String,
    val championName: String,
    val role: BotLaneRole,
    val synergies: List<SynergyPair>,
    val weakPairings: List<SynergyPair>
)

data class SynergyPair(
    val partnerChampionId: String,
    val partnerChampionName: String,
    val synergyScore: SynergyScore,
    val winRate: Float,
    val playStyle: PlayStyle,
    val powerSpike: PowerSpike,
    val description: String,
    val tips: List<String>,
    val combo: String? = null // Örn: "Leona E + Jhin W = Root Zinciri"
)

enum class BotLaneRole(val displayName: String) {
    ADC("ADC"),
    SUPPORT("Support")
}

enum class SynergyScore(val displayName: String, val color: Long) {
    S_TIER("S Tier", 0xFFFF5722),
    A_TIER("A Tier", 0xFFFFA726),
    B_TIER("B Tier", 0xFFFFEE58),
    C_TIER("C Tier", 0xFF66BB6A)
}

enum class PlayStyle(val displayName: String, val description: String) {
    AGGRESSIVE("Agresif", "Erken baskı ve kill potansiyeli"),
    POKE("Poke", "Uzaktan hasar ve yıpratma"),
    ALL_IN("All-In", "Tam angaje ve burst hasar"),
    SUSTAIN("Sustain", "İyileşme ve lane dayanıklılığı"),
    SCALING("Scaling", "Geç oyun odaklı farm"),
    PICK("Pick", "Tek hedef yakalama"),
    PROTECT("Protect", "ADC koruma odaklı"),
    ENGAGE("Engage", "Takım kavgası başlatma")
}

enum class PowerSpike(val displayName: String) {
    EARLY("Erken Oyun (1-6)"),
    MID("Orta Oyun (6-11)"),
    LATE("Geç Oyun (11+)"),
    LEVEL_2("Level 2 Spike"),
    LEVEL_6("Level 6 Spike"),
    FIRST_ITEM("İlk Eşya")
}

// ==================== LANE MATCHUP DETAYLI ====================

data class LaneMatchupInfo(
    val championId: String,
    val lane: ChampionRole,
    val matchups: List<DetailedMatchup>
)

data class DetailedMatchup(
    val enemyChampionId: String,
    val enemyChampionName: String,
    val difficulty: MatchupDifficulty,
    val winRate: Float,
    val goldDiffAt15: Int, // +200 veya -150 gibi
    val laneTips: List<LaneTip>,
    val keyAbilitiesToDodge: List<String>, // Örn: ["Lux Q", "Syndra E"]
    val tradingPattern: String,
    val itemsToBuy: List<String>,
    val summonerSpellTips: String?,
    val earlyGame: String,
    val midGame: String,
    val lateGame: String,
    val teamfightTips: String
)

enum class MatchupDifficulty(val displayName: String, val color: Long, val level: Int) {
    VERY_EASY("Çok Kolay", 0xFF4CAF50, 1),
    EASY("Kolay", 0xFF8BC34A, 2),
    SKILL_MATCHUP("Skill Matchup", 0xFFFFEB3B, 3),
    HARD("Zor", 0xFFFF9800, 4),
    VERY_HARD("Çok Zor", 0xFFE84057, 5),
    COUNTER("Hard Counter", 0xFF9C27B0, 6)
}

data class LaneTip(
    val phase: GamePhase,
    val tip: String,
    val importance: TipImportance
)

enum class GamePhase(val displayName: String) {
    LEVEL_1("Level 1"),
    LEVEL_2_3("Level 2-3"),
    LEVEL_6("Level 6"),
    EARLY_LANING("Erken Lane"),
    MID_LANING("Orta Lane"),
    POST_LANING("Lane Sonrası"),
    TEAMFIGHT("Takım Kavgası")
}

enum class TipImportance(val displayName: String, val color: Long) {
    CRITICAL("Kritik", 0xFFE84057),
    HIGH("Yüksek", 0xFFFF9800),
    MEDIUM("Orta", 0xFFFFEB3B),
    LOW("Düşük", 0xFF4CAF50)
}

// ==================== TEAM COMPOSITION ====================

data class TeamCompAdvice(
    val championId: String,
    val goodWith: List<TeamSynergyChamp>, // Takımda iyi çalıştığı şampiyonlar
    val badWith: List<TeamSynergyChamp>, // Takımda kötü çalıştığı şampiyonlar
    val goodAgainst: List<TeamSynergyChamp>, // Karşı takımda olunca iyi
    val badAgainst: List<TeamSynergyChamp> // Karşı takımda olunca kötü
)

data class TeamSynergyChamp(
    val championId: String,
    val championName: String,
    val reason: String,
    val synergyType: TeamSynergyType
)

enum class TeamSynergyType(val displayName: String) {
    WOMBO_COMBO("Wombo Combo"),
    PROTECT_COMP("Protect Comp"),
    DIVE_COMP("Dive Comp"),
    POKE_COMP("Poke Comp"),
    SPLIT_PUSH("Split Push"),
    ENGAGE("Engage"),
    DISENGAGE("Disengage"),
    SCALING("Scaling"),
    EARLY_GAME("Early Game")
}

// ==================== LANE SYNERGY (Mid-Jung, Top-Jung) ====================

data class LaneSynergy(
    val championId: String,
    val championName: String,
    val role: LaneRole,
    val synergies: List<LaneSynergyPair>,
    val weakPairings: List<LaneSynergyPair>
)

data class LaneSynergyPair(
    val partnerChampionId: String,
    val partnerChampionName: String,
    val partnerRole: LaneRole,
    val synergyScore: SynergyScore,
    val winRate: Float,
    val gankStyle: GankStyle,
    val powerSpike: PowerSpike,
    val description: String,
    val tips: List<String>,
    val combo: String? = null
)

enum class LaneRole(val displayName: String, val icon: String, val color: Long) {
    TOP("Top", "🛡️", 0xFF8B5A2B),
    JUNGLE("Orman", "🌲", 0xFF228B22),
    MID("Mid", "⚡", 0xFF9932CC)
}

enum class GankStyle(val displayName: String, val description: String) {
    DIVE("Dive", "Kule altı dalış ve burst hasar"),
    CC_CHAIN("CC Zinciri", "Arka arkaya CC ve kontrol"),
    BURST("Burst", "Hızlı hasar ve one-shot potansiyeli"),
    SLOW_PUSH("Slow Push", "Dalga kontrolü ve kule baskısı"),
    COUNTER_GANK("Counter Gank", "Düşman jungler'ı yakalama"),
    FLANK("Flank", "Arkadan sarma ve sürpriz gank"),
    LEVEL_2_CHEESE("Level 2 Cheese", "Erken level baskısı"),
    INVADE("Invade", "Düşman ormanına baskın")
}
