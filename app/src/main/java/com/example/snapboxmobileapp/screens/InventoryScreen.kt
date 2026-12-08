package com.example.snapboxmobileapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.snapboxmobileapp.data.local.AssetCondition
import com.example.snapboxmobileapp.data.local.AssetListItem
import com.example.snapboxmobileapp.data.local.AssetStatus
import com.example.snapboxmobileapp.ui.components.AssetCard
import com.example.snapboxmobileapp.ui.components.FilterChips
import com.example.snapboxmobileapp.ui.components.SegmentedTabs
import com.example.snapboxmobileapp.ui.components.TopBarWithSearchOverlay
import com.example.snapboxmobileapp.ui.theme.Accent
import com.example.snapboxmobileapp.ui.theme.Bg
import com.example.snapboxmobileapp.ui.theme.Border
import com.example.snapboxmobileapp.ui.theme.CapsText
import com.example.snapboxmobileapp.ui.theme.SnapBoxTheme
import com.example.snapboxmobileapp.ui.theme.SurfaceColor
import com.example.snapboxmobileapp.ui.theme.TextMuted
import com.example.snapboxmobileapp.ui.theme.TextPrimary

private fun AssetStatus.label() = when (this) {
    AssetStatus.AVAILABLE -> "Available"
    AssetStatus.CHECKED_OUT -> "Checked Out"
    AssetStatus.STORED -> "Stored"
    AssetStatus.UNUSABLE -> "Unusable"
}

@Composable
fun InventoryScreen(
    viewModel: InventoryViewModel,
    onOpenCustodians: () -> Unit,
    onAssetClick: (Long) -> Unit,
    contentPadding: PaddingValues = PaddingValues()
) {
    val state by viewModel.uiState.collectAsState()
    InventoryScreen(
        state = state,
        onOpenCustodians = onOpenCustodians,
        onAssetClick = onAssetClick,
        onFilterSelect = { viewModel.setFilter(it) },
        onLoadMore = { viewModel.loadMore() },
        contentPadding = contentPadding
    )
}

@Composable
fun InventoryScreen(
    state: InventoryUiState,
    onOpenCustodians: () -> Unit,
    onAssetClick: (Long) -> Unit,
    onFilterSelect: (AssetStatus?) -> Unit,
    onLoadMore: () -> Unit,
    contentPadding: PaddingValues = PaddingValues()
) {
    val filters: List<AssetStatus?> = listOf(null) + AssetStatus.entries
    val chipLabels = filters.map { it?.label() ?: "All" }
    val listState = rememberLazyListState()

    LaunchedEffect(Unit) {
        listState.scrollToItem(0)
    }

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize().background(Bg),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 16.dp,
            bottom = contentPadding.calculateBottomPadding() + 16.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            TopBarWithSearchOverlay(
                title = "Inventory",
                isSearchOpen = state.isSearchOpen,
                searchQuery = state.searchQuery,
                onToggleSearch = { viewModel.toggleSearch() },
                onSearchQueryChange = { viewModel.setSearchQuery(it) },
                placeholder = "Search asset by name, label, or location",
                showNotifications = false
            )
        }
        item {
            SegmentedTabs(
                options = listOf("Inventory", "Custodian"),
                selectedIndex = 0,
                onSelect = { if (it == 1) onOpenCustodians() }
            )
        }
        item {
            FilterChips(
                options = chipLabels,
                selectedIndex = filters.indexOf(state.filter),
                onSelect = { viewModel.setFilter(filters[it]) }
            )
        }
        item {
            CapsText("Assets", MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), color = TextPrimary)
        }
        items(state.items, key = { it.id }) { asset ->
            AssetCard(asset, onClick = { onAssetClick(asset.id) })
        }
        item {
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Showing ${state.items.size} of ${state.total}", color = TextMuted, style = MaterialTheme.typography.bodyMedium)
                if (state.hasMore) {
                    Text(
                        "Load more",
                        color = TextPrimary,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.clickable { viewModel.loadMore() }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun InventoryScreenPreview() {
    SnapBoxTheme {
        InventoryScreen(
            state = InventoryUiState(
                items = listOf(
                    AssetListItem(
                        id = 1,
                        name = "Samsung A53",
                        labelCode = "SAM-00012",
                        status = AssetStatus.CHECKED_OUT,
                        condition = AssetCondition.GOOD,
                        location = "Storage A",
                        categoryName = "Smartphone",
                        holderName = "Flora Mayumi"
                    ),
                    AssetListItem(
                        id = 2,
                        name = "Camera Tripod",
                        labelCode = "TRI-00019",
                        status = AssetStatus.AVAILABLE,
                        condition = AssetCondition.GOOD,
                        location = "Main Cabinet",
                        categoryName = "Camera",
                        holderName = null
                    ),
                    AssetListItem(
                        id = 3,
                        name = "Wireless Mic Set",
                        labelCode = "MIC-00005",
                        status = AssetStatus.STORED,
                        condition = AssetCondition.NEEDS_REPAIR,
                        location = "Warehouse",
                        categoryName = "Audio",
                        holderName = null
                    )
                ),
                total = 3,
                filter = null
            ),
            onOpenCustodians = {},
            onAssetClick = {},
            onFilterSelect = {},
            onLoadMore = {}
        )
    }
}
