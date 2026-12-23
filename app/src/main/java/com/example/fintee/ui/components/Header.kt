package com.example.fintee.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fintee.R
import com.example.fintee.ui.theme.FinteeTheme

// Plan:
// 1. Add spacing between `AccountSelectorDropdown` and the trailing notification action.
// 2. Prevent text wrapping/clipping inside `ElevatedButton` using `maxLines = 1` and `TextOverflow.Ellipsis`.
// 3. Preserve original vector colors on `ic_green_circle` using `tint = Color.Unspecified`.
// 4. Configure `@Preview` with `widthDp = 412` so Android Studio renders at standard phone width.

@Composable
fun Header(
    account: String,
    @DrawableRes profilePic: Int? = null,
    unreadNotificationsCount: Int = 0,
    onProfileClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val avatarRes = profilePic ?: R.drawable.ic_account_circle

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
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
            accounts = listOf(Account(id = "1", name = account)),
            selectedAccount = Account(id = "1", name = account),
            onAccountSelected = {},
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(8.dp))
        BadgedBox(
           badge = {
                    if(unreadNotificationsCount > 0) {
                        Badge(
                            containerColor = MaterialTheme.colorScheme.error,
                            contentColor = MaterialTheme.colorScheme.onError
                        ) {
                            Text(
                                text = if(unreadNotificationsCount > 99) {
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
                    contentDescription = if(unreadNotificationsCount > 0) {
                        "$unreadNotificationsCount Notifications"
                    }else {
                        "Notifications"
                    },
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(35.dp)
                )
            }
        }
    }
}

data class Account(
    val id: String,
    val name: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountSelectorDropdown(
    accounts: List<Account>,
    selectedAccount: Account,
    onAccountSelected: (Account) -> Unit,
    modifier: Modifier = Modifier
) {
    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()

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
                tint = Color.Unspecified, // Keeps the green fill from your vector drawable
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
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_left),
                        contentDescription = "Arrow left",
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { showBottomSheet = false }
                    )
                    Text(
                        text = "Select an Account",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Icon(
                        painter = painterResource(id = R.drawable.ic_settings),
                        contentDescription = "Settings icon",
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 412)
@Composable
fun HeaderPreview() {
    FinteeTheme {
        Header(
            account = "Onchain Account 1",
            unreadNotificationsCount = 100,
            onProfileClick = {}
        )
    }
}
