package com.myproject.summonerstoolkit.data.local

import com.myproject.summonerstoolkit.domain.model.*

object ChampionDataProvider {

    // ============ TIER LIST (Patch 26.1.1 Meta) ============
    fun getTierList(): List<TierListEntry> = listOf(
        // S+ Tier - 2026 Meta Dominators
        TierListEntry("Mel", "Mel", ChampionRole.MID, Tier.S_PLUS, 54.2f, 15.8f, 32.5f, Trend.RISING),
        TierListEntry("Ambessa", "Ambessa", ChampionRole.TOP, Tier.S_PLUS, 52.8f, 14.2f, 28.1f, Trend.STABLE),
        TierListEntry("Viego", "Viego", ChampionRole.JUNGLE, Tier.S_PLUS, 53.1f, 12.5f, 22.3f, Trend.RISING),
        TierListEntry("Smolder", "Smolder", ChampionRole.ADC, Tier.S_PLUS, 52.5f, 18.7f, 15.2f, Trend.RISING),

        // S Tier - Strong Picks
        TierListEntry("Yone", "Yone", ChampionRole.MID, Tier.S, 51.8f, 16.5f, 18.3f, Trend.STABLE),
        TierListEntry("Aurora", "Aurora", ChampionRole.MID, Tier.S, 51.5f, 9.8f, 14.2f, Trend.FALLING),
        TierListEntry("KSante", "K'Sante", ChampionRole.TOP, Tier.S, 51.2f, 8.5f, 20.1f, Trend.FALLING),
        TierListEntry("Jinx", "Jinx", ChampionRole.ADC, Tier.S, 52.3f, 19.2f, 8.5f, Trend.STABLE),
        TierListEntry("Thresh", "Thresh", ChampionRole.SUPPORT, Tier.S, 51.8f, 12.2f, 6.2f, Trend.STABLE),
        TierListEntry("LeeSin", "Lee Sin", ChampionRole.JUNGLE, Tier.S, 51.2f, 14.8f, 11.5f, Trend.STABLE),
        TierListEntry("Ahri", "Ahri", ChampionRole.MID, Tier.S, 52.5f, 13.1f, 7.8f, Trend.RISING),
        TierListEntry("Caitlyn", "Caitlyn", ChampionRole.ADC, Tier.S, 52.1f, 17.4f, 10.2f, Trend.STABLE),
        TierListEntry("Nautilus", "Nautilus", ChampionRole.SUPPORT, Tier.S, 52.2f, 10.8f, 8.5f, Trend.STABLE),
        TierListEntry("Aatrox", "Aatrox", ChampionRole.TOP, Tier.S, 51.5f, 11.2f, 9.8f, Trend.RISING),
        TierListEntry("Kindred", "Kindred", ChampionRole.JUNGLE, Tier.S, 52.0f, 8.5f, 5.2f, Trend.RISING),
        TierListEntry("Renata", "Renata Glasc", ChampionRole.SUPPORT, Tier.S, 52.8f, 7.2f, 4.5f, Trend.RISING),

        // A Tier - Solid Picks
        TierListEntry("Yasuo", "Yasuo", ChampionRole.MID, Tier.A, 50.8f, 14.2f, 16.6f, Trend.STABLE),
        TierListEntry("Darius", "Darius", ChampionRole.TOP, Tier.A, 51.2f, 9.5f, 12.2f, Trend.STABLE),
        TierListEntry("Kayn", "Kayn", ChampionRole.JUNGLE, Tier.A, 51.5f, 11.2f, 7.5f, Trend.STABLE),
        TierListEntry("Lux", "Lux", ChampionRole.SUPPORT, Tier.A, 51.9f, 13.5f, 4.2f, Trend.STABLE),
        TierListEntry("Jhin", "Jhin", ChampionRole.ADC, Tier.A, 51.2f, 15.1f, 5.5f, Trend.STABLE),
        TierListEntry("Zed", "Zed", ChampionRole.MID, Tier.A, 50.5f, 12.8f, 19.5f, Trend.FALLING),
        TierListEntry("Vayne", "Vayne", ChampionRole.ADC, Tier.A, 51.8f, 11.5f, 9.9f, Trend.STABLE),
        TierListEntry("Leona", "Leona", ChampionRole.SUPPORT, Tier.A, 51.5f, 9.2f, 7.1f, Trend.STABLE),
        TierListEntry("Graves", "Graves", ChampionRole.JUNGLE, Tier.A, 51.2f, 8.8f, 6.2f, Trend.STABLE),
        TierListEntry("Irelia", "Irelia", ChampionRole.TOP, Tier.A, 50.2f, 10.1f, 13.8f, Trend.FALLING),
        TierListEntry("Orianna", "Orianna", ChampionRole.MID, Tier.A, 51.0f, 7.5f, 3.2f, Trend.RISING),
        TierListEntry("Senna", "Senna", ChampionRole.SUPPORT, Tier.A, 51.3f, 10.5f, 5.8f, Trend.STABLE),
        TierListEntry("Hecarim", "Hecarim", ChampionRole.JUNGLE, Tier.A, 51.8f, 9.2f, 8.5f, Trend.RISING),
        TierListEntry("Jax", "Jax", ChampionRole.TOP, Tier.A, 51.5f, 8.2f, 7.5f, Trend.STABLE),
        TierListEntry("Ezreal", "Ezreal", ChampionRole.ADC, Tier.A, 50.2f, 22.1f, 5.5f, Trend.STABLE),

        // B Tier - Average Picks
        TierListEntry("Garen", "Garen", ChampionRole.TOP, Tier.B, 51.5f, 7.5f, 2.1f, Trend.STABLE),
        TierListEntry("MissFortune", "Miss Fortune", ChampionRole.ADC, Tier.B, 51.0f, 9.9f, 4.5f, Trend.STABLE),
        TierListEntry("Blitzcrank", "Blitzcrank", ChampionRole.SUPPORT, Tier.B, 50.8f, 8.2f, 9.5f, Trend.STABLE),
        TierListEntry("MasterYi", "Master Yi", ChampionRole.JUNGLE, Tier.B, 50.5f, 7.8f, 6.8f, Trend.FALLING),
        TierListEntry("Viktor", "Viktor", ChampionRole.MID, Tier.B, 50.8f, 6.5f, 3.8f, Trend.STABLE),
        TierListEntry("Morgana", "Morgana", ChampionRole.SUPPORT, Tier.B, 50.5f, 8.5f, 10.2f, Trend.STABLE),
        TierListEntry("Nasus", "Nasus", ChampionRole.TOP, Tier.B, 50.8f, 5.2f, 4.5f, Trend.STABLE),
        TierListEntry("JarvanIV", "Jarvan IV", ChampionRole.JUNGLE, Tier.B, 50.2f, 6.5f, 3.2f, Trend.STABLE),

        // C Tier - Below Average
        TierListEntry("Teemo", "Teemo", ChampionRole.TOP, Tier.C, 49.8f, 5.2f, 7.5f, Trend.STABLE),
        TierListEntry("Ryze", "Ryze", ChampionRole.MID, Tier.C, 48.5f, 3.1f, 2.2f, Trend.FALLING),
        TierListEntry("Azir", "Azir", ChampionRole.MID, Tier.C, 48.8f, 4.5f, 2.8f, Trend.FALLING),
        TierListEntry("Aphelios", "Aphelios", ChampionRole.ADC, Tier.C, 49.2f, 6.2f, 3.5f, Trend.STABLE),

        // D Tier - Struggling
        TierListEntry("Corki", "Corki", ChampionRole.MID, Tier.D, 47.5f, 2.8f, 1.5f, Trend.FALLING),
        TierListEntry("Kalista", "Kalista", ChampionRole.ADC, Tier.D, 47.2f, 2.2f, 1.8f, Trend.FALLING)
    )

    // ============ BUILDS ============
    fun getChampionBuild(championId: String): ChampionBuild? {
        return builds[championId.lowercase()]
    }

    private val builds = mapOf(
        "yasuo" to ChampionBuild(
            championId = "Yasuo",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.Q),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1055", "2003"), // Doran's Blade, Health Pot
            coreItems = listOf("3031", "3046", "3072"), // IE, Phantom Dancer, BT
            situationalItems = listOf("3139", "3026", "3156"), // Mercurial, GA, Maw
            boots = listOf("3006", "3111"), // Berserker's, Mercury's
            runePageId = "Precision",
            primaryRune = "Lethal Tempo",
            secondaryRune = "Resolve",
            tips = listOf(
                "E ile minyon arasında dash yaparak mobilite kazan",
                "Rüzgar duvarını (W) kritik skillshot'ları engellemek için sakla",
                "2 Q stack'i ile 3. Q tornado atar",
                "R sadece havadaki düşmanlara kullanılabilir"
            ),
            difficulty = Difficulty.HARD,
            winRate = 50.5f,
            pickRate = 13.2f
        ),

