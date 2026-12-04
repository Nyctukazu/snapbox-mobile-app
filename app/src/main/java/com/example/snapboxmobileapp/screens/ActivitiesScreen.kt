package com.example.snapboxmobileapp.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.snapboxmobileapp.data.local.ActivityListItem
import com.example.snapboxmobileapp.data.local.ActivityType
import com.example.snapboxmobileapp.data.local.AssetCondition
import com.example.snapboxmobileapp.data.local.AssetStatus
import com.example.snapboxmobileapp.ui.components.ActivityCard
import com.example.snapboxmobileapp.ui.components.FilterChips
import com.example.snapboxmobileapp.ui.theme.Accent
import com.example.snapboxmobileapp.ui.theme.Bg
import com.example.snapboxmobileapp.ui.theme.Border
import com.example.snapboxmobileapp.ui.theme.CapsText
import com.example.snapboxmobileapp.ui.theme.SnapBoxTheme
import com.example.snapboxmobileapp.ui.theme.SurfaceColor
import com.example.snapboxmobileapp.ui.theme.TextMuted
import com.example.snapboxmobileapp.ui.theme.TextPrimary

@Composable
fun ActivitiesScreen(
    viewModel: ActivitiesViewModel,
    onAssetClick: (Long) -> Unit,
    onCustodianClick: (Long) -> Unit,
    contentPadding: PaddingValues = PaddingValues()
) {
    val state by viewModel.uiState.collectAsState()

    ActivitiesContent(
        state = state,
        onSelectDay = viewModel::selectDay,
        onPreviousWeek = viewModel::previousWeek,
        onNextWeek = viewModel::nextWeek,
        onSelectFilter = viewModel::setFilter,
        onToggleSearch = viewModel::toggleSearch,
        onSearchQueryChange = viewModel::setSearchQuery,
        onLoadMore = viewModel::loadMore,
        onAssetClick = onAssetClick,
        onCustodianClick = onCustodianClick,
        contentPadding = contentPadding
    )
}

@Composable
fun ActivitiesContent(
    state: ActivitiesUiState,
    onSelectDay: (Int) -> Unit,
    onPreviousWeek: () -> Unit,
    onNextWeek: () -> Unit,
    onSelectFilter: (ActivityFilter) -> Unit,
    onToggleSearch: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onLoadMore: () -> Unit,
    onAssetClick: (Long) -> Unit,
    onCustodianClick: (Long) -> Unit,
    contentPadding: PaddingValues = PaddingValues()
) {
    val filters = ActivityFilter.entries
    val chipLabels = filters.map { it.label }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 16.dp,
            bottom = contentPadding.calculateBottomPadding() + 16.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CapsText("Activity", MaterialTheme.typography.headlineLarge, color = TextPrimary)

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (state.isSearchOpen) TextPrimary else Accent)
                        .border(
                            width = if (state.isSearchOpen) 1.5.dp else 0.dp,
                            color = if (state.isSearchOpen) Accent else Color.Transparent,
                            shape = CircleShape
                        )
                        .clickable(onClick = onToggleSearch),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (state.isSearchOpen) Icons.Default.Close else Icons.Default.Search,
                        contentDescription = if (state.isSearchOpen) "Close search" else "Search activities",
                        tint = if (state.isSearchOpen) Accent else Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        item {
            AnimatedVisibility(visible = state.isSearchOpen) {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = onSearchQueryChange,
                    placeholder = {
                        Text(
                            "Search asset, label, or custodian",
                            color = TextMuted,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(50),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SurfaceColor,
                        unfocusedContainerColor = SurfaceColor,
                        focusedBorderColor = Accent,
                        unfocusedBorderColor = Border.copy(alpha = 0.4f),
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        cursorColor = Accent
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = state.monthLabel,
                        color = TextPrimary,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.2.em
                        )
                    )
                    Text(
                        text = state.yearLabel,
                        color = Accent,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.15.em
                        )
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onPreviousWeek,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Previous week",
                            tint = TextPrimary
                        )
                    }
                    IconButton(
                        onClick = onNextWeek,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Next week",
                            tint = TextPrimary
                        )
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                state.weekDays.forEach { day ->
                    val selected = state.selectedDayKey == day.dayKey
                    DayPill(
                        day = day,
                        selected = selected,
                        onClick = { onSelectDay(day.dayKey) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        item {
            FilterChips(
                options = chipLabels,
                selectedIndex = filters.indexOf(state.filter),
                onSelect = { onSelectFilter(filters[it]) }
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CapsText(
                    text = if (state.selectedDayKey == null) "All Activity" else "Activity Log",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = TextPrimary
                )
                if (state.selectedDayKey != null) {
                    Text(
                        text = "Show all days",
                        color = TextPrimary,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.clickable { onSelectDay(state.selectedDayKey) }
                    )
                }
            }
        }

        if (state.items.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(SurfaceColor)
                        .border(1.dp, Border.copy(alpha = 0.35f), RoundedCornerShape(20.dp))
                        .padding(vertical = 28.dp, horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No activity recorded for this selection.",
                        color = TextMuted,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        } else {
            items(state.items, key = { it.id }) { activity ->
                ActivityCard(
                    item = activity,
                    onAssetClick = onAssetClick,
                    onCustodianClick = onCustodianClick
                )
            }
        }

        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Showing ${state.items.size} of ${state.total}",
                    color = TextMuted,
                    style = MaterialTheme.typography.bodyMedium
                )
                if (state.hasMore) {
                    Text(
                        text = "Load more",
                        color = TextPrimary,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.clickable(onClick = onLoadMore)
                    )
                }
            }
        }
    }
}

