package com.example.snapboxmobileapp.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.ui.platform.LocalContext
import com.example.snapboxmobileapp.data.local.AssetStatus
import com.example.snapboxmobileapp.ui.components.SegmentedTabs
import com.example.snapboxmobileapp.ui.components.TopBarWithSearchOverlay
import com.example.snapboxmobileapp.ui.theme.Accent
import com.example.snapboxmobileapp.ui.theme.Bg
import com.example.snapboxmobileapp.ui.theme.Border
import com.example.snapboxmobileapp.ui.theme.CapsText
import com.example.snapboxmobileapp.ui.theme.ErrorColor
import com.example.snapboxmobileapp.ui.theme.IconTile
import com.example.snapboxmobileapp.ui.theme.PassColor
import com.example.snapboxmobileapp.ui.theme.SnapBoxTheme
import com.example.snapboxmobileapp.ui.theme.SurfaceColor
import com.example.snapboxmobileapp.ui.theme.TextMuted
import com.example.snapboxmobileapp.ui.theme.TextPrimary
import com.example.snapboxmobileapp.ui.theme.WarnColor

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel = viewModel(),
    onNavigateToInventory: ((AssetStatus?) -> Unit)? = null,
    onNavigateToActivities: (() -> Unit)? = null,
    onAssetClick: ((Long) -> Unit)? = null,
    onCustodianClick: ((Long) -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues()
) {
    val uiState by homeViewModel.uiState.collectAsState()
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    LaunchedEffect(Unit) {
        scrollState.scrollTo(0)
    }

    BackHandler {
        (context as? Activity)?.finish()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = contentPadding.calculateTopPadding() + 16.dp,
                    bottom = contentPadding.calculateBottomPadding() + 16.dp
                ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Bar Header with Overlay Search
            TopBarWithSearchOverlay(
                title = "Home",
                isSearchOpen = uiState.isSearchOpen,
                searchQuery = uiState.searchQuery,
                onToggleSearch = { homeViewModel.toggleSearch() },
                onSearchQueryChange = { homeViewModel.setSearchQuery(it) },
                placeholder = "Search ID, Asset, Person"
            )

            // Greeting & Role Badges
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                CapsText(
                    text = "GOOD MORNING, ${uiState.userName}",
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextPrimary
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    uiState.roles.forEachIndexed { index, role ->
                        val isPrimaryRole = index == 0
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(if (isPrimaryRole) TextPrimary else SurfaceColor)
                                .then(
                                    if (isPrimaryRole) Modifier.border(1.dp, Accent, RoundedCornerShape(50))
                                    else Modifier.border(1.dp, Border.copy(alpha = 0.3f), RoundedCornerShape(50))
                                )
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = role,
                                color = if (isPrimaryRole) Accent else TextPrimary,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                        }
                    }
                }
            }

            // 2x2 Stats Grid
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "Total Assets",
                        value = uiState.totalAssets.toString(),
                        onClick = { onNavigateToInventory?.invoke(null) }
                    )
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "Available",
                        value = uiState.availableAssets.toString(),
                        onClick = { onNavigateToInventory?.invoke(AssetStatus.AVAILABLE) }
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "Checked Out",
                        value = uiState.checkedOutAssets.toString(),
                        onClick = { onNavigateToInventory?.invoke(AssetStatus.CHECKED_OUT) }
                    )
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "Needs Attention",
                        value = uiState.needsAttentionAssets.toString(),
                        warningIcon = true,
                        onClick = { onNavigateToInventory?.invoke(AssetStatus.UNUSABLE) }
                    )
                }
            }

            // Quick Actions
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                CapsText(
                    text = "Quick Actions",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickActionCard(
                        modifier = Modifier.weight(1f),
                        title = "Manage Labels",
                        icon = Icons.Default.Edit,
                        onClick = { onNavigateToInventory?.invoke(null) }
                    )
                    QuickActionCard(
                        modifier = Modifier.weight(1f),
                        title = "Export Reports",
                        icon = Icons.Default.FileUpload,
                        onClick = { onNavigateToActivities?.invoke() }
                    )
                    QuickActionCard(
                        modifier = Modifier.weight(1f),
                        title = "Admin Mode",
                        icon = Icons.Default.AdminPanelSettings,
                        isHighlighted = true,
                        onClick = {}
                    )
                }
            }

            // Audit Coverage Card
            HomeCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CapsText(
                        text = "Audit Coverage",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Text(
                        text = "${uiState.auditCoveragePercent}%",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "of assets verified in the last 90 days",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("10 weeks ago", style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp), color = TextMuted)
                        Text("This week", style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp), color = TextMuted)
                    }

                    // Heatmap Grid
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        for (row in uiState.auditHeatmap) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                for (intensity in row) {
                                    val boxColor = when {
                                        intensity > 0.7f -> Accent
                                        intensity > 0.5f -> Accent.copy(alpha = 0.65f)
                                        intensity > 0.3f -> Accent.copy(alpha = 0.35f)
                                        else -> Border.copy(alpha = 0.2f)
                                    }
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(20.dp)
                                            .clip(RoundedCornerShape(3.dp))
                                            .background(boxColor)
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Less", style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp), color = TextMuted)
                        Spacer(modifier = Modifier.width(4.dp))
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Border.copy(alpha = 0.2f), RoundedCornerShape(2.dp))
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Accent.copy(alpha = 0.35f), RoundedCornerShape(2.dp))
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Accent.copy(alpha = 0.65f), RoundedCornerShape(2.dp))
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Accent, RoundedCornerShape(2.dp))
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("More", style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp), color = TextMuted)
                    }
                }
            }

            // Asset Status Card
            HomeCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CapsText(
                            text = "Asset Status",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "Current",
                            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                            color = TextMuted
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Donut Chart
                        Box(
                            modifier = Modifier.size(130.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            val status = uiState.assetStatus
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val strokeWidth = 16.dp.toPx()
                                val availSweep = 360f * (status.availablePct / 100f)
                                val checkedSweep = 360f * (status.checkedOutPct / 100f)
                                val attentionSweep = 360f * (status.attentionPct / 100f)

                                // Available -> PassColor
                                drawArc(
                                    color = PassColor,
                                    startAngle = -90f,
                                    sweepAngle = availSweep,
                                    useCenter = false,
                                    style = Stroke(strokeWidth, cap = StrokeCap.Round)
                                )
                                // Checked out -> Accent
                                drawArc(
                                    color = Accent,
                                    startAngle = -90f + availSweep,
                                    sweepAngle = checkedSweep,
                                    useCenter = false,
                                    style = Stroke(strokeWidth, cap = StrokeCap.Round)
                                )
                                // Attention -> ErrorColor
                                drawArc(
                                    color = ErrorColor,
                                    startAngle = -90f + availSweep + checkedSweep,
                                    sweepAngle = attentionSweep,
                                    useCenter = false,
                                    style = Stroke(strokeWidth, cap = StrokeCap.Round)
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = uiState.totalAssets.toString(),
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Total assets",
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                    color = TextMuted
                                )
                            }
                        }

                        // Legend
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(start = 16.dp)
                        ) {
                            val status = uiState.assetStatus
                            StatusLegendItem(color = PassColor, label = "Available", count = status.availableCount.toString(), percentage = "${status.availablePct}%")
                            StatusLegendItem(color = Accent, label = "Checked out", count = status.checkedOutCount.toString(), percentage = "${status.checkedOutPct}%")
                            StatusLegendItem(color = ErrorColor, label = "Attention", count = status.attentionCount.toString(), percentage = "${status.attentionPct}%")
                        }
                    }
                }
            }

            // Asset Utilization Card
            HomeCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CapsText(
                            text = "Asset Utilization",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "Last 6 months",
                            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                            color = TextMuted
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column {
                            Text(
                                text = "${uiState.assetUtilization.averageUtilization}%",
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Text(
                                text = "average utilization",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextMuted
                            )
                        }
                        Text(
                            text = uiState.assetUtilization.vsOctText,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = PassColor
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Bar Chart
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        for (bar in uiState.assetUtilization.monthlyBars) {
                            BarItem(
                                month = bar.month,
                                percentage = bar.percentage,
                                heightFraction = bar.heightFraction,
                                isHighlighted = bar.isHighlighted
                            )
                        }
                    }
                }
            }

            // Verification Due Card
            HomeCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CapsText(
                            text = "Verification Due",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "Next 30 days",
                            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                            color = TextMuted
                        )
                    }

                    for (item in uiState.verificationDueItems) {
                        VerificationRow(room = item.room, count = item.count, progress = item.progress)
                    }

                    Text(
                        text = "${uiState.approachingVerificationCount} assets are approaching their verification date.",
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = TextMuted
                    )
                }
            }

            // Needs Attention Card
            HomeCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CapsText(
                            text = "Needs Attention",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "View all",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = TextPrimary,
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .clickable { onNavigateToInventory?.invoke(AssetStatus.UNUSABLE) }
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }

                    val filteredAttention = remember(uiState.needsAttentionItems, uiState.searchQuery) {
                        val q = uiState.searchQuery.trim()
                        if (q.isEmpty()) uiState.needsAttentionItems
                        else uiState.needsAttentionItems.filter {
                            it.title.contains(q, ignoreCase = true) ||
                            it.id.contains(q, ignoreCase = true) ||
                            it.location.contains(q, ignoreCase = true) ||
                            it.badge1.contains(q, ignoreCase = true) ||
                            it.badge2.contains(q, ignoreCase = true)
                        }
                    }

                    for (item in filteredAttention) {
                        val icon = if (item.iconType == "camera") Icons.Default.CameraAlt else Icons.Default.Tv
                        val b1Color = when (item.badge1Color) {
                            "green" -> PassColor
                            "red" -> ErrorColor
                            else -> WarnColor
                        }
                        val b2Color = when (item.badge2Color) {
                            "yellow" -> WarnColor
                            "red" -> ErrorColor
                            else -> PassColor
                        }
                        val b2TextColor = if (item.badge2Color == "yellow") TextPrimary else Color.White

                        AttentionItemCard(
                            icon = icon,
                            title = item.title,
                            badge1 = item.badge1,
                            badge1Color = b1Color,
                            badge2 = item.badge2,
                            badge2Color = b2Color,
                            badge2TextColor = b2TextColor,
                            id = item.id,
                            location = item.location,
                            onClick = { onAssetClick?.invoke(1L) }
                        )
                    }
                }
            }

            // Recent / Audit Activity Tab Selector
            SegmentedTabs(
                options = listOf("Recent Activity", "Audit Activity"),
                selectedIndex = uiState.selectedActivityTab,
                onSelect = { homeViewModel.selectActivityTab(it) }
            )

            // Activity Card Content
            HomeCard {
                if (uiState.selectedActivityTab == 0) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CapsText(
                                text = "Recent Activity",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "View all",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = TextPrimary,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .clickable { onNavigateToActivities?.invoke() }
                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }

                        val filteredActivities = remember(uiState.recentActivities, uiState.searchQuery) {
                            val q = uiState.searchQuery.trim()
                            if (q.isEmpty()) uiState.recentActivities
                            else uiState.recentActivities.filter { activity ->
                                activity.actionTitle.contains(q, ignoreCase = true) ||
                                activity.time.contains(q, ignoreCase = true) ||
                                (activity.user?.name?.contains(q, ignoreCase = true) == true) ||
                                activity.assets.any { asset ->
                                    asset.title.contains(q, ignoreCase = true) ||
                                    asset.subtitle.contains(q, ignoreCase = true) ||
                                    asset.badge1.contains(q, ignoreCase = true)
                                }
                            }
                        }

                        for (activity in filteredActivities.take(4)) {
                            RecentActivityCardItem(
                                activity = activity,
                                onAssetClick = onAssetClick,
                                onCustodianClick = onCustodianClick
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CapsText(
                            text = "Audit Activity",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = "No audit activity recorded yet.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMuted,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun HomeCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val cardShape = RoundedCornerShape(20.dp)
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .border(1.dp, Border.copy(alpha = 0.3f), cardShape),
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = SurfaceColor)
    ) {
        content()
    }
}

@Composable
fun StatCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    warningIcon: Boolean = false,
    onClick: () -> Unit
) {
    val cardShape = RoundedCornerShape(20.dp)
    Card(
        onClick = onClick,
        modifier = modifier
            .clip(cardShape)
            .border(1.dp, Border.copy(alpha = 0.3f), cardShape),
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = SurfaceColor)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = TextMuted
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = TextPrimary,
                    modifier = Modifier.size(18.dp)
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = value,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                if (warningIcon) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Warning",
                        tint = ErrorColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun QuickActionCard(
    modifier: Modifier = Modifier,
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isHighlighted: Boolean = false,
    onClick: () -> Unit
) {
    val cardShape = RoundedCornerShape(20.dp)
    Card(
        onClick = onClick,
        modifier = modifier
            .height(110.dp)
            .clip(cardShape)
            .border(
                width = if (isHighlighted) 1.5.dp else 1.dp,
                color = if (isHighlighted) Accent else Border.copy(alpha = 0.3f),
                shape = cardShape
            ),
        shape = cardShape,
        colors = CardDefaults.cardColors(
            containerColor = SurfaceColor
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(if (isHighlighted) TextPrimary else IconTile),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isHighlighted) Accent else Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary,
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
fun StatusLegendItem(color: Color, label: String, count: String, percentage: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color, CircleShape)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = TextPrimary,
            modifier = Modifier.width(80.dp)
        )
        Text(
            text = count,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary,
            modifier = Modifier.width(20.dp),
            textAlign = TextAlign.End
        )
        Text(
            text = percentage,
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            modifier = Modifier.width(36.dp),
            textAlign = TextAlign.End
        )
    }
}