        "yone" to ChampionBuild(
            championId = "Yone",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("3031", "3046", "6673"), // IE, PD, Shieldbow
            situationalItems = listOf("3139", "3026", "3156"),
            boots = listOf("3006", "3111"),
            runePageId = "Precision",
            primaryRune = "Lethal Tempo",
            secondaryRune = "Domination",
            tips = listOf(
                "E ile trade yap ve güvenli şekilde geri dön",
                "Q3 + R combo ile takım savaşı başlat",
                "W shield'i trade'lerde kullan",
                "E süresi dolmadan R kullanabilirsin"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.2f,
            pickRate = 14.5f
        ),

        "zed" to ChampionBuild(
            championId = "Zed",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1036", "2003", "2003"), // Long Sword, 2x Pot
            coreItems = listOf("6697", "3142", "3814"), // Hubris, Youmuu's, Edge of Night
            situationalItems = listOf("6676", "3179", "6694"),
            boots = listOf("3158", "3111"), // Ionian, Mercury's
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Sorcery",
            tips = listOf(
                "W>E>Q poke combo ile lane'de baskı kur",
                "R ile dalış yap, W'yi kaçış için sakla",
                "R gölgesine dönmeden önce tüm hasarı ver",
                "3 shuriken vurmak önemli burst için"
            ),
            difficulty = Difficulty.HARD,
            winRate = 50.2f,
            pickRate = 11.8f
        ),

        "ahri" to ChampionBuild(
            championId = "Ahri",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1056", "2003"), // Doran's Ring
            coreItems = listOf("6655", "3089", "3135"), // Luden's, Rabadon's, Void
            situationalItems = listOf("3157", "3102", "3165"),
            boots = listOf("3020", "3158"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Inspiration",
            tips = listOf(
                "E charm'ı önce at, sonra Q ile tam hasar ver",
                "R'yi hem saldırı hem kaçış için kullan",
                "Q gidiş-dönüşte true damage verir",
                "Pasif ile can regenerasyonu unutma"
            ),
            difficulty = Difficulty.EASY,
            winRate = 52.3f,
            pickRate = 12.1f
        ),

        "jinx" to ChampionBuild(
            championId = "Jinx",
            role = ChampionRole.ADC,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.Q),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Heal"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("3031", "3094", "3085"), // IE, RFC, Runaan's
            situationalItems = listOf("3036", "3072", "3026"),
            boots = listOf("3006"),
            runePageId = "Precision",
            primaryRune = "Lethal Tempo",
            secondaryRune = "Domination",
            tips = listOf(
                "Rocket (Q) ile poke yap, minigun ile DPS",
                "Get Excited pasifi ile takım savaşlarında snowball",
                "E tuzaklarını kaçış yollarına koy",
                "R ile düşük can düşmanları execute et"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 52.1f,
            pickRate = 18.2f
        ),

        "thresh" to ChampionBuild(
            championId = "Thresh",
            role = ChampionRole.SUPPORT,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("3858", "2003"), // Relic Shield
            coreItems = listOf("3109", "3190", "3050"), // Knight's Vow, Locket, Zeke's
            situationalItems = listOf("3107", "3222", "4401"),
            boots = listOf("3117", "3111"), // Mobility, Mercury's
            runePageId = "Resolve",
            primaryRune = "Aftershock",
            secondaryRune = "Inspiration",
            tips = listOf(
                "Hook (Q) tutmadan önce E ile yavaşlat",
                "Lantern (W) ile ADC'yi kurtar",
                "E pasifi ile güçlü AA trade yap",
                "R ile takım savaşında alan kontrolü sağla"
            ),
            difficulty = Difficulty.HARD,
            winRate = 51.5f,
            pickRate = 11.2f
        ),

        "leesin" to ChampionBuild(
            championId = "LeeSin",
            role = ChampionRole.JUNGLE,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Smite"),
            startingItems = listOf("1035", "2003"), // Jungle Item
            coreItems = listOf("6692", "3071", "3156"), // Eclipse, Black Cleaver, Maw
            situationalItems = listOf("3026", "3053", "6333"),
            boots = listOf("3158", "3111"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Inspiration",
            tips = listOf(
                "Q>Q>R>Q combo ile insec yap",
                "Ward hop ile mobilite kazan",
                "Erken oyunda güçlüsün, snowball yap",
                "R ile priority hedefi takıma tekme at"
            ),
            difficulty = Difficulty.HARD,
            winRate = 50.8f,
            pickRate = 15.3f
        ),

        "darius" to ChampionBuild(
            championId = "Darius",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ghost"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("6632", "3053", "3742"),
            situationalItems = listOf("3071", "3156", "3026"),
            boots = listOf("3111", "3047"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf(
                "5 stack bleeding ile R gerçek hasar verir",
                "Q dış kenarıyla can çal",
                "Ghost ile kiting'e karşı koy",
                "E pull ile combo başlat"
            ),
            difficulty = Difficulty.EASY,
            winRate = 51.0f,
            pickRate = 8.5f
        ),

        "garen" to ChampionBuild(
            championId = "Garen",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "E > Q > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3078", "3742", "3053"),
            situationalItems = listOf("3071", "3065", "3075"),
            boots = listOf("3009", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf(
                "Q ile slow kır ve silence ver",
                "E spinle minyon arasında trade yap",
                "Pasif ile lane sustain sağla",
                "Villain'e R true damage verir"
            ),
            difficulty = Difficulty.EASY,
            winRate = 51.2f,
            pickRate = 6.5f
        ),

        "irelia" to ChampionBuild(
            championId = "Irelia",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.Q),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("3153", "3078", "3053"),
            situationalItems = listOf("3026", "3156", "3139"),
            boots = listOf("3111", "3047"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf(
                "Pasif 4 stack ile all-in yap",
                "Q reset için düşük can minyon kullan",
                "E'yi düşmanın arkasına at",
                "W ile burst hasarı azalt"
            ),
            difficulty = Difficulty.HARD,
            winRate = 49.5f,
            pickRate = 9.1f
        ),

        "camille" to ChampionBuild(
            championId = "Camille",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("3078", "3748", "3053"),
            situationalItems = listOf("3026", "3156", "3742"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Resolve",
            tips = listOf(
                "Q2 true damage için bekle",
                "E ile wall jump ve stun",
                "R ile düşmanı izole et",
                "Pasif shield'i trade'lerde kullan"
            ),
            difficulty = Difficulty.HARD,
            winRate = 50.8f,
            pickRate = 7.2f
        ),

        "renekton" to ChampionBuild(
            championId = "Renekton",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("6631", "3071", "3053"),
            situationalItems = listOf("3026", "3156", "3742"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf(
                "50 fury ile empowered W stun",
                "E-AA-W-Q-E combo ile trade",
                "R ile teamfight'ta tanky ol",
                "Early game dominant ol"
            ),
            difficulty = Difficulty.EASY,
            winRate = 48.5f,
            pickRate = 4.2f
        ),

        "aatrox" to ChampionBuild(
            championId = "Aatrox",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("6630", "3071", "3053"),
            situationalItems = listOf("3026", "3156", "3742"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf(
                "Q sweetspot'larını tuttur",
                "W ile düşmanı çek, Q3 garantile",
                "E ile Q reposition yap",
                "R ile lifesteal artışı al"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 49.8f,
            pickRate = 8.7f
        ),

        "lux" to ChampionBuild(
            championId = "Lux",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.Q, SkillKey.E),
                priority = "E > Q > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Barrier"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("6655", "3089", "3135"),
            situationalItems = listOf("3157", "3102", "3165"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "Arcane Comet",
            secondaryRune = "Inspiration",
            tips = listOf(
                "Q-E-AA combo ile pasif patlat",
                "E'yi zone tool olarak kullan",
                "W ile takımı shield'le",
                "R ile uzaktan kill al"
            ),
            difficulty = Difficulty.EASY,
            winRate = 50.5f,
            pickRate = 7.5f
        ),

        "syndra" to ChampionBuild(
            championId = "Syndra",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("6655", "3089", "3135"),
            situationalItems = listOf("3157", "3102", "3165"),
            boots = listOf("3020", "3158"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Sorcery",
            tips = listOf(
                "Q-E stun combo'yu pratik et",
                "7 orb ile R maximum damage verir",
                "W ile jungle kamp çal",
                "E ile gank'ları durdur"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 49.2f,
            pickRate = 5.8f
        ),

        "katarina" to ChampionBuild(
            championId = "Katarina",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "E > Q > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1036", "2003"),
            coreItems = listOf("3152", "3115", "3089"),
            situationalItems = listOf("3157", "3135", "3165"),
            boots = listOf("3020", "3158"),
            runePageId = "Domination",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf(
                "Dagger'lara E ile reset al",
                "E-W-Q-E combo ile trade",
                "R'ı teamfight'ta doğru zamanda kullan",
                "Roam ile diğer lane'leri snowball et"
            ),
            difficulty = Difficulty.HARD,
            winRate = 50.1f,
            pickRate = 8.9f
        ),

        "orianna" to ChampionBuild(
            championId = "Orianna",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Barrier"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("6655", "3089", "3135"),
            situationalItems = listOf("3157", "3102", "3165"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "Phase Rush",
            secondaryRune = "Inspiration",
            tips = listOf(
                "Ball pozisyonunu takip et",
                "E ile engage şampiyonlarına ball ver",
                "R ile wombo combo yap",
                "Q-W ile lane control sağla"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 49.8f,
            pickRate = 4.5f
        ),

        "vayne" to ChampionBuild(
            championId = "Vayne",
            role = ChampionRole.ADC,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Heal"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("3153", "6672", "3031"),
            situationalItems = listOf("3139", "3026", "3156"),
            boots = listOf("3006", "3111"),
            runePageId = "Precision",
            primaryRune = "Lethal Tempo",
            secondaryRune = "Domination",
            tips = listOf(
                "W pasif ile tank'ları eritir",
                "E ile duvara condemn",
                "Q ile kiting yap",
                "R'da görünmezken reposition"
            ),
            difficulty = Difficulty.HARD,
            winRate = 51.5f,
            pickRate = 10.5f
        ),

        "caitlyn" to ChampionBuild(
            championId = "Caitlyn",
            role = ChampionRole.ADC,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Heal"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("6672", "3031", "3094"),
            situationalItems = listOf("3139", "3026", "3036"),
            boots = listOf("3006", "3009"),
            runePageId = "Precision",
            primaryRune = "Fleet Footwork",
            secondaryRune = "Sorcery",
            tips = listOf(
                "Headshot pasifini trade'lerde kullan",
                "W tuzaklarını brush'lara koy",
                "E-Q combo ile poke",
                "R ile düşük canlı hedefleri bitir"
            ),
            difficulty = Difficulty.EASY,
            winRate = 51.9f,
            pickRate = 16.4f
        ),

        "ezreal" to ChampionBuild(
            championId = "Ezreal",
            role = ChampionRole.ADC,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.Q),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Heal"),
            startingItems = listOf("1083", "2003"),
            coreItems = listOf("6632", "3508", "3042"),
            situationalItems = listOf("3139", "3026", "3036"),
            boots = listOf("3158", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Inspiration",
            tips = listOf(
                "Q spam ile poke ve stack kasma",
                "W-E combo ile burst",
                "E'yi savunma için sakla",
                "R ile wave clear ve snipe"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 49.8f,
            pickRate = 20.1f
        ),

        "kaisa" to ChampionBuild(
            championId = "Kaisa",
            role = ChampionRole.ADC,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Heal"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("6672", "3115", "3124"),
            situationalItems = listOf("3139", "3026", "3156"),
            boots = listOf("3006", "3111"),
            runePageId = "Precision",
            primaryRune = "Hail of Blades",
            secondaryRune = "Domination",
            tips = listOf(
                "Pasif stack'i W ile mark'la",
                "Q evolve için AD stack et",
                "E'yi engage ve escape için kullan",
                "R ile marked hedeflere dash"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 50.2f,
            pickRate = 12.8f
        ),

        "jhin" to ChampionBuild(
            championId = "Jhin",
            role = ChampionRole.ADC,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Heal"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("6672", "3094", "3031"),
            situationalItems = listOf("3139", "3036", "3026"),
            boots = listOf("3009", "3006"),
            runePageId = "Precision",
            primaryRune = "Fleet Footwork",
            secondaryRune = "Sorcery",
            tips = listOf(
                "4. shot her zaman crit atar",
                "W ile root at, team follow alsın",
                "E tuzaklarıyla vision kontrol",
                "R ile uzaktan snipe"
            ),
            difficulty = Difficulty.EASY,
            winRate = 51.8f,
            pickRate = 14.2f
        ),

        "missfortune" to ChampionBuild(
            championId = "MissFortune",
            role = ChampionRole.ADC,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Heal"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("6692", "3036", "3031"),
            situationalItems = listOf("3139", "3026", "3094"),
            boots = listOf("3006", "3009"),
            runePageId = "Sorcery",
            primaryRune = "Arcane Comet",
            secondaryRune = "Precision",
            tips = listOf(
                "Q bounce ile arkadaki hedefi vur",
                "Pasif ile target değiştirerek DPS artır",
                "E slow ile R kanalını garantile",
                "R'ı narrow alanlarda kullan"
            ),
            difficulty = Difficulty.EASY,
            winRate = 50.8f,
            pickRate = 8.9f
        ),

        "lulu" to ChampionBuild(
            championId = "Lulu",
            role = ChampionRole.SUPPORT,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.W, SkillKey.Q),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.W, SkillKey.Q),
                priority = "E > W > Q"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("3850", "2003"),
            coreItems = listOf("3504", "3011", "3107"),
            situationalItems = listOf("3222", "3190", "4005"),
            boots = listOf("3158", "3111"),
            runePageId = "Sorcery",
            primaryRune = "Summon Aery",
            secondaryRune = "Resolve",
            tips = listOf(
                "W ile düşmanı polymorph et",
                "E shield + pix damage combo",
                "R ile carry'yi büyüt ve knockup",
                "Q slow ile gank setup"
            ),
            difficulty = Difficulty.EASY,
            winRate = 51.2f,
            pickRate = 7.8f
        ),

        "nautilus" to ChampionBuild(
            championId = "Nautilus",
            role = ChampionRole.SUPPORT,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "E > Q > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("3858", "2003"),
            coreItems = listOf("3001", "3190", "3109"),
            situationalItems = listOf("3110", "3065", "4401"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Aftershock",
            secondaryRune = "Domination",
            tips = listOf(
                "Q hook ile engage",
                "Pasif root her AA'da",
                "R ile priority hedefi lockdown",
                "W shield ile trade al"
            ),
            difficulty = Difficulty.EASY,
            winRate = 52.0f,
            pickRate = 9.8f
        ),

        "leona" to ChampionBuild(
            championId = "Leona",
            role = ChampionRole.SUPPORT,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.W, SkillKey.Q, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                priority = "W > Q > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("3858", "2003"),
            coreItems = listOf("3190", "3001", "3109"),
            situationalItems = listOf("3110", "3065", "4401"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Aftershock",
            secondaryRune = "Domination",
            tips = listOf(
                "E-Q combo ile stun zinciri",
                "W aktifken engage ol",
                "R ile AoE stun at",
                "Pasif'i ADC'nin patlatmasını bekle"
            ),
            difficulty = Difficulty.EASY,
            winRate = 51.2f,
            pickRate = 8.2f
        ),

        "morgana" to ChampionBuild(
            championId = "Morgana",
            role = ChampionRole.SUPPORT,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("3850", "2003"),
            coreItems = listOf("3157", "6655", "3116"),
            situationalItems = listOf("3135", "3165", "4005"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "Arcane Comet",
            secondaryRune = "Inspiration",
            tips = listOf(
                "Q binding 3 saniye root",
                "E black shield ile CC engelle",
                "W ile bush control",
                "R ile teamfight zoning"
            ),
            difficulty = Difficulty.EASY,
            winRate = 50.5f,
            pickRate = 6.5f
        ),

        "blitzcrank" to ChampionBuild(
            championId = "Blitzcrank",
            role = ChampionRole.SUPPORT,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("3858", "2003"),
            coreItems = listOf("3001", "3190", "3110"),
            situationalItems = listOf("3109", "3065", "4401"),
            boots = listOf("3158", "3111"),
            runePageId = "Resolve",
            primaryRune = "Aftershock",
            secondaryRune = "Inspiration",
            tips = listOf(
                "Q hook positioning critical",
                "E knockup garantili follow-up",
                "W ile roam hızı",
                "R silence ile combo tamamla"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 50.5f,
            pickRate = 7.2f
        ),

        "kayn" to ChampionBuild(
            championId = "Kayn",
            role = ChampionRole.JUNGLE,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Smite"),
            startingItems = listOf("1035", "2003"),
            coreItems = listOf("6693", "3071", "3156"),
            situationalItems = listOf("3026", "3053", "6609"),
            boots = listOf("3047", "3111"),
            runePageId = "Domination",
            primaryRune = "Conqueror",
            secondaryRune = "Precision",
            tips = listOf(
                "Rhaast için melee'lere, Shadow Assassin için range'e vur",
                "E ile duvardan geç ve gank",
                "Q ile dash + damage",
                "R ile hedef içine gir ve bekle"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.3f,
            pickRate = 10.2f
        ),

        "vi" to ChampionBuild(
            championId = "Vi",
            role = ChampionRole.JUNGLE,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Smite"),
            startingItems = listOf("1035", "2003"),
            coreItems = listOf("6631", "3053", "3742"),
            situationalItems = listOf("3026", "3156", "3071"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf(
                "Q charge ile engage",
                "E AA reset",
                "W armor shred stack et",
                "R ile carry'yi lockdown"
            ),
            difficulty = Difficulty.EASY,
            winRate = 51.5f,
            pickRate = 6.8f
        ),

        "viego" to ChampionBuild(
            championId = "Viego",
            role = ChampionRole.JUNGLE,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Smite"),
            startingItems = listOf("1035", "2003"),
            coreItems = listOf("6631", "3153", "3053"),
            situationalItems = listOf("3026", "3156", "3071"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Domination",
            tips = listOf(
                "Pasif ile öldürdüğün şampiyona dönüş",
                "W stun ile gank",
                "E mist ile vision deny",
                "R execute ile reset al"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 50.8f,
            pickRate = 8.5f
        ),

        "hecarim" to ChampionBuild(
            championId = "Hecarim",
            role = ChampionRole.JUNGLE,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Ghost", "Smite"),
            startingItems = listOf("1035", "2003"),
            coreItems = listOf("6631", "3053", "3742"),
            situationalItems = listOf("3065", "3071", "3026"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Domination",
            tips = listOf(
                "E charge ile flank",
                "Ghost + E = maximum hız",
                "Q spam ile DPS",
                "R fear ile teamfight disrupt"
            ),
            difficulty = Difficulty.MEDIUM,
            winRate = 50.5f,
            pickRate = 7.2f
        ),

        "elise" to ChampionBuild(
            championId = "Elise",
            role = ChampionRole.JUNGLE,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Smite"),
            startingItems = listOf("1035", "2003"),
            coreItems = listOf("3020", "4005", "3157"),
            situationalItems = listOf("3135", "3165", "3089"),
            boots = listOf("3020", "3158"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Sorcery",
            tips = listOf(
                "Human E stun ile gank",
                "Spider form Q execute",
                "Rappel ile tower aggro drop",
                "Early game dominant ol"
            ),
            difficulty = Difficulty.HARD,
            winRate = 49.5f,
            pickRate = 5.2f
        ),

        // ========== TOP LANE ==========
        "sett" to ChampionBuild(
            championId = "Sett",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("6631", "3053", "3742"),
            situationalItems = listOf("3143", "3065", "3748"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf("W timing çok önemli", "E ile stun ve pull", "R ile carry'yi takıma at"),
            difficulty = Difficulty.EASY,
            winRate = 51.5f,
            pickRate = 8.2f
        ),

        "jax" to ChampionBuild(
            championId = "Jax",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.W, SkillKey.E, SkillKey.Q),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.W, SkillKey.Q),
                priority = "W > E > Q"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3078", "3053", "3161"),
            situationalItems = listOf("3143", "3065", "3026"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf("E counterstrike timing", "Q ile gap close", "R aktif ile trade"),
            difficulty = Difficulty.MEDIUM,
            winRate = 50.8f,
            pickRate = 9.5f
        ),

        "mordekaiser" to ChampionBuild(
            championId = "Mordekaiser",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3116", "3157"),
            situationalItems = listOf("3089", "3135", "3065"),
            boots = listOf("3020", "3047"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Domination",
            tips = listOf("R ile carry izole et", "Pasif stackle", "E ile çek Q at"),
            difficulty = Difficulty.EASY,
            winRate = 51.2f,
            pickRate = 7.8f
        ),

        "shen" to ChampionBuild(
            championId = "Shen",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3068", "3748", "3742"),
            situationalItems = listOf("3143", "3065", "3193"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Domination",
            tips = listOf("R ile map pressure", "E taunt çok önemli", "W ile ADC koru"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.8f,
            pickRate = 6.5f
        ),

        "malphite" to ChampionBuild(
            championId = "Malphite",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3068", "3143", "3110"),
            situationalItems = listOf("3075", "3742", "3193"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Sorcery",
            tips = listOf("R ile engage", "Armor stack", "Q ile poke"),
            difficulty = Difficulty.EASY,
            winRate = 52.1f,
            pickRate = 5.8f
        ),

        "nasus" to ChampionBuild(
            championId = "Nasus",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3078", "3065", "3110"),
            situationalItems = listOf("3143", "3742", "3193"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Fleet Footwork",
            secondaryRune = "Resolve",
            tips = listOf("Q stackle", "W ile slow", "Geç oyun canavar"),
            difficulty = Difficulty.EASY,
            winRate = 51.5f,
            pickRate = 6.2f
        ),

        "ornn" to ChampionBuild(
            championId = "Ornn",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3068", "3143", "3110"),
            situationalItems = listOf("3075", "3193", "3065"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Inspiration",
            tips = listOf("R ile engage", "Takıma item yükselt", "W brittle önemli"),
            difficulty = Difficulty.MEDIUM,
            winRate = 52.5f,
            pickRate = 4.5f
        ),

        "gangplank" to ChampionBuild(
            championId = "Gangplank",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("2033"),
            coreItems = listOf("3078", "6676", "3031"),
            situationalItems = listOf("3036", "3072", "6694"),
            boots = listOf("3158", "3047"),
            runePageId = "Precision",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Inspiration",
            tips = listOf("Barrel combo öğren", "W ile CC temizle", "R ile global etki"),
            difficulty = Difficulty.HARD,
            winRate = 48.5f,
            pickRate = 5.2f
        ),

        "tryndamere" to ChampionBuild(
            championId = "Tryndamere",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                priority = "E > Q > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ghost"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("6672", "3031", "6673"),
            situationalItems = listOf("3139", "3156", "6676"),
            boots = listOf("3006", "3047"),
            runePageId = "Precision",
            primaryRune = "Lethal Tempo",
            secondaryRune = "Resolve",
            tips = listOf("R timing çok önemli", "E ile mobility", "Split push kral"),
            difficulty = Difficulty.EASY,
            winRate = 50.2f,
            pickRate = 4.8f
        ),

        "teemo" to ChampionBuild(
            championId = "Teemo",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                priority = "E > Q > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3115", "4628", "3089"),
            situationalItems = listOf("3135", "3157", "3116"),
            boots = listOf("3020", "3047"),
            runePageId = "Domination",
            primaryRune = "Summon Aery",
            secondaryRune = "Domination",
            tips = listOf("Mantar yerleştir", "Q ile blind", "Görünmez ol ve bekle"),
            difficulty = Difficulty.EASY,
            winRate = 51.2f,
            pickRate = 5.5f
        ),

        "drmundo" to ChampionBuild(
            championId = "DrMundo",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("6665", "3065", "3143"),
            situationalItems = listOf("3075", "3742", "3193"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Domination",
            tips = listOf("Q ile poke ve farm", "R ile sustain", "Pasif ile CC kır"),
            difficulty = Difficulty.EASY,
            winRate = 51.8f,
            pickRate = 4.2f
        ),

        "chogath" to ChampionBuild(
            championId = "Chogath",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("6665", "3065", "3143"),
            situationalItems = listOf("3075", "3742", "3110"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Domination",
            tips = listOf("R stack biriktir", "Q knock-up önemli", "W silence"),
            difficulty = Difficulty.EASY,
            winRate = 52.2f,
            pickRate = 3.8f
        ),

        "illaoi" to ChampionBuild(
            championId = "Illaoi",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3071", "3053", "6631"),
            situationalItems = listOf("3065", "3143", "3193"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf("E ile ruh çek", "R ile 1v2", "Tentacle pozisyon önemli"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.5f,
            pickRate = 3.5f
        ),

        "poppy" to ChampionBuild(
            championId = "Poppy",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3068", "3742", "3143"),
            situationalItems = listOf("3065", "3193", "3075"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Inspiration",
            tips = listOf("W ile dash durdur", "E duvara çarp", "R ile disengage"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.8f,
            pickRate = 3.2f
        ),

        "singed" to ChampionBuild(
            championId = "Singed",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ghost"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3116", "3742"),
            situationalItems = listOf("3065", "3143", "3157"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Conqueror",
            secondaryRune = "Inspiration",
            tips = listOf("Proxy farm", "Q açık koştur", "E flip önemli"),
            difficulty = Difficulty.HARD,
            winRate = 52.5f,
            pickRate = 2.8f
        ),

        "sion" to ChampionBuild(
            championId = "Sion",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("6665", "3068", "3143"),
            situationalItems = listOf("3065", "3075", "3742"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Domination",
            tips = listOf("Q charge timing", "W shield pop", "R ile engage"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.2f,
            pickRate = 4.5f
        ),

        "volibear" to ChampionBuild(
            championId = "Volibear",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3068", "3065"),
            situationalItems = listOf("3143", "3742", "3193"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Lethal Tempo",
            secondaryRune = "Resolve",
            tips = listOf("Q stun", "W execute", "R tower disable"),
            difficulty = Difficulty.EASY,
            winRate = 51.5f,
            pickRate = 5.8f
        ),

        "urgot" to ChampionBuild(
            championId = "Urgot",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.W, SkillKey.Q),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.W, SkillKey.Q),
                priority = "E > W > Q"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3071", "3748", "3053"),
            situationalItems = listOf("3143", "3065", "6333"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf("E flip çok önemli", "W ile DPS", "R execute çek"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.8f,
            pickRate = 4.2f
        ),

        "kled" to ChampionBuild(
            championId = "Kled",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("6631", "3071", "3053"),
            situationalItems = listOf("3143", "3065", "3193"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf("R ile engage", "Skaarl geri getir", "Q pull önemli"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.2f,
            pickRate = 3.5f
        ),

        "gnar" to ChampionBuild(
            championId = "Gnar",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3071", "3748", "3143"),
            situationalItems = listOf("3065", "3193", "6333"),
            boots = listOf("3047", "3111"),
            runePageId = "Resolve",
            primaryRune = "Grasp of the Undying",
            secondaryRune = "Inspiration",
            tips = listOf("Rage kontrol et", "Mega R duvara at", "Mini Q poke"),
            difficulty = Difficulty.HARD,
            winRate = 50.5f,
            pickRate = 4.8f
        ),

        "kennen" to ChampionBuild(
            championId = "Kennen",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3157", "3089"),
            situationalItems = listOf("3116", "3135", "3152"),
            boots = listOf("3020", "3047"),
            runePageId = "Sorcery",
            primaryRune = "Summon Aery",
            secondaryRune = "Resolve",
            tips = listOf("R + Zhonya", "E ile engage", "Q poke önemli"),
            difficulty = Difficulty.MEDIUM,
            winRate = 50.8f,
            pickRate = 3.2f
        ),

        "jayce" to ChampionBuild(
            championId = "Jayce",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1055", "2003"),
            coreItems = listOf("6692", "3042", "3814"),
            situationalItems = listOf("3156", "6676", "3036"),
            boots = listOf("3158", "3047"),
            runePageId = "Domination",
            primaryRune = "First Strike",
            secondaryRune = "Sorcery",
            tips = listOf("Range form poke", "Melee form burst", "E Q combo"),
            difficulty = Difficulty.HARD,
            winRate = 49.5f,
            pickRate = 4.5f
        ),

        "yorick" to ChampionBuild(
            championId = "Yorick",
            role = ChampionRole.TOP,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3078", "6333", "3053"),
            situationalItems = listOf("3065", "3143", "3193"),
            boots = listOf("3047", "3111"),
            runePageId = "Precision",
            primaryRune = "Conqueror",
            secondaryRune = "Resolve",
            tips = listOf("Ghoul spawn önemli", "E ile ghoul gönder", "Maiden kontrolü"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.5f,
            pickRate = 3.2f
        ),

        // ========== MID LANE ==========
        "akali" to ChampionBuild(
            championId = "Akali",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3157", "3152"),
            situationalItems = listOf("3089", "3135", "3116"),
            boots = listOf("3020", "3047"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Resolve",
            tips = listOf("Shroud kullanımı önemli", "E E ile gap close", "R execute"),
            difficulty = Difficulty.HARD,
            winRate = 49.5f,
            pickRate = 8.5f
        ),

        "sylas" to ChampionBuild(
            championId = "Sylas",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("6655", "3157", "3116"),
            situationalItems = listOf("3089", "3135", "3165"),
            boots = listOf("3020", "3158"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Inspiration",
            tips = listOf("Doğru R çal", "W heal timing", "E E ile engage"),
            difficulty = Difficulty.HARD,
            winRate = 50.2f,
            pickRate = 7.8f
        ),

        "viktor" to ChampionBuild(
            championId = "Viktor",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                priority = "E > Q > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("6655", "3003", "3089"),
            situationalItems = listOf("3135", "3157", "3116"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "First Strike",
            secondaryRune = "Inspiration",
            tips = listOf("Hexcore upgrade önemli", "E poke", "W zone kontrol"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.5f,
            pickRate = 5.2f
        ),

        "fizz" to ChampionBuild(
            championId = "Fizz",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.W, SkillKey.Q),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.W, SkillKey.Q),
                priority = "E > W > Q"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3157", "3089"),
            situationalItems = listOf("3135", "3116", "3165"),
            boots = listOf("3020", "3047"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Sorcery",
            tips = listOf("E ile dodge", "R shark önemli", "Q W trade"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.5f,
            pickRate = 6.8f
        ),

        "diana" to ChampionBuild(
            championId = "Diana",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3157", "3089"),
            situationalItems = listOf("3116", "3135", "3165"),
            boots = listOf("3020", "3047"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Resolve",
            tips = listOf("Q tuttur E reset", "R engage için", "W shield önemli"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.8f,
            pickRate = 5.5f
        ),

        "ekko" to ChampionBuild(
            championId = "Ekko",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3100", "3089"),
            situationalItems = listOf("3135", "3157", "3116"),
            boots = listOf("3020", "3047"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Sorcery",
            tips = listOf("R ile kaç veya hasar", "W stun zone", "E blink"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.2f,
            pickRate = 6.2f
        ),

        "leblanc" to ChampionBuild(
            championId = "Leblanc",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("6655", "3157", "3089"),
            situationalItems = listOf("3135", "3165", "3116"),
            boots = listOf("3020", "3158"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Inspiration",
            tips = listOf("W geri dön timing", "Q W poke", "E chain önemli"),
            difficulty = Difficulty.HARD,
            winRate = 49.8f,
            pickRate = 5.8f
        ),

        "talon" to ChampionBuild(
            championId = "Talon",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.W, SkillKey.Q, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.W, SkillKey.Q, SkillKey.E),
                priority = "W > Q > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1036", "2003"),
            coreItems = listOf("6693", "3814", "6676"),
            situationalItems = listOf("3179", "3156", "6609"),
            boots = listOf("3158", "3047"),
            runePageId = "Domination",
            primaryRune = "First Strike",
            secondaryRune = "Precision",
            tips = listOf("E ile roam", "W Q pasif proc", "R görünmezlik"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.2f,
            pickRate = 5.5f
        ),

        "kassadin" to ChampionBuild(
            championId = "Kassadin",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3003", "3157"),
            situationalItems = listOf("3089", "3135", "3116"),
            boots = listOf("3020", "3158"),
            runePageId = "Domination",
            primaryRune = "Fleet Footwork",
            secondaryRune = "Inspiration",
            tips = listOf("16 seviye canavar", "R stack yönet", "Q ile poke"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.5f,
            pickRate = 4.2f
        ),

        "veigar" to ChampionBuild(
            championId = "Veigar",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("6655", "3157", "3089"),
            situationalItems = listOf("3135", "3116", "3165"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "First Strike",
            secondaryRune = "Inspiration",
            tips = listOf("Q stack biriktir", "E cage önemli", "R execute"),
            difficulty = Difficulty.EASY,
            winRate = 52.5f,
            pickRate = 4.8f
        ),

        "annie" to ChampionBuild(
            championId = "Annie",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Ignite"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("6655", "3157", "3089"),
            situationalItems = listOf("3135", "3116", "3165"),
            boots = listOf("3020", "3158"),
            runePageId = "Domination",
            primaryRune = "Electrocute",
            secondaryRune = "Inspiration",
            tips = listOf("Stun stack tut", "Flash R engage", "Q farm ve mana"),
            difficulty = Difficulty.EASY,
            winRate = 51.8f,
            pickRate = 3.5f
        ),

        "malzahar" to ChampionBuild(
            championId = "Malzahar",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.E, SkillKey.Q, SkillKey.W),
                priority = "E > Q > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("6655", "3116", "3165"),
            situationalItems = listOf("3089", "3135", "3157"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "Summon Aery",
            secondaryRune = "Inspiration",
            tips = listOf("E spread önemli", "R lockdown", "Pasif spell shield"),
            difficulty = Difficulty.EASY,
            winRate = 52.2f,
            pickRate = 3.8f
        ),

        "azir" to ChampionBuild(
            championId = "Azir",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.W, SkillKey.Q, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.W, SkillKey.Q, SkillKey.E),
                priority = "W > Q > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("3115", "4633", "3089"),
            situationalItems = listOf("3135", "3157", "3116"),
            boots = listOf("3020", "3158"),
            runePageId = "Precision",
            primaryRune = "Lethal Tempo",
            secondaryRune = "Sorcery",
            tips = listOf("Soldier pozisyon önemli", "R shurima shuffle", "E E Q combo"),
            difficulty = Difficulty.HARD,
            winRate = 48.5f,
            pickRate = 4.2f
        ),

        "twistedfate" to ChampionBuild(
            championId = "TwistedFate",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.W, SkillKey.Q, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("6655", "3157", "3100"),
            situationalItems = listOf("3089", "3116", "3135"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "First Strike",
            secondaryRune = "Inspiration",
            tips = listOf("Gold card önemli", "R ile roam", "Q ile waveclear"),
            difficulty = Difficulty.MEDIUM,
            winRate = 50.5f,
            pickRate = 4.5f
        ),

        "vladimir" to ChampionBuild(
            championId = "Vladimir",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Ghost"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("4633", "3089", "3157"),
            situationalItems = listOf("3116", "3135", "3165"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "Phase Rush",
            secondaryRune = "Inspiration",
            tips = listOf("W ile untargetable", "Empowered Q heal", "R ile teamfight"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.2f,
            pickRate = 4.8f
        ),

        "galio" to ChampionBuild(
            championId = "Galio",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1054", "2003"),
            coreItems = listOf("3068", "3157", "3065"),
            situationalItems = listOf("3116", "3193", "4633"),
            boots = listOf("3111", "3047"),
            runePageId = "Resolve",
            primaryRune = "Aftershock",
            secondaryRune = "Inspiration",
            tips = listOf("R ile global assist", "W taunt önemli", "E knock-up"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.5f,
            pickRate = 3.2f
        ),

        "xerath" to ChampionBuild(
            championId = "Xerath",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.W, SkillKey.E),
                priority = "Q > W > E"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("3100", "3089", "3135"),
            situationalItems = listOf("3157", "3165", "3116"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "Arcane Comet",
            secondaryRune = "Inspiration",
            tips = listOf("Q poke önemli", "E stun ile combo", "R snipe"),
            difficulty = Difficulty.MEDIUM,
            winRate = 50.8f,
            pickRate = 3.5f
        ),

        "ziggs" to ChampionBuild(
            championId = "Ziggs",
            role = ChampionRole.MID,
            skillOrder = SkillOrder(
                maxOrder = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                firstThreeLevels = listOf(SkillKey.Q, SkillKey.E, SkillKey.W),
                priority = "Q > E > W"
            ),
            summonerSpells = SummonerSpells("Flash", "Teleport"),
            startingItems = listOf("1056", "2003"),
            coreItems = listOf("3100", "3089", "3135"),
            situationalItems = listOf("3157", "3165", "3116"),
            boots = listOf("3020", "3158"),
            runePageId = "Sorcery",
            primaryRune = "Arcane Comet",
            secondaryRune = "Inspiration",
            tips = listOf("Q spam", "W ile turret kır", "R cross-map"),
            difficulty = Difficulty.MEDIUM,
            winRate = 51.5f,
            pickRate = 3.2f
        )
    )

    // ============ COUNTERS ============
    fun getCounterInfo(championId: String): CounterInfo? {
        return counters[championId.lowercase()]
    }

    private val counters = mapOf(
        "yasuo" to CounterInfo(
            championId = "Yasuo",
            strongAgainst = listOf(
                CounterPick("Lux", "Lux", 54.2f, Difficulty.EASY, listOf("W ile tüm skillshot'ları blokla", "E ile yaklaş ve burst yap")),
                CounterPick("Veigar", "Veigar", 55.1f, Difficulty.EASY, listOf("Cage'den E ile kaç", "W ile Q'larını blokla")),
                CounterPick("Xerath", "Xerath", 53.8f, Difficulty.EASY, listOf("W her şeyi bloklar", "E ile minyon üzerinden gap close"))
            ),
            weakAgainst = listOf(
                CounterPick("Renekton", "Renekton", 44.2f, Difficulty.HARD, listOf("Trade'lerden kaçın", "Jungler yardımı iste")),
                CounterPick("Pantheon", "Pantheon", 43.5f, Difficulty.HARD, listOf("W ile stununu bloklayamazsın", "Safe farm yap")),
                CounterPick("Annie", "Annie", 45.8f, Difficulty.HARD, listOf("Stun stack'ine dikkat et", "R öncesi wind wall at"))
            ),
            evenMatchups = listOf(
                CounterPick("Yone", "Yone", 50.2f, Difficulty.MEDIUM, listOf("Benzer güç seviyesi", "Kim daha iyi combo yaparsa kazanır")),
                CounterPick("Zed", "Zed", 49.8f, Difficulty.MEDIUM, listOf("R'sine W at", "Skill matchup"))
            )
        ),

        "zed" to CounterInfo(
            championId = "Zed",
            strongAgainst = listOf(
                CounterPick("Veigar", "Veigar", 56.5f, Difficulty.EASY, listOf("R ile cage'den kaç", "All-in yap")),
                CounterPick("TwistedFate", "Twisted Fate", 55.2f, Difficulty.EASY, listOf("Gold kart atmadan öldür", "Roam'da takip et")),
                CounterPick("Lux", "Lux", 54.1f, Difficulty.EASY, listOf("Q'dan W ile kaç", "All-in yap"))
            ),
            weakAgainst = listOf(
                CounterPick("Lissandra", "Lissandra", 42.5f, Difficulty.HARD, listOf("R'ine R ile cevap verir", "Poke'u çok güçlü")),
                CounterPick("Malzahar", "Malzahar", 43.8f, Difficulty.HARD, listOf("R'ini R'inle durduruyor", "Push'a cevap ver")),
                CounterPick("Kayle", "Kayle", 44.2f, Difficulty.HARD, listOf("R ile hasarı ignore ediyor", "6 öncesi öldür"))
            ),
            evenMatchups = listOf(
                CounterPick("Yasuo", "Yasuo", 50.2f, Difficulty.MEDIUM, listOf("W'sini baitle", "R'den sonra W'leyebilir")),
                CounterPick("Ahri", "Ahri", 49.5f, Difficulty.MEDIUM, listOf("Charm'a dikkat", "E yerse öldürür"))
            )
        ),

        "darius" to CounterInfo(
            championId = "Darius",
            strongAgainst = listOf(
                CounterPick("Nasus", "Nasus", 58.2f, Difficulty.EASY, listOf("Stack almasını engelle", "Erken baskı kur")),
                CounterPick("Malphite", "Malphite", 54.5f, Difficulty.EASY, listOf("Armor'ı eritirsin", "All-in yap")),
                CounterPick("Garen", "Garen", 53.2f, Difficulty.EASY, listOf("Q ile silence'ına cevap ver", "5 stack ile öldür"))
            ),
            weakAgainst = listOf(
                CounterPick("Quinn", "Quinn", 41.5f, Difficulty.HARD, listOf("Kite'layamaz", "E ile mesafe koy")),
                CounterPick("Vayne", "Vayne", 42.8f, Difficulty.HARD, listOf("Top Vayne çok zor", "Jungler iste")),
                CounterPick("Kayle", "Kayle", 44.1f, Difficulty.HARD, listOf("6'dan sonra çok zor", "Erken öldür"))
            ),
            evenMatchups = listOf(
                CounterPick("Mordekaiser", "Mordekaiser", 50.5f, Difficulty.MEDIUM, listOf("Skill matchup", "R'ine dikkat")),
                CounterPick("Sett", "Sett", 49.8f, Difficulty.MEDIUM, listOf("W'sine dikkat", "5 stack ile kazanırsın"))
            )
        ),

        // Top Lane
        "garen" to CounterInfo(
            championId = "Garen",
            strongAgainst = listOf(
                CounterPick("Nasus", "Nasus", 54.5f, Difficulty.EASY, listOf("Stack almasını engelle", "Q ile silence at")),
                CounterPick("Yasuo", "Yasuo", 53.8f, Difficulty.EASY, listOf("Silence wind wall'ı durdurur", "W ile shield al")),
                CounterPick("Sion", "Sion", 52.1f, Difficulty.EASY, listOf("Q'sunu silence'la", "Sustain ile kazanırsın"))
            ),
            weakAgainst = listOf(
                CounterPick("Vayne", "Vayne", 42.5f, Difficulty.HARD, listOf("Kite'layamaz", "Jungler iste")),
                CounterPick("Darius", "Darius", 44.2f, Difficulty.HARD, listOf("5 stack'ten kaçın", "Q dışına çık")),
                CounterPick("Mordekaiser", "Mordekaiser", 45.1f, Difficulty.HARD, listOf("R'ine QSS al", "Shield'ını bekle"))
            ),
            evenMatchups = listOf(
                CounterPick("Sett", "Sett", 49.5f, Difficulty.MEDIUM, listOf("W'sinden kaç", "Short trade yap")),
                CounterPick("Renekton", "Renekton", 50.2f, Difficulty.MEDIUM, listOf("Fury'sine dikkat", "Sustain savaşı kazanırsın"))
            )
        ),

        "irelia" to CounterInfo(
            championId = "Irelia",
            strongAgainst = listOf(
                CounterPick("Gnar", "Gnar", 55.2f, Difficulty.EASY, listOf("Mini Gnar'ı punish et", "Q reset ile yaklaş")),
                CounterPick("Gangplank", "Gangplank", 54.8f, Difficulty.EASY, listOf("Barrel'ları Q ile al", "All-in yap")),
                CounterPick("Vladimir", "Vladimir", 53.5f, Difficulty.EASY, listOf("Pool CD uzun", "E ile stun, burst yap"))
            ),
            weakAgainst = listOf(
                CounterPick("Tryndamere", "Tryndamere", 42.8f, Difficulty.HARD, listOf("R ile ölmüyor", "Kite yapamaz")),
                CounterPick("Volibear", "Volibear", 43.5f, Difficulty.HARD, listOf("Çok tanky", "R'i tower'ı kapatır")),
                CounterPick("Sett", "Sett", 44.2f, Difficulty.HARD, listOf("W true damage çok ağrıyor", "E'den kaç"))
            ),
            evenMatchups = listOf(
                CounterPick("Riven", "Riven", 50.5f, Difficulty.MEDIUM, listOf("Skill matchup", "Stun trade'i önemli")),
                CounterPick("Fiora", "Fiora", 49.8f, Difficulty.MEDIUM, listOf("Parry'sine dikkat", "E'yi parry'lemesine izin verme"))
            )
        ),

        "camille" to CounterInfo(
            championId = "Camille",
            strongAgainst = listOf(
                CounterPick("Gangplank", "Gangplank", 55.8f, Difficulty.EASY, listOf("R'den kaçamaz", "All-in yap")),
                CounterPick("Gnar", "Gnar", 54.2f, Difficulty.EASY, listOf("Mini Gnar'ı punish et", "E ile gap close")),
                CounterPick("Kayle", "Kayle", 53.1f, Difficulty.EASY, listOf("6 öncesi kes", "R'den kaçamaz"))
            ),
            weakAgainst = listOf(
                CounterPick("Jax", "Jax", 42.5f, Difficulty.HARD, listOf("E'yi counter ediyor", "Late game kaybet")),
                CounterPick("Renekton", "Renekton", 44.1f, Difficulty.HARD, listOf("Erken çok güçlü", "W shield'ı kırıyor")),
                CounterPick("Darius", "Darius", 45.2f, Difficulty.HARD, listOf("5 stack öldürür", "Kite yap"))
            ),
            evenMatchups = listOf(
                CounterPick("Fiora", "Fiora", 50.2f, Difficulty.MEDIUM, listOf("Parry'sine dikkat", "W'yi baitle")),
                CounterPick("Riven", "Riven", 49.8f, Difficulty.MEDIUM, listOf("Skill matchup", "E trade'i önemli"))
            )
        ),

        "renekton" to CounterInfo(
            championId = "Renekton",
            strongAgainst = listOf(
                CounterPick("Camille", "Camille", 55.8f, Difficulty.EASY, listOf("E'yi W ile durdur", "All-in yap")),
                CounterPick("Riven", "Riven", 54.5f, Difficulty.EASY, listOf("W ile combo kes", "Sustain ile kazan")),
                CounterPick("Irelia", "Irelia", 53.2f, Difficulty.EASY, listOf("W ile stun kes", "Fury trade"))
            ),
            weakAgainst = listOf(
                CounterPick("Volibear", "Volibear", 43.5f, Difficulty.HARD, listOf("Çok tanky", "Sustain daha iyi")),
                CounterPick("Illaoi", "Illaoi", 44.2f, Difficulty.HARD, listOf("E'sine dikkat", "R'inde savaşma")),
                CounterPick("Quinn", "Quinn", 45.1f, Difficulty.HARD, listOf("Kite çok zor", "E'yi E ile durdur"))
            ),
            evenMatchups = listOf(
                CounterPick("Darius", "Darius", 50.5f, Difficulty.MEDIUM, listOf("5 stack'ten kaçın", "Short trade")),
                CounterPick("Sett", "Sett", 49.8f, Difficulty.MEDIUM, listOf("W'sinden kaç", "Fury advantage"))
            )
        ),

        "aatrox" to CounterInfo(
            championId = "Aatrox",
            strongAgainst = listOf(
                CounterPick("Gangplank", "Gangplank", 56.2f, Difficulty.EASY, listOf("Barrel'ları Q ile vur", "All-in yap")),
                CounterPick("Malphite", "Malphite", 54.5f, Difficulty.EASY, listOf("Sustain ile geç", "Q spam")),
                CounterPick("Ornn", "Ornn", 53.8f, Difficulty.EASY, listOf("Çok sustain var", "Trade kazanırsın"))
            ),
            weakAgainst = listOf(
                CounterPick("Fiora", "Fiora", 42.5f, Difficulty.HARD, listOf("Q sweet spot'ları parry'ler", "Çok mobil")),
                CounterPick("Irelia", "Irelia", 43.8f, Difficulty.HARD, listOf("Q dodge'lar", "Stun combo")),
                CounterPick("Riven", "Riven", 44.5f, Difficulty.HARD, listOf("Q'dan kaçar", "All-in daha iyi"))
            ),
            evenMatchups = listOf(
                CounterPick("Darius", "Darius", 50.2f, Difficulty.MEDIUM, listOf("Heal cut önemli", "Q dışına çık")),
                CounterPick("Mordekaiser", "Mordekaiser", 49.5f, Difficulty.MEDIUM, listOf("R içinde sustain", "Skill matchup"))
            )
        ),

        // Mid Lane
        "ahri" to CounterInfo(
            championId = "Ahri",
            strongAgainst = listOf(
                CounterPick("Veigar", "Veigar", 55.5f, Difficulty.EASY, listOf("R ile cage'den kaç", "Charm ile öldür")),
                CounterPick("Twisted Fate", "TwistedFate", 54.2f, Difficulty.EASY, listOf("Charm ile kes", "Roam takip et")),
                CounterPick("Syndra", "Syndra", 53.1f, Difficulty.EASY, listOf("R'den R ile kaç", "Charm ile kes"))
            ),
            weakAgainst = listOf(
                CounterPick("Kassadin", "Kassadin", 43.5f, Difficulty.HARD, listOf("6'dan sonra çok zor", "Erken öldür")),
                CounterPick("Yasuo", "Yasuo", 44.2f, Difficulty.HARD, listOf("W charm'ı bloklar", "Dash spam")),
                CounterPick("Zed", "Zed", 45.1f, Difficulty.HARD, listOf("R ile dodge", "All-in daha güçlü"))
            ),
            evenMatchups = listOf(
                CounterPick("LeBlanc", "LeBlanc", 50.5f, Difficulty.MEDIUM, listOf("Skill matchup", "Burst yarışı")),
                CounterPick("Orianna", "Orianna", 49.8f, Difficulty.MEDIUM, listOf("Farming lane", "Roam advantage"))
            )
        ),

        "lux" to CounterInfo(
            championId = "Lux",
            strongAgainst = listOf(
                CounterPick("Veigar", "Veigar", 54.8f, Difficulty.EASY, listOf("Range advantage", "Poke ile kes")),
                CounterPick("Annie", "Annie", 53.5f, Difficulty.EASY, listOf("Uzaktan poke", "Stun range dışı")),
                CounterPick("Brand", "Brand", 52.8f, Difficulty.EASY, listOf("Skill yarışı", "Q ile kes"))
            ),
            weakAgainst = listOf(
                CounterPick("Yasuo", "Yasuo", 41.5f, Difficulty.HARD, listOf("W her şeyi bloklar", "Dash ile yaklaşır")),
                CounterPick("Fizz", "Fizz", 42.8f, Difficulty.HARD, listOf("E ile dodge", "All-in ölüm")),
                CounterPick("Zed", "Zed", 43.5f, Difficulty.HARD, listOf("W ile kaçar", "Burst çok yüksek"))
            ),
            evenMatchups = listOf(
                CounterPick("Ahri", "Ahri", 50.2f, Difficulty.MEDIUM, listOf("Skill yarışı", "Charm'a dikkat")),
                CounterPick("Syndra", "Syndra", 49.5f, Difficulty.MEDIUM, listOf("Range benzer", "Burst yarışı"))
            )
        ),

        "syndra" to CounterInfo(
            championId = "Syndra",
            strongAgainst = listOf(
                CounterPick("Veigar", "Veigar", 55.2f, Difficulty.EASY, listOf("Range advantage", "E ile kes")),
                CounterPick("TwistedFate", "Twisted Fate", 54.5f, Difficulty.EASY, listOf("Poke çok güçlü", "R ile öldür")),
                CounterPick("Orianna", "Orianna", 53.2f, Difficulty.EASY, listOf("Burst daha yüksek", "Lane bully"))
            ),
            weakAgainst = listOf(
                CounterPick("Fizz", "Fizz", 42.5f, Difficulty.HARD, listOf("E ile dodge", "All-in ölüm")),
                CounterPick("Yasuo", "Yasuo", 43.8f, Difficulty.HARD, listOf("W her şeyi bloklar", "Mobil")),
                CounterPick("Kassadin", "Kassadin", 44.5f, Difficulty.HARD, listOf("6'dan sonra zor", "MR stack"))
            ),
            evenMatchups = listOf(
                CounterPick("Ahri", "Ahri", 50.5f, Difficulty.MEDIUM, listOf("Burst yarışı", "Charm'a dikkat")),
                CounterPick("LeBlanc", "LeBlanc", 49.8f, Difficulty.MEDIUM, listOf("Skill matchup", "Burst yarışı"))
            )
        ),

        "katarina" to CounterInfo(
            championId = "Katarina",
            strongAgainst = listOf(
                CounterPick("Veigar", "Veigar", 56.5f, Difficulty.EASY, listOf("E ile cage'den kaç", "All-in yap")),
                CounterPick("Karthus", "Karthus", 55.2f, Difficulty.EASY, listOf("Çok immobil", "All-in öldürür")),
                CounterPick("TwistedFate", "Twisted Fate", 54.1f, Difficulty.EASY, listOf("E ile stun'dan kaç", "Roam yarışı"))
            ),
            weakAgainst = listOf(
                CounterPick("Diana", "Diana", 42.5f, Difficulty.HARD, listOf("Shield çok güçlü", "CC var")),
                CounterPick("Galio", "Galio", 43.2f, Difficulty.HARD, listOf("Taunt kes", "MR tank")),
                CounterPick("Pantheon", "Pantheon", 44.1f, Difficulty.HARD, listOf("Point-click stun", "Early dominant"))
            ),
            evenMatchups = listOf(
                CounterPick("Yasuo", "Yasuo", 50.2f, Difficulty.MEDIUM, listOf("Wind wall dikkat", "Skill matchup")),
                CounterPick("Akali", "Akali", 49.5f, Difficulty.MEDIUM, listOf("Benzer assassin", "Trade yarışı"))
            )
        ),

        "yone" to CounterInfo(
            championId = "Yone",
            strongAgainst = listOf(
                CounterPick("Veigar", "Veigar", 56.2f, Difficulty.EASY, listOf("E ile cage'den kaç", "R ile öldür")),
                CounterPick("Lux", "Lux", 55.5f, Difficulty.EASY, listOf("E-Q ile yaklaş", "All-in yap")),
                CounterPick("Xerath", "Xerath", 54.8f, Difficulty.EASY, listOf("E ile gap close", "Burst çok yüksek"))
            ),
            weakAgainst = listOf(
                CounterPick("Renekton", "Renekton", 42.5f, Difficulty.HARD, listOf("W ile stun", "Early dominant")),
                CounterPick("Pantheon", "Pantheon", 43.2f, Difficulty.HARD, listOf("Point-click stun", "Erken güçlü")),
                CounterPick("Akshan", "Akshan", 44.1f, Difficulty.HARD, listOf("Range harass", "Mobil"))
            ),
            evenMatchups = listOf(
                CounterPick("Yasuo", "Yasuo", 50.2f, Difficulty.MEDIUM, listOf("Kardeş kavgası", "Skill matchup")),
                CounterPick("Irelia", "Irelia", 49.8f, Difficulty.MEDIUM, listOf("Stun dikkat", "All-in yarışı"))
            )
        ),

        // ADC
        "vayne" to CounterInfo(
            championId = "Vayne",
            strongAgainst = listOf(
                CounterPick("KogMaw", "Kog'Maw", 55.5f, Difficulty.EASY, listOf("Daha mobil", "All-in yap")),
                CounterPick("Twitch", "Twitch", 54.2f, Difficulty.EASY, listOf("1v1 kazanır", "E ile wall stun")),
                CounterPick("Jinx", "Jinx", 53.5f, Difficulty.EASY, listOf("All-in güçlü", "Mobilite advantage"))
            ),
            weakAgainst = listOf(
                CounterPick("Caitlyn", "Caitlyn", 43.5f, Difficulty.HARD, listOf("Range çok uzun", "Lane kaybeder")),
                CounterPick("Draven", "Draven", 44.2f, Difficulty.HARD, listOf("Early damage çok yüksek", "Trade kaybeder")),
                CounterPick("MissFortune", "Miss Fortune", 45.1f, Difficulty.HARD, listOf("Lane bully", "Poke çok güçlü"))
            ),
            evenMatchups = listOf(
                CounterPick("Kaisa", "Kai'Sa", 50.2f, Difficulty.MEDIUM, listOf("Skill matchup", "Late yarışı")),
                CounterPick("Lucian", "Lucian", 49.8f, Difficulty.MEDIUM, listOf("Early trade", "Outscale"))
            )
        ),

        "caitlyn" to CounterInfo(
            championId = "Caitlyn",
            strongAgainst = listOf(
                CounterPick("Vayne", "Vayne", 56.5f, Difficulty.EASY, listOf("Range dominant", "Zone trap ile")),
                CounterPick("KogMaw", "Kog'Maw", 55.2f, Difficulty.EASY, listOf("Poke çok güçlü", "Headshot ile")),
                CounterPick("Twitch", "Twitch", 54.5f, Difficulty.EASY, listOf("Lane control", "Trap ile kontrol"))
            ),
            weakAgainst = listOf(
                CounterPick("Sivir", "Sivir", 44.5f, Difficulty.HARD, listOf("Shield trap'i bloklar", "Push daha iyi")),
                CounterPick("Samira", "Samira", 43.8f, Difficulty.HARD, listOf("W skill bloklar", "All-in güçlü")),
                CounterPick("Draven", "Draven", 44.2f, Difficulty.HARD, listOf("Trade damage yüksek", "Snowball"))
            ),
            evenMatchups = listOf(
                CounterPick("Jinx", "Jinx", 50.5f, Difficulty.MEDIUM, listOf("Lane control", "Late yarışı")),
                CounterPick("Jhin", "Jhin", 49.8f, Difficulty.MEDIUM, listOf("Poke yarışı", "Skill matchup"))
            )
        ),

        "jinx" to CounterInfo(
            championId = "Jinx",
            strongAgainst = listOf(
                CounterPick("Ezreal", "Ezreal", 54.5f, Difficulty.EASY, listOf("Outrange Q ile", "Late çok güçlü")),
                CounterPick("Varus", "Varus", 53.8f, Difficulty.EASY, listOf("Rocket range", "All-in caution")),
                CounterPick("Aphelios", "Aphelios", 52.5f, Difficulty.EASY, listOf("Consistent damage", "Kite daha iyi"))
            ),
            weakAgainst = listOf(
                CounterPick("Draven", "Draven", 42.5f, Difficulty.HARD, listOf("Lane kaybeder", "Axes ağrıyor")),
                CounterPick("Lucian", "Lucian", 43.8f, Difficulty.HARD, listOf("Short trade kaybet", "Dash ile yaklaşır")),
                CounterPick("Tristana", "Tristana", 44.5f, Difficulty.HARD, listOf("All-in güçlü", "Jump ile yaklaşır"))
            ),
            evenMatchups = listOf(
                CounterPick("Caitlyn", "Caitlyn", 49.5f, Difficulty.MEDIUM, listOf("Lane phase dikkat", "Outscale")),
                CounterPick("Kaisa", "Kai'Sa", 50.2f, Difficulty.MEDIUM, listOf("Skill matchup", "Late yarışı"))
            )
        ),

        "kaisa" to CounterInfo(
            championId = "Kaisa",
            strongAgainst = listOf(
                CounterPick("Ezreal", "Ezreal", 54.8f, Difficulty.EASY, listOf("All-in güçlü", "R ile takip")),
                CounterPick("Varus", "Varus", 53.5f, Difficulty.EASY, listOf("R ile gap close", "Burst yüksek")),
                CounterPick("Aphelios", "Aphelios", 52.8f, Difficulty.EASY, listOf("Daha mobil", "All-in yap"))
            ),
            weakAgainst = listOf(
                CounterPick("Draven", "Draven", 43.2f, Difficulty.HARD, listOf("Early çok güçlü", "Trade kaybeder")),
                CounterPick("Caitlyn", "Caitlyn", 44.1f, Difficulty.HARD, listOf("Range harass", "Lane kontrol")),
                CounterPick("MissFortune", "Miss Fortune", 44.8f, Difficulty.HARD, listOf("Lane bully", "Poke damage"))
            ),
            evenMatchups = listOf(
                CounterPick("Jinx", "Jinx", 49.8f, Difficulty.MEDIUM, listOf("Late yarışı", "Team reliant")),
                CounterPick("Vayne", "Vayne", 50.2f, Difficulty.MEDIUM, listOf("Skill matchup", "1v1 dikkat"))
            )
        ),

        "ezreal" to CounterInfo(
            championId = "Ezreal",
            strongAgainst = listOf(
                CounterPick("Aphelios", "Aphelios", 53.5f, Difficulty.EASY, listOf("Poke güçlü", "E ile kaç")),
                CounterPick("KogMaw", "Kog'Maw", 52.8f, Difficulty.EASY, listOf("Poke ile kes", "Immobil")),
                CounterPick("Jhin", "Jhin", 52.1f, Difficulty.EASY, listOf("E ile W'den kaç", "Poke yarışı"))
            ),
            weakAgainst = listOf(
                CounterPick("Draven", "Draven", 41.5f, Difficulty.HARD, listOf("Trade kaybeder", "All-in ölüm")),
                CounterPick("Kaisa", "Kai'Sa", 43.2f, Difficulty.HARD, listOf("R ile takip", "All-in güçlü")),
                CounterPick("Lucian", "Lucian", 44.1f, Difficulty.HARD, listOf("Short trade kaybeder", "E takip"))
            ),
            evenMatchups = listOf(
                CounterPick("Caitlyn", "Caitlyn", 50.5f, Difficulty.MEDIUM, listOf("Range yarışı", "Poke war")),
                CounterPick("Tristana", "Tristana", 49.5f, Difficulty.MEDIUM, listOf("E ile kaçış", "All-in dikkat"))
            )
        ),

        // Support
        "thresh" to CounterInfo(
            championId = "Thresh",
            strongAgainst = listOf(
                CounterPick("Soraka", "Soraka", 55.5f, Difficulty.EASY, listOf("Hook ile kes", "Engage yap")),
                CounterPick("Sona", "Sona", 54.8f, Difficulty.EASY, listOf("Squishy", "All-in öldür")),
                CounterPick("Yuumi", "Yuumi", 54.2f, Difficulty.EASY, listOf("Atlayamadan hook at", "Lane bully"))
            ),
            weakAgainst = listOf(
                CounterPick("Morgana", "Morgana", 42.5f, Difficulty.HARD, listOf("E hook'u bloklar", "Counter pick")),
                CounterPick("Alistar", "Alistar", 43.8f, Difficulty.HARD, listOf("Engage daha güçlü", "Tanky")),
                CounterPick("Leona", "Leona", 44.5f, Difficulty.HARD, listOf("All-in daha güçlü", "Tankier"))
            ),
            evenMatchups = listOf(
                CounterPick("Nautilus", "Nautilus", 50.2f, Difficulty.MEDIUM, listOf("Hook yarışı", "Skill matchup")),
                CounterPick("Blitzcrank", "Blitzcrank", 49.8f, Difficulty.MEDIUM, listOf("Hook yarışı", "Positioning"))
            )
        ),

        "lulu" to CounterInfo(
            championId = "Lulu",
            strongAgainst = listOf(
                CounterPick("Leona", "Leona", 54.5f, Difficulty.EASY, listOf("W ile polymorph", "Disengage")),
                CounterPick("Alistar", "Alistar", 53.8f, Difficulty.EASY, listOf("W ile kes", "Poke yap")),
                CounterPick("Nautilus", "Nautilus", 53.2f, Difficulty.EASY, listOf("W ile engage kes", "Kite"))
            ),
            weakAgainst = listOf(
                CounterPick("Zyra", "Zyra", 43.5f, Difficulty.HARD, listOf("Poke çok güçlü", "Plants ağrıyor")),
                CounterPick("Brand", "Brand", 44.2f, Difficulty.HARD, listOf("Poke damage yüksek", "Passive burn")),
                CounterPick("Xerath", "Xerath", 44.8f, Difficulty.HARD, listOf("Long range poke", "Lane kaybeder"))
            ),
            evenMatchups = listOf(
                CounterPick("Nami", "Nami", 50.5f, Difficulty.MEDIUM, listOf("Enchanter yarışı", "Poke trade")),
                CounterPick("Janna", "Janna", 49.8f, Difficulty.MEDIUM, listOf("Disengage yarışı", "Utility"))
            )
        ),

        "nautilus" to CounterInfo(
            championId = "Nautilus",
            strongAgainst = listOf(
                CounterPick("Soraka", "Soraka", 56.2f, Difficulty.EASY, listOf("Hook ile öldür", "Squishy")),
                CounterPick("Sona", "Sona", 55.5f, Difficulty.EASY, listOf("All-in yap", "CC chain")),
                CounterPick("Yuumi", "Yuumi", 54.8f, Difficulty.EASY, listOf("Hook ile kes", "Atlayamadan öldür"))
            ),
            weakAgainst = listOf(
                CounterPick("Morgana", "Morgana", 41.5f, Difficulty.HARD, listOf("E her şeyi bloklar", "Counter pick")),
                CounterPick("Braum", "Braum", 43.2f, Difficulty.HARD, listOf("Shield hook bloklar", "Tanky")),
                CounterPick("Lulu", "Lulu", 44.1f, Difficulty.HARD, listOf("W engage kes", "Poke harass"))
            ),
            evenMatchups = listOf(
                CounterPick("Thresh", "Thresh", 49.8f, Difficulty.MEDIUM, listOf("Hook yarışı", "Skill matchup")),
                CounterPick("Leona", "Leona", 50.2f, Difficulty.MEDIUM, listOf("All-in yarışı", "CC chain"))
            )
        ),

        "leona" to CounterInfo(
            championId = "Leona",
            strongAgainst = listOf(
                CounterPick("Sona", "Sona", 56.5f, Difficulty.EASY, listOf("All-in öldür", "Squishy")),
                CounterPick("Soraka", "Soraka", 55.8f, Difficulty.EASY, listOf("Engage ile kes", "CC lock")),
                CounterPick("Lux", "Lux", 54.5f, Difficulty.EASY, listOf("E ile yaklaş", "Burst combo"))
            ),
            weakAgainst = listOf(
                CounterPick("Morgana", "Morgana", 42.5f, Difficulty.HARD, listOf("E stun bloklar", "Hard counter")),
                CounterPick("Janna", "Janna", 43.8f, Difficulty.HARD, listOf("R ile disengage", "Q knockup")),
                CounterPick("Braum", "Braum", 44.5f, Difficulty.HARD, listOf("Shield block", "Tankier"))
            ),
            evenMatchups = listOf(
                CounterPick("Nautilus", "Nautilus", 49.8f, Difficulty.MEDIUM, listOf("Tank yarışı", "CC chain")),
                CounterPick("Alistar", "Alistar", 50.5f, Difficulty.MEDIUM, listOf("Engage yarışı", "Utility"))
            )
        ),

        "blitzcrank" to CounterInfo(
            championId = "Blitzcrank",
            strongAgainst = listOf(
                CounterPick("Soraka", "Soraka", 57.2f, Difficulty.EASY, listOf("Hook = ölüm", "Squishy")),
                CounterPick("Sona", "Sona", 56.5f, Difficulty.EASY, listOf("Hook ile öldür", "No escape")),
                CounterPick("Yuumi", "Yuumi", 55.8f, Difficulty.EASY, listOf("Atlayamadan hook", "Lane bully"))
            ),
            weakAgainst = listOf(
                CounterPick("Morgana", "Morgana", 40.5f, Difficulty.HARD, listOf("E hook bloklar", "Hard counter")),
                CounterPick("Sivir", "Sivir", 42.8f, Difficulty.HARD, listOf("Shield hook bloklar", "Safe farm")),
                CounterPick("Ezreal", "Ezreal", 43.5f, Difficulty.HARD, listOf("E ile kaçar", "Hard to hook"))
            ),
            evenMatchups = listOf(
                CounterPick("Thresh", "Thresh", 50.2f, Difficulty.MEDIUM, listOf("Hook yarışı", "Skill matchup")),
                CounterPick("Nautilus", "Nautilus", 49.5f, Difficulty.MEDIUM, listOf("Hook yarışı", "Engage"))
            )
        ),

        // Jungle
        "leesin" to CounterInfo(
            championId = "LeeSin",
            strongAgainst = listOf(
                CounterPick("Evelynn", "Evelynn", 55.8f, Difficulty.EASY, listOf("Erken invade", "6 öncesi öldür")),
                CounterPick("Karthus", "Karthus", 54.5f, Difficulty.EASY, listOf("Çok immobil", "Early invade")),
                CounterPick("Amumu", "Amumu", 53.2f, Difficulty.EASY, listOf("Early güçlü", "Invade yap"))
            ),
            weakAgainst = listOf(
                CounterPick("Rammus", "Rammus", 43.5f, Difficulty.HARD, listOf("Taunt öldürür", "Armor stack")),
                CounterPick("Shyvana", "Shyvana", 44.2f, Difficulty.HARD, listOf("Late çok güçlü", "Farm jungle")),
                CounterPick("Udyr", "Udyr", 44.8f, Difficulty.HARD, listOf("1v1 kaybeder", "Run away"))
            ),
            evenMatchups = listOf(
                CounterPick("Elise", "Elise", 50.5f, Difficulty.MEDIUM, listOf("Skill matchup", "Early yarışı")),
                CounterPick("Viego", "Viego", 49.8f, Difficulty.MEDIUM, listOf("Duel dikkat", "R timing"))
            )
        ),

        "kayn" to CounterInfo(
            championId = "Kayn",
            strongAgainst = listOf(
                CounterPick("Amumu", "Amumu", 54.5f, Difficulty.EASY, listOf("Wall pass ile kaç", "Invade yap")),
                CounterPick("Zac", "Zac", 53.8f, Difficulty.EASY, listOf("R ile çık", "Rhaast sustain")),
                CounterPick("Sejuani", "Sejuani", 52.5f, Difficulty.EASY, listOf("Duvar geç", "Kite"))
            ),
            weakAgainst = listOf(
                CounterPick("Elise", "Elise", 43.5f, Difficulty.HARD, listOf("Early invade", "Form öncesi zor")),
                CounterPick("Nidalee", "Nidalee", 44.2f, Difficulty.HARD, listOf("Early dominant", "Invade")),
                CounterPick("LeeSin", "Lee Sin", 44.8f, Difficulty.HARD, listOf("Early çok güçlü", "İnvade yap"))
            ),
            evenMatchups = listOf(
                CounterPick("Viego", "Viego", 50.2f, Difficulty.MEDIUM, listOf("Skill matchup", "Form önemli")),
                CounterPick("Graves", "Graves", 49.5f, Difficulty.MEDIUM, listOf("Kite dikkat", "All-in"))
            )
        ),

        "viego" to CounterInfo(
            championId = "Viego",
            strongAgainst = listOf(
                CounterPick("Amumu", "Amumu", 55.2f, Difficulty.EASY, listOf("1v1 kazanır", "Invade yap")),
                CounterPick("Sejuani", "Sejuani", 54.5f, Difficulty.EASY, listOf("Sustain daha iyi", "Duel güçlü")),
                CounterPick("Zac", "Zac", 53.8f, Difficulty.EASY, listOf("Anti-heal al", "1v1 yap"))
            ),
            weakAgainst = listOf(
                CounterPick("Elise", "Elise", 43.2f, Difficulty.HARD, listOf("Early dominant", "Cocoon stun")),
                CounterPick("Nidalee", "Nidalee", 44.1f, Difficulty.HARD, listOf("Poke çok güçlü", "Kite")),
                CounterPick("Kindred", "Kindred", 44.8f, Difficulty.HARD, listOf("R counter", "Kite"))
            ),
            evenMatchups = listOf(
                CounterPick("Kayn", "Kayn", 49.8f, Difficulty.MEDIUM, listOf("Form yarışı", "Skill matchup")),
                CounterPick("LeeSin", "Lee Sin", 50.2f, Difficulty.MEDIUM, listOf("Early dikkat", "Duel iyi"))
            )
        ),

        "hecarim" to CounterInfo(
            championId = "Hecarim",
            strongAgainst = listOf(
                CounterPick("Amumu", "Amumu", 55.5f, Difficulty.EASY, listOf("Invade yap", "Clear daha hızlı")),
                CounterPick("Sejuani", "Sejuani", 54.2f, Difficulty.EASY, listOf("Run circles", "Sustain")),
                CounterPick("Zac", "Zac", 53.5f, Difficulty.EASY, listOf("Anti-heal", "Burst damage"))
            ),
            weakAgainst = listOf(
                CounterPick("Lillia", "Lillia", 42.5f, Difficulty.HARD, listOf("Kite çok zor", "Hızlı")),
                CounterPick("Kindred", "Kindred", 43.8f, Difficulty.HARD, listOf("R counter", "Kite")),
                CounterPick("Graves", "Graves", 44.5f, Difficulty.HARD, listOf("Kite yapabilir", "Tanky"))
            ),
            evenMatchups = listOf(
                CounterPick("LeeSin", "Lee Sin", 50.5f, Difficulty.MEDIUM, listOf("Early dikkat", "Skill matchup")),
                CounterPick("Viego", "Viego", 49.8f, Difficulty.MEDIUM, listOf("Duel yarışı", "R timing"))
            )
        ),

        "elise" to CounterInfo(
            championId = "Elise",
            strongAgainst = listOf(
                CounterPick("Kayn", "Kayn", 56.5f, Difficulty.EASY, listOf("Form öncesi kes", "Invade yap")),
                CounterPick("Evelynn", "Evelynn", 55.8f, Difficulty.EASY, listOf("6 öncesi öldür", "Tower dive")),
                CounterPick("Shyvana", "Shyvana", 54.5f, Difficulty.EASY, listOf("Early dominant", "Invade"))
            ),
            weakAgainst = listOf(
                CounterPick("Rammus", "Rammus", 43.5f, Difficulty.HARD, listOf("Taunt öldürür", "Armor stack")),
                CounterPick("Udyr", "Udyr", 44.2f, Difficulty.HARD, listOf("1v1 kaybeder", "Tanky")),
                CounterPick("Warwick", "Warwick", 44.8f, Difficulty.HARD, listOf("Sustain çok iyi", "1v1 zor"))
            ),
            evenMatchups = listOf(
                CounterPick("LeeSin", "Lee Sin", 49.5f, Difficulty.MEDIUM, listOf("Skill matchup", "Early yarışı")),
                CounterPick("Nidalee", "Nidalee", 50.2f, Difficulty.MEDIUM, listOf("Poke yarışı", "Early güç"))
            )
        ),

        "jhin" to CounterInfo(
            championId = "Jhin",
            strongAgainst = listOf(
                CounterPick("Kogmaw", "Kog'Maw", 55.5f, Difficulty.EASY, listOf("Immobile hedef", "W root kolay")),
                CounterPick("Twitch", "Twitch", 54.8f, Difficulty.EASY, listOf("Zayıf lane", "4. shot burst")),
                CounterPick("Aphelios", "Aphelios", 53.5f, Difficulty.MEDIUM, listOf("Range avantajı", "Poke üstünlüğü"))
            ),
            weakAgainst = listOf(
                CounterPick("Samira", "Samira", 44.5f, Difficulty.HARD, listOf("All-in güçlü", "W ile R bloklar")),
                CounterPick("Yasuo", "Yasuo", 45.2f, Difficulty.HARD, listOf("Windwall R bloklar", "Gap close")),
                CounterPick("Draven", "Draven", 45.8f, Difficulty.HARD, listOf("Trade kaybeder", "Agresif lane"))
            ),
            evenMatchups = listOf(
                CounterPick("Caitlyn", "Caitlyn", 49.8f, Difficulty.MEDIUM, listOf("Range yarışı", "Trap savaşı")),
                CounterPick("Jinx", "Jinx", 50.2f, Difficulty.MEDIUM, listOf("Late game yarışı", "Skill matchup"))
            )
        ),

        "missfortune" to CounterInfo(
            championId = "MissFortune",
            strongAgainst = listOf(
                CounterPick("Vayne", "Vayne", 54.5f, Difficulty.EASY, listOf("Lane bully", "Q poke")),
                CounterPick("Twitch", "Twitch", 54.2f, Difficulty.EASY, listOf("Lane dominant", "Burst potansiyeli")),
                CounterPick("Kogmaw", "Kog'Maw", 53.8f, Difficulty.EASY, listOf("R ile kolay kill", "Lane güçlü"))
            ),
            weakAgainst = listOf(
                CounterPick("Caitlyn", "Caitlyn", 45.5f, Difficulty.HARD, listOf("Range farkı", "Poke kaybeder")),
                CounterPick("Sivir", "Sivir", 46.2f, Difficulty.HARD, listOf("Spellshield R'yi bloklar", "Waveclear")),
                CounterPick("Samira", "Samira", 46.5f, Difficulty.HARD, listOf("W ile R bloklar", "All-in güçlü"))
            ),
            evenMatchups = listOf(
                CounterPick("Jinx", "Jinx", 50.2f, Difficulty.MEDIUM, listOf("Lane eşit", "Teamfight yarışı")),
                CounterPick("Ashe", "Ashe", 49.5f, Difficulty.MEDIUM, listOf("Utility yarışı", "Poke savaşı"))
            )
        ),

        "orianna" to CounterInfo(
            championId = "Orianna",
            strongAgainst = listOf(
                CounterPick("Veigar", "Veigar", 55.2f, Difficulty.EASY, listOf("Range avantajı", "Cage dışında kal")),
                CounterPick("TwistedFate", "Twisted Fate", 54.5f, Difficulty.EASY, listOf("Lane dominant", "Zoning üstün")),
                CounterPick("Lux", "Lux", 53.8f, Difficulty.MEDIUM, listOf("Shield ile trade", "Benzer range"))
            ),
            weakAgainst = listOf(
                CounterPick("Fizz", "Fizz", 44.5f, Difficulty.HARD, listOf("E ile combo dodge", "All-in korkutucu")),
                CounterPick("Zed", "Zed", 45.2f, Difficulty.HARD, listOf("Shadow gap close", "Ult ile burst")),
                CounterPick("Yasuo", "Yasuo", 45.8f, Difficulty.HARD, listOf("Windwall Q bloklar", "Dash spam"))
            ),
            evenMatchups = listOf(
                CounterPick("Syndra", "Syndra", 50.2f, Difficulty.MEDIUM, listOf("Skill matchup", "Range eşit")),
                CounterPick("Viktor", "Viktor", 49.8f, Difficulty.MEDIUM, listOf("Scaling yarışı", "Teamfight gücü"))
            )
        ),

        "morgana" to CounterInfo(
            championId = "Morgana",
            strongAgainst = listOf(
                CounterPick("Leona", "Leona", 56.5f, Difficulty.EASY, listOf("E ile engage durdur", "Q root")),
                CounterPick("Nautilus", "Nautilus", 55.8f, Difficulty.EASY, listOf("Blackshield hook'u durdurur", "Lane safe")),
                CounterPick("Thresh", "Thresh", 54.5f, Difficulty.EASY, listOf("E ile ADC koru", "Hook deny"))
            ),
            weakAgainst = listOf(
                CounterPick("Zyra", "Zyra", 45.5f, Difficulty.HARD, listOf("Poke üstün", "Plant spam")),
                CounterPick("Xerath", "Xerath", 46.2f, Difficulty.HARD, listOf("Range çok uzun", "Poke lane")),
                CounterPick("Brand", "Brand", 46.8f, Difficulty.HARD, listOf("Damage üstün", "E shield yetmez"))
            ),
            evenMatchups = listOf(
                CounterPick("Lulu", "Lulu", 50.2f, Difficulty.MEDIUM, listOf("Utility yarışı", "Peel savaşı")),
                CounterPick("Karma", "Karma", 49.5f, Difficulty.MEDIUM, listOf("Poke eşit", "Shield savaşı"))
            )
        ),

        "vi" to CounterInfo(
            championId = "Vi",
            strongAgainst = listOf(
                CounterPick("Evelynn", "Evelynn", 56.2f, Difficulty.EASY, listOf("6 öncesi baskı", "R ile yakala")),
                CounterPick("Karthus", "Karthus", 55.5f, Difficulty.EASY, listOf("Early invade", "Gap close")),
                CounterPick("Kayn", "Kayn", 54.2f, Difficulty.EASY, listOf("Form öncesi kes", "1v1 güçlü"))
            ),
            weakAgainst = listOf(
                CounterPick("Rammus", "Rammus", 44.5f, Difficulty.HARD, listOf("Armor stack", "Taunt ölümcül")),
                CounterPick("Poppy", "Poppy", 45.2f, Difficulty.HARD, listOf("W dash durdurur", "Tanky")),
                CounterPick("Trundle", "Trundle", 45.8f, Difficulty.HARD, listOf("R ile stat çalar", "1v1 zor"))
            ),
            evenMatchups = listOf(
                CounterPick("LeeSin", "Lee Sin", 49.8f, Difficulty.MEDIUM, listOf("Skill matchup", "Early yarışı")),
                CounterPick("Jarvan", "Jarvan IV", 50.2f, Difficulty.MEDIUM, listOf("Benzer stil", "Teamfight"))
            )
        )
    )

    // ============ COMBOS ============
    fun getChampionCombos(championId: String): ChampionCombo? {
        return combos[championId.lowercase()]
    }

    private val combos = mapOf(
        "yasuo" to ChampionCombo(
            championId = "Yasuo",
            combos = listOf(
                Combo(
                    name = "Temel Trade",
                    description = "Kısa trade için basit combo",
                    sequence = listOf("E", "Q", "AA", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "E ile gir, Q at, AA yap, E ile çık"
                ),
                Combo(
                    name = "Airblade",
                    description = "Havada Q atmak için ileri seviye combo",
                    sequence = listOf("EQ", "R", "Q"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.HIGH,
                    tips = "E ve Q'yu aynı anda at, R ile devam et"
                ),
                Combo(
                    name = "Beyblade",
                    description = "Flash ile dönüş yaparak tornado",
                    sequence = listOf("E", "Q3", "Flash", "R"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "E>Q3 anında Flash at, R ile bitir"
                ),
                Combo(
                    name = "Keyblade",
                    description = "En zor Yasuo combo'su",
                    sequence = listOf("EQ", "Flash", "Q3", "R", "Q"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "Airblade + Beyblade kombinasyonu"
                )
            )
        ),

        "zed" to ChampionCombo(
            championId = "Zed",
            combos = listOf(
                Combo(
                    name = "Poke Combo",
                    description = "Güvenli poke için",
                    sequence = listOf("W", "E", "Q"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "W at, E yavaşlat, Q ile hasarı ver"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Tam all-in için",
                    sequence = listOf("W", "R", "E", "Q", "AA", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "W koy, R dal, hasar ver, R ile kaç"
                ),
                Combo(
                    name = "Triple Shuriken",
                    description = "Maksimum burst için",
                    sequence = listOf("R", "W", "E", "Q", "AA", "Ignite"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "R>W hızlıca, 3 shuriken vur"
                )
            )
        ),

        "leesin" to ChampionCombo(
            championId = "LeeSin",
            combos = listOf(
                Combo(
                    name = "Basit Gank",
                    description = "Temel gank combo",
                    sequence = listOf("Q", "Q", "E", "E", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q ile gap close, E ile slow, AA ile biter"
                ),
                Combo(
                    name = "Insec",
                    description = "Efsanevi Lee Sin combo",
                    sequence = listOf("Q", "Q", "Ward", "W", "R", "Flash"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.HIGH,
                    tips = "Q ile git, ward at, W ile hop, R ile tekme, Flash ile ayarla"
                ),
                Combo(
                    name = "Chinese Insec",
                    description = "Flash ile hızlı Insec",
                    sequence = listOf("Q", "Ward", "W", "Flash", "R", "Q"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.HIGH,
                    tips = "Daha hızlı versiyon, pratik gerektirir"
                )
            )
        ),

        "ahri" to ChampionCombo(
            championId = "Ahri",
            combos = listOf(
                Combo(
                    name = "Charm Combo",
                    description = "Temel burst combo",
                    sequence = listOf("E", "Q", "W", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.HIGH,
                    tips = "E ile CC, Q ve W ile hasarı ver"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Kill için tam combo",
                    sequence = listOf("R", "E", "Q", "W", "R", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "R ile yaklaş, E at, hasarı ver, R ile kovala"
                ),
                Combo(
                    name = "Flash Charm",
                    description = "Sürpriz engage",
                    sequence = listOf("E", "Flash", "Q", "W", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "E anında Flash ile menzil kazan"
                )
            )
        ),

        "thresh" to ChampionCombo(
            championId = "Thresh",
            combos = listOf(
                Combo(
                    name = "Hook Combo",
                    description = "Temel engage combo",
                    sequence = listOf("Q", "Q", "E", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.MEDIUM,
                    tips = "Hook tut, git, E ile geri it, R at"
                ),
                Combo(
                    name = "Flay Hook",
                    description = "Garantili hook",
                    sequence = listOf("E", "Q", "Q", "R"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.MEDIUM,
                    tips = "E ile yavaşlat, garantili Q at"
                ),
                Combo(
                    name = "Lantern Engage",
                    description = "Jungler ile koordineli",
                    sequence = listOf("W", "Q", "Q", "E", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "Jungler'a lantern at, engage yap"
                )
            )
        ),

        "yone" to ChampionCombo(
            championId = "Yone",
            combos = listOf(
                Combo(
                    name = "Temel Trade",
                    description = "Güvenli trade combo",
                    sequence = listOf("E", "Q", "W", "AA", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "E ile gir, Q-W at, AA yap, E ile geri dön"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Kill için tam combo",
                    sequence = listOf("E", "Q3", "R", "Q", "W", "AA", "E"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "E ile git, Q3 tornado, R ile takip, combo bitir, E geri"
                ),
                Combo(
                    name = "Flash Engage",
                    description = "Sürpriz engage combo",
                    sequence = listOf("Q3", "Flash", "R", "Q", "W"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "Q3 anında Flash, R ile kes, combo yap"
                ),
                Combo(
                    name = "Tower Dive",
                    description = "Güvenli tower dive",
                    sequence = listOf("E", "R", "Q", "W", "AA", "E"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "E ile spirit formu, dive yap, E ile güvenli çık"
                )
            )
        ),

        "garen" to ChampionCombo(
            championId = "Garen",
            combos = listOf(
                Combo(
                    name = "Temel Trade",
                    description = "Basit trade combo",
                    sequence = listOf("Q", "AA", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q ile silence, AA, E ile spin"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Kill için tam combo",
                    sequence = listOf("Q", "AA", "E", "Ignite", "R"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.BURST,
                    tips = "Q ile yaklaş, combo yap, R ile bitir"
                ),
                Combo(
                    name = "Flash Execute",
                    description = "Sürpriz kill combo",
                    sequence = listOf("Q", "Flash", "AA", "E", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.EXECUTE,
                    tips = "Q aktifken Flash, anında burst yap"
                )
            )
        ),

        "irelia" to ChampionCombo(
            championId = "Irelia",
            combos = listOf(
                Combo(
                    name = "Minyon Reset",
                    description = "Minyon ile gap close",
                    sequence = listOf("Q", "Q", "E", "Q", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.MEDIUM,
                    tips = "Düşük canlı minyona Q, sonra düşmana E-Q"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Tam engage combo",
                    sequence = listOf("E", "E", "R", "Q", "W", "Q", "AA"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "E ile stun, R at, Q reset, W hasar azalt"
                ),
                Combo(
                    name = "Flash E",
                    description = "Sürpriz stun combo",
                    sequence = listOf("E", "Flash", "E", "Q", "R", "Q"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "E1 at, Flash ile uzaklaş, E2 ile sürpriz stun"
                )
            )
        ),

        "vayne" to ChampionCombo(
            championId = "Vayne",
            combos = listOf(
                Combo(
                    name = "Short Trade",
                    description = "Hızlı trade",
                    sequence = listOf("AA", "Q", "AA", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "AA, Q ile reposition, AA, E ile uzaklaş"
                ),
                Combo(
                    name = "Wall Condemn",
                    description = "Duvara E combo",
                    sequence = listOf("AA", "AA", "E", "AA", "Q"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "2 AA ile W stack, E ile duvara, proc ve Q AA"
                ),
                Combo(
                    name = "Tumble Cancel",
                    description = "Animasyon cancel combo",
                    sequence = listOf("R", "Q", "AA", "E", "Q", "AA"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "R aktif, Q ile AA cancel, burst yap"
                ),
                Combo(
                    name = "Flash Condemn",
                    description = "Sürpriz wall stun",
                    sequence = listOf("Flash", "E", "AA", "Q", "AA"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "Flash ile pozisyon al, E ile duvara it"
                )
            )
        ),

        "caitlyn" to ChampionCombo(
            championId = "Caitlyn",
            combos = listOf(
                Combo(
                    name = "Trap Combo",
                    description = "Trap üstünde burst",
                    sequence = listOf("W", "E", "Q", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "W at, E ile geri çekil, Q-AA headshot"
                ),
                Combo(
                    name = "E-Q Cancel",
                    description = "Animasyon cancel combo",
                    sequence = listOf("E", "Q", "AA", "W"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.MEDIUM,
                    tips = "E anında Q, headshot AA"
                ),
                Combo(
                    name = "Bush Control",
                    description = "Bush headshot combo",
                    sequence = listOf("AA", "Bush", "AA", "W", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.HIGH,
                    tips = "Bush'tan çıkıp headshot, gir çık"
                ),
                Combo(
                    name = "Kill Secure",
                    description = "Uzaktan kill",
                    sequence = listOf("W", "E", "Q", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.EXECUTE,
                    tips = "Trap'e düşürüp burst, R ile bitir"
                )
            )
        ),

        "katarina" to ChampionCombo(
            championId = "Katarina",
            combos = listOf(
                Combo(
                    name = "Quick Trade",
                    description = "Hızlı trade combo",
                    sequence = listOf("Q", "E", "W", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q at, hançere E, W bırak, dagger'a E ile çık"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Kill combo",
                    sequence = listOf("E", "W", "Q", "E", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "E ile gir, W-Q at, hançere E, R bitir"
                ),
                Combo(
                    name = "Shunpo Reset",
                    description = "Reset ile çoklu kill",
                    sequence = listOf("Q", "E", "W", "R", "E", "Q", "E"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "Kill al, reset kullan, devam et"
                ),
                Combo(
                    name = "Flash Ult",
                    description = "Sürpriz ult combo",
                    sequence = listOf("E", "Flash", "W", "R"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "E ile yaklaş, Flash ile merkeze, ult"
                )
            )
        ),

        "darius" to ChampionCombo(
            championId = "Darius",
            combos = listOf(
                Combo(
                    name = "Quick Trade",
                    description = "Kısa trade combo",
                    sequence = listOf("AA", "W", "AA", "Q"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "AA, W slow, AA, Q ile heal ve stack"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "5 stack kill combo",
                    sequence = listOf("E", "AA", "W", "Q", "AA", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "E ile çek, stack kas, 5 stack R ile kes"
                ),
                Combo(
                    name = "Flash E",
                    description = "Sürpriz pull combo",
                    sequence = listOf("Flash", "E", "AA", "W", "Q", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "Flash E ile yakala, combo yap"
                ),
                Combo(
                    name = "Noxian Might",
                    description = "Tam stack combo",
                    sequence = listOf("Q", "E", "AA", "W", "AA", "Q", "R"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.EXECUTE,
                    tips = "5 stack = Noxian Might, R çok daha güçlü"
                )
            )
        ),

        "nautilus" to ChampionCombo(
            championId = "Nautilus",
            combos = listOf(
                Combo(
                    name = "Temel Engage",
                    description = "Basit CC chain",
                    sequence = listOf("Q", "AA", "W", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q ile çek, AA root, W shield, E slow"
                ),
                Combo(
                    name = "Full CC Combo",
                    description = "Tam CC lock",
                    sequence = listOf("R", "AA", "Q", "E", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.MEDIUM,
                    tips = "R ile başla, AA root, Q hold, E slow"
                ),
                Combo(
                    name = "Flash Hook",
                    description = "Sürpriz engage",
                    sequence = listOf("Flash", "Q", "AA", "R", "E"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.MEDIUM,
                    tips = "Flash ile yaklaş, Q garantile"
                )
            )
        ),

        "leona" to ChampionCombo(
            championId = "Leona",
            combos = listOf(
                Combo(
                    name = "Temel Engage",
                    description = "Basit CC combo",
                    sequence = listOf("E", "Q", "AA", "W"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "E ile atla, Q stun, AA, W tankiness"
                ),
                Combo(
                    name = "Full Lockdown",
                    description = "Tam CC chain",
                    sequence = listOf("E", "Q", "R", "AA", "W"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.MEDIUM,
                    tips = "E-Q, R stun/slow, uzun CC süresi"
                ),
                Combo(
                    name = "Flash E",
                    description = "Sürpriz engage",
                    sequence = listOf("Flash", "E", "Q", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.MEDIUM,
                    tips = "Flash ile menzil kazan, E garantile"
                ),
                Combo(
                    name = "Level 2 All-in",
                    description = "Erken kill combo",
                    sequence = listOf("E", "Q", "AA", "Ignite"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.HIGH,
                    tips = "Level 2'de E-Q ile all-in, ADC follow"
                )
            )
        ),

        "lulu" to ChampionCombo(
            championId = "Lulu",
            combos = listOf(
                Combo(
                    name = "Poke Combo",
                    description = "Güvenli poke",
                    sequence = listOf("E", "Q", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.LOW,
                    tips = "E ile pix gönder, Q poke, AA harass"
                ),
                Combo(
                    name = "Peel Combo",
                    description = "ADC koruma",
                    sequence = listOf("W", "E", "R"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.LOW,
                    tips = "Dalan düşmana W, ADC'ye E shield, R save"
                ),
                Combo(
                    name = "Disengage",
                    description = "Engeli kes",
                    sequence = listOf("W", "Q", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.LOW,
                    tips = "Dalana W polymorph, Q slow, E shield"
                )
            )
        ),

        "blitzcrank" to ChampionCombo(
            championId = "Blitzcrank",
            combos = listOf(
                Combo(
                    name = "Hook Combo",
                    description = "Temel hook combo",
                    sequence = listOf("Q", "E", "AA", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "Q hook, E knockup, AA, R silence"
                ),
                Combo(
                    name = "Flash Hook",
                    description = "Sürpriz hook",
                    sequence = listOf("Flash", "Q", "E", "R"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.HIGH,
                    tips = "Flash ile açı değiştir, hook garantile"
                ),
                Combo(
                    name = "Speed Engage",
                    description = "W ile yaklaş",
                    sequence = listOf("W", "E", "AA", "Q", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "W ile yaklaş, E knockup, sonra Q"
                )
            )
        ),

        "kayn" to ChampionCombo(
            championId = "Kayn",
            combos = listOf(
                Combo(
                    name = "Shadow Trade",
                    description = "Temel trade (Base/Blue)",
                    sequence = listOf("W", "Q", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "W slow, Q dash through, AA"
                ),
                Combo(
                    name = "Blue Kayn Burst",
                    description = "Assassin combo",
                    sequence = listOf("W", "Q", "R", "AA", "W"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "W-Q burst, R ile invulnerable, çık W at"
                ),
                Combo(
                    name = "Rhaast Sustain",
                    description = "Bruiser combo",
                    sequence = listOf("Q", "W", "AA", "R", "Q", "W"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "Q-W ile hasar ve heal, R ile sustain"
                ),
                Combo(
                    name = "Wall Gank",
                    description = "Duvar ile sürpriz",
                    sequence = listOf("E", "W", "Q", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "E ile duvardan çık, W-Q combo"
                )
            )
        ),

        "viego" to ChampionCombo(
            championId = "Viego",
            combos = listOf(
                Combo(
                    name = "Quick Trade",
                    description = "Hızlı trade",
                    sequence = listOf("Q", "AA", "AA", "W"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q ile mark, AA'lar, W ile slow/stun"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Kill combo",
                    sequence = listOf("W", "AA", "Q", "AA", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "W stun, Q ile mark, AA'lar, R execute"
                ),
                Combo(
                    name = "Possession Chain",
                    description = "Reset combo",
                    sequence = listOf("Q", "W", "R", "Possess", "R"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "Kill al, possess et, yeni kit kullan, R reset"
                )
            )
        ),

        "hecarim" to ChampionCombo(
            championId = "Hecarim",
            combos = listOf(
                Combo(
                    name = "Gank Combo",
                    description = "Temel gank",
                    sequence = listOf("E", "AA", "Q", "W", "Q"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "E ile koş, knockback, Q spam, W heal"
                ),
                Combo(
                    name = "Full Engage",
                    description = "Takım fight engage",
                    sequence = listOf("E", "R", "Q", "W", "Q"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "E hız kazan, R dive, Q-W ile AoE"
                ),
                Combo(
                    name = "Flash Ult",
                    description = "Sürpriz engage",
                    sequence = listOf("E", "Flash", "R", "Q", "W"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "E hızı + Flash ult menzili artır"
                )
            )
        ),

        "elise" to ChampionCombo(
            championId = "Elise",
            combos = listOf(
                Combo(
                    name = "Burst Combo",
                    description = "Temel burst",
                    sequence = listOf("E", "W", "Q", "R", "Q", "W", "E"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "Human E stun, W-Q, spider form Q-W-E"
                ),
                Combo(
                    name = "Tower Dive",
                    description = "Güvenli dive",
                    sequence = listOf("E", "W", "Q", "R", "Q", "E"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.HIGH,
                    tips = "Human burst, spider E ile tower drop"
                ),
                Combo(
                    name = "Quick Gank",
                    description = "Hızlı gank combo",
                    sequence = listOf("E", "Q", "R", "Q", "W"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.MEDIUM,
                    tips = "E stun, Q poke, spider all-in"
                )
            )
        ),

        "syndra" to ChampionCombo(
            championId = "Syndra",
            combos = listOf(
                Combo(
                    name = "Poke Combo",
                    description = "Güvenli poke",
                    sequence = listOf("Q", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q spawn, E ile stun veya poke"
                ),
                Combo(
                    name = "Stun Combo",
                    description = "Garantili stun",
                    sequence = listOf("Q", "E", "W", "Q", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "Q-E stun, W pick up, Q tekrar, harass"
                ),
                Combo(
                    name = "Full Burst",
                    description = "One-shot combo",
                    sequence = listOf("Q", "Q", "Q", "W", "E", "R"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "Q spam ile top biriktir, E stun, R max damage"
                )
            )
        ),

        "lux" to ChampionCombo(
            championId = "Lux",
            combos = listOf(
                Combo(
                    name = "Snare Combo",
                    description = "Temel burst",
                    sequence = listOf("Q", "E", "AA", "R"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.BURST,
                    tips = "Q snare, E slow, AA passive, R bitir"
                ),
                Combo(
                    name = "Long Range",
                    description = "Uzaktan hasar",
                    sequence = listOf("E", "R"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.HIGH,
                    tips = "E atıp R ile snipe"
                ),
                Combo(
                    name = "Full Combo",
                    description = "Maksimum hasar",
                    sequence = listOf("Q", "E", "AA", "E", "R", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "Q tut, E at, AA passive, E detonate, R, AA"
                )
            )
        ),

        "camille" to ChampionCombo(
            championId = "Camille",
            combos = listOf(
                Combo(
                    name = "Quick Trade",
                    description = "Kısa trade",
                    sequence = listOf("E", "AA", "Q", "AA", "Q"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.MEDIUM,
                    tips = "E ile atla, AA, Q1, AA, Q2 true damage"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Kill combo",
                    sequence = listOf("E", "E", "R", "AA", "Q", "W", "AA", "Q"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "E stun, R ult, Q-W-Q2 ile burst"
                ),
                Combo(
                    name = "Flash E",
                    description = "Sürpriz engage",
                    sequence = listOf("E", "Flash", "E", "R", "Q", "Q"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "E1, Flash ile reposition, E2 stun, R lock"
                )
            )
        ),

        "renekton" to ChampionCombo(
            championId = "Renekton",
            combos = listOf(
                Combo(
                    name = "Quick Trade",
                    description = "Hızlı trade",
                    sequence = listOf("E", "W", "AA", "Q", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "E gir, W stun, AA-Q, E çık"
                ),
                Combo(
                    name = "Fury Combo",
                    description = "50+ fury trade",
                    sequence = listOf("E", "AA", "W", "Q", "E"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "50 fury W = extended stun ve extra damage"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Kill combo",
                    sequence = listOf("R", "E", "W", "Q", "AA", "E", "Ignite"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "R fury kazandırır, full combo ile burst"
                )
            )
        ),

        "aatrox" to ChampionCombo(
            championId = "Aatrox",
            combos = listOf(
                Combo(
                    name = "Quick Trade",
                    description = "Kısa trade",
                    sequence = listOf("Q", "AA", "Q", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q1 poke, AA, Q2 ile disengage"
                ),
                Combo(
                    name = "Full Combo",
                    description = "Tam combo",
                    sequence = listOf("W", "Q", "E", "Q", "Q", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "W slow, Q1, E reposition, Q2-Q3 sweet spots"
                ),
                Combo(
                    name = "World Ender",
                    description = "Ult combo",
                    sequence = listOf("R", "E", "Q", "W", "Q", "E", "Q"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "R ile bonus AD ve hız, full Q combo"
                )
            )
        ),

        "jinx" to ChampionCombo(
            championId = "Jinx",
            combos = listOf(
                Combo(
                    name = "Trade Combo",
                    description = "Rocket harass",
                    sequence = listOf("Q", "AA", "AA", "W"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Rocket form AA poke, W slow"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Kill combo",
                    sequence = listOf("E", "W", "Q", "AA", "AA", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "E trap, W slow, minigun DPS, R execute"
                ),
                Combo(
                    name = "Reset Chain",
                    description = "Get Excited! combo",
                    sequence = listOf("Q", "AA", "AA", "R", "Q", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "Kill al, passive ile hızlan, devam et"
                )
            )
        ),

        "kaisa" to ChampionCombo(
            championId = "Kaisa",
            combos = listOf(
                Combo(
                    name = "Quick Trade",
                    description = "Plasma stack",
                    sequence = listOf("Q", "AA", "AA", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q + AA'lar ile plasma stack"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Kill combo",
                    sequence = listOf("W", "R", "Q", "AA", "E", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "W plasma, R gap close, Q-AA burst, E chase"
                ),
                Combo(
                    name = "Isolation Burst",
                    description = "İzole hedef burst",
                    sequence = listOf("R", "AA", "Q", "E", "AA", "W"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "İzole Q = çok daha fazla hasar"
                )
            )
        ),

        "ezreal" to ChampionCombo(
            championId = "Ezreal",
            combos = listOf(
                Combo(
                    name = "Poke Combo",
                    description = "Güvenli poke",
                    sequence = listOf("Q", "AA", "Q"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q ile poke, weave AA, tekrar Q"
                ),
                Combo(
                    name = "All-in Combo",
                    description = "Burst combo",
                    sequence = listOf("E", "AA", "W", "Q", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "E ile yaklaş, W mark, Q proc, R bitir"
                ),
                Combo(
                    name = "W-Q Poke",
                    description = "Uzun menzil burst",
                    sequence = listOf("W", "Q"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "W at, Q ile proc et, bonus hasar"
                )
            )
        ),

        "jhin" to ChampionCombo(
            championId = "Jhin",
            combos = listOf(
                Combo(
                    name = "Temel Trade",
                    description = "Kısa trade combo",
                    sequence = listOf("AA", "Q", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "4. shot için stack tut"
                ),
                Combo(
                    name = "W Root Combo",
                    description = "CC sonrası burst",
                    sequence = listOf("W", "Q", "AA", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "Takım CC'si sonrası W at"
                ),
                Combo(
                    name = "Full Burst",
                    description = "4. shot ile one-shot",
                    sequence = listOf("E", "W", "Q", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "Son shot 4. olmalı"
                ),
                Combo(
                    name = "Sniper Combo",
                    description = "Uzak mesafe finish",
                    sequence = listOf("W", "R", "R", "R", "R"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.EXECUTE,
                    tips = "W root sonrası 4 R at"
                )
            )
        ),

        "missfortune" to ChampionCombo(
            championId = "MissFortune",
            combos = listOf(
                Combo(
                    name = "Q Bounce Poke",
                    description = "Minion arkası poke",
                    sequence = listOf("Q"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Düşük can minyona Q at, bounce kritik"
                ),
                Combo(
                    name = "Trade Combo",
                    description = "Kısa trade",
                    sequence = listOf("AA", "Q", "AA", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Pasif procu önemli, E slow"
                ),
                Combo(
                    name = "Full Combo",
                    description = "All-in burst",
                    sequence = listOf("E", "AA", "Q", "AA", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "E slow ile R tuttur"
                ),
                Combo(
                    name = "Teamfight Ult",
                    description = "Takım kavgası R",
                    sequence = listOf("Flash", "R"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "CC sonrası veya flank R"
                )
            )
        ),

        "orianna" to ChampionCombo(
            championId = "Orianna",
            combos = listOf(
                Combo(
                    name = "Temel Trade",
                    description = "Lane trade combo",
                    sequence = listOf("Q", "W", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q pozisyon, W hasar"
                ),
                Combo(
                    name = "Full Combo",
                    description = "Burst combo",
                    sequence = listOf("Q", "R", "W", "AA"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "Q ile top yerleştir, R çek, W bitir"
                ),
                Combo(
                    name = "Shockwave Setup",
                    description = "Engage ile wombo",
                    sequence = listOf("E", "R", "W", "Q"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "E ile topu engage şampiyona ver"
                ),
                Combo(
                    name = "Flash Ult",
                    description = "Surprise shockwave",
                    sequence = listOf("Q", "Flash", "R", "W"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "Beklenmedik açıdan R at"
                )
            )
        ),

        "morgana" to ChampionCombo(
            championId = "Morgana",
            combos = listOf(
                Combo(
                    name = "Q-W Poke",
                    description = "Temel poke",
                    sequence = listOf("Q", "W"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q tutarsa W tam hasar"
                ),
                Combo(
                    name = "Full Combo",
                    description = "All-in burst",
                    sequence = listOf("Q", "R", "W"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.HIGH,
                    tips = "Q root, R stun, W hasar"
                ),
                Combo(
                    name = "Flash Ult Combo",
                    description = "Engage combo",
                    sequence = listOf("Flash", "R", "Zhonya", "Q", "W"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "Flash R, Zhonya ile stun garantile"
                )
            )
        ),

        "vi" to ChampionCombo(
            championId = "Vi",
            combos = listOf(
                Combo(
                    name = "Temel Trade",
                    description = "Jungle trade",
                    sequence = listOf("Q", "AA", "E", "AA"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.MEDIUM,
                    tips = "Q charge, AA reset E"
                ),
                Combo(
                    name = "Gank Combo",
                    description = "Standart gank",
                    sequence = listOf("Q", "AA", "E", "AA", "E"),
                    difficulty = Difficulty.EASY,
                    damage = ComboDamage.HIGH,
                    tips = "Q ile gap close, E ile armor shred"
                ),
                Combo(
                    name = "Full Lockdown",
                    description = "Carry deletion",
                    sequence = listOf("R", "AA", "Q", "AA", "E", "AA", "E"),
                    difficulty = Difficulty.MEDIUM,
                    damage = ComboDamage.BURST,
                    tips = "R ile engage, Q buffer edilebilir"
                ),
                Combo(
                    name = "Flash Q",
                    description = "Uzak engage",
                    sequence = listOf("Q", "Flash", "AA", "E", "R"),
                    difficulty = Difficulty.HARD,
                    damage = ComboDamage.BURST,
                    tips = "Q charge başlat, flash ile uzat"
                )
            )
        )
    )

    // ============ BOT LANE SYNERGY ============
    fun getBotLaneSynergy(championId: String): BotLaneSynergy? {
        return botLaneSynergies[championId.lowercase()]
    }

    fun getAllBotLaneSynergies(): List<BotLaneSynergy> = botLaneSynergies.values.toList()

    private val botLaneSynergies = mapOf(
        // ============ ADC SYNERGIES ============
        "jinx" to BotLaneSynergy(
            championId = "Jinx",
            championName = "Jinx",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Thresh",
                    partnerChampionName = "Thresh",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Thresh hook'u + Jinx E = Garantili kill potansiyeli",
                    tips = listOf(
                        "Thresh Q'sundan sonra Jinx E atarak chain CC yap",
                        "Level 2 all-in çok güçlü",
                        "Lantern ile kurtulma şansın var"
                    ),
                    combo = "Thresh Q → Jinx E → Thresh E → Jinx W"
                ),
                SynergyPair(
                    partnerChampionId = "Nautilus",
                    partnerChampionName = "Nautilus",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Nautilus CC zinciri ile Jinx rahat hasar verir",
                    tips = listOf(
                        "Nautilus pasifi + Q + R = Uzun CC",
                        "Level 6'da kesin kill potansiyeli",
                        "Jinx E'yi Naut engage'inin üstüne koy"
                    ),
                    combo = "Naut Q → Naut Passive → Jinx E → Naut R"
                ),
                SynergyPair(
                    partnerChampionId = "Lulu",
                    partnerChampionName = "Lulu",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Lulu Jinx'i korur ve bufflar, geç oyun canavarı",
                    tips = listOf(
                        "Lulu W hız + Jinx pasifi = Koşan silah",
                        "Lulu R ile Jinx'i kurtarabilir",
                        "Pix ile ekstra hasar"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.1f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Agresif lane için mükemmel",
                    tips = listOf(
                        "Leona E'sinden sonra Jinx E at",
                        "Level 2 first blood potansiyeli",
                        "Leona R + Jinx R = Takım kavgası başlatma"
                    )
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Erken oyun çok zayıf, kolay gank yenir",
                    tips = listOf(
                        "Lane kaybetmemeye çalış",
                        "Farm odaklı oyna",
                        "Geç oyunda güçlenirsiniz"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Senna",
                    partnerChampionName = "Senna",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.MID,
                    description = "İki zayıf erken şampiyon, baskı alamaz",
                    tips = listOf(
                        "Push yapamayabilirsiniz",
                        "Poke odaklı oyna",
                        "All-in'den kaçın"
                    )
                )
            )
        ),

        "caitlyn" to BotLaneSynergy(
            championId = "Caitlyn",
            championName = "Caitlyn",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Lux",
                    partnerChampionName = "Lux",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Poke cenneti - Snare = Headshot + Trap",
                    tips = listOf(
                        "Lux Q = Cait trap + Headshot",
                        "Double snare kill potansiyeli",
                        "Lane hakimiyeti çok güçlü"
                    ),
                    combo = "Lux Q → Cait Trap → Cait Headshot → Lux E"
                ),
                SynergyPair(
                    partnerChampionId = "Morgana",
                    partnerChampionName = "Morgana",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.1f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "3 saniye snare = 3 Headshot + Trap",
                    tips = listOf(
                        "Morg Q = Garantili Cait combo",
                        "Black Shield ile korunma",
                        "En uzun root + en uzun range"
                    ),
                    combo = "Morgana Q → Cait Trap → Cait Headshot x3"
                ),
                SynergyPair(
                    partnerChampionId = "Karma",
                    partnerChampionName = "Karma",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Erken oyun lane bullies",
                    tips = listOf(
                        "Karma R+Q poke ile lane domine et",
                        "Karma shield ile trade kazan",
                        "Erken tower al"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Zyra",
                    partnerChampionName = "Zyra",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Zone control ve poke kombinasyonu",
                    tips = listOf(
                        "Zyra E = Cait trap fırsatı",
                        "Level 6 all-in çok güçlü",
                        "Bush kontrolü önemli"
                    )
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Braum",
                    partnerChampionName = "Braum",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.5f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.MID,
                    description = "Caitlyn agresif, Braum pasif - uyumsuz",
                    tips = listOf(
                        "Poke avantajını kullanamazsın",
                        "Braum stack'lemesi zor Cait ile"
                    )
                )
            )
        ),

        "vayne" to BotLaneSynergy(
            championId = "Vayne",
            championName = "Vayne",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Lulu",
                    partnerChampionName = "Lulu",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Protect the Vayne - Geç oyun canavarı",
                    tips = listOf(
                        "Lulu buffları ile Vayne durdurulamaz",
                        "Polymorph assassin'leri durdurur",
                        "R ile Vayne ölmez"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Nami",
                    partnerChampionName = "Nami",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.5f,
                    playStyle = PlayStyle.SUSTAIN,
                    powerSpike = PowerSpike.MID,
                    description = "E buff + Heal = Lane sustain ve trade",
                    tips = listOf(
                        "Nami E Vayne AA'sını güçlendirir",
                        "Bubble ile peel veya engage",
                        "Heal ile lane'de kalabilirsiniz"
                    ),
                    combo = "Nami E → Vayne AA → Nami Q"
                ),
                SynergyPair(
                    partnerChampionId = "Thresh",
                    partnerChampionName = "Thresh",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Condemn + Flay = Wall stun",
                    tips = listOf(
                        "Thresh E ile duvara doğru itebilir",
                        "Lantern kaçış şansı verir",
                        "Level 6 all-in güçlü"
                    ),
                    combo = "Thresh E (duvara doğru) → Vayne E → Stun"
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Vayne erken zayıf, Leona erken agresif - tempo uyumsuz",
                    tips = listOf(
                        "Leona engage'inde follow etmek zor",
                        "Vayne'in spike'ını beklemek gerekiyor"
                    )
                )
            )
        ),

        "ezreal" to BotLaneSynergy(
            championId = "Ezreal",
            championName = "Ezreal",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Karma",
                    partnerChampionName = "Karma",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Double poke lane - Güvenli ve etkili",
                    tips = listOf(
                        "İkisi de güvenli, ikisi de poke",
                        "R+Q combo ile lane hakimiyeti",
                        "Karşı engage'e karşı E + Shield"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Ezreal E ile güvenlik, Yuumi heal ile sustain",
                    tips = listOf(
                        "Güvenli lane, geç oyuna scale",
                        "Ezreal E ile Yuumi'yi korur",
                        "Poke ve sustain kombinasyonu"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Braum",
                    partnerChampionName = "Braum",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.1f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.MID,
                    description = "Braum Q + Ezreal Q = Hızlı stun stack",
                    tips = listOf(
                        "Ezreal Q ile Braum pasifi stackle",
                        "E ile Braum'un yanına kaçabilirsin",
                        "Defansif ama etkili"
                    )
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Ezreal all-in'de zayıf, Leona all-in istiyor",
                    tips = listOf(
                        "Tempo uyumsuzluğu",
                        "Ezreal follow edemez",
                        "Safe farm oyna"
                    )
                )
            )
        ),

        "draven" to BotLaneSynergy(
            championId = "Draven",
            championName = "Draven",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Kill lane - Level 2'de öldür",
                    tips = listOf(
                        "Level 2 first olun ve all-in",
                        "Leona CC = Draven axes",
                        "Snowball çok hızlı"
                    ),
                    combo = "Leona E → Draven E → Leona Q → Draven AA"
                ),
                SynergyPair(
                    partnerChampionId = "Nautilus",
                    partnerChampionName = "Nautilus",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Heavy CC + Heavy damage",
                    tips = listOf(
                        "Hook = Death",
                        "Nautilus R garantili Draven R",
                        "Lane'de çok agresif ol"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Thresh",
                    partnerChampionName = "Thresh",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.1f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Hook = 2 Axe = Kill",
                    tips = listOf(
                        "Thresh hook tutarsa Draven patlatır",
                        "Lantern ile agresif pozisyon al",
                        "Flay + Stand Aside combo"
                    )
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 46.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Draven erken snowball istiyor, Yuumi veremez",
                    tips = listOf(
                        "Draven'ın baskı potansiyeli boşa gidiyor",
                        "Passive stack kaybedebilirsin",
                        "Oyun stili uyumsuz"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Sona",
                    partnerChampionName = "Sona",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "İkisi de squishy, all-in yenilir",
                    tips = listOf(
                        "Erken gank'lere dikkat",
                        "Defansif oynamak zorunda kalırsın"
                    )
                )
            )
        ),

        // ============ SUPPORT SYNERGIES ============
        "thresh" to BotLaneSynergy(
            championId = "Thresh",
            championName = "Thresh",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.1f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Hook = Axe = Kill",
                    tips = listOf(
                        "Level 2 all-in çok güçlü",
                        "Flay ile Draven'a yaklaştır",
                        "Lantern ile agresif pozisyon"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Jinx",
                    partnerChampionName = "Jinx",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "CC zinciri + Trap",
                    tips = listOf(
                        "Hook sonrası Jinx E at",
                        "Get Excited pasifi için kill al",
                        "Lantern save önemli"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Kalista",
                    partnerChampionName = "Kalista",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.AGGRESSIVE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Kalista R + Thresh = Double engage",
                    tips = listOf(
                        "Kalista seni fırlatabilir",
                        "Hook miss'lesen bile engage var",
                        "Çok agresif lane"
                    )
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.5f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.MID,
                    description = "Ezreal all-in follow edemez",
                    tips = listOf(
                        "Hook tutsan bile burst yok",
                        "Poke odaklı oyna"
                    )
                )
            )
        ),

        "leona" to BotLaneSynergy(
            championId = "Leona",
            championName = "Leona",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "En güçlü kill lane",
                    tips = listOf(
                        "Level 2 first blood her zaman",
                        "Pasif + Draven damage = Instakill",
                        "Snowball durdurulamaz"
                    ),
                    combo = "Leona E → Q → Draven Full combo"
                ),
                SynergyPair(
                    partnerChampionId = "MissFortune",
                    partnerChampionName = "Miss Fortune",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Leona R + MF R = Wombo Combo",
                    tips = listOf(
                        "Level 6 engage çok güçlü",
                        "R ile herkesi yakala, MF R ile bitir",
                        "Takım kavgası potansiyeli yüksek"
                    ),
                    combo = "Leona R → E → Q → MF R"
                ),
                SynergyPair(
                    partnerChampionId = "Jhin",
                    partnerChampionName = "Jhin",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.2f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "CC + W root zinciri",
                    tips = listOf(
                        "Leona CC = Garantili Jhin W",
                        "4. shot timing önemli",
                        "Grenade slow ile engage kolaylaşır"
                    ),
                    combo = "Leona E → Jhin W → Leona Q → Jhin 4th shot"
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Vayne",
                    partnerChampionName = "Vayne",
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Vayne erken zayıf, Leona erken güçlü",
                    tips = listOf(
                        "Tempo uyumsuzluğu",
                        "Vayne'in scale olmasını bekle"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Ezreal all-in follow edemez",
                    tips = listOf(
                        "Leona dalsa Ezreal geride kalır",
                        "Zayıf synergy"
                    )
                )
            )
        ),

        "nautilus" to BotLaneSynergy(
            championId = "Nautilus",
            championName = "Nautilus",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Jinx",
                    partnerChampionName = "Jinx",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Hook + Passive + R = Ölüm",
                    tips = listOf(
                        "Q tutarsan Jinx E at",
                        "Passive root + Jinx trap",
                        "Level 6 garantili kill"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "CC zinciri + Burst damage",
                    tips = listOf(
                        "Hook = Garantili kill",
                        "Snowball çok hızlı",
                        "Lane'de çok dominant"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Jhin",
                    partnerChampionName = "Jhin",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Root üstüne root",
                    tips = listOf(
                        "Naut CC = Jhin W garantisi",
                        "R ile takım kavgası başlat",
                        "Pick potansiyeli yüksek"
                    )
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.1f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Ezreal follow edemez",
                    tips = listOf(
                        "All-in'de hasar eksik",
                        "Safe oyna"
                    )
                )
            )
        ),

        "lulu" to BotLaneSynergy(
            championId = "Lulu",
            championName = "Lulu",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Vayne",
                    partnerChampionName = "Vayne",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Protect the Vayne - Geç oyun imba",
                    tips = listOf(
                        "W hız + Vayne R = Durdurulamaz",
                        "Polymorph assassin'leri",
                        "R ile Vayne ölmez"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "KogMaw",
                    partnerChampionName = "Kog'Maw",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.5f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Klasik Protect Comp ADC",
                    tips = listOf(
                        "W attack speed + Kog'Maw W = DPS",
                        "R ile hayatta tut",
                        "Geç oyun canavarı"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Jinx",
                    partnerChampionName = "Jinx",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Hyper carry koruma",
                    tips = listOf(
                        "W hız + Get Excited = Uçan Jinx",
                        "Polymorph dive'cıları",
                        "Scale için oyna"
                    )
                ),
                SynergyPair(
                    partnerChampionId = "Twitch",
                    partnerChampionName = "Twitch",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.2f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Buff the rat",
                    tips = listOf(
                        "E ile Twitch R devastasyonu",
                        "Polymorph koruma",
                        "R ile save"
                    )
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.5f,
                    playStyle = PlayStyle.AGGRESSIVE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Draven agresif lane istiyor",
                    tips = listOf(
                        "Lulu'nun CC'si engage için yetersiz",
                        "Draven snowball istediğinde Lulu veremez"
                    )
                )
            )
        ),

        "lux" to BotLaneSynergy(
            championId = "Lux",
            championName = "Lux",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Caitlyn",
                    partnerChampionName = "Caitlyn",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Snare = Trap + Headshot",
                    tips = listOf(
                        "Q hit = Cait trap + Headshot",
                        "Double snare potential",
                        "Lane bully combo"
                    ),
                    combo = "Lux Q → Cait Trap → Headshot → Lux E"
                ),
                SynergyPair(
                    partnerChampionId = "MissFortune",
                    partnerChampionName = "Miss Fortune",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Double R wombo combo",
                    tips = listOf(
                        "Lux Q/R + MF R = Team wipe",
                        "Poke güçlü",
                        "Level 6 spike çok yüksek"
                    ),
                    combo = "Lux Q → R → MF R"
                ),
                SynergyPair(
                    partnerChampionId = "Jhin",
                    partnerChampionName = "Jhin",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Double snare lane",
                    tips = listOf(
                        "Lux Q = Jhin W",
                        "Poke ve catch potansiyeli",
                        "Range avantajı"
                    )
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Vayne",
                    partnerChampionName = "Vayne",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "İkisi de squishy, peel yok",
                    tips = listOf(
                        "All-in'e karşı savunmasız",
                        "Lux peel yapamaz"
                    )
                )
            )
        ),

        // ============ EK ADC'LER ============
        "missfortune" to BotLaneSynergy(
            championId = "MissFortune",
            championName = "Miss Fortune",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Leona R + MF R = Wombo Combo",
                    tips = listOf("R'leri aynı anda kullan", "Level 6 spike çok güçlü"),
                    combo = "Leona R → MF R"
                ),
                SynergyPair(
                    partnerChampionId = "Nautilus",
                    partnerChampionName = "Nautilus",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Naut R ile MF R garanti",
                    tips = listOf("Naut R = MF R zamanı", "CC zinciri ile burst")
                ),
                SynergyPair(
                    partnerChampionId = "Lux",
                    partnerChampionName = "Lux",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Double ult wombo",
                    tips = listOf("Poke güçlü", "Lux Q + MF R")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Erken baskı yok",
                    tips = listOf("Farm odaklı oyna")
                )
            )
        ),

        "jhin" to BotLaneSynergy(
            championId = "Jhin",
            championName = "Jhin",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.2f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "CC zinciri + 4th shot",
                    tips = listOf("Leona CC = W root garantisi", "4. shot ile execute"),
                    combo = "Leona E → Jhin W → 4th shot"
                ),
                SynergyPair(
                    partnerChampionId = "Nautilus",
                    partnerChampionName = "Nautilus",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Hook = W garantisi",
                    tips = listOf("Naut pasifi + Jhin W = Uzun root")
                ),
                SynergyPair(
                    partnerChampionId = "Lux",
                    partnerChampionName = "Lux",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Double snare combo",
                    tips = listOf("Lux Q + Jhin W = Kaçış yok")
                ),
                SynergyPair(
                    partnerChampionId = "Xerath",
                    partnerChampionName = "Xerath",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Double long range ult",
                    tips = listOf("Artillery lane", "Safe poke")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Braum",
                    partnerChampionName = "Braum",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.MID,
                    description = "Jhin reload sırasında Braum pasifi stackleyemez",
                    tips = listOf("Sinerji eksik")
                )
            )
        ),

        "kaisa" to BotLaneSynergy(
            championId = "Kaisa",
            championName = "Kai'Sa",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Nautilus",
                    partnerChampionName = "Nautilus",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Naut CC ile Kai'Sa pasif stackler",
                    tips = listOf("5 pasif stack = Bonus damage", "R ile follow-up"),
                    combo = "Naut Q → Kai'Sa W → R → Burst"
                ),
                SynergyPair(
                    partnerChampionId = "Thresh",
                    partnerChampionName = "Thresh",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Lantern + R ile agresif pozisyon",
                    tips = listOf("Thresh hook = Kai'Sa R fırsatı")
                ),
                SynergyPair(
                    partnerChampionId = "Alistar",
                    partnerChampionName = "Alistar",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.1f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Ali combo = Kai'Sa burst",
                    tips = listOf("W+Q combo ile pasif stackle")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Senna",
                    partnerChampionName = "Senna",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.8f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "İki geç oyun şampiyonu",
                    tips = listOf("Erken oyun çok zayıf")
                )
            )
        ),

        "ashe" to BotLaneSynergy(
            championId = "Ashe",
            championName = "Ashe",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Double R engage = Garantili kill",
                    tips = listOf("Ashe R + Leona R wombo", "CC zinciri çok güçlü"),
                    combo = "Ashe R → Leona E → R"
                ),
                SynergyPair(
                    partnerChampionId = "Zyra",
                    partnerChampionName = "Zyra",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Zone control ve slow",
                    tips = listOf("Ashe slow + Zyra plants = DPS")
                ),
                SynergyPair(
                    partnerChampionId = "Braum",
                    partnerChampionName = "Braum",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.MID,
                    description = "Ashe Q ile Braum pasifi hızlı stackler",
                    tips = listOf("Flurry ile hızlı stun")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Ashe escape yok, Yuumi koruma yok",
                    tips = listOf("Gank'lere dikkat")
                )
            )
        ),

        "lucian" to BotLaneSynergy(
            championId = "Lucian",
            championName = "Lucian",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Nami",
                    partnerChampionName = "Nami",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.2f,
                    playStyle = PlayStyle.AGGRESSIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Nami E + Lucian pasif = BURST",
                    tips = listOf("E ile her AA güçlenir", "Level 2 all-in çok güçlü"),
                    combo = "Nami E → Lucian AA-Q-AA"
                ),
                SynergyPair(
                    partnerChampionId = "Braum",
                    partnerChampionName = "Braum",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    playStyle = PlayStyle.AGGRESSIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Lucian pasif ile Braum hızlı stack",
                    tips = listOf("Double shot = 2 stack", "Agresif lane")
                ),
                SynergyPair(
                    partnerChampionId = "Thresh",
                    partnerChampionName = "Thresh",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Hook = Full combo",
                    tips = listOf("Thresh CC = Lucian burst")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Lucian erken güçlü, Yuumi değil",
                    tips = listOf("Tempo uyumsuzluğu")
                )
            )
        ),

        "samira" to BotLaneSynergy(
            championId = "Samira",
            championName = "Samira",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Nautilus",
                    partnerChampionName = "Nautilus",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Naut CC = Samira S-rank",
                    tips = listOf("CC üstüne pasif proc", "Hızlı S-rank için mükemmel"),
                    combo = "Naut Q → Samira pasif → Full combo → R"
                ),
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.1f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Leona engage = Samira S-rank",
                    tips = listOf("Level 2 kill potansiyeli çok yüksek")
                ),
                SynergyPair(
                    partnerChampionId = "Alistar",
                    partnerChampionName = "Alistar",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Ali W+Q = Samira engage",
                    tips = listOf("Knockup üstüne pasif proc")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Senna",
                    partnerChampionName = "Senna",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 46.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LATE,
                    description = "Samira all-in istiyor, Senna veremez",
                    tips = listOf("Oyun stili uyumsuz")
                )
            )
        ),

        "xayah" to BotLaneSynergy(
            championId = "Xayah",
            championName = "Xayah",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Rakan",
                    partnerChampionName = "Rakan",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 56.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "SEVGILI DUO - Özel sinerji",
                    tips = listOf("W hız bonusu birbirine", "R combo ile wombo", "Rakan W range artışı"),
                    combo = "Rakan R → W → Xayah E → Rakan E"
                ),
                SynergyPair(
                    partnerChampionId = "Nautilus",
                    partnerChampionName = "Nautilus",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "CC = Feather setup",
                    tips = listOf("Naut CC ile feather yerleştir")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Engage yok, feather setup zor",
                    tips = listOf("Pasif oynamak zorunda")
                )
            )
        ),

        "tristana" to BotLaneSynergy(
            championId = "Tristana",
            championName = "Tristana",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Double gap close = Ölüm",
                    tips = listOf("Trist W + Leona E = Kaçış yok", "Level 2 first blood"),
                    combo = "Leona E → Trist W → E bomb → R"
                ),
                SynergyPair(
                    partnerChampionId = "Alistar",
                    partnerChampionName = "Alistar",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Headbutt + Rocket Jump wombo",
                    tips = listOf("Tower dive potansiyeli yüksek")
                ),
                SynergyPair(
                    partnerChampionId = "Braum",
                    partnerChampionName = "Braum",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.AGGRESSIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Trist atış hızı ile hızlı Braum stun",
                    tips = listOf("Agresif ama güvenli")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Senna",
                    partnerChampionName = "Senna",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Trist agresif, Senna pasif",
                    tips = listOf("Lane hakimiyeti yok")
                )
            )
        ),

        "sivir" to BotLaneSynergy(
            championId = "Sivir",
            championName = "Sivir",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Spell shield + Yuumi heal = Lane sustain",
                    tips = listOf("Güvenli farm", "Geç oyuna scale")
                ),
                SynergyPair(
                    partnerChampionId = "Karma",
                    partnerChampionName = "Karma",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Double speedup ve poke",
                    tips = listOf("Sivir R + Karma E = Hız timi")
                ),
                SynergyPair(
                    partnerChampionId = "Lulu",
                    partnerChampionName = "Lulu",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Hız + Shield = Güvenli ADC",
                    tips = listOf("Teamfight potansiyeli yüksek")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Sivir all-in'de zayıf",
                    tips = listOf("Leona'nın agresifliğine cevap veremez")
                )
            )
        ),

        "kogmaw" to BotLaneSynergy(
            championId = "KogMaw",
            championName = "Kog'Maw",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Lulu",
                    partnerChampionName = "Lulu",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.5f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Klasik Protect the Kog",
                    tips = listOf("Lulu W attack speed IMBA", "R ile Kog ölmez", "Geç oyun canavarı")
                ),
                SynergyPair(
                    partnerChampionId = "Braum",
                    partnerChampionName = "Braum",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Kog W ile Braum hızlı stack",
                    tips = listOf("Shield ile koruma", "Pasif hızlı stacklenir")
                ),
                SynergyPair(
                    partnerChampionId = "Nami",
                    partnerChampionName = "Nami",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.SUSTAIN,
                    powerSpike = PowerSpike.LATE,
                    description = "E buff + Heal ile koruma",
                    tips = listOf("Lane sustain güçlü")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Kog erken çok zayıf",
                    tips = listOf("All-in'de ölürsün")
                )
            )
        ),

        "twitch" to BotLaneSynergy(
            championId = "Twitch",
            championName = "Twitch",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Lulu",
                    partnerChampionName = "Lulu",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.2f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Buff the Rat",
                    tips = listOf("Lulu E + Twitch R = Team wipe", "W hız ile kite")
                ),
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Görünmez Yuumi taşıyıcısı",
                    tips = listOf("Twitch Q + Yuumi = Surprise engage", "Roam potansiyeli")
                ),
                SynergyPair(
                    partnerChampionId = "Braum",
                    partnerChampionName = "Braum",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Twitch atış hızı ile hızlı stun",
                    tips = listOf("Koruma güçlü")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Twitch erken zayıf",
                    tips = listOf("Leona engage'ine follow zor")
                )
            )
        ),

        "aphelios" to BotLaneSynergy(
            championId = "Aphelios",
            championName = "Aphelios",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Thresh",
                    partnerChampionName = "Thresh",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Thresh CC = Aphelios combo",
                    tips = listOf("Lantern ile save", "Hook = Full DPS")
                ),
                SynergyPair(
                    partnerChampionId = "Lulu",
                    partnerChampionName = "Lulu",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Aphelios koruma ile çok güçlü",
                    tips = listOf("Geç oyun canavarı")
                ),
                SynergyPair(
                    partnerChampionId = "Nautilus",
                    partnerChampionName = "Nautilus",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Naut CC = Aphelios DPS",
                    tips = listOf("Severum ile lifesteal", "Crescendum ile burst")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.8f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Zor lane, erken zayıf",
                    tips = listOf("Kolayca baskı yenir")
                )
            )
        ),

        "varus" to BotLaneSynergy(
            championId = "Varus",
            championName = "Varus",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Double R engage",
                    tips = listOf("Varus R + Leona R = Team lockdown")
                ),
                SynergyPair(
                    partnerChampionId = "Xerath",
                    partnerChampionName = "Xerath",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Artillery lane",
                    tips = listOf("Double poke dominant", "Varus R setup")
                ),
                SynergyPair(
                    partnerChampionId = "Zyra",
                    partnerChampionName = "Zyra",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.5f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Zone control ve poke",
                    tips = listOf("Zyra R + Varus R wombo")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Varus immobile, koruma yok",
                    tips = listOf("Gank'lere açıksınız")
                )
            )
        ),

        "zeri" to BotLaneSynergy(
            championId = "Zeri",
            championName = "Zeri",
            role = BotLaneRole.ADC,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Lulu",
                    partnerChampionName = "Lulu",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Zeri R + Lulu buffs = Durdurulamaz",
                    tips = listOf("W hız + Zeri pasif = Uçan ADC", "Geç oyunda imba")
                ),
                SynergyPair(
                    partnerChampionId = "Yuumi",
                    partnerChampionName = "Yuumi",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Zeri hız + Yuumi = Yakalanmaz",
                    tips = listOf("Kite çok güçlü")
                ),
                SynergyPair(
                    partnerChampionId = "Karma",
                    partnerChampionName = "Karma",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Double speed buff",
                    tips = listOf("Çok hızlı lane")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Leona",
                    partnerChampionName = "Leona",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Zeri erken oyunda zayıf",
                    tips = listOf("Leona engage'ine hasar yok")
                )
            )
        ),

        // ============ EK SUPPORT'LAR ============
        "morgana" to BotLaneSynergy(
            championId = "Morgana",
            championName = "Morgana",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Caitlyn",
                    partnerChampionName = "Caitlyn",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.1f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "3 saniye Q = 3 Headshot",
                    tips = listOf("Morg Q = Cait trap + Headshot x3", "Lane bully"),
                    combo = "Morgana Q → Cait Trap → Headshot → Headshot"
                ),
                SynergyPair(
                    partnerChampionId = "Jhin",
                    partnerChampionName = "Jhin",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Double snare",
                    tips = listOf("Morg Q = Jhin W garantisi")
                ),
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Q = Axes = Kill",
                    tips = listOf("Black Shield Draven'ı korur")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.5f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.MID,
                    description = "Ezreal burst yok, Morg follow zor",
                    tips = listOf("Poke odaklı oyna")
                )
            )
        ),

        "nami" to BotLaneSynergy(
            championId = "Nami",
            championName = "Nami",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Lucian",
                    partnerChampionName = "Lucian",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.2f,
                    playStyle = PlayStyle.AGGRESSIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "E + Lucian pasif = IMBA",
                    tips = listOf("Her AA'ya E buff", "Level 2 kill"),
                    combo = "Nami E → Lucian AA-Q-AA"
                ),
                SynergyPair(
                    partnerChampionId = "Vayne",
                    partnerChampionName = "Vayne",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.5f,
                    playStyle = PlayStyle.SUSTAIN,
                    powerSpike = PowerSpike.MID,
                    description = "E buff + Heal = Trade kralı",
                    tips = listOf("Sustain güçlü", "E ile chase")
                ),
                SynergyPair(
                    partnerChampionId = "Jhin",
                    partnerChampionName = "Jhin",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Bubble + W combo",
                    tips = listOf("Nami Q = Jhin W", "Poke güçlü")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Sivir",
                    partnerChampionName = "Sivir",
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Sivir short range, E çok faydalı değil",
                    tips = listOf("Wave clear odaklı oyna")
                )
            )
        ),

        "yuumi" to BotLaneSynergy(
            championId = "Yuumi",
            championName = "Yuumi",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "En güvenli lane",
                    tips = listOf("Ezreal E ile ikisini de kurtarır", "Scale oyna")
                ),
                SynergyPair(
                    partnerChampionId = "Zeri",
                    partnerChampionName = "Zeri",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Zeri hız + Yuumi = Yakalanmaz",
                    tips = listOf("Geç oyun imba", "Kite tanrısı")
                ),
                SynergyPair(
                    partnerChampionId = "Sivir",
                    partnerChampionName = "Sivir",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Spell Shield + Heal = Sustain",
                    tips = listOf("Güvenli farm", "Sivir R + Yuumi R")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 46.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Draven erken baskı istiyor",
                    tips = listOf("Snowball potansiyeli yok", "Draven pasifi boşa gidiyor")
                ),
                SynergyPair(
                    partnerChampionId = "Lucian",
                    partnerChampionName = "Lucian",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Lucian erken güçlü, Yuumi değil",
                    tips = listOf("Tempo kaybı")
                )
            )
        ),

        "blitzcrank" to BotLaneSynergy(
            championId = "Blitzcrank",
            championName = "Blitzcrank",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Hook = Death",
                    tips = listOf("Q tutarsan Draven öldürür", "Lane pressure çok yüksek"),
                    combo = "Blitz Q → E → Draven burst"
                ),
                SynergyPair(
                    partnerChampionId = "Lucian",
                    partnerChampionName = "Lucian",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Hook = Full combo",
                    tips = listOf("Lucian burst çok hızlı")
                ),
                SynergyPair(
                    partnerChampionId = "Samira",
                    partnerChampionName = "Samira",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Knockup pasif proc",
                    tips = listOf("E knockup = Samira pasif", "S-rank için kolay stack")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.MID,
                    description = "Ezreal follow edemez",
                    tips = listOf("Hook tutsan bile burst yok")
                )
            )
        ),

        "braum" to BotLaneSynergy(
            championId = "Braum",
            championName = "Braum",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Lucian",
                    partnerChampionName = "Lucian",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    playStyle = PlayStyle.AGGRESSIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Lucian pasif = 2 Braum stack",
                    tips = listOf("En hızlı stun proc", "Agresif lane"),
                    combo = "Braum Q → Lucian AA-Q-AA → Stun"
                ),
                SynergyPair(
                    partnerChampionId = "Ashe",
                    partnerChampionName = "Ashe",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.MID,
                    description = "Ashe Q ile hızlı stack",
                    tips = listOf("Flurry = Hızlı stun")
                ),
                SynergyPair(
                    partnerChampionId = "KogMaw",
                    partnerChampionName = "Kog'Maw",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Kog W = Hızlı stack",
                    tips = listOf("Shield ile koruma", "Geç oyun potansiyeli")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Jhin",
                    partnerChampionName = "Jhin",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.MID,
                    description = "Jhin reload = Stack kaybı",
                    tips = listOf("Sinerji eksik")
                )
            )
        ),

        "pyke" to BotLaneSynergy(
            championId = "Pyke",
            championName = "Pyke",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Double gold = Snowball",
                    tips = listOf("Pyke R + Draven pasif = Zenginlik", "Kill lane"),
                    combo = "Pyke Q → E → Draven burst → Pyke R"
                ),
                SynergyPair(
                    partnerChampionId = "Lucian",
                    partnerChampionName = "Lucian",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Hook = Combo",
                    tips = listOf("Agresif lane", "Double gold")
                ),
                SynergyPair(
                    partnerChampionId = "MissFortune",
                    partnerChampionName = "Miss Fortune",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Pyke E stun + MF R",
                    tips = listOf("Wombo combo potansiyeli")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.MID,
                    description = "Ezreal all-in'de zayıf",
                    tips = listOf("Pyke dalsa Ezreal geride kalır")
                )
            )
        ),

        "rakan" to BotLaneSynergy(
            championId = "Rakan",
            championName = "Rakan",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Xayah",
                    partnerChampionName = "Xayah",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 56.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "SEVGILI DUO - Özel sinerji",
                    tips = listOf("W range artışı", "R combo", "E ile save"),
                    combo = "Rakan R → W → Xayah E"
                ),
                SynergyPair(
                    partnerChampionId = "Samira",
                    partnerChampionName = "Samira",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "W knockup = Samira pasif",
                    tips = listOf("S-rank için kolay setup")
                ),
                SynergyPair(
                    partnerChampionId = "Kaisa",
                    partnerChampionName = "Kai'Sa",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Rakan engage = Kai'Sa R",
                    tips = listOf("Double dive potansiyeli")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.MID,
                    description = "Rakan all-in, Ezreal poke",
                    tips = listOf("Tempo uyumsuzluğu")
                )
            )
        ),

        "karma" to BotLaneSynergy(
            championId = "Karma",
            championName = "Karma",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Double poke lane",
                    tips = listOf("Güvenli ve etkili", "R+Q poke güçlü")
                ),
                SynergyPair(
                    partnerChampionId = "Sivir",
                    partnerChampionName = "Sivir",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Double speed = Engage/Disengage",
                    tips = listOf("Sivir R + Karma E = Hız")
                ),
                SynergyPair(
                    partnerChampionId = "Zeri",
                    partnerChampionName = "Zeri",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Hız buffları OP",
                    tips = listOf("Çok mobil lane")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.5f,
                    playStyle = PlayStyle.AGGRESSIVE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Draven all-in istiyor",
                    tips = listOf("Karma CC yok")
                )
            )
        ),

        "zyra" to BotLaneSynergy(
            championId = "Zyra",
            championName = "Zyra",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Caitlyn",
                    partnerChampionName = "Caitlyn",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Zone control ve poke",
                    tips = listOf("Zyra E = Cait trap", "Bush kontrolü")
                ),
                SynergyPair(
                    partnerChampionId = "Ashe",
                    partnerChampionName = "Ashe",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Slow + Plants = DPS",
                    tips = listOf("Double R wombo")
                ),
                SynergyPair(
                    partnerChampionId = "Varus",
                    partnerChampionName = "Varus",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.5f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Double R CC zinciri",
                    tips = listOf("Wombo combo")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Vayne",
                    partnerChampionName = "Vayne",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "İkisi de squishy",
                    tips = listOf("All-in'e karşı zayıf")
                )
            )
        ),

        "senna" to BotLaneSynergy(
            championId = "Senna",
            championName = "Senna",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Tahm Kench",
                    partnerChampionName = "Tahm Kench",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Fasting Senna + Tahm",
                    tips = listOf("Tahm CS alır, Senna stack toplar", "Geç oyun canavarı")
                ),
                SynergyPair(
                    partnerChampionId = "Jhin",
                    partnerChampionName = "Jhin",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.MID,
                    description = "Double snare potansiyeli",
                    tips = listOf("Senna W + Jhin W")
                ),
                SynergyPair(
                    partnerChampionId = "Ashe",
                    partnerChampionName = "Ashe",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.5f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.MID,
                    description = "Double long range R",
                    tips = listOf("Global presence")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Draven erken baskı istiyor",
                    tips = listOf("Senna veremez")
                )
            )
        ),

        "alistar" to BotLaneSynergy(
            championId = "Alistar",
            championName = "Alistar",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Tristana",
                    partnerChampionName = "Tristana",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Double gap close",
                    tips = listOf("Tower dive çok güçlü", "Ali R ile tanking"),
                    combo = "Ali W+Q → Trist W → E bomb"
                ),
                SynergyPair(
                    partnerChampionId = "Samira",
                    partnerChampionName = "Samira",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.5f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Knockup = Pasif proc",
                    tips = listOf("S-rank için kolay setup")
                ),
                SynergyPair(
                    partnerChampionId = "Kaisa",
                    partnerChampionName = "Kai'Sa",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.1f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Ali combo = Kai'Sa pasif stack",
                    tips = listOf("W+Q = Hızlı stack")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Ezreal",
                    partnerChampionName = "Ezreal",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.ALL_IN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Ezreal follow edemez",
                    tips = listOf("Ali dalsa Ez geride kalır")
                )
            )
        ),

        "sona" to BotLaneSynergy(
            championId = "Sona",
            championName = "Sona",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "MissFortune",
                    partnerChampionName = "Miss Fortune",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 53.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Double R wombo",
                    tips = listOf("Sona R + MF R = Team wipe"),
                    combo = "Sona R → MF R"
                ),
                SynergyPair(
                    partnerChampionId = "Jhin",
                    partnerChampionName = "Jhin",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Poke ve CC",
                    tips = listOf("Sona R = Jhin W")
                ),
                SynergyPair(
                    partnerChampionId = "Sivir",
                    partnerChampionName = "Sivir",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Double buff teamfight",
                    tips = listOf("Sivir R + Sona E = Hız")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.2f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Draven erken baskı istiyor",
                    tips = listOf("İkisi de squishy", "All-in yenilir")
                )
            )
        ),

        "seraphine" to BotLaneSynergy(
            championId = "Seraphine",
            championName = "Seraphine",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "MissFortune",
                    partnerChampionName = "Miss Fortune",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    playStyle = PlayStyle.POKE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Double R wombo combo",
                    tips = listOf("Sera R + MF R = Team wipe"),
                    combo = "Seraphine R → MF R"
                ),
                SynergyPair(
                    partnerChampionId = "Jhin",
                    partnerChampionName = "Jhin",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.5f,
                    playStyle = PlayStyle.PICK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Charm + Root combo",
                    tips = listOf("Sera E = Jhin W")
                ),
                SynergyPair(
                    partnerChampionId = "Jinx",
                    partnerChampionName = "Jinx",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 51.8f,
                    playStyle = PlayStyle.SCALING,
                    powerSpike = PowerSpike.LATE,
                    description = "Shield ve heal koruma",
                    tips = listOf("Geç oyun potansiyeli yüksek")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    playStyle = PlayStyle.AGGRESSIVE,
                    powerSpike = PowerSpike.EARLY,
                    description = "Draven agresif lane istiyor",
                    tips = listOf("Seraphine bunu veremez")
                )
            )
        ),

        "milio" to BotLaneSynergy(
            championId = "Milio",
            championName = "Milio",
            role = BotLaneRole.SUPPORT,
            synergies = listOf(
                SynergyPair(
                    partnerChampionId = "Jinx",
                    partnerChampionName = "Jinx",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Attack range + buff = OP",
                    tips = listOf("Jinx range zaten uzun, daha da uzar", "R ile cleanse"),
                    combo = "Milio W → Jinx rockets"
                ),
                SynergyPair(
                    partnerChampionId = "KogMaw",
                    partnerChampionName = "Kog'Maw",
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.2f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Ultimate protect comp",
                    tips = listOf("Range buff + Kog W = IMBA", "Geç oyun canavarı")
                ),
                SynergyPair(
                    partnerChampionId = "Aphelios",
                    partnerChampionName = "Aphelios",
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Koruma ve buff",
                    tips = listOf("Attack range bonus güçlü")
                )
            ),
            weakPairings = listOf(
                SynergyPair(
                    partnerChampionId = "Draven",
                    partnerChampionName = "Draven",
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.5f,
                    playStyle = PlayStyle.PROTECT,
                    powerSpike = PowerSpike.LATE,
                    description = "Draven erken agresif lane istiyor",
                    tips = listOf("Milio pasif")
                )
            )
        )
    )

    // ============ DETAILED LANE MATCHUPS ============
    fun getLaneMatchupInfo(championId: String, role: ChampionRole): LaneMatchupInfo? {
        return laneMatchups["${championId.lowercase()}_${role.name.lowercase()}"]
    }

    private val laneMatchups = mapOf(
        "yasuo_mid" to LaneMatchupInfo(
            championId = "Yasuo",
            lane = ChampionRole.MID,
            matchups = listOf(
                DetailedMatchup(
                    enemyChampionId = "Zed",
                    enemyChampionName = "Zed",
                    difficulty = MatchupDifficulty.SKILL_MATCHUP,
                    winRate = 49.8f,
                    goldDiffAt15 = -50,
                    laneTips = listOf(
                        LaneTip(GamePhase.LEVEL_1, "Q ile farm, E ile poke'tan kaç", TipImportance.HIGH),
                        LaneTip(GamePhase.LEVEL_2_3, "W'yi Zed Q için sakla", TipImportance.CRITICAL),
                        LaneTip(GamePhase.LEVEL_6, "Zed R attığında arkana W at", TipImportance.CRITICAL),
                        LaneTip(GamePhase.TEAMFIGHT, "Zed'i takımdan ayır, ult'ını boşa harcatır", TipImportance.HIGH)
                    ),
                    keyAbilitiesToDodge = listOf("Zed Q", "Zed R"),
                    tradingPattern = "Zed W attığında all-in yap, W cooldown'dayken güçlüsün",
                    itemsToBuy = listOf("3047", "3026"), // Tabis, GA
                    summonerSpellTips = "Exhaust alabilirsin R hasarını azaltmak için",
                    earlyGame = "Farm odaklı oyna, Zed poke'una dikkat",
                    midGame = "Side lane'de 1v1 skill matchup",
                    lateGame = "Teamfight'ta daha güçlüsün",
                    teamfightTips = "Zed'in ADC'ye dalmasını engelle"
                ),
                DetailedMatchup(
                    enemyChampionId = "Annie",
                    enemyChampionName = "Annie",
                    difficulty = MatchupDifficulty.HARD,
                    winRate = 45.8f,
                    goldDiffAt15 = -200,
                    laneTips = listOf(
                        LaneTip(GamePhase.LEVEL_1, "Stun stack sayısını takip et", TipImportance.CRITICAL),
                        LaneTip(GamePhase.LEVEL_2_3, "Stun varken yaklaşma", TipImportance.CRITICAL),
                        LaneTip(GamePhase.LEVEL_6, "Flash + R combo çok tehlikeli", TipImportance.CRITICAL),
                        LaneTip(GamePhase.EARLY_LANING, "W ile Q'ları bloklayamazsın (point click)", TipImportance.HIGH)
                    ),
                    keyAbilitiesToDodge = listOf("Annie R"),
                    tradingPattern = "Stun kullandıktan sonra kısa trade yap",
                    itemsToBuy = listOf("3111", "3156"), // Mercury's, Maw
                    summonerSpellTips = "Cleanse alabilirsin stun için",
                    earlyGame = "Safe farm, kill almaya çalışma",
                    midGame = "Roam yap, Annie'den kaç",
                    lateGame = "Teamfight'ta dikkatli ol, R + Flash bekle",
                    teamfightTips = "Annie R'sini bekle sonra dal"
                ),
                DetailedMatchup(
                    enemyChampionId = "Lux",
                    enemyChampionName = "Lux",
                    difficulty = MatchupDifficulty.EASY,
                    winRate = 54.2f,
                    goldDiffAt15 = 300,
                    laneTips = listOf(
                        LaneTip(GamePhase.LEVEL_1, "E ile minyona dash yap, yaklaş", TipImportance.MEDIUM),
                        LaneTip(GamePhase.LEVEL_2_3, "W ile Q ve E'yi blokla", TipImportance.HIGH),
                        LaneTip(GamePhase.LEVEL_6, "W ile R'ı bloklayabilirsin", TipImportance.HIGH),
                        LaneTip(GamePhase.EARLY_LANING, "Minyon wave'i kullanarak gap close", TipImportance.HIGH)
                    ),
                    keyAbilitiesToDodge = listOf("Lux Q", "Lux E", "Lux R"),
                    tradingPattern = "E ile gir, Q at, combo yap, E ile çık",
                    itemsToBuy = listOf("3155"), // Hexdrinker
                    summonerSpellTips = null,
                    earlyGame = "Agresif oyna, zone et",
                    midGame = "Solo kill potansiyeli yüksek",
                    lateGame = "Kolay hedef, burst yap",
                    teamfightTips = "Lux'u önce öldür, backline'a ulaş"
                )
            )
        ),

        "darius_top" to LaneMatchupInfo(
            championId = "Darius",
            lane = ChampionRole.TOP,
            matchups = listOf(
                DetailedMatchup(
                    enemyChampionId = "Garen",
                    enemyChampionName = "Garen",
                    difficulty = MatchupDifficulty.EASY,
                    winRate = 53.2f,
                    goldDiffAt15 = 250,
                    laneTips = listOf(
                        LaneTip(GamePhase.LEVEL_1, "AA trade yap, Q dış kenarıyla vur", TipImportance.HIGH),
                        LaneTip(GamePhase.LEVEL_2_3, "W ile slow at, kaçamasın", TipImportance.MEDIUM),
                        LaneTip(GamePhase.LEVEL_6, "5 stack ile R = True damage execute", TipImportance.CRITICAL),
                        LaneTip(GamePhase.EARLY_LANING, "Garen'ın pasifini tetikleme, sürekli trade", TipImportance.HIGH)
                    ),
                    keyAbilitiesToDodge = listOf("Garen Q"),
                    tradingPattern = "E ile çek, W at, AA+Q, 5 stack'e ulaş",
                    itemsToBuy = listOf("3071"), // Black Cleaver
                    summonerSpellTips = "Ghost ile kite'a karşı koy",
                    earlyGame = "Lane'de dominant ol",
                    midGame = "1v1'de her zaman kazanırsın",
                    lateGame = "Teamfight'ta Garen'dan daha iyi",
                    teamfightTips = "5 stack al, R reset zinciri yap"
                ),
                DetailedMatchup(
                    enemyChampionId = "Vayne",
                    enemyChampionName = "Vayne",
                    difficulty = MatchupDifficulty.VERY_HARD,
                    winRate = 42.8f,
                    goldDiffAt15 = -400,
                    laneTips = listOf(
                        LaneTip(GamePhase.LEVEL_1, "Bush kontrolü önemli", TipImportance.HIGH),
                        LaneTip(GamePhase.LEVEL_2_3, "Ghost olmadan yaklaşamazsın", TipImportance.CRITICAL),
                        LaneTip(GamePhase.LEVEL_6, "Vayne R ile görünmez, dikkatli ol", TipImportance.CRITICAL),
                        LaneTip(GamePhase.EARLY_LANING, "CS için canını feda et", TipImportance.HIGH)
                    ),
                    keyAbilitiesToDodge = listOf("Vayne E"),
                    tradingPattern = "Ghost ile all-in dene, başka şans yok",
                    itemsToBuy = listOf("3047", "3742", "6333"), // Tabis, Deadman's, Death's Dance
                    summonerSpellTips = "Ghost şart, Flash yetmez",
                    earlyGame = "Farm için canını ver, ölme",
                    midGame = "Teamfight'a odaklan, 1v1 yapma",
                    lateGame = "Vayne scale oldu, takımla oyna",
                    teamfightTips = "Vayne'e odaklanma, frontline ol"
                ),
                DetailedMatchup(
                    enemyChampionId = "Nasus",
                    enemyChampionName = "Nasus",
                    difficulty = MatchupDifficulty.VERY_EASY,
                    winRate = 58.2f,
                    goldDiffAt15 = 500,
                    laneTips = listOf(
                        LaneTip(GamePhase.LEVEL_1, "Q ile poke, AA ile zone et", TipImportance.MEDIUM),
                        LaneTip(GamePhase.LEVEL_2_3, "All-in her zaman", TipImportance.HIGH),
                        LaneTip(GamePhase.LEVEL_6, "Nasus R'ı bile seni durduramaz", TipImportance.HIGH),
                        LaneTip(GamePhase.EARLY_LANING, "Stack almasını engelle", TipImportance.CRITICAL)
                    ),
                    keyAbilitiesToDodge = listOf(),
                    tradingPattern = "Sürekli trade, zone et, stack aldırma",
                    itemsToBuy = listOf("6632", "3071"), // Trinity, Cleaver
                    summonerSpellTips = "Ignite al, kill pressure artır",
                    earlyGame = "Freeze yap, tower'dan uzak tut",
                    midGame = "Split push ile baskı kur",
                    lateGame = "Nasus stack aldıysa dikkat, ama hala kazanmalısın",
                    teamfightTips = "Nasus'u takımdan ayır"
                )
            )
        )
    )

    // ============ MID-JUNGLE SYNERGY ============
    fun getMidJungleSynergy(championId: String): LaneSynergy? {
        return midJungleSynergies[championId.lowercase()]
    }

    fun getAllMidJungleSynergies(): Map<String, LaneSynergy> = midJungleSynergies

    private val midJungleSynergies = mapOf(
        // ===== MID LANERS =====
        "yasuo" to LaneSynergy(
            championId = "Yasuo",
            championName = "Yasuo",
            role = LaneRole.MID,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "LeeSin",
                    partnerChampionName = "Lee Sin",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Lee Sin R ile düşmanı havaya kaldırır, Yasuo R ile takip eder",
                    tips = listOf(
                        "Lee Sin R → Yasuo R combo çok güçlü",
                        "Level 6 sonrası her gank kill potansiyeli",
                        "Lee Sin Q'su ile engage, Yasuo E ile takip"
                    ),
                    combo = "Lee Sin R → Yasuo R → Full Combo"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Gragas",
                    partnerChampionName = "Gragas",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.2f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Gragas R ile düşmanı havaya atar, Yasuo R garantili",
                    tips = listOf(
                        "Gragas E ile engage, R ile knock-up",
                        "Yasuo R için mükemmel setup",
                        "Teamfight'ta wombo combo potansiyeli"
                    ),
                    combo = "Gragas E → R → Yasuo R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "JarvanIV",
                    partnerChampionName = "Jarvan IV",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.5f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "J4 E-Q combo knock-up sağlar, Yasuo R kullanabilir",
                    tips = listOf(
                        "Level 2'de bile gank potansiyeli var",
                        "J4 E-Q → Yasuo R",
                        "J4 R ile düşmanı hapset, Yasuo temizler"
                    ),
                    combo = "J4 E-Q → Yasuo R → J4 R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Vi",
                    partnerChampionName = "Vi",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.1f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Vi R hedefi havaya kaldırır, Yasuo takip eder",
                    tips = listOf(
                        "Vi R → Yasuo R garantili",
                        "Vi Q ile de knock-up sağlar",
                        "Target seçimi önemli, carry'ye odaklan"
                    ),
                    combo = "Vi R → Yasuo R → Burst"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Nidalee",
                    partnerChampionName = "Nidalee",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.2f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.EARLY,
                    description = "Nidalee'nin CC'si yok, Yasuo R için setup yapamaz",
                    tips = listOf(
                        "Synergy düşük, kendi başına oyna",
                        "Nidalee early invade yapar, mid'e az gelir"
                    )
                )
            )
        ),

        "ahri" to LaneSynergy(
            championId = "Ahri",
            championName = "Ahri",
            role = LaneRole.MID,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Elise",
                    partnerChampionName = "Elise",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Elise E + Ahri E = uzun CC zinciri",
                    tips = listOf(
                        "Elise cocoon + Ahri charm garantili kill",
                        "Level 3'te çok güçlü gank",
                        "Tower dive potansiyeli yüksek"
                    ),
                    combo = "Elise E → Ahri E → Full Combo"
                ),
                LaneSynergyPair(
                    partnerChampionId = "LeeSin",
                    partnerChampionName = "Lee Sin",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.2f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Lee Sin'in mobility'si Ahri'nin pick potansiyelini artırır",
                    tips = listOf(
                        "Lee Sin Q + Ahri E = catch potansiyeli",
                        "Her ikisi de mobile, roam birlikte yapın",
                        "Level 6'da insec + charm combo"
                    ),
                    combo = "Lee Sin Q → Ahri E → Burst"
                ),
                LaneSynergyPair(
                    partnerChampionId = "RekSai",
                    partnerChampionName = "Rek'Sai",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Rek'Sai knock-up + Ahri burst",
                    tips = listOf(
                        "Tunnel gank çok etkili",
                        "Rek'Sai W → Ahri E zinciri",
                        "Erken oyun baskısı çok yüksek"
                    ),
                    combo = "Rek'Sai W → Ahri E → Q-W"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Shyvana",
                    partnerChampionName = "Shyvana",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.1f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Shyvana level 6 öncesi zayıf, Ahri erken gank ister",
                    tips = listOf(
                        "Shyvana farm odaklı, gank az",
                        "Level 6'ya kadar yalnızsın"
                    )
                )
            )
        ),

        "syndra" to LaneSynergy(
            championId = "Syndra",
            championName = "Syndra",
            role = LaneRole.MID,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "JarvanIV",
                    partnerChampionName = "Jarvan IV",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.1f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "J4 E-Q + Syndra E-Q stun = garanti kill",
                    tips = listOf(
                        "J4 knock-up sonrası Syndra combo garantili",
                        "J4 R içinde Syndra R ile one-shot",
                        "Level 2 cheese gank çok güçlü"
                    ),
                    combo = "J4 E-Q → Syndra E-Q → R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Zac",
                    partnerChampionName = "Zac",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    gankStyle = GankStyle.FLANK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Zac E ile uzaktan engage, Syndra burst ile temizler",
                    tips = listOf(
                        "Zac'ın uzun range engage'i ile sürpriz gank",
                        "Zac R + Syndra burst = team wipe",
                        "Lane'i push et, Zac'a gank fırsatı ver"
                    ),
                    combo = "Zac E → R → Syndra Full Combo"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Amumu",
                    partnerChampionName = "Amumu",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.5f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Amumu Q + R = Syndra için mükemmel setup",
                    tips = listOf(
                        "Amumu R sonrası Syndra her şeyi one-shot eder",
                        "2v2 çok güçlü, skirmish'lerde dominant"
                    ),
                    combo = "Amumu Q → R → Syndra R"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Nidalee",
                    partnerChampionName = "Nidalee",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.EARLY,
                    description = "İkisi de immobile ve CC eksik",
                    tips = listOf(
                        "Setup yok, gank zor",
                        "Farm ve scale oyna"
                    )
                )
            )
        ),

        "zed" to LaneSynergy(
            championId = "Zed",
            championName = "Zed",
            role = LaneRole.MID,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "LeeSin",
                    partnerChampionName = "Lee Sin",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "İkisi de yüksek burst, dive potansiyeli çok yüksek",
                    tips = listOf(
                        "Lee Sin + Zed dive çok güçlü",
                        "İkisi de mobile, roam birlikte yapın",
                        "Zed R + Lee Sin R = garantili kill"
                    ),
                    combo = "Lee Sin Q → Zed R → Lee Sin R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Elise",
                    partnerChampionName = "Elise",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.0f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Elise rappel + Zed shadow = tower dive master",
                    tips = listOf(
                        "Tower dive ikilisi",
                        "Elise E ile tower aggro düşür, Zed temizler",
                        "Erken oyunda çok baskın"
                    ),
                    combo = "Elise E → Zed W-E-Q → Elise Rappel"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Khazix",
                    partnerChampionName = "Kha'Zix",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "İkisi de assassin, pick potansiyeli aşırı yüksek",
                    tips = listOf(
                        "Izole hedefleri anında öldürün",
                        "Vision kontrolü kritik",
                        "Roam ve invade birlikte"
                    ),
                    combo = "Kha'Zix E → Zed R → Burst"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Amumu",
                    partnerChampionName = "Amumu",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.B_TIER,
                    winRate = 49.5f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Zed burst oynarken Amumu teamfight istiyor",
                    tips = listOf(
                        "Farklı win condition'lar",
                        "Amumu'ya göre adapte ol"
                    )
                )
            )
        ),

        "orianna" to LaneSynergy(
            championId = "Orianna",
            championName = "Orianna",
            role = LaneRole.MID,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Hecarim",
                    partnerChampionName = "Hecarim",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.5f,
                    gankStyle = GankStyle.FLANK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Ball delivery service - Hecarim taşır, Orianna R atar",
                    tips = listOf(
                        "Hecarim'e ball ver, içeri girer R'ı patlatır",
                        "Teamfight wombo combo",
                        "Gank'larda Hecarim E + Ori R"
                    ),
                    combo = "Ball on Hecarim → Hecarim E → Ori R-W"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Nocturne",
                    partnerChampionName = "Nocturne",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.1f,
                    gankStyle = GankStyle.FLANK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Nocturne R + Ori ball = backline delete",
                    tips = listOf(
                        "Nocturne'a ball, R ile uçar, Ori R patlatır",
                        "Karanlıkta düşman göremez, combo gelir"
                    ),
                    combo = "Ball on Nocturne → Noc R → Ori R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "JarvanIV",
                    partnerChampionName = "Jarvan IV",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.8f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "J4 R içinde Ori R = team wipe",
                    tips = listOf(
                        "J4 R ile düşmanları hapset, Ori R at",
                        "Klasik wombo combo",
                        "Lane'de de J4 E-Q + Ori burst"
                    ),
                    combo = "J4 R → Ori R-W-Q"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Nidalee",
                    partnerChampionName = "Nidalee",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.8f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.EARLY,
                    description = "Nidalee ball taşıyamaz, synergy düşük",
                    tips = listOf(
                        "Ori control mage, Nidalee poke - uyumsuz",
                        "Kendi oyununuzu oynayın"
                    )
                )
            )
        ),

        "katarina" to LaneSynergy(
            championId = "Katarina",
            championName = "Katarina",
            role = LaneRole.MID,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Diana",
                    partnerChampionName = "Diana",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Diana R toplar, Kat R ile AoE burst",
                    tips = listOf(
                        "Diana R + Kat R = team wipe",
                        "Dive ikilisi, tower altı bile kill"
                    ),
                    combo = "Diana E-R → Kat E-R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "JarvanIV",
                    partnerChampionName = "Jarvan IV",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.2f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "J4 R içinde Kat R = AoE yıkım",
                    tips = listOf(
                        "J4 ult'ı düşmanı hapseder, Kat temizler",
                        "Escape yok, full damage"
                    ),
                    combo = "J4 E-Q-R → Kat E-R"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Ivern",
                    partnerChampionName = "Ivern",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.0f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Ivern supportive, Kat aggressive - uyumsuz",
                    tips = listOf(
                        "Kat burst istiyor, Ivern utility veriyor",
                        "Farklı oyun tarzları"
                    )
                )
            )
        ),

        // ===== JUNGLERS =====
        "leesin" to LaneSynergy(
            championId = "LeeSin",
            championName = "Lee Sin",
            role = LaneRole.JUNGLE,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Yasuo",
                    partnerChampionName = "Yasuo",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Lee R ile kick, Yasuo R ile takip",
                    tips = listOf(
                        "Insec combo → Yasuo R = insta kill",
                        "Q-Q sonrası R, Yasuo R atar"
                    ),
                    combo = "Lee Q-Q → R → Yasuo R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Syndra",
                    partnerChampionName = "Syndra",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.5f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Lee engage, Syndra burst ile temizler",
                    tips = listOf(
                        "Lee Q + Syndra E stun zinciri",
                        "Lee R ile düşmanı Syndra'ya at"
                    ),
                    combo = "Lee Q → Syndra E-Q-W → Lee R → Syndra R"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Kassadin",
                    partnerChampionName = "Kassadin",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Kassadin pre-6 çok zayıf, Lee early istiyor",
                    tips = listOf(
                        "Kassadin scale şampiyon, Lee early şampiyon",
                        "Farklı tempo"
                    )
                )
            )
        ),

        "elise" to LaneSynergy(
            championId = "Elise",
            championName = "Elise",
            role = LaneRole.JUNGLE,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Ahri",
                    partnerChampionName = "Ahri",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Elise cocoon + Ahri charm = uzun CC",
                    tips = listOf(
                        "Level 2-3 gank çok güçlü",
                        "Tower dive master combo"
                    ),
                    combo = "Elise E → Ahri E → Full Combo"
                ),
                LaneSynergyPair(
                    partnerChampionId = "TwistedFate",
                    partnerChampionName = "Twisted Fate",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "TF gold card + Elise cocoon = perma CC",
                    tips = listOf(
                        "TF R ile gelen Elise dive çok güçlü",
                        "Global pressure max"
                    ),
                    combo = "TF R → Gold Card → Elise E → Burst"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Kassadin",
                    partnerChampionName = "Kassadin",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 46.8f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Her ikisi de pre-6 gank istemiyor",
                    tips = listOf(
                        "Kassadin weak early, Elise strong early - uyumsuz"
                    )
                )
            )
        ),

        "hecarim" to LaneSynergy(
            championId = "Hecarim",
            championName = "Hecarim",
            role = LaneRole.JUNGLE,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Orianna",
                    partnerChampionName = "Orianna",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.5f,
                    gankStyle = GankStyle.FLANK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Ori ball taşıyıcı - Hecarim içeri girer, R patlar",
                    tips = listOf(
                        "Ball on Hecarim = wombo combo",
                        "Gank ve teamfight'ta dominant"
                    ),
                    combo = "Ori E → Hecarim E-R → Ori R-W"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Ryze",
                    partnerChampionName = "Ryze",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 52.8f,
                    gankStyle = GankStyle.FLANK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Ryze R ile Hecarim'i backline'a ışınla",
                    tips = listOf(
                        "Ryze R + Hecarim E = sürpriz engage",
                        "Splitpush ve flank potansiyeli"
                    ),
                    combo = "Ryze R → Hecarim E-R → Burst"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Ziggs",
                    partnerChampionName = "Ziggs",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Ziggs poke, Hecarim dive - farklı oyun tarzı",
                    tips = listOf(
                        "Ziggs CC yok, gank zor",
                        "Farklı win condition"
                    )
                )
            )
        ),

        "viego" to LaneSynergy(
            championId = "Viego",
            championName = "Viego",
            role = LaneRole.JUNGLE,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Akali",
                    partnerChampionName = "Akali",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.0f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "İkisi de skirmish kralı, 2v2 dominant",
                    tips = listOf(
                        "Akali shroud + Viego mist = görünmez duo",
                        "Dive çok güçlü, tower aggro yönetimi kolay"
                    ),
                    combo = "Akali E → Viego W → Full Burst"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Sylas",
                    partnerChampionName = "Sylas",
                    partnerRole = LaneRole.MID,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.2f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "İkisi de sustain ve outplay potansiyeli yüksek",
                    tips = listOf(
                        "Skirmish'lerde dominant",
                        "Her ikisi de tower dive yapabilir"
                    ),
                    combo = "Sylas E → Viego W → Burst"
                )
            ),
            weakPairings = listOf()
        )
    )

    // ============ TOP-JUNGLE SYNERGY ============
    fun getTopJungleSynergy(championId: String): LaneSynergy? {
        return topJungleSynergies[championId.lowercase()]
    }

    fun getAllTopJungleSynergies(): Map<String, LaneSynergy> = topJungleSynergies

    private val topJungleSynergies = mapOf(
        // ===== TOP LANERS =====
        "darius" to LaneSynergy(
            championId = "Darius",
            championName = "Darius",
            role = LaneRole.TOP,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Elise",
                    partnerChampionName = "Elise",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.2f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Elise E + Darius E = garanti pull, tower dive kolay",
                    tips = listOf(
                        "Level 2-3 gank çok güçlü",
                        "Elise rappel ile tower aggro düşür",
                        "Darius 5 stack + Elise burst = anında kill"
                    ),
                    combo = "Elise E → Darius E → Stack → R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "JarvanIV",
                    partnerChampionName = "Jarvan IV",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "J4 E-Q knock-up + Darius E = kaçış yok",
                    tips = listOf(
                        "J4 R içinde Darius 5 stack alır",
                        "Level 2 cheese gank dominant",
                        "Her ikisi de lane bully"
                    ),
                    combo = "J4 E-Q → Darius E-W-Q → R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Volibear",
                    partnerChampionName = "Volibear",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.5f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Voli R tower disable + Darius dive",
                    tips = listOf(
                        "Level 6'da tower disable ile free dive",
                        "İkisi de tanky, uzun fight'lar kazanır"
                    ),
                    combo = "Voli R → Darius E → Fight"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Nidalee",
                    partnerChampionName = "Nidalee",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.EARLY,
                    description = "Nidalee CC yok, Darius pull'u zor",
                    tips = listOf(
                        "Synergy düşük, slow yok",
                        "Nidalee counter jungle'a odaklanmalı"
                    )
                )
            )
        ),

        "garen" to LaneSynergy(
            championId = "Garen",
            championName = "Garen",
            role = LaneRole.TOP,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Nocturne",
                    partnerChampionName = "Nocturne",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    gankStyle = GankStyle.FLANK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Nocturne R + Garen Q silence = kaçış yok",
                    tips = listOf(
                        "Nocturne fear + Garen E-R = burst",
                        "Her ikisi de villain execute edebilir"
                    ),
                    combo = "Nocturne R → Garen Q-E-R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Hecarim",
                    partnerChampionName = "Hecarim",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.2f,
                    gankStyle = GankStyle.FLANK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Hecarim hız + Garen hız = uçan duo",
                    tips = listOf(
                        "İkisi de hızlı, gank kaçmaz",
                        "Hecarim E fear + Garen silence"
                    ),
                    combo = "Hecarim E → Garen Q → E"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Ivern",
                    partnerChampionName = "Ivern",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.0f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Garen burst, Ivern support - uyumsuz",
                    tips = listOf(
                        "Daisy yardımcı olabilir ama sınırlı"
                    )
                )
            )
        ),

        "irelia" to LaneSynergy(
            championId = "Irelia",
            championName = "Irelia",
            role = LaneRole.TOP,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "LeeSin",
                    partnerChampionName = "Lee Sin",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.0f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "İkisi de high skill cap, outplay potansiyeli max",
                    tips = listOf(
                        "Irelia E + Lee Sin Q = garanti hit",
                        "Dive çok güçlü, ikisi de mobile"
                    ),
                    combo = "Irelia E → Lee Q → Irelia Q reset"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Elise",
                    partnerChampionName = "Elise",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Elise cocoon + Irelia E = CC zinciri",
                    tips = listOf(
                        "Tower dive kolay, rappel + Q reset",
                        "Level 3'te kill potansiyeli yüksek"
                    ),
                    combo = "Elise E → Irelia E → Q reset"
                ),
                LaneSynergyPair(
                    partnerChampionId = "JarvanIV",
                    partnerChampionName = "Jarvan IV",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.8f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "J4 flag'e Irelia Q atabilir, bonus gap close",
                    tips = listOf(
                        "J4 E + Irelia Q = extra mobility",
                        "J4 R içinde Irelia full stack"
                    ),
                    combo = "J4 E-Q → Irelia Q(flag) → E"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Shyvana",
                    partnerChampionName = "Shyvana",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.0f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Shyvana pre-6 yok, Irelia early gank istiyor",
                    tips = listOf(
                        "Shyvana farm jungler, Irelia gank ister"
                    )
                )
            )
        ),

        "renekton" to LaneSynergy(
            championId = "Renekton",
            championName = "Renekton",
            role = LaneRole.TOP,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Elise",
                    partnerChampionName = "Elise",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.5f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "En güçlü tower dive ikilisi",
                    tips = listOf(
                        "Renekton W stun + Elise burst",
                        "Level 3'te neredeyse her şampiyon ölür",
                        "Rappel ile tower aggro kontrolü"
                    ),
                    combo = "Elise E → Renekton W → Q → Rappel"
                ),
                LaneSynergyPair(
                    partnerChampionId = "LeeSin",
                    partnerChampionName = "Lee Sin",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.8f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "İkisi de early game bully, dive kolay",
                    tips = listOf(
                        "Lee Q + Renekton E-W = CC chain",
                        "Erken oyunda snowball"
                    ),
                    combo = "Lee Q → Renekton E-W → Lee R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "JarvanIV",
                    partnerChampionName = "Jarvan IV",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.5f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "J4 + Renekton = agresif early duo",
                    tips = listOf(
                        "J4 E-Q → Renekton E-W garantili",
                        "Flag'e E atabilir Renekton"
                    ),
                    combo = "J4 E-Q → Renekton E-W-Q"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "MasterYi",
                    partnerChampionName = "Master Yi",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.8f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Yi power farm, Renekton early istiyor",
                    tips = listOf(
                        "Farklı oyun temposu, synergy düşük"
                    )
                )
            )
        ),

        "aatrox" to LaneSynergy(
            championId = "Aatrox",
            championName = "Aatrox",
            role = LaneRole.TOP,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Zac",
                    partnerChampionName = "Zac",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    gankStyle = GankStyle.FLANK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Zac E ile gank, Aatrox Q combo'yu tutturur",
                    tips = listOf(
                        "Zac knock-up + Aatrox Q chain",
                        "Teamfight'ta wombo combo"
                    ),
                    combo = "Zac E → Aatrox Q1-W-Q2-Q3"
                ),
                LaneSynergyPair(
                    partnerChampionId = "JarvanIV",
                    partnerChampionName = "Jarvan IV",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.2f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "J4 R içinde Aatrox Q = multi hit garantili",
                    tips = listOf(
                        "J4 E-Q knock-up + Aatrox combo",
                        "Arena içinde Aatrox dominant"
                    ),
                    combo = "J4 E-Q → Aatrox Q-W → J4 R"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Nidalee",
                    partnerChampionName = "Nidalee",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 47.5f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.EARLY,
                    description = "Nidalee CC yok, Aatrox Q tutturmak zor",
                    tips = listOf(
                        "Synergy düşük, setup yok"
                    )
                )
            )
        ),

        "camille" to LaneSynergy(
            championId = "Camille",
            championName = "Camille",
            role = LaneRole.TOP,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Elise",
                    partnerChampionName = "Elise",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 55.0f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_2,
                    description = "Camille R + Elise rappel = dive master",
                    tips = listOf(
                        "Camille R düşmanı hapseder",
                        "Elise cocoon + Camille E = CC chain"
                    ),
                    combo = "Camille E → Elise E → Camille R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "LeeSin",
                    partnerChampionName = "Lee Sin",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "İkisi de mobile, outplay potansiyeli max",
                    tips = listOf(
                        "Lee R ile düşmanı Camille R'a at",
                        "Dive çok kolay"
                    ),
                    combo = "Camille E → Lee Q → Camille R → Lee R"
                )
            ),
            weakPairings = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Shyvana",
                    partnerChampionName = "Shyvana",
                    partnerRole = LaneRole.JUNGLE,
                    synergyScore = SynergyScore.C_TIER,
                    winRate = 48.2f,
                    gankStyle = GankStyle.BURST,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Shyvana pre-6 yok, Camille gank ister",
                    tips = listOf(
                        "Tempo uyumsuz"
                    )
                )
            )
        ),

        // ===== JUNGLERS (Top Synergy) =====
        "volibear" to LaneSynergy(
            championId = "Volibear",
            championName = "Volibear",
            role = LaneRole.JUNGLE,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Darius",
                    partnerChampionName = "Darius",
                    partnerRole = LaneRole.TOP,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Voli R tower disable + Darius dive",
                    tips = listOf(
                        "Tower disable = free kill",
                        "İkisi de tanky, uzun fight kazanır"
                    ),
                    combo = "Voli R → Darius E → Full Combo"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Mordekaiser",
                    partnerChampionName = "Mordekaiser",
                    partnerRole = LaneRole.TOP,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.2f,
                    gankStyle = GankStyle.DIVE,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Morde R + Voli tower disable = 1v1 force",
                    tips = listOf(
                        "Morde ult ile düşmanı al, Voli tower'ı disable et",
                        "Dive çok güçlü"
                    ),
                    combo = "Voli R → Morde E-R"
                )
            ),
            weakPairings = listOf()
        ),

        "zac" to LaneSynergy(
            championId = "Zac",
            championName = "Zac",
            role = LaneRole.JUNGLE,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Aatrox",
                    partnerChampionName = "Aatrox",
                    partnerRole = LaneRole.TOP,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.5f,
                    gankStyle = GankStyle.FLANK,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Zac E gank + Aatrox Q combo",
                    tips = listOf(
                        "Uzun range gank, sürpriz factor",
                        "Zac R + Aatrox Q = AoE CC"
                    ),
                    combo = "Zac E → Aatrox Q-W → Zac R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Sion",
                    partnerChampionName = "Sion",
                    partnerRole = LaneRole.TOP,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.0f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "CC zinciri çok uzun, düşman hareket edemez",
                    tips = listOf(
                        "Zac E → Sion Q chain",
                        "Teamfight'ta engage"
                    ),
                    combo = "Zac E → Sion Q → Zac R"
                )
            ),
            weakPairings = listOf()
        ),

        "vi" to LaneSynergy(
            championId = "Vi",
            championName = "Vi",
            role = LaneRole.JUNGLE,
            synergies = listOf(
                LaneSynergyPair(
                    partnerChampionId = "Gnar",
                    partnerChampionName = "Gnar",
                    partnerRole = LaneRole.TOP,
                    synergyScore = SynergyScore.S_TIER,
                    winRate = 54.2f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Mega Gnar R + Vi R = wombo combo",
                    tips = listOf(
                        "Vi R ile target seç, Gnar R wall stun",
                        "Teamfight dominant"
                    ),
                    combo = "Vi R → Gnar R"
                ),
                LaneSynergyPair(
                    partnerChampionId = "Sett",
                    partnerChampionName = "Sett",
                    partnerRole = LaneRole.TOP,
                    synergyScore = SynergyScore.A_TIER,
                    winRate = 53.5f,
                    gankStyle = GankStyle.CC_CHAIN,
                    powerSpike = PowerSpike.LEVEL_6,
                    description = "Vi R + Sett R = backline'a ulaşım",
                    tips = listOf(
                        "İkisi de tanky diver",
                        "Carry'yi hedefleyin"
                    ),
                    combo = "Vi R → Sett E-R"
                )
            ),
            weakPairings = listOf()
        )
    )
}