@Composable
private fun DayPill(
    day: CalendarDay,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(50)
    Column(
        modifier = modifier
            .height(66.dp)
            .clip(shape)
            .background(if (selected) SurfaceColor else SurfaceColor.copy(alpha = 0.65f))
            .then(if (selected) Modifier.border(1.5.dp, Accent, shape) else Modifier)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = day.dayOfWeekLabel,
            color = if (selected) TextPrimary else TextMuted,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 11.sp,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
            )
        )
        Text(
            text = day.dayOfMonth.toString(),
            color = if (selected) TextPrimary else TextMuted,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 15.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            )
        )
        if (day.hasActivities) {
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .clip(CircleShape)
                    .background(Accent)
            )
        } else {
            Spacer(modifier = Modifier.size(4.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ActivitiesContentPreview() {
    val now = System.currentTimeMillis()
    val sampleDays = listOf(
        CalendarDay("Mon", 30, 20261130, false),
        CalendarDay("Tue", 1, 20261201, false),
        CalendarDay("Wed", 2, 20261202, false),
        CalendarDay("Thu", 3, 20261203, true),
        CalendarDay("Fri", 4, 20261204, true),
        CalendarDay("Sat", 5, 20261205, true),
        CalendarDay("Sun", 6, 20261206, false)
    )
    val sampleItems = listOf(
        ActivityListItem(
            id = 1,
            type = ActivityType.LOG_IN,
            title = "LOG IN",
            occurredAt = now,
            note = null,
            assetId = null,
            assetName = null,
            assetLabelCode = null,
            assetStatus = null,
            assetCondition = null,
            assetLocation = null,
            assetCategoryName = null,
            holderId = null,
            holderFirstName = null,
            holderLastName = null,
            holderEmail = null,
            holderMinistry = null,
            holderContactNumber = null,
            holderAssetCount = null
        ),
        ActivityListItem(
            id = 2,
            type = ActivityType.ENCODED_ASSET,
            title = "ENCODED A NEW ASSET",
            occurredAt = now,
            note = null,
            assetId = 7,
            assetName = "DSLR Camera",
            assetLabelCode = "SAM-00129",
            assetStatus = AssetStatus.AVAILABLE,
            assetCondition = AssetCondition.GOOD,
            assetLocation = "Media Room",
            assetCategoryName = "Media",
            holderId = null,
            holderFirstName = null,
            holderLastName = null,
            holderEmail = null,
            holderMinistry = null,
            holderContactNumber = null,
            holderAssetCount = null
        ),
        ActivityListItem(
            id = 3,
            type = ActivityType.ADDED_CUSTODIAN,
            title = "ADDED A NEW CUSTODIAN",
            occurredAt = now,
            note = null,
            assetId = null,
            assetName = null,
            assetLabelCode = null,
            assetStatus = null,
            assetCondition = null,
            assetLocation = null,
            assetCategoryName = null,
            holderId = 1,
            holderFirstName = "Flora Mayumi",
            holderLastName = "Sakura",
            holderEmail = "floramsakura@gmail.com",
            holderMinistry = "Media Ministry",
            holderContactNumber = "0917 123 4567",
            holderAssetCount = 2
        )
    )

    SnapBoxTheme {
        ActivitiesContent(
            state = ActivitiesUiState(
                monthLabel = "DECEMBER",
                yearLabel = "2026",
                weekDays = sampleDays,
                selectedDayKey = 20261205,
                items = sampleItems,
                total = sampleItems.size
            ),
            onSelectDay = {},
            onPreviousWeek = {},
            onNextWeek = {},
            onSelectFilter = {},
            onToggleSearch = {},
            onSearchQueryChange = {},
            onLoadMore = {},
            onAssetClick = {},
            onCustodianClick = {}
        )
    }
}
