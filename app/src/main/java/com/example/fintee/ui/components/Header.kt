package com.example.fintee.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fintee.R
import com.example.fintee.ui.theme.FinteeTheme
import kotlinx.coroutines.launch

// Plan:
// 1. Add `isActive` to `Account` so inactive accounts can be filtered out from the sheet.
// 2. Update `Header` to accept `accounts`, `selectedAccount`, and `onAccountSelected` instead of a single String.
// 3. Render the filtered active accounts in a `LazyColumn` inside `ModalBottomSheet` with selection state.
// 4. Dismiss the bottom sheet automatically when an account is tapped and update `HeaderPreview` with sample accounts.

data class Account(
    val id: String,
    val name: String,
    val balance: String = "",
    val isActive: Boolean = true
)

@Composable
fun Header(
    accounts: List<Account>,
    selectedAccount: Account,
    onAccountSelected: (Account) -> Unit,
    @DrawableRes profilePic: Int? = null,
    unreadNotificationsCount: Int = 0,
    onProfileClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onAccountSettingsClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val avatarRes = profilePic ?: R.drawable.ic_account_circle

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .background(color = Color.Transparent),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = avatarRes),
            contentDescription = "User Profile Avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .clickable(onClick = onProfileClick)
        )

        Spacer(modifier = Modifier.width(12.dp))

        AccountSelectorDropdown(
            accounts = accounts,
            selectedAccount = selectedAccount,
            onAccountSelected = onAccountSelected,
            onSettingsClick = onAccountSettingsClick,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(8.dp))

        BadgedBox(
            badge = {
                if (unreadNotificationsCount > 0) {
                    Badge(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ) {
                        Text(
                            text = if (unreadNotificationsCount > 99) {
                                "99+"
                            } else {
                                unreadNotificationsCount.toString()
                            }
                        )
                    }
                }
            }
        ) {
            IconButton(onClick = onNotificationClick) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_notification),
                    contentDescription = if (unreadNotificationsCount > 0) {
                        "$unreadNotificationsCount Notifications"
                    } else {
                        "Notifications"
                    },
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(35.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountSelectorDropdown(
    accounts: List<Account>,
    selectedAccount: Account,
    onAccountSelected: (Account) -> Unit,
    onSettingsClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden
    )
    val coroutineScope = rememberCoroutineScope()

    val dismissSheet: (onClosed: () -> Unit) -> Unit = { onClosed ->
        coroutineScope.launch {
            sheetState.hide()
        }.invokeOnCompletion {
            if(!sheetState.isVisible) {
                showBottomSheet = false
                onClosed()
            }
        }
    }

    // Filter to ensure only active accounts are shown in the sheet
    val activeAccounts = remember(accounts) {
        accounts.filter { it.isActive }
    }

    ElevatedButton(
        onClick = { showBottomSheet = true },
        modifier = modifier.height(48.dp),
        contentPadding = PaddingValues(horizontal = 12.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_green_circle),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(18.dp)
            )
            Text(
                text = selectedAccount.name,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 26.dp)
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_down),
                contentDescription = "Dropdown Arrow",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(20.dp)
            )
        }
    }

    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { dismissSheet {} },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_arrow_left),
                            contentDescription = "Close sheet",
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Text(
                        text = "Select an Account",
                        style = MaterialTheme.typography.titleMedium
                    )

                    IconButton(
                        onClick = {dismissSheet {onSettingsClick()}},
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_settings),
                            contentDescription = "Manage accounts",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Scrollable list of all active accounts
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(
                        items = activeAccounts,
                        key = { it.id }
                    ) { account ->
                        val isSelected = account.id == selectedAccount.id

                        ActiveAccountRow(
                            account = account,
                            isSelected = isSelected,
                            onClick = {
                                onAccountSelected(account)
                                showBottomSheet = false
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ActiveAccountRow(
    account: Account,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_green_circle),
                    contentDescription = "Active status",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(16.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = account.name,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (account.balance.isNotEmpty()) {
                        Text(
                            text = account.balance,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (isSelected) {
                Text(
                    text = "Active",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 412)
@Composable
fun HeaderPreview() {
    val sampleAccounts = remember {
        listOf(
            Account(id = "1", name = "Onchain Account 1", balance = "$4,250.00", isActive = true),
            Account(id = "2", name = "Savings Vault", balance = "$12,800.50", isActive = true),
            Account(id = "3", name = "M-Pesa Wallet", balance = "KES 45,000", isActive = true),
            Account(id = "4", name = "Archived Account", balance = "$0.00", isActive = false)
        )
    }
    var selectedAccount by remember { mutableStateOf(sampleAccounts.first()) }

    FinteeTheme {
        Header(
            accounts = sampleAccounts,
            selectedAccount = selectedAccount,
            onAccountSelected = { selectedAccount = it },
            unreadNotificationsCount = 100
        )
    }
}
