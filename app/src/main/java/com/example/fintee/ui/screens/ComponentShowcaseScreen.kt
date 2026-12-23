package com.example.fintee.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fintee.ui.components.AssetRow
import com.example.fintee.ui.components.BalanceDisplay
import com.example.fintee.ui.components.shared.FinteeButton
import com.example.fintee.ui.components.FinteeCard
import com.example.fintee.ui.components.TransactionItem

@Composable
fun ComponentShowcaseScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            text = "Fintee Components",
            style = MaterialTheme.typography.headlineLarge
        )

//        Balance
        FinteeCard {
            Column(modifier = Modifier.padding(20.dp)) {
                BalanceDisplay(
                    amount = "2,450.00",
                    yieldPercentage = "12.2",
                    yieldEarnings = "21.22",
                    currency = "USDC"
                )

                Spacer(modifier = Modifier.height(20.dp))

                FinteeButton(
                    text = "Add Funds",
                    onClick = {}
                )
            }
        }

//        Assets
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Your assets",
                style = MaterialTheme.typography.titleLarge
            )
            FinteeCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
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

//        Transactions
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Recent Activity",
                style = MaterialTheme.typography.titleLarge
            )
            FinteeCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    TransactionItem(
                        title = "Received USDC",
                        subtitle = "Today · 10:20 AM ",
                        amount = "250.00 USDC",
                        isIncoming = true
                    )
                    TransactionItem(
                        title = "Sent USDC",
                        subtitle = "Yesterday · 10:20 AM ",
                        amount = "50.00 USDC",
                        isIncoming = false
                    )
                }
            }
        }
    }
}