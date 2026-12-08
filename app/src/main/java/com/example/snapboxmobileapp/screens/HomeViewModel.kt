package com.example.snapboxmobileapp.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.snapboxmobileapp.data.local.AppDatabase
import com.example.snapboxmobileapp.data.local.AssetCondition
import com.example.snapboxmobileapp.data.local.AssetListItem
import com.example.snapboxmobileapp.data.local.AssetStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class AssetStatusUi(
    val availableCount: Int = 0,
    val availablePct: Int = 0,
    val checkedOutCount: Int = 0,
    val checkedOutPct: Int = 0,
    val attentionCount: Int = 0,
    val attentionPct: Int = 0
)

data class MonthlyBarUi(
    val month: String,
    val percentage: String,
    val heightFraction: Float,
    val isHighlighted: Boolean = false
)

data class AssetUtilizationUi(
    val averageUtilization: Int = 68,
    val vsOctText: String = "+6% vs Oct",
    val monthlyBars: List<MonthlyBarUi> = listOf(
        MonthlyBarUi("Jun", "58%", 0.58f),
        MonthlyBarUi("Jul", "64%", 0.64f),
        MonthlyBarUi("Aug", "61%", 0.61f),
        MonthlyBarUi("Sep", "70%", 0.70f),
        MonthlyBarUi("Oct", "68%", 0.68f),
        MonthlyBarUi("Nov", "74%", 0.74f, isHighlighted = true)
    )
)

data class VerificationDueItem(
    val room: String,
    val count: Int,
    val progress: Float
)

data class NeedsAttentionItem(
    val iconType: String,
    val title: String,
    val badge1: String,
    val badge1Color: String,
    val badge2: String,
    val badge2Color: String,
    val id: String,
    val location: String,
    val assetId: Long? = null
)

data class ActivityUser(
    val initials: String,
    val name: String,
    val email: String,
    val details: String,
    val holderId: Long? = null
)

data class ActivityAsset(
    val iconType: String,
    val title: String,
    val badge1: String,
    val badge1Color: String,
    val badge2: String,
    val badge2Color: String,
    val subtitle: String,
    val assetId: Long? = null
)

data class RecentActivityItem(
    val time: String,
    val actionTitle: String,
    val user: ActivityUser? = null,
    val assets: List<ActivityAsset> = emptyList()
)

data class HomeUiState(
    val userName: String = "LAURENCE",
    val roles: List<String> = listOf("Inventory Manager", "Assignment Officer", "Super Admin"),
    val totalAssets: Int = 0,
    val availableAssets: Int = 0,
    val checkedOutAssets: Int = 0,
    val needsAttentionAssets: Int = 0,
    val auditCoveragePercent: Int = 0,
    val auditHeatmap: List<List<Float>> = listOf(
        listOf(0.2f, 0.7f, 0.3f, 0.8f, 0.6f, 0.2f, 0.9f, 0.4f, 0.7f, 0.8f),
        listOf(0.6f, 0.4f, 0.8f, 0.2f, 0.7f, 0.9f, 0.3f, 0.6f, 0.4f, 0.9f),
        listOf(0.3f, 0.8f, 0.6f, 0.7f, 0.2f, 0.4f, 0.8f, 0.7f, 0.9f, 0.6f)
    ),
    val assetStatus: AssetStatusUi = AssetStatusUi(),
    val assetUtilization: AssetUtilizationUi = AssetUtilizationUi(),
    val verificationDueItems: List<VerificationDueItem> = emptyList(),
    val approachingVerificationCount: Int = 0,
    val needsAttentionItems: List<NeedsAttentionItem> = emptyList(),
    val selectedActivityTab: Int = 0,
    val recentActivities: List<RecentActivityItem> = emptyList(),
    val searchQuery: String = "",
    val isSearchOpen: Boolean = false
)

private data class HomeFilterState(
    val selectedTab: Int,
    val searchQuery: String,
    val isSearchOpen: Boolean
)

private fun isToday(timestamp: Long): Boolean {
    val now = Calendar.getInstance()
    val time = Calendar.getInstance().apply { timeInMillis = timestamp }
    return now.get(Calendar.YEAR) == time.get(Calendar.YEAR) &&
           now.get(Calendar.DAY_OF_YEAR) == time.get(Calendar.DAY_OF_YEAR)
}

