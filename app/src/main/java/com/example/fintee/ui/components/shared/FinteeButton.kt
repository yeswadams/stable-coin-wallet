package com.example.fintee.ui.components.shared

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fintee.R
import com.example.fintee.ui.theme.FinteeTheme

enum class FinteeButtonVariant {
    Primary,
    Secondary
}

enum class IconPosition {
    Left,
    Right
}
@Composable
fun FinteeButton(
    text: String? = null,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: FinteeButtonVariant = FinteeButtonVariant.Primary,
    @DrawableRes iconRes: Int? = null,
    iconPosition: IconPosition = IconPosition.Left,
    enabled: Boolean = true
) {
    // container and content colors
    val buttonColors = when(variant) {
        FinteeButtonVariant.Primary -> ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        )

        FinteeButtonVariant.Secondary -> ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = RoundedCornerShape(14.dp),
        colors = buttonColors
    ) {

//        Left Icon rendering:
        if(iconRes != null && iconPosition == IconPosition.Left) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.IconSize)
            )
            Spacer(modifier = Modifier.width(ButtonDefaults.IconSpacing))
        }

//        Center
        if(text != null) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge
            )
        }


//        Right Icon rendering:
        if(iconRes != null && iconPosition == IconPosition.Right) {
            Spacer(modifier = Modifier.width(ButtonDefaults.IconSpacing))
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.IconSize)
            )
        }
    }
}

@Preview
@Composable
fun FinteeButtonPreview() {
    FinteeTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FinteeButton(
                text = "Test Button",
                onClick = {},
                modifier = Modifier.padding(12.dp),
                enabled = true
            )
            FinteeButton(
                text = "Deposit",
                iconRes = R.drawable.ic_arrow_down,
                iconPosition = IconPosition.Left,
                onClick = {}
            )

            // 3. Secondary with right icon
            FinteeButton(
                text = "Account Details",
                variant = FinteeButtonVariant.Secondary,
                iconRes = R.drawable.ic_arrow_down,
                iconPosition = IconPosition.Right,
                onClick = {}
            )
        }
    }
}