package com.example.fintee.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fintee.R
import com.example.fintee.ui.components.*
import com.example.fintee.ui.components.shared.FinteeButton
import com.example.fintee.ui.components.shared.IconPosition
import com.example.fintee.ui.theme.FinteeScreenContainer
import com.example.fintee.ui.theme.FinteeSpacing
import com.example.fintee.ui.theme.FinteeTheme
import com.example.fintee.ui.components.shared.ActionButton
import com.example.fintee.ui.components.shared.FinteeButtonVariant

// Plan:
// 1. Place `Header`, `BalanceDisplay`, and action buttons directly inside `FinteeScreenContainer` without `FinteeCard` so the parent mint gradient shows through.
// 2. Keep `FinteeCard` only on the lower content sections ("Your assets" and "Recent Activity").
// 3. Use consistent spacing tokens (`FinteeSpacing`) across all sections and cards.


data class QuickAction(
    val id: String,
    @DrawableRes val iconRes: Int,
    val label: String,
    val onClick: () -> Unit
)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {

    val sampleAccounts = remember {
        listOf(
            Account(id = "1", name = "Onchain Account 1", balance = "$4,250.00", isActive = true),
            Account(id = "2", name = "Savings Vault", balance = "$12,800.50", isActive = true),
            Account(id = "3", name = "M-Pesa Wallet", balance = "KES 45,000", isActive = true),
            Account(id = "4", name = "Archived Account", balance = "$0.00", isActive = false)
        )
    }

    val quickActions = listOf<QuickAction>(
        QuickAction("receive", R.drawable.ic_receive, "Receive", onClick = {}),
        QuickAction("swap", R.drawable.ic_swap, "Swap", onClick = {}),
        QuickAction("earn", R.drawable.ic_dollar_sign, "Earn", onClick = {}),
        QuickAction("more", R.drawable.ic_more, "More", onClick = {})
    )
    var selectedAccount by remember { mutableStateOf(sampleAccounts.first()) }

    FinteeScreenContainer(modifier = modifier) {
        // 1. Top Balance & Quick Actions (sits directly on the parent gradient)
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Header(
                accounts = sampleAccounts,
                selectedAccount = selectedAccount,
                onAccountSelected = { selectedAccount = it },
                unreadNotificationsCount = 100
            )

            Spacer(modifier = Modifier.height(12.dp))

            BalanceDisplay(
                amount = "2,450.00",
                yieldEarnings = "87.32",
                yieldPercentage = "12.3",
                currency = "USDC"
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(FinteeSpacing.ItemGap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FinteeButton(
                    iconRes = R.drawable.ic_add,
                    iconPosition = IconPosition.Left,
                    text = "Buy Crypto",
                    onClick = {},
                    modifier = Modifier.weight(1f)
                )
                FinteeButton(
                    iconRes = R.drawable.ic_arrow_top_right,
                    iconPosition = IconPosition.Left,
                    variant = FinteeButtonVariant.Secondary,
                    text = "Send Crypto",
                    onClick = {},
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))

//            Action Buttons:
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                quickActions.forEach { action ->
                    key(action.id) { // Equivalent to React's key={action.id}
                        ActionButton(
                            iconRes = action.iconRes,
                            label = action.label,
                            onClick = action.onClick
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))

        // 2. Your Assets Section
        Column(
            verticalArrangement = Arrangement.spacedBy(FinteeSpacing.ItemGap)
        ) {
            Text(
                text = "Your assets",
                style = MaterialTheme.typography.titleLarge
            )
            FinteeCard {
                Column(
                    modifier = Modifier.padding(FinteeSpacing.CardPadding),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    AssetRow(
                        symbol = "USDC",
                        name = "USDC Coin",
                        network = "Base",
                        balance = "2,450.00",
                        fiatValue = "$2,450.00"
                    )
                }
            }
        }

        // 3. Recent Activity Section
        Column(
            verticalArrangement = Arrangement.spacedBy(FinteeSpacing.ItemGap)
        ) {
            Text(
                text = "Recent Activity",
                style = MaterialTheme.typography.titleLarge
            )
            FinteeCard {
                Column(
                    modifier = Modifier.padding(FinteeSpacing.CardPadding),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    TransactionItem(
                        title = "Received USDC",
                        subtitle = "Today · 10:20 AM",
                        amount = "250.00 USDC",
                        isIncoming = true
                    )
                    TransactionItem(
                        title = "Sent USDC",
                        subtitle = "Yesterday · 10:20 AM",
                        amount = "50.00 USDC",
                        isIncoming = false
                    )
                }
            }
        }
    }
}
}

@Preview(showBackground = true, widthDp = 412, heightDp = 892)
@Composable
fun HomeScreenPreview() {
    FinteeTheme {
        HomeScreen()
    }
}