private fun isYesterday(timestamp: Long): Boolean {
    val yesterday = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
    val time = Calendar.getInstance().apply { timeInMillis = timestamp }
    return yesterday.get(Calendar.YEAR) == time.get(Calendar.YEAR) &&
           yesterday.get(Calendar.DAY_OF_YEAR) == time.get(Calendar.DAY_OF_YEAR)
}

/**
 * Holds UI state and tab selection for [HomeScreen], populated directly from Room Database.
 */
class HomeViewModel(db: AppDatabase? = null) : ViewModel() {

    private val fallbackState = MutableStateFlow(HomeUiState())
    private val selectedTab = MutableStateFlow(0)
    private val searchQuery = MutableStateFlow("")
    private val isSearchOpen = MutableStateFlow(false)

    private val filterState = combine(selectedTab, searchQuery, isSearchOpen) { tab, q, open ->
        HomeFilterState(tab, q, open)
    }

    val uiState: StateFlow<HomeUiState> = if (db == null) {
        fallbackState.asStateFlow()
    } else {
        combine(
            db.assetDao().observeListItems(),
            db.assetDao().observeAll(),
            db.activityDao().observeActivities(),
            filterState
        ) { assetItems, allAssets, activities, filter ->
            val totalAssets = assetItems.size
            val availableAssets = assetItems.count { it.status == AssetStatus.AVAILABLE }
            val checkedOutAssets = assetItems.count { it.status == AssetStatus.CHECKED_OUT }
            val needsAttentionAssets = assetItems.count {
                it.status == AssetStatus.UNUSABLE ||
                it.condition == AssetCondition.NEEDS_REPAIR ||
                it.condition == AssetCondition.DAMAGED
            }

            val availPct = if (totalAssets > 0) (availableAssets * 100) / totalAssets else 0
            val checkedPct = if (totalAssets > 0) (checkedOutAssets * 100) / totalAssets else 0
            val attentionPct = if (totalAssets > 0) (needsAttentionAssets * 100) / totalAssets else 0

            val statusUi = AssetStatusUi(
                availableCount = availableAssets,
                availablePct = availPct,
                checkedOutCount = checkedOutAssets,
                checkedOutPct = checkedPct,
                attentionCount = needsAttentionAssets,
                attentionPct = attentionPct
            )

            // Audit Coverage metrics
            val ninetyDaysAgo = System.currentTimeMillis() - (90L * 24 * 60 * 60 * 1000)
            val verifiedInLast90Days = allAssets.count { it.lastVerifiedAt != null && it.lastVerifiedAt >= ninetyDaysAgo }
            val auditCoverage = if (totalAssets > 0) (verifiedInLast90Days * 100) / totalAssets else 82

            // Verification Due by Room / Location
            val locationGroups = assetItems.groupBy { it.location ?: "Storage" }
            val verificationDue = locationGroups.map { (loc, items) ->
                val verifiedCount = items.count { asset ->
                    val full = allAssets.find { it.id == asset.id }
                    full?.lastVerifiedAt != null && full.lastVerifiedAt >= ninetyDaysAgo
                }
                VerificationDueItem(
                    room = loc,
                    count = items.size,
                    progress = if (items.isNotEmpty()) verifiedCount.toFloat() / items.size else 0f
                )
            }.take(3)

            // Needs Attention list sourced from Room DB
            val attentionList = assetItems.filter {
                it.status == AssetStatus.UNUSABLE ||
                it.condition == AssetCondition.NEEDS_REPAIR ||
                it.condition == AssetCondition.DAMAGED ||
                it.status == AssetStatus.CHECKED_OUT
            }.take(5).map { item ->
                val b1 = when {
                    item.status == AssetStatus.UNUSABLE -> "Unusable"
                    item.condition == AssetCondition.DAMAGED -> "Damaged"
                    item.condition == AssetCondition.NEEDS_REPAIR -> "Needs Repair"
                    else -> "Checked Out"
                }
                val b1Color = when {
                    item.status == AssetStatus.UNUSABLE || item.condition == AssetCondition.DAMAGED -> "red"
                    item.condition == AssetCondition.NEEDS_REPAIR -> "yellow"
                    else -> "orange"
                }
                NeedsAttentionItem(
                    iconType = when {
                        item.categoryName?.contains("Media", ignoreCase = true) == true -> "camera"
                        item.categoryName?.contains("Music", ignoreCase = true) == true -> "tv"
                        else -> "phone"
                    },
                    title = item.name,
                    badge1 = b1,
                    badge1Color = b1Color,
                    badge2 = item.holderName ?: item.status.name.lowercase().replaceFirstChar { it.uppercase() },
                    badge2Color = if (item.holderName != null) "yellow" else "green",
                    id = item.labelCode ?: "AST-${item.id}",
                    location = item.location ?: "Main Storage",
                    assetId = item.id
                )
            }

            // Recent Activity logs sourced from Room DB
            val timeFormat = SimpleDateFormat("h:mm a", Locale.getDefault())
            val recentList = activities.take(10).map { act ->
                val timeStr = if (isToday(act.occurredAt)) {
                    timeFormat.format(Date(act.occurredAt))
                } else if (isYesterday(act.occurredAt)) {
                    "Yesterday"
                } else {
                    SimpleDateFormat("MMM d", Locale.getDefault()).format(Date(act.occurredAt))
                }

                val user = if (act.holderFirstName != null) {
                    ActivityUser(
                        initials = buildString {
                            if (!act.holderFirstName.isNullOrEmpty()) append(act.holderFirstName.first())
                            if (!act.holderLastName.isNullOrEmpty()) append(act.holderLastName.first())
                        }.uppercase(),
                        name = "${act.holderFirstName} ${act.holderLastName.orEmpty()}".trim(),
                        email = act.holderEmail ?: "",
                        details = "${act.holderMinistry ?: "Custodian"} • ${act.assetLocation ?: "On site"}",
                        holderId = act.holderId
                    )
                } else null

                val assets = if (act.assetName != null) {
                    listOf(
                        ActivityAsset(
                            iconType = when {
                                act.assetCategoryName?.contains("Media", ignoreCase = true) == true -> "camera"
                                act.assetCategoryName?.contains("Music", ignoreCase = true) == true -> "tv"
                                else -> "phone"
                            },
                            title = act.assetName,
                            badge1 = act.assetStatus?.name?.lowercase()?.replaceFirstChar { it.uppercase() } ?: "Available",
                            badge1Color = if (act.assetStatus == AssetStatus.CHECKED_OUT) "orange" else "green",
                            badge2 = act.assetCondition?.name?.lowercase()?.replaceFirstChar { it.uppercase() } ?: "Good",
                            badge2Color = "yellow",
                            subtitle = "${act.assetLabelCode ?: "AST-${act.assetId}"} • ${act.assetLocation ?: "Storage"}",
                            assetId = act.assetId
                        )
                    )
                } else emptyList()

                RecentActivityItem(
                    time = timeStr,
                    actionTitle = act.title,
                    user = user,
                    assets = assets
                )
            }

            HomeUiState(
                userName = "LAURENCE",
                roles = listOf("Inventory Manager", "Assignment Officer", "Super Admin"),
                totalAssets = totalAssets,
                availableAssets = availableAssets,
                checkedOutAssets = checkedOutAssets,
                needsAttentionAssets = needsAttentionAssets,
                auditCoveragePercent = auditCoverage,
                assetStatus = statusUi,
                verificationDueItems = if (verificationDue.isNotEmpty()) verificationDue else listOf(
                    VerificationDueItem("Media Room", totalAssets, 0.8f)
                ),
                approachingVerificationCount = needsAttentionAssets,
                needsAttentionItems = attentionList,
                selectedActivityTab = filter.selectedTab,
                recentActivities = recentList,
                searchQuery = filter.searchQuery,
                isSearchOpen = filter.isSearchOpen
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())
    }

    fun selectActivityTab(tab: Int) {
        selectedTab.value = tab
        if (fallbackState.value.selectedActivityTab != tab) {
            fallbackState.update { it.copy(selectedActivityTab = tab) }
        }
    }

    fun toggleSearch() {
        val next = !isSearchOpen.value
        isSearchOpen.value = next
        if (!next) searchQuery.value = ""
        fallbackState.update { current ->
            val nextState = !current.isSearchOpen
            current.copy(
                isSearchOpen = nextState,
                searchQuery = if (nextState) current.searchQuery else ""
            )
        }
    }

    fun setSearchQuery(query: String) {
        searchQuery.value = query
        fallbackState.update { it.copy(searchQuery = query) }
    }
}
