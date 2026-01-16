# Remote Config Kullanim Kilavuzu

Bu klasordeki JSON dosyalari, uygulamanin uzaktan guncellenebilir verilerinin ornek formatlarini icerir.

## Kurulum

1. Bu JSON dosyalarini bir hosting servisine yukleyin:
   - GitHub Raw (onerilen - ucretsiz)
   - Firebase Hosting
   - Herhangi bir statik dosya sunucusu

2. `Constants.kt` dosyasindaki URL'leri guncelleyin:
```kotlin
object RemoteConfig {
    private const val BASE_URL = "https://raw.githubusercontent.com/KULLANICI_ADI/REPO_ADI/main/"

    const val INDEX_URL = "${BASE_URL}config.json"
    const val PATCH_NOTES_URL = "${BASE_URL}patch_notes.json"
    const val TIER_LIST_URL = "${BASE_URL}tier_list.json"
    const val SYNERGY_URL = "${BASE_URL}synergy.json"
}
```

## Dosya Formatlari

### config.json
Ana konfigürasyon dosyasi. Versiyon numaralarini icerir.

```json
{
  "patch_notes_version": 1,     // Her guncellemeye 1 artir
  "tier_list_version": 1,       // Her guncellemeye 1 artir
  "synergy_version": 1,         // Her guncellemeye 1 artir
  "last_game_patch": "25.S1.2", // Guncel oyun yamasi
  "min_app_version": 1          // Minimum desteklenen uygulama versiyonu
}
```

### patch_notes.json
Yama notlari verisi.

**Highlight Types:**
- `BUFF` - Guclenme
- `NERF` - Zayiflama
- `ADJUST` - Duzenleme
- `NEW_CHAMPION` - Yeni sampiyon
- `REWORK` - Yeniden tasarim
- `NEW_SKIN` - Yeni skin
- `BUGFIX` - Hata duzeltme
- `SYSTEM` - Sistem degisikligi

### tier_list.json
Meta tier list verisi.

**Roles:**
- `TOP`
- `JUNGLE`
- `MID`
- `ADC`
- `SUPPORT`

**Tiers:**
- `S+`, `S`, `A`, `B`, `C`, `D`

**Trends:**
- `RISING` - Yukseliyor
- `STABLE` - Stabil
- `FALLING` - Dusuyor

## Guncelleme Sureci

1. Yeni yama ciktiginda ilgili JSON dosyalarini guncelleyin
2. `config.json` dosyasindaki versiyon numaralarini artirin
3. Dosyalari hosting servisine push edin
4. Uygulama otomatik olarak yeni verileri cekecektir (30 dk cache)

## Cache Davranisi

- Veriler 30 dakika boyunca cache'lenir
- Internet baglantisi yoksa cache'li veri kullanilir
- Cache bossa ve internet yoksa fallback (yerel) veri kullanilir

## Onemli Notlar

- JSON dosyalarinin gecerli formatta oldugundan emin olun
- Turkce karakterler icin UTF-8 encoding kullanin
- Buyuk gorseller icin CDN kullanmayi tercih edin
