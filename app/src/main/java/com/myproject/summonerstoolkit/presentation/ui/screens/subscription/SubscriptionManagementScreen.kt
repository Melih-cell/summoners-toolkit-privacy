package com.myproject.summonerstoolkit.presentation.ui.screens.subscription

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.myproject.summonerstoolkit.BuildConfig
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.domain.model.SubscriptionTier
import com.myproject.summonerstoolkit.presentation.viewmodel.SubscriptionViewModel
import java.text.DateFormat
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionManagementScreen(
    onBack: () -> Unit,
    onUpgrade: () -> Unit,
    viewModel: SubscriptionViewModel = hiltViewModel()
) {
    val status by viewModel.subscriptionStatus.collectAsState()
    val isPremium by viewModel.isPremium.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.sub_mgmt_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (isPremium) Color(0xFF1B2D1B) else MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isPremium) Icons.Default.CheckCircle else Icons.Default.Block,
                            contentDescription = null,
                            tint = if (isPremium) Color(0xFF4ADE80) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.size(12.dp))
                        Text(
                            text = stringResource(R.string.sub_mgmt_status),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = if (status.isActive) stringResource(R.string.sub_mgmt_active)
                        else stringResource(R.string.sub_mgmt_inactive)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "${stringResource(R.string.sub_mgmt_plan)}: ${planLabel(status.tier)}"
                    )
                    status.expiryTime?.let { expiry ->
                        Text(
                            text = "${stringResource(R.string.sub_mgmt_renews)}: ${
                                DateFormat.getDateInstance(DateFormat.MEDIUM).format(Date(expiry))
                            }"
                        )
                    }
                    Text(
                        text = "${stringResource(R.string.sub_mgmt_auto_renew)}: ${
                            if (status.autoRenewing) "Açık" else "Kapalı"
                        }"
                    )
                }
            }

            // Benefits
            Text(
                stringResource(R.string.sub_mgmt_benefits),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Card {
                Column {
                    BenefitRow(Icons.Default.Block, stringResource(R.string.sub_mgmt_benefit_no_ads))
                    HorizontalDivider()
                    BenefitRow(Icons.Default.AutoAwesome, stringResource(R.string.sub_mgmt_benefit_unlimited_chat))
                    HorizontalDivider()
                    BenefitRow(Icons.Default.EmojiEvents, stringResource(R.string.sub_mgmt_benefit_pro_builds))
                    HorizontalDivider()
                    BenefitRow(Icons.Default.Bolt, stringResource(R.string.sub_mgmt_benefit_early))
                }
            }

            Spacer(Modifier.height(8.dp))

            if (isPremium) {
                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        // Open Google Play subscription management
                        val uri = Uri.parse(
                            "https://play.google.com/store/account/subscriptions" +
                                "?package=${BuildConfig.APPLICATION_ID}" +
                                "&sku=${productSku(status.tier)}"
                        )
                        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, uri)) }
                    }
                ) { Text(stringResource(R.string.sub_mgmt_manage)) }
            } else {
                androidx.compose.material3.Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onUpgrade
                ) { Text("Premium'a Yükselt") }
            }

            TextButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = { viewModel.restorePurchases() },
                enabled = !isLoading
            ) { Text(stringResource(R.string.sub_mgmt_restore)) }
        }
    }
}

@Composable
private fun BenefitRow(icon: ImageVector, text: String) {
    ListItem(
        headlineContent = { Text(text) },
        leadingContent = {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    )
}

private fun planLabel(tier: SubscriptionTier): String = when (tier) {
    SubscriptionTier.FREE -> "Ücretsiz"
    SubscriptionTier.PREMIUM_MONTHLY -> "Premium (Aylık)"
    SubscriptionTier.PREMIUM_YEARLY -> "Premium (Yıllık)"
}

private fun productSku(tier: SubscriptionTier): String = when (tier) {
    SubscriptionTier.PREMIUM_YEARLY -> "premium_yearly"
    else -> "premium_monthly"
}
