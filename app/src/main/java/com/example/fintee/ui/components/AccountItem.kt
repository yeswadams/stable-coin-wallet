package com.example.fintee.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.example.fintee.R
import com.example.fintee.ui.theme.FinteeTheme

// Plan:
// 1. Track menu visibility locally with `menuExpanded`.
// 2. Wrap the trailing `IconButton` in a `Box` so `DropdownMenu` anchors directly to the three dots.
// 3. Render all menu trailing icons using `@DrawableRes` and `painterResource(R.drawable.*)` to avoid `material-icons-extended`.
// 4. Expose individual action callbacks for Details, Rename, Addresses, Pin, and Hide.

@Composable
fun AccountItem(
    icon: Painter,
    accountName: String,
    address: String,
    isActive: Boolean,
    onClick: () -> Unit,
    onAccountDetailsClick: () -> Unit = {},
    onRenameClick: () -> Unit = {},
    onAddressesClick: () -> Unit = {},
    onPinToTopClick: () -> Unit = {},
    onHideAccountClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // Controls visibility of the overflow DropdownMenu
    var menuExpanded by remember { mutableStateOf(false) }

    val backgroundColor = if (isActive) {
        MaterialTheme.colorScheme.secondaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceContainerLow
    }

    val interactionSource = remember { MutableInteractionSource() }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = backgroundColor
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    role = Role.Button,
                    onClick = onClick
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(Modifier.width(16.dp))

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            MaterialTheme.colorScheme.primaryContainer,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = accountName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = address,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.MiddleEllipsis,
                            softWrap = true

                        )
                        Icon(
                            painter = painterResource(R.drawable.ic_copy),
                            contentDescription = "Copy address",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(Modifier.width(8.dp))
            }

            // Anchor Box for the IconButton and its DropdownMenu
            Box {
                IconButton(onClick = { menuExpanded = true }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_more_vert),
                        contentDescription = "More options for $accountName",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                AccountActionMenu(
                    expanded = menuExpanded,
                    onDismissRequest = { menuExpanded = false },
                    onAccountDetailsClick = {
                        menuExpanded = false
                        onAccountDetailsClick()
                    },
                    onRenameClick = {
                        menuExpanded = false
                        onRenameClick()
                    },
                    onAddressesClick = {
                        menuExpanded = false
                        onAddressesClick()
                    },
                    onPinToTopClick = {
                        menuExpanded = false
                        onPinToTopClick()
                    },
                    onHideAccountClick = {
                        menuExpanded = false
                        onHideAccountClick()
                    }
                )
            }
        }
    }
}

@Composable
private fun AccountActionMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    onAccountDetailsClick: () -> Unit,
    onRenameClick: () -> Unit,
    onAddressesClick: () -> Unit,
    onPinToTopClick: () -> Unit,
    onHideAccountClick: () -> Unit
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        // Shifts menu slightly left so it aligns cleanly beside the three-dots button
        offset = DpOffset(x = (-12).dp, y = 0.dp),
        shape = RoundedCornerShape(14.dp),
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier.width(230.dp)
    ) {
        AccountMenuItem(
            label = "Account details",
            iconRes = R.drawable.ic_description, // Replace with your drawable name
            onClick = onAccountDetailsClick
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

        AccountMenuItem(
            label = "Rename",
            iconRes = R.drawable.ic_edit, // Replace with your drawable name
            onClick = onRenameClick
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

        AccountMenuItem(
            label = "Addresses",
            iconRes = R.drawable.ic_qr_code, // Replace with your drawable name
            onClick = onAddressesClick
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

        AccountMenuItem(
            label = "Pin to top",
            iconRes = R.drawable.ic_push_pin, // Replace with your drawable name
            onClick = onPinToTopClick
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

        AccountMenuItem(
            label = "Hide account",
            iconRes = R.drawable.ic_visibility_off, // Replace with your drawable name
            onClick = onHideAccountClick
        )
    }
}

@Composable
private fun AccountMenuItem(
    label: String,
    @DrawableRes iconRes: Int,
    onClick: () -> Unit
) {
    DropdownMenuItem(
        text = {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        trailingIcon = {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        },
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        onClick = onClick
    )
}

@Preview(showBackground = true, widthDp = 420, heightDp = 520)
@Composable
private fun AccountItemPreview() {
    FinteeTheme {
        Box(modifier = Modifier.size(width = 420.dp, height = 520.dp)) {
            AccountItem(
                icon = painterResource(R.drawable.ic_account_circle),
                accountName = "Account 1",
                address = "0x71C7656EC7ab88b098defB751B7401B5f6d8976F",
                isActive = true,
                onClick = {},
                modifier = Modifier.fillMaxWidth()
            )
            AccountItem(
                icon = painterResource(R.drawable.ic_account_circle),
                accountName = "Account 2",
                address = "0x71C7656EC7ab88b098defB751B7401B5f6d8976F",
                isActive = false,
                onClick = {},
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
