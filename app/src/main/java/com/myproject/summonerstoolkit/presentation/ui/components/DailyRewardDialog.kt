package com.myproject.summonerstoolkit.presentation.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.myproject.summonerstoolkit.domain.model.DailyReward
import com.myproject.summonerstoolkit.domain.model.DailyRewardState
import com.myproject.summonerstoolkit.ui.theme.LolGold

@Composable
fun DailyRewardDialog(
    rewardState: DailyRewardState,
    weeklyRewards: List<DailyReward>,
    timeUntilNextReward: String,
    isLoading: Boolean,
    onClaimClick: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1A1A2E)
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🎁 Günlük Ödüller",
                        color = LolGold,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Kapat",
                            tint = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Streak Info
                StreakInfoCard(
                    currentStreak = rewardState.currentStreak,
                    longestStreak = rewardState.longestStreak
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Weekly Rewards
                Text(
                    text = "Haftalık Ödüller",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    weeklyRewards.forEach { reward ->
                        DailyRewardItem(
                            reward = reward,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Today's Reward
                rewardState.currentReward?.let { todayReward ->
                    TodayRewardCard(
                        reward = todayReward,
                        isClaimed = rewardState.todaysClaimed,
                        timeUntilNextReward = timeUntilNextReward
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Claim Button
                Button(
                    onClick = onClaimClick,
                    enabled = !rewardState.todaysClaimed && !isLoading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LolGold,
                        disabledContainerColor = Color.Gray.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (isLoading) {
                        Text(
                            text = "Alınıyor...",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    } else if (rewardState.todaysClaimed) {
                        Text(
                            text = "✓ Bugünkü ödül alındı",
                            color = Color.Black.copy(alpha = 0.6f),
                            fontWeight = FontWeight.Bold
                        )
                    } else {
                        Text(
                            text = "🎉 Ödülü Al!",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StreakInfoCard(
    currentStreak: Int,
    longestStreak: Int
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFF2A2A4A)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "🔥",
                    fontSize = 24.sp
                )
                Text(
                    text = currentStreak.toString(),
                    color = LolGold,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Günlük Seri",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(60.dp)
                    .background(Color.Gray.copy(alpha = 0.3f))
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "🏆",
                    fontSize = 24.sp
                )
                Text(
                    text = longestStreak.toString(),
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "En Uzun Seri",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun DailyRewardItem(
    reward: DailyReward,
    modifier: Modifier = Modifier
) {
    val alpha by animateFloatAsState(
        targetValue = if (reward.isLocked) 0.5f else 1f,
        label = "alpha"
    )

    val scale by animateFloatAsState(
        targetValue = if (reward.isToday && !reward.isClaimed) 1.1f else 1f,
        animationSpec = tween(300),
        label = "scale"
    )

    Column(
        modifier = modifier
            .alpha(alpha)
            .scale(scale)
            .padding(horizontal = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .size(40.dp)
                    .then(
                        if (reward.isToday && !reward.isClaimed) {
                            Modifier.border(2.dp, LolGold, CircleShape)
                        } else {
                            Modifier
                        }
                    ),
                shape = CircleShape,
                color = when {
                    reward.isClaimed -> Color(0xFF4CAF50).copy(alpha = 0.3f)
                    reward.isToday -> Color(0xFF2A2A4A)
                    else -> Color(0xFF1E1E2E)
                }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    when {
                        reward.isClaimed -> {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = Color(0xFF4CAF50),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        reward.isLocked -> {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = Color.Gray,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        else -> {
                            Text(
                                text = reward.type.icon,
                                fontSize = 18.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "G${reward.day}",
            color = if (reward.isToday) LolGold else Color.Gray,
            fontSize = 10.sp,
            fontWeight = if (reward.isToday) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun TodayRewardCard(
    reward: DailyReward,
    isClaimed: Boolean,
    timeUntilNextReward: String
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.Transparent
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            LolGold.copy(alpha = 0.2f),
                            Color(0xFF0AC8B9).copy(alpha = 0.2f)
                        )
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
                .border(
                    width = 1.dp,
                    brush = Brush.horizontalGradient(
                        colors = listOf(LolGold, Color(0xFF0AC8B9))
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Reward Icon
                Surface(
                    modifier = Modifier.size(56.dp),
                    shape = CircleShape,
                    color = Color(0xFF2A2A4A)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = reward.type.icon,
                            fontSize = 28.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Reward Info
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isClaimed) "Bugünkü Ödül Alındı!" else "Bugünkü Ödül",
                        color = LolGold,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${reward.type.displayName} x${reward.amount}",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = reward.type.description,
                        color = Color.Gray,
                        fontSize = 12.sp
                    )

                    if (isClaimed) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Sonraki ödül: $timeUntilNextReward",
                            color = Color(0xFF0AC8B9),
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RewardClaimedAnimation(
    reward: DailyReward,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        AnimatedVisibility(
            visible = true,
            enter = scaleIn(animationSpec = tween(300)) + fadeIn(),
            exit = scaleOut() + fadeOut()
        ) {
            Card(
                modifier = Modifier.padding(32.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1A1A2E)
                )
            ) {
                Column(
                    modifier = Modifier.padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "🎉",
                        fontSize = 64.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Tebrikler!",
                        color = LolGold,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "${reward.type.displayName} x${reward.amount}",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = reward.type.description,
                        color = Color.Gray,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LolGold
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Harika!",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
