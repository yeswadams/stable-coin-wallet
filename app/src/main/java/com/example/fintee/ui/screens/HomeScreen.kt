package com.example.fintee.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fintee.ui.theme.FinteeTheme
import com.example.fintee.ui.components.*

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(8.dp)
    ) {
//        Balance
        FinteeCard {
            Column(modifier = Modifier.padding(20.dp)) {
                BalanceDisplay(
                    amount = "2,450.00",
                    currency = "USDC"
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(space) {
                    FinteeButton(
                        text = "Buy Crypto",
                        onClick = {}
                    )
                    FinteeButton(
                        text = "Add Funds",
                        onClick = {}
                    )
                }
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

@Preview(showBackground = true, widthDp = 320, heightDp = 520)
@Composable
fun HomeScreenPreview() {
    FinteeTheme{
        HomeScreen()
    }
}
