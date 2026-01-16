package com.myproject.summonerstoolkit.data.local

import com.myproject.summonerstoolkit.domain.model.CounterData
import com.myproject.summonerstoolkit.domain.model.CounterDifficulty
import com.myproject.summonerstoolkit.domain.model.CounterChampion
import com.myproject.summonerstoolkit.domain.model.SynergyChampion
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CounterDataProvider @Inject constructor() {

    private val baseImageUrl = "https://ddragon.leagueoflegends.com/cdn/14.1.1/img/champion/"

    fun getCounterData(championId: String): CounterData? {
        return counterDatabase[championId.lowercase()]
    }

    private val counterDatabase: Map<String, CounterData> by lazy {
        mapOf(
            // Top Lane Champions
            "aatrox" to CounterData(
                championId = "Aatrox",
                championName = "Aatrox",
                counters = listOf(
                    CounterChampion("Fiora", "Fiora", "${baseImageUrl}Fiora.png", 54.2f, 8.5f, CounterDifficulty.HARD,
                        listOf("Riposte ile Q'nun şifa kısmını engelleyebilir", "Uzun tradeler Fiora'nın lehinedir")),
                    CounterChampion("Irelia", "Irelia", "${baseImageUrl}Irelia.png", 53.1f, 7.2f, CounterDifficulty.MEDIUM,
                        listOf("Blade surge ile Aatrox'un Q'larından kaçabilir", "Erken oyunda agresif ol")),
                    CounterChampion("Riven", "Riven", "${baseImageUrl}Riven.png", 52.8f, 6.1f, CounterDifficulty.HARD,
                        listOf("Mobility avantajını kullan", "Q combo'larından kaç")),
                    CounterChampion("Camille", "Camille", "${baseImageUrl}Camille.png", 52.3f, 5.8f, CounterDifficulty.MEDIUM,
                        listOf("Hookshot ile Q'lardan kaç", "Level 6'dan sonra daha güçlüsün"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Malphite", "Malphite", "${baseImageUrl}Malphite.png", 55.1f, 4.2f, CounterDifficulty.EASY,
                        listOf("Şifa azaltma al", "Passif kalkan kırıldığında trade yap")),
                    CounterChampion("Ornn", "Ornn", "${baseImageUrl}Ornn.png", 54.3f, 3.8f, CounterDifficulty.EASY,
                        listOf("Tank olduğu için şifa çok değerli", "Lane'de dominant ol")),
                    CounterChampion("Sion", "Sion", "${baseImageUrl}Sion.png", 53.8f, 4.5f, CounterDifficulty.EASY,
                        listOf("Q'larını kolayca vurabilirsin", "Ultimate'ini W ile kesebilirsin"))
                ),
                synergies = listOf(
                    SynergyChampion("Jarvan IV", "Jarvan IV", "${baseImageUrl}JarvanIV.png", 54.5f, 8.2f, "Jungle"),
                    SynergyChampion("Orianna", "Orianna", "${baseImageUrl}Orianna.png", 53.8f, 7.5f, "Mid"),
                    SynergyChampion("Leona", "Leona", "${baseImageUrl}Leona.png", 53.2f, 7.1f, "Support")
                )
            ),

            "yasuo" to CounterData(
                championId = "Yasuo",
                championName = "Yasuo",
                counters = listOf(
                    CounterChampion("Rammus", "Rammus", "${baseImageUrl}Rammus.png", 57.2f, 2.1f, CounterDifficulty.EASY,
                        listOf("Thornmail efektif", "Taunt ile combo'yu bozabilirsin")),
                    CounterChampion("Malzahar", "Malzahar", "${baseImageUrl}Malzahar.png", 55.8f, 4.3f, CounterDifficulty.EASY,
                        listOf("Passif kalkan wind wall'u geçemez", "R ile suppress'le")),
                    CounterChampion("Renekton", "Renekton", "${baseImageUrl}Renekton.png", 54.5f, 5.2f, CounterDifficulty.MEDIUM,
                        listOf("Erken oyunda çok güçlüsün", "W ile kalkanı kır")),
                    CounterChampion("Pantheon", "Pantheon", "${baseImageUrl}Pantheon.png", 53.9f, 4.8f, CounterDifficulty.MEDIUM,
                        listOf("Point-click stun", "Erken agresif ol"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Lux", "Lux", "${baseImageUrl}Lux.png", 56.2f, 6.5f, CounterDifficulty.EASY,
                        listOf("Wind Wall tüm yeteneklerini bloklar", "Dash ile yaklaş")),
                    CounterChampion("Veigar", "Veigar", "${baseImageUrl}Veigar.png", 55.1f, 3.8f, CounterDifficulty.EASY,
                        listOf("Cage içinde bile E ile kaçabilirsin", "R'sini wall'la")),
                    CounterChampion("Xerath", "Xerath", "${baseImageUrl}Xerath.png", 54.8f, 3.2f, CounterDifficulty.EASY,
                        listOf("Tüm skillshot'ları bloklayabilirsin", "Gap close sonrası kolay kill"))
                ),
                synergies = listOf(
                    SynergyChampion("Diana", "Diana", "${baseImageUrl}Diana.png", 56.8f, 9.5f, "Jungle"),
                    SynergyChampion("Malphite", "Malphite", "${baseImageUrl}Malphite.png", 55.9f, 9.2f, "Top"),
                    SynergyChampion("Gragas", "Gragas", "${baseImageUrl}Gragas.png", 54.2f, 8.1f, "Jungle")
                )
            ),

            "zed" to CounterData(
                championId = "Zed",
                championName = "Zed",
                counters = listOf(
                    CounterChampion("Lissandra", "Lissandra", "${baseImageUrl}Lissandra.png", 56.1f, 3.2f, CounterDifficulty.EASY,
                        listOf("Ult geldiğinde R ile kendini dondur", "CC zinciri kur")),
                    CounterChampion("Malzahar", "Malzahar", "${baseImageUrl}Malzahar.png", 55.5f, 4.1f, CounterDifficulty.EASY,
                        listOf("Passif kalkan poke'u engeller", "R ile suppress")),
                    CounterChampion("Kayle", "Kayle", "${baseImageUrl}Kayle.png", 54.8f, 3.8f, CounterDifficulty.MEDIUM,
                        listOf("R ile burst'ü engelle", "Scale olduktan sonra güçlüsün")),
                    CounterChampion("Renekton", "Renekton", "${baseImageUrl}Renekton.png", 54.2f, 2.5f, CounterDifficulty.MEDIUM,
                        listOf("Armor stack'le", "W ile burst combo'yu kes"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Veigar", "Veigar", "${baseImageUrl}Veigar.png", 57.3f, 3.5f, CounterDifficulty.EASY,
                        listOf("Ult ile cage'den kaç", "Erken all-in yap")),
                    CounterChampion("Xerath", "Xerath", "${baseImageUrl}Xerath.png", 56.1f, 3.1f, CounterDifficulty.EASY,
                        listOf("Shadow ile gap close", "Burst ile öldür")),
                    CounterChampion("Lux", "Lux", "${baseImageUrl}Lux.png", 55.4f, 5.8f, CounterDifficulty.EASY,
                        listOf("W ile Q'dan kaç", "All-in potansiyeli yüksek"))
                ),
                synergies = listOf(
                    SynergyChampion("Leona", "Leona", "${baseImageUrl}Leona.png", 54.5f, 7.8f, "Support"),
                    SynergyChampion("Nautilus", "Nautilus", "${baseImageUrl}Nautilus.png", 53.9f, 7.5f, "Support"),
                    SynergyChampion("Jarvan IV", "Jarvan IV", "${baseImageUrl}JarvanIV.png", 53.2f, 7.2f, "Jungle")
                )
            ),

            "jinx" to CounterData(
                championId = "Jinx",
                championName = "Jinx",
                counters = listOf(
                    CounterChampion("Draven", "Draven", "${baseImageUrl}Draven.png", 54.8f, 5.2f, CounterDifficulty.HARD,
                        listOf("Erken oyunda çok baskın", "Lane'de farm yapmasına izin verme")),
                    CounterChampion("Caitlyn", "Caitlyn", "${baseImageUrl}Caitlyn.png", 53.5f, 12.1f, CounterDifficulty.MEDIUM,
                        listOf("Menzil avantajı var", "Trap'lerle zone'la")),
                    CounterChampion("Lucian", "Lucian", "${baseImageUrl}Lucian.png", 52.9f, 8.5f, CounterDifficulty.MEDIUM,
                        listOf("Kısa trade'lerde güçlü", "Erken agresif ol")),
                    CounterChampion("Tristana", "Tristana", "${baseImageUrl}Tristana.png", 52.3f, 6.8f, CounterDifficulty.MEDIUM,
                        listOf("All-in potansiyeli yüksek", "Jump ile engage'le"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Kog'Maw", "Kog'Maw", "${baseImageUrl}KogMaw.png", 55.2f, 3.2f, CounterDifficulty.EASY,
                        listOf("Daha iyi range", "Daha güvenli laning")),
                    CounterChampion("Twitch", "Twitch", "${baseImageUrl}Twitch.png", 54.1f, 4.5f, CounterDifficulty.EASY,
                        listOf("Lane'de daha güçlü", "Pink ward al")),
                    CounterChampion("Aphelios", "Aphelios", "${baseImageUrl}Aphelios.png", 53.5f, 5.1f, CounterDifficulty.MEDIUM,
                        listOf("Daha kolay mekanikler", "Team fight'ta iyi"))
                ),
                synergies = listOf(
                    SynergyChampion("Thresh", "Thresh", "${baseImageUrl}Thresh.png", 55.1f, 8.5f, "Support"),
                    SynergyChampion("Lulu", "Lulu", "${baseImageUrl}Lulu.png", 54.8f, 8.2f, "Support"),
                    SynergyChampion("Nautilus", "Nautilus", "${baseImageUrl}Nautilus.png", 54.2f, 7.8f, "Support")
                )
            ),

            "leona" to CounterData(
                championId = "Leona",
                championName = "Leona",
                counters = listOf(
                    CounterChampion("Morgana", "Morgana", "${baseImageUrl}Morgana.png", 56.5f, 8.2f, CounterDifficulty.EASY,
                        listOf("Black Shield engage'i iptal eder", "Q ile uzaktan poke yap")),
                    CounterChampion("Janna", "Janna", "${baseImageUrl}Janna.png", 54.2f, 6.1f, CounterDifficulty.MEDIUM,
                        listOf("Q ve R ile disengage", "Peel çok güçlü")),
                    CounterChampion("Braum", "Braum", "${baseImageUrl}Braum.png", 53.8f, 4.5f, CounterDifficulty.MEDIUM,
                        listOf("E ile skillshot'ları blokla", "Counterengage yap")),
                    CounterChampion("Alistar", "Alistar", "${baseImageUrl}Alistar.png", 52.5f, 3.8f, CounterDifficulty.HARD,
                        listOf("W ile combo'yu kes", "Tank vs tank lane"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Sona", "Sona", "${baseImageUrl}Sona.png", 57.8f, 4.2f, CounterDifficulty.EASY,
                        listOf("Squish hedef", "Tek combo ile öldürebilirsin")),
                    CounterChampion("Soraka", "Soraka", "${baseImageUrl}Soraka.png", 56.5f, 5.8f, CounterDifficulty.EASY,
                        listOf("All-in çok etkili", "Şifa gelmeden öldür")),
                    CounterChampion("Yuumi", "Yuumi", "${baseImageUrl}Yuumi.png", 55.2f, 3.5f, CounterDifficulty.EASY,
                        listOf("Detach anında engage", "2v1 gibi lane"))
                ),
                synergies = listOf(
                    SynergyChampion("Miss Fortune", "Miss Fortune", "${baseImageUrl}MissFortune.png", 55.8f, 9.1f, "ADC"),
                    SynergyChampion("Samira", "Samira", "${baseImageUrl}Samira.png", 55.2f, 8.8f, "ADC"),
                    SynergyChampion("Draven", "Draven", "${baseImageUrl}Draven.png", 54.5f, 8.2f, "ADC")
                )
            ),

            "leesin" to CounterData(
                championId = "LeeSin",
                championName = "Lee Sin",
                counters = listOf(
                    CounterChampion("Rammus", "Rammus", "${baseImageUrl}Rammus.png", 55.8f, 2.5f, CounterDifficulty.EASY,
                        listOf("Taunt engage'i bozar", "Thornmail ile counter")),
                    CounterChampion("Warwick", "Warwick", "${baseImageUrl}Warwick.png", 54.2f, 3.8f, CounterDifficulty.MEDIUM,
                        listOf("Sustain ile 1v1 kazanır", "Kan kokusu takip")),
                    CounterChampion("Volibear", "Volibear", "${baseImageUrl}Volibear.png", 53.5f, 4.2f, CounterDifficulty.MEDIUM,
                        listOf("Stat check champion", "Q disable ile dur")),
                    CounterChampion("Nocturne", "Nocturne", "${baseImageUrl}Nocturne.png", 52.8f, 5.1f, CounterDifficulty.MEDIUM,
                        listOf("Spell shield Q'yu bloklar", "Ult ile takip"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Evelynn", "Evelynn", "${baseImageUrl}Evelynn.png", 56.2f, 4.8f, CounterDifficulty.EASY,
                        listOf("Erken invade yap", "Form öncesi öldür")),
                    CounterChampion("Karthus", "Karthus", "${baseImageUrl}Karthus.png", 55.5f, 3.5f, CounterDifficulty.EASY,
                        listOf("Jungle'da zayıf", "Erken gank yap")),
                    CounterChampion("Nidalee", "Nidalee", "${baseImageUrl}Nidalee.png", 54.8f, 2.8f, CounterDifficulty.MEDIUM,
                        listOf("1v1'de daha güçlüsün", "Agresif oyna"))
                ),
                synergies = listOf(
                    SynergyChampion("Yasuo", "Yasuo", "${baseImageUrl}Yasuo.png", 55.5f, 9.2f, "Mid"),
                    SynergyChampion("Orianna", "Orianna", "${baseImageUrl}Orianna.png", 54.2f, 8.1f, "Mid"),
                    SynergyChampion("Samira", "Samira", "${baseImageUrl}Samira.png", 53.8f, 7.8f, "ADC")
                )
            ),

            "ahri" to CounterData(
                championId = "Ahri",
                championName = "Ahri",
                counters = listOf(
                    CounterChampion("Kassadin", "Kassadin", "${baseImageUrl}Kassadin.png", 55.2f, 4.5f, CounterDifficulty.HARD,
                        listOf("Magic damage azaltma", "Level 6 sonrası çok güçlü")),
                    CounterChampion("Yasuo", "Yasuo", "${baseImageUrl}Yasuo.png", 54.1f, 8.2f, CounterDifficulty.HARD,
                        listOf("Wind Wall charm'ı bloklar", "Agresif trade yap")),
                    CounterChampion("Fizz", "Fizz", "${baseImageUrl}Fizz.png", 53.5f, 5.8f, CounterDifficulty.MEDIUM,
                        listOf("E ile charm'dan kaç", "All-in potansiyeli yüksek")),
                    CounterChampion("Zed", "Zed", "${baseImageUrl}Zed.png", 52.8f, 7.1f, CounterDifficulty.MEDIUM,
                        listOf("Shadow ile charm'dan kaç", "Ult ile burst yap"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Veigar", "Veigar", "${baseImageUrl}Veigar.png", 56.5f, 3.5f, CounterDifficulty.EASY,
                        listOf("R ile cage'den kaç", "Roam yap")),
                    CounterChampion("Twisted Fate", "Twisted Fate", "${baseImageUrl}TwistedFate.png", 55.2f, 4.2f, CounterDifficulty.EASY,
                        listOf("Charm ile combo kes", "Lane'de baskın")),
                    CounterChampion("Lux", "Lux", "${baseImageUrl}Lux.png", 54.1f, 6.8f, CounterDifficulty.EASY,
                        listOf("Mobility ile skillshot'lardan kaç", "All-in yap"))
                ),
                synergies = listOf(
                    SynergyChampion("Jarvan IV", "Jarvan IV", "${baseImageUrl}JarvanIV.png", 54.5f, 7.8f, "Jungle"),
                    SynergyChampion("Amumu", "Amumu", "${baseImageUrl}Amumu.png", 53.8f, 7.2f, "Jungle"),
                    SynergyChampion("Leona", "Leona", "${baseImageUrl}Leona.png", 53.2f, 6.8f, "Support")
                )
            ),

            "thresh" to CounterData(
                championId = "Thresh",
                championName = "Thresh",
                counters = listOf(
                    CounterChampion("Morgana", "Morgana", "${baseImageUrl}Morgana.png", 55.8f, 8.5f, CounterDifficulty.EASY,
                        listOf("Black Shield hook'u iptal eder", "Lane'de güvenli oyna")),
                    CounterChampion("Sivir", "Sivir", "${baseImageUrl}Sivir.png", 54.2f, 5.2f, CounterDifficulty.MEDIUM,
                        listOf("Spell shield hook'u bloklar", "Push avantajı")),
                    CounterChampion("Lulu", "Lulu", "${baseImageUrl}Lulu.png", 53.5f, 6.8f, CounterDifficulty.MEDIUM,
                        listOf("Polymorph engage'i bozar", "Poke ile harass")),
                    CounterChampion("Zyra", "Zyra", "${baseImageUrl}Zyra.png", 52.8f, 4.5f, CounterDifficulty.MEDIUM,
                        listOf("Range avantajı", "Plant'ler hook'u bloklar"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Sona", "Sona", "${baseImageUrl}Sona.png", 57.2f, 4.1f, CounterDifficulty.EASY,
                        listOf("Hook = kill", "Squish hedef")),
                    CounterChampion("Soraka", "Soraka", "${baseImageUrl}Soraka.png", 56.1f, 5.5f, CounterDifficulty.EASY,
                        listOf("Engage ile burst yap", "Şifa gelmeden öldür")),
                    CounterChampion("Janna", "Janna", "${baseImageUrl}Janna.png", 54.5f, 5.8f, CounterDifficulty.MEDIUM,
                        listOf("Flay tornado'yu kesebilir", "Lantern ile kurtul"))
                ),
                synergies = listOf(
                    SynergyChampion("Lucian", "Lucian", "${baseImageUrl}Lucian.png", 55.8f, 9.2f, "ADC"),
                    SynergyChampion("Draven", "Draven", "${baseImageUrl}Draven.png", 55.2f, 8.5f, "ADC"),
                    SynergyChampion("Kalista", "Kalista", "${baseImageUrl}Kalista.png", 54.5f, 7.8f, "ADC")
                )
            ),

            "darius" to CounterData(
                championId = "Darius",
                championName = "Darius",
                counters = listOf(
                    CounterChampion("Vayne", "Vayne", "${baseImageUrl}Vayne.png", 56.2f, 4.5f, CounterDifficulty.HARD,
                        listOf("Kite ile uzak dur", "Tumble ile Q'dan kaç")),
                    CounterChampion("Quinn", "Quinn", "${baseImageUrl}Quinn.png", 55.5f, 2.8f, CounterDifficulty.HARD,
                        listOf("Range ile harass", "E ile uzaklaş")),
                    CounterChampion("Kayle", "Kayle", "${baseImageUrl}Kayle.png", 54.8f, 5.2f, CounterDifficulty.MEDIUM,
                        listOf("Scale ol", "R ile ult'u engelle")),
                    CounterChampion("Heimerdinger", "Heimerdinger", "${baseImageUrl}Heimerdinger.png", 54.1f, 1.5f, CounterDifficulty.MEDIUM,
                        listOf("Turret ile zone'la", "Uzaktan farm yap"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Garen", "Garen", "${baseImageUrl}Garen.png", 55.8f, 8.5f, CounterDifficulty.EASY,
                        listOf("Bleed passive'i güçlü", "Extended trade yap")),
                    CounterChampion("Sion", "Sion", "${baseImageUrl}Sion.png", 55.2f, 4.2f, CounterDifficulty.EASY,
                        listOf("Q charge'ını E ile kes", "Stack biriktir")),
                    CounterChampion("Cho'Gath", "Cho'Gath", "${baseImageUrl}Chogath.png", 54.5f, 3.8f, CounterDifficulty.EASY,
                        listOf("Agresif oyna", "True damage ile execute"))
                ),
                synergies = listOf(
                    SynergyChampion("Yuumi", "Yuumi", "${baseImageUrl}Yuumi.png", 56.2f, 9.5f, "Support"),
                    SynergyChampion("Lulu", "Lulu", "${baseImageUrl}Lulu.png", 55.5f, 8.8f, "Support"),
                    SynergyChampion("Morgana", "Morgana", "${baseImageUrl}Morgana.png", 54.8f, 8.2f, "Support")
                )
            ),

            "vayne" to CounterData(
                championId = "Vayne",
                championName = "Vayne",
                counters = listOf(
                    CounterChampion("Draven", "Draven", "${baseImageUrl}Draven.png", 56.5f, 5.2f, CounterDifficulty.HARD,
                        listOf("Erken oyunda çok güçlü", "Lane'de baskı kur")),
                    CounterChampion("Caitlyn", "Caitlyn", "${baseImageUrl}Caitlyn.png", 55.2f, 12.5f, CounterDifficulty.MEDIUM,
                        listOf("Range avantajı", "Trap'lerle zone'la")),
                    CounterChampion("Miss Fortune", "Miss Fortune", "${baseImageUrl}MissFortune.png", 54.5f, 8.8f, CounterDifficulty.MEDIUM,
                        listOf("Lane bully", "Q poke ile harass")),
                    CounterChampion("Ashe", "Ashe", "${baseImageUrl}Ashe.png", 53.8f, 10.2f, CounterDifficulty.MEDIUM,
                        listOf("Slow ile kite", "Ult ile engage"))
                ),
                strongAgainst = listOf(
                    CounterChampion("Kog'Maw", "Kog'Maw", "${baseImageUrl}KogMaw.png", 56.8f, 3.1f, CounterDifficulty.EASY,
                        listOf("Mobility avantajı", "All-in ile öldür")),
                    CounterChampion("Jinx", "Jinx", "${baseImageUrl}Jinx.png", 55.5f, 9.5f, CounterDifficulty.MEDIUM,
                        listOf("1v1'de güçlüsün", "Condemn ile wall stun")),
                    CounterChampion("Sivir", "Sivir", "${baseImageUrl}Sivir.png", 54.2f, 5.8f, CounterDifficulty.MEDIUM,
                        listOf("Short range", "All-in potansiyeli yüksek"))
                ),
                synergies = listOf(
                    SynergyChampion("Lulu", "Lulu", "${baseImageUrl}Lulu.png", 56.8f, 9.8f, "Support"),
                    SynergyChampion("Nami", "Nami", "${baseImageUrl}Nami.png", 55.5f, 8.5f, "Support"),
                    SynergyChampion("Thresh", "Thresh", "${baseImageUrl}Thresh.png", 54.2f, 7.8f, "Support")
                )
            )
        )
    }

    fun getAllCounterChampionIds(): List<String> {
        return counterDatabase.keys.toList()
    }
}
