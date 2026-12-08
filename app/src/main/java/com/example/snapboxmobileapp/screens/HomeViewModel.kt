package com.example.snapboxmobileapp.screens

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AssetStatusUi(
    val availableCount: Int = 60,
    val availablePct: Int = 50,
    val checkedOutCount: Int = 48,
    val checkedOutPct: Int = 40,
    val attentionCount: Int = 12,
    val attentionPct: Int = 10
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
    val location: String
)

data class ActivityUser(
    val initials: String,
    val name: String,
    val email: String,
    val details: String
)

data class ActivityAsset(
    val iconType: String,
    val title: String,
    val badge1: String,
    val badge1Color: String,
    val badge2: String,
    val badge2Color: String,
    val subtitle: String
)

data class RecentActivityItem(
    val time: String,
    val actionTitle: String,
    val user: ActivityUser? = null,
    val assets: List<ActivityAsset> = emptyList()
)

data class HomeUiState(
    val userName: String = "LAURENCE",
    val roles: List<String> = listOf("IT Support", "Admin"),
    val totalAssets: Int = 120,
    val availableAssets: Int = 60,
    val checkedOutAssets: Int = 48,
    val needsAttentionAssets: Int = 12,
    val auditCoveragePercent: Int = 82,
    val auditHeatmap: List<List<Float>> = listOf(
        listOf(0.2f, 0.7f, 0.3f, 0.8f, 0.6f, 0.2f, 0.9f, 0.4f, 0.7f, 0.8f),
        listOf(0.6f, 0.4f, 0.8f, 0.2f, 0.7f, 0.9f, 0.3f, 0.6f, 0.4f, 0.9f),
        listOf(0.3f, 0.8f, 0.6f, 0.7f, 0.2f, 0.4f, 0.8f, 0.7f, 0.9f, 0.6f)
    ),
    val assetStatus: AssetStatusUi = AssetStatusUi(),
    val assetUtilization: AssetUtilizationUi = AssetUtilizationUi(),
    val verificationDueItems: List<VerificationDueItem> = listOf(
        VerificationDueItem("Studio A", 5, 0.7f),
        VerificationDueItem("IT Storage", 4, 0.55f),
        VerificationDueItem("Edit Suite 2", 3, 0.4f)
    ),
    val approachingVerificationCount: Int = 12,
    val needsAttentionItems: List<NeedsAttentionItem> = listOf(
        NeedsAttentionItem(
            iconType = "camera",
            title = "Sony FX3 Cinema Camera",
            badge1 = "Overdue",
            badge1Color = "red",
            badge2 = "Due 3d ago",
            badge2Color = "yellow",
            id = "AST-0142",
            location = "Studio A"
        ),
        NeedsAttentionItem(
            iconType = "tv",
            title = "Dell UltraSharp 27\"",
            badge1 = "Maintenance",
            badge1Color = "yellow",
            badge2 = "Unverified",
            badge2Color = "red",
            id = "AST-0089",
            location = "Edit Suite 2"
        )
    ),
    val selectedActivityTab: Int = 0,
    val recentActivities: List<RecentActivityItem> = listOf(
        RecentActivityItem(
            time = "10:24 AM",
            actionTitle = "CHECKED OUT",
            user = ActivityUser(
                initials = "LC",
                name = "Laurence Cruz",
                email = "laurence@snapbox.io",
                details = "IT Support • Studio A"
            ),
            assets = listOf(
                ActivityAsset(
                    iconType = "camera",
                    title = "Sony A7S III",
                    badge1 = "Checked Out",
                    badge1Color = "orange",
                    badge2 = "Due Fri",
                    badge2Color = "yellow",
                    subtitle = "AST-0104 • Studio A"
                )
            )
        ),
        RecentActivityItem(
            time = "Yesterday",
            actionTitle = "VERIFIED",
            user = null,
            assets = listOf(
                ActivityAsset(
                    iconType = "phone",
                    title = "iPhone 15 Pro",
                    badge1 = "Available",
                    badge1Color = "green",
                    badge2 = "Verified",
                    badge2Color = "gray",
                    subtitle = "AST-0211 • IT Storage"
                )
            )
        )
    )
)

/**
 * Holds UI state and tab selection for [HomeScreen].
 */
class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun selectActivityTab(tab: Int) {
        _uiState.update { it.copy(selectedActivityTab = tab) }
    }
}
