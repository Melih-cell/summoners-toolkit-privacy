package com.myproject.summonerstoolkit.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.text.HtmlCompat
import coil.compose.AsyncImage
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.domain.model.Item
import com.myproject.summonerstoolkit.ui.theme.LolGold

private val SheetDark = Color(0xFF0a0a14)
private val CardDark = Color(0xFF1a1a2e)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ItemDetailBottomSheet(
    item: Item,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = SheetDark,
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(vertical = 12.dp)
                    .width(40.dp)
                    .height(4.dp)
                    .background(LolGold.copy(alpha = 0.5f), RoundedCornerShape(2.dp))
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 32.dp)
        ) {
            // Header with image and name
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Item Image
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    LolGold.copy(alpha = 0.3f),
                                    Color.Transparent
                                )
                            ),
                            RoundedCornerShape(16.dp)
                        )
                        .border(2.dp, LolGold.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                        .padding(4.dp)
                ) {
                    AsyncImage(
                        model = item.imageUrl,
                        contentDescription = item.name,
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    if (item.plaintext.isNotBlank()) {
                        Text(
                            text = item.plaintext,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }
                }

                // Close button
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .size(40.dp)
                        .background(CardDark, CircleShape)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_close),
                        contentDescription = "Kapat",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Gold Info
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardDark, RoundedCornerShape(12.dp))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                GoldInfoItem(label = "Toplam", value = "${item.gold.total}", isMain = true)
                GoldInfoItem(label = "Temel", value = "${item.gold.base}")
                GoldInfoItem(label = "Satış", value = "${item.gold.sell}")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Description
            if (item.description.isNotBlank()) {
                Text(
                    text = "Açıklama",
                    style = MaterialTheme.typography.titleMedium,
                    color = LolGold,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Parse HTML description
                val cleanDescription = parseItemDescription(item.description)

                Text(
                    text = cleanDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f),
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(20.dp))
            }

            // Stats
            if (item.stats.isNotEmpty()) {
                Text(
                    text = "İstatistikler",
                    style = MaterialTheme.typography.titleMedium,
                    color = LolGold,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CardDark, RoundedCornerShape(12.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item.stats.forEach { (stat, value) ->
                        StatRow(
                            statName = formatStatName(stat),
                            value = formatStatValue(stat, value)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }

            // Tags
            if (item.tags.isNotEmpty()) {
                Text(
                    text = "Etiketler",
                    style = MaterialTheme.typography.titleMedium,
                    color = LolGold,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item.tags.forEach { tag ->
                        TagChip(tag = translateTag(tag))
                    }
                }
            }
        }
    }
}

@Composable
private fun GoldInfoItem(
    label: String,
    value: String,
    isMain: Boolean = false
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(id = R.drawable.ic_gold_coin),
                contentDescription = null,
                tint = LolGold,
                modifier = Modifier.size(if (isMain) 20.dp else 16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = value,
                style = if (isMain) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleMedium,
                color = if (isMain) LolGold else Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.6f)
        )
    }
}

@Composable
private fun StatRow(
    statName: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = statName,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.7f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF4CAF50),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun TagChip(tag: String) {
    Box(
        modifier = Modifier
            .background(LolGold.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
            .border(1.dp, LolGold.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = tag,
            style = MaterialTheme.typography.labelSmall,
            color = LolGold
        )
    }
}

private fun parseItemDescription(html: String): String {
    // Convert HTML to plain text
    val spanned = HtmlCompat.fromHtml(html, HtmlCompat.FROM_HTML_MODE_LEGACY)
    return spanned.toString()
        .replace("<br>", "\n")
        .replace(Regex("<[^>]*>"), "")
        .trim()
}

private fun formatStatName(stat: String): String {
    return when (stat) {
        "FlatPhysicalDamageMod" -> "Saldırı Hasarı"
        "FlatMagicDamageMod" -> "Yetenek Gücü"
        "FlatHPPoolMod" -> "Can"
        "FlatMPPoolMod" -> "Mana"
        "FlatArmorMod" -> "Zırh"
        "FlatSpellBlockMod" -> "Büyü Direnci"
        "PercentAttackSpeedMod" -> "Saldırı Hızı"
        "PercentMovementSpeedMod" -> "Hareket Hızı"
        "FlatCritChanceMod" -> "Kritik Şansı"
        "PercentLifeStealMod" -> "Can Çalma"
        "FlatHPRegenMod" -> "Can Yenileme"
        "FlatMPRegenMod" -> "Mana Yenileme"
        "PercentSpellVampMod" -> "Büyü Vampirizm"
        else -> stat.replace("Flat", "").replace("Mod", "").replace("Percent", "%")
    }
}

private fun formatStatValue(stat: String, value: Double): String {
    return when {
        stat.startsWith("Percent") -> "+${(value * 100).toInt()}%"
        stat.contains("Crit") -> "+${(value * 100).toInt()}%"
        else -> "+${value.toInt()}"
    }
}

private fun translateTag(tag: String): String {
    return when (tag) {
        "Damage" -> "Hasar"
        "AttackSpeed" -> "Saldırı Hızı"
        "CriticalStrike" -> "Kritik"
        "LifeSteal" -> "Can Çalma"
        "ArmorPenetration" -> "Zırh Delme"
        "SpellDamage" -> "Yetenek Gücü"
        "Mana" -> "Mana"
        "ManaRegen" -> "Mana Yenileme"
        "MagicPenetration" -> "Büyü Delme"
        "Health" -> "Can"
        "HealthRegen" -> "Can Yenileme"
        "Armor" -> "Zırh"
        "SpellBlock" -> "Büyü Direnci"
        "Boots" -> "Bot"
        "Consumable" -> "Sarf Malzeme"
        "CooldownReduction" -> "Yetenek İvmesi"
        "OnHit" -> "Vuruş Efekti"
        "Slow" -> "Yavaşlatma"
        "Active" -> "Aktif"
        "NonbootsMovement" -> "Hareket"
        "Jungle" -> "Orman"
        "Lane" -> "Koridor"
        "Stealth" -> "Gizlilik"
        "Vision" -> "Görüş"
        "Tenacity" -> "Sağlamlık"
        "SpellVamp" -> "Büyü Vampirizm"
        "Aura" -> "Aura"
        "GoldPer" -> "Altın Kazancı"
        "Trinket" -> "Biblo"
        else -> tag
    }
}
