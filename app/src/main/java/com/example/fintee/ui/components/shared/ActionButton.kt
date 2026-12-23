package com.example.fintee.ui.components.shared

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.fintee.R
import com.example.fintee.ui.theme.FinteeTheme

// Plan:
// 1. Create a standalone `ActionButton` composable with a circular icon surface on top and a descriptive label underneath.
// 2. Make styling parameters (`containerColor`, `iconColor`, `buttonSize`, `shape`, `enabled`) optional with sensible defaults.
// 3. Apply `onClick` directly to `Surface` so the icon circle gets clean ripple feedback while remaining compact.
// 4. Provide a multi-item `Row` preview to demonstrate how quick actions align side-by-side.

@Composable
fun ActionButton(
    @DrawableRes iconRes: Int,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    buttonSize: Dp = 52.dp,
    iconSize: Dp = 22.dp,
    shape: Shape = CircleShape,
    containerColor: Color = Color.White,
    iconColor: Color = MaterialTheme.colorScheme.primary,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            onClick = onClick,
            enabled = enabled,
            shape = shape,
            color = if (enabled) containerColor else containerColor.copy(alpha = 0.5f),
            border = BorderStroke(1.dp, borderColor),
            shadowElevation = 1.dp,
            modifier = Modifier.size(buttonSize)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = label,
                    tint = if (enabled) iconColor else iconColor.copy(alpha = 0.4f),
                    modifier = Modifier.size(iconSize)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = if (enabled) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
            },
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ActionButtonPreview() {
    FinteeTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            ActionButton(
                iconRes = R.drawable.ic_add,
                label = "Buy",
                onClick = {}
            )
            ActionButton(
                iconRes = R.drawable.ic_arrow_top_right,
                label = "Send",
                onClick = {}
            )
            ActionButton(
                iconRes = R.drawable.ic_arrow_down,
                label = "Receive",
                onClick = {}
            )
        }
    }
}