@Composable
fun BarItem(month: String, percentage: String, heightFraction: Float, isHighlighted: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = percentage,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Normal,
                fontSize = 11.sp
            ),
            color = if (isHighlighted) Accent else TextMuted
        )
        Box(
            modifier = Modifier
                .width(36.dp)
                .height(100.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(heightFraction)
                    .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                    .background(if (isHighlighted) Accent else IconTile.copy(alpha = 0.35f))
            )
        }
        Text(
            text = month,
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted
        )
    }
}

@Composable
fun VerificationRow(room: String, count: Int, progress: Float) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = room,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                color = TextPrimary
            )
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Border.copy(alpha = 0.2f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(progress)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Accent)
            )
        }
    }
}

@Composable
fun AttentionItemCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    badge1: String,
    badge1Color: Color,
    badge2: String,
    badge2Color: Color,
    badge2TextColor: Color,
    id: String,
    location: String,
    onClick: () -> Unit
) {
    val cardShape = RoundedCornerShape(16.dp)
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .clip(cardShape)
            .border(1.dp, Border.copy(alpha = 0.2f), cardShape),
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = SurfaceColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(IconTile),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, fontSize = 14.sp),
                        color = TextPrimary
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(badge1Color)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = badge1,
                                color = Color.White,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp, fontStyle = FontStyle.Normal)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(badge2Color)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = badge2,
                                color = badge2TextColor,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp, fontStyle = FontStyle.Normal)
                            )
                        }
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = id,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMuted
                        )
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMuted
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = TextMuted,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = location,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextMuted
                            )
                        }
                    }
                }
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = TextPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun RecentActivityCardItem(
    activity: RecentActivityItem,
    onAssetClick: ((Long) -> Unit)? = null,
    onCustodianClick: ((Long) -> Unit)? = null
) {
    val cardShape = RoundedCornerShape(14.dp)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(cardShape)
            .border(1.dp, Border.copy(alpha = 0.2f), cardShape),
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = SurfaceColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CapsText(
                    text = activity.actionTitle,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, fontSize = 13.sp),
                    color = TextPrimary
                )
                Text(
                    text = activity.time,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, fontStyle = FontStyle.Normal),
                    color = TextMuted
                )
            }

            // User info if present
            activity.user?.let { user ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onCustodianClick?.invoke(1L) }
                        .padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(IconTile),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = user.initials,
                            color = Color.White,
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp, fontStyle = FontStyle.Normal)
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                        Text(
                            text = user.name,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, fontSize = 12.sp),
                            color = TextPrimary
                        )
                        Text(
                            text = if (user.email.isNotEmpty()) "${user.email} • ${user.details}" else user.details,
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, fontStyle = FontStyle.Normal),
                            color = TextMuted,
                            maxLines = 1
                        )
                    }
                }
            }

            // Assets list
            for (asset in activity.assets) {
                ActivityAssetRow(asset = asset, onClick = { onAssetClick?.invoke(1L) })
            }
        }
    }
}

@Composable
fun ActivityAssetRow(
    asset: ActivityAsset,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = SurfaceColor
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp, horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(IconTile),
                    contentAlignment = Alignment.Center
                ) {
                    val icon = when (asset.iconType) {
                        "camera" -> Icons.Default.CameraAlt
                        "phone" -> Icons.Default.PhoneAndroid
                        else -> Icons.Default.Tv
                    }
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = asset.title,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, fontSize = 13.sp),
                        color = TextPrimary
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val b1Color = when (asset.badge1Color) {
                            "green" -> PassColor
                            "orange" -> Accent
                            "red" -> ErrorColor
                            else -> WarnColor
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(b1Color)
                                .padding(horizontal = 5.dp, vertical = 1.dp)
                        ) {
                            Text(
                                text = asset.badge1,
                                color = Color.White,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, fontSize = 9.sp, fontStyle = FontStyle.Normal)
                            )
                        }
                        Text(
                            text = asset.subtitle,
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, fontStyle = FontStyle.Normal),
                            color = TextMuted,
                            maxLines = 1
                        )
                    }
                }
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = TextPrimary,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    SnapBoxTheme {
        HomeScreen()
    }
}
