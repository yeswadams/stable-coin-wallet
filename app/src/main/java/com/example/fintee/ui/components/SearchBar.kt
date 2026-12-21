package com.example.fintee.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExpandedFullScreenSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fintee.R
import com.example.fintee.ui.theme.FinteeTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleSearchBar(
    textFieldState: TextFieldState,
    onSearch: (String) -> Unit,
    searchResults: List<String>,
    modifier: Modifier = Modifier
) {
    val searchBarState = rememberSearchBarState()
    val scope = rememberCoroutineScope()

    // Reusable InputField shared between the collapsed bar and the expanded full-screen view
    val inputField = @Composable {
        SearchBarDefaults.InputField(
            searchBarState = searchBarState,
            textFieldState = textFieldState,
            onSearch = { query ->
                onSearch(query)
                scope.launch { searchBarState.animateToCollapsed() }
            },
            placeholder = { Text("Search accounts or addresses") },
            leadingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_search),
                    contentDescription = "Search"
                )
            },
            trailingIcon = {
                if (textFieldState.text.isNotEmpty()) {
                    IconButton(onClick = { textFieldState.clearText() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_close),
                            contentDescription = "Clear search"
                        )
                    }
                }
            }
        )
    }

    // Collapsed search bar rendered inline on the screen
    SearchBar(
        state = searchBarState,
        inputField = inputField,
        modifier = modifier.fillMaxWidth()
    )

    // Full-screen overlay displayed when the user taps the search bar
    ExpandedFullScreenSearchBar(
        state = searchBarState,
        inputField = inputField
    ) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            searchResults.forEach { result ->
                ListItem(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            textFieldState.edit { replace(0, length, result) }
                            onSearch(result)
                            scope.launch { searchBarState.animateToCollapsed() }
                        }
                ) {
                    // Trailing lambda replaces the deprecated headlineContent parameter
                    Text(text = result)
                }
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 420)
@Composable
private fun SimpleSearchBarPreview() {
    FinteeTheme {
        SimpleSearchBar(
            textFieldState = rememberTextFieldState(),
            onSearch = {},
            searchResults = listOf("Main Savings", "ETH Vault", "M-Pesa Escrow"),
            modifier = Modifier.padding(16.dp)
        )
    }
}
