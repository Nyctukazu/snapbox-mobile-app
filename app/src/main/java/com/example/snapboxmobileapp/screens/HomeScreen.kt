package com.example.snapboxmobileapp.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.snapboxmobileapp.data.local.AssetStatus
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

// ---------------------------------------------------------------------------
// Helpers
// ---------------------------------------------------------------------------

private fun greeting(): String {
    val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
    return when {
        hour < 12 -> "GOOD MORNING"
        hour < 18 -> "GOOD AFTERNOON"
        else -> "GOOD EVENING"
    }
}

private fun badgeColor(name: String): Color = when (name) {
    "green" -> PassColor
    "orange" -> Accent
    "red" -> ErrorColor
    else -> WarnColor
}

private fun iconFor(type: String): ImageVector = when (type) {
    "camera" -> Icons.Default.CameraAlt
    "tv" -> Icons.Default.Tv
    else -> Icons.Default.PhoneAndroid
}

private val ActivityTabLabels = listOf("All", "With custodian")

// ---------------------------------------------------------------------------
// Screen
// ---------------------------------------------------------------------------

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onToggleSearch: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSelectActivityTab: (Int) -> Unit,
    onNavigateToInventory: ((AssetStatus?) -> Unit)? = null,
    onNavigateToActivities: (() -> Unit)? = null,
    onAssetClick: ((Long) -> Unit)? = null,
    onCustodianClick: ((Long) -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues()
) {
    // Back button closes the search bar first instead of leaving the screen.
    BackHandler(enabled = uiState.isSearchOpen) { onToggleSearch() }

    val greeting = remember { greeting() }
    val query = uiState.searchQuery.trim()

    val attentionItems = remember(uiState.needsAttentionItems, query) {
        if (query.isEmpty()) uiState.needsAttentionItems
        else uiState.needsAttentionItems.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.id.contains(query, ignoreCase = true) ||
                    it.location.contains(query, ignoreCase = true)
        }
    }

    val activities = remember(uiState.recentActivities, uiState.selectedActivityTab, query) {
        uiState.recentActivities
            .filter { uiState.selectedActivityTab == 0 || it.user != null }
            .filter { act ->
                query.isEmpty() ||
                        act.actionTitle.contains(query, ignoreCase = true) ||
                        act.user?.name?.contains(query, ignoreCase = true) == true ||
                        act.assets.any { it.title.contains(query, ignoreCase = true) }
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .verticalScroll(rememberScrollState())
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = contentPadding.calculateTopPadding() + 16.dp,
                bottom = contentPadding.calculateBottomPadding() + 16.dp
            ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HomeHeader(
            greeting = greeting,
            userName = uiState.userName,
            roles = uiState.roles,
            isSearchOpen = uiState.isSearchOpen,
            onToggleSearch = onToggleSearch
        )

        AnimatedVisibility(visible = uiState.isSearchOpen) {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(50),
                placeholder = { Text("Search assets, IDs, custodians", color = TextMuted) },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null, tint = TextMuted)
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary,
                    cursorColor = Accent,
                    focusedBorderColor = Accent,
                    unfocusedBorderColor = TextPrimary.copy(alpha = 0.4f),
                    focusedContainerColor = SurfaceColor,
                    unfocusedContainerColor = SurfaceColor
                )
            )
        }

        // Stat cards (2 x 2)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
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
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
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
                warningIcon = uiState.needsAttentionAssets > 0,
                onClick = { onNavigateToInventory?.invoke(AssetStatus.UNUSABLE) }
            )
        }

        // Quick actions
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickActionCard(
                modifier = Modifier.weight(1f),
                title = "Browse\nInventory",
                icon = Icons.Default.Search,
                isHighlighted = true,
                onClick = { onNavigateToInventory?.invoke(null) }
            )
            QuickActionCard(
                modifier = Modifier.weight(1f),
                title = "Recent\nActivity",
                icon = Icons.Default.Notifications,
                onClick = { onNavigateToActivities?.invoke() }
            )
        }

        // Audit coverage
        HomeCard {
            SectionTitle("Audit coverage")
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AuditRing(percent = uiState.auditCoveragePercent)
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    uiState.auditHeatmap.forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            row.forEach { value ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(Accent.copy(alpha = value.coerceIn(0.1f, 1f)))
                                )
                            }
                        }
                    }
                }
            }
        }

        // Asset status
        HomeCard {
            SectionTitle("Asset status")
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StatusDonut(status = uiState.assetStatus, total = uiState.totalAssets)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatusLegendItem(
                        color = PassColor,
                        label = "Available",
                        count = uiState.assetStatus.availableCount.toString(),
                        percentage = "${uiState.assetStatus.availablePct}%"
                    )
                    StatusLegendItem(
                        color = Accent,
                        label = "Checked out",
                        count = uiState.assetStatus.checkedOutCount.toString(),
                        percentage = "${uiState.assetStatus.checkedOutPct}%"
                    )
                    StatusLegendItem(
                        color = ErrorColor,
                        label = "Attention",
                        count = uiState.assetStatus.attentionCount.toString(),
                        percentage = "${uiState.assetStatus.attentionPct}%"
                    )
                }
            }
        }

        // Utilization
        HomeCard {
            SectionTitle("Asset utilization")
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${uiState.assetUtilization.averageUtilization}%",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = uiState.assetUtilization.vsOctText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = PassColor,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                uiState.assetUtilization.monthlyBars.forEach { bar ->
                    BarItem(
                        month = bar.month,
                        percentage = bar.percentage,
                        heightFraction = bar.heightFraction,
                        isHighlighted = bar.isHighlighted
                    )
                }
            }
        }

        // Verification due
        if (uiState.verificationDueItems.isNotEmpty()) {
            HomeCard {
                SectionTitle("Verification due")
                Text(
                    text = "${uiState.approachingVerificationCount} approaching deadline",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
                uiState.verificationDueItems.forEach { item ->
                    VerificationRow(room = item.room, count = item.count, progress = item.progress)
                }
            }
        }

        // Needs attention
        SectionTitle("Needs attention")
        if (attentionItems.isEmpty()) {
            EmptyText(if (query.isEmpty()) "Nothing needs attention." else "No matching assets.")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                attentionItems.forEach { item ->
                    AttentionItemCard(
                        item = item,
                        onClick = { item.assetId?.let { onAssetClick?.invoke(it) } }
                    )
                }
            }
        }

        // Recent activity
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SectionTitle("Recent activity")
            if (onNavigateToActivities != null) {
                Text(
                    text = "View all",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = Accent,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onNavigateToActivities() }
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                )
            }
        }
        ActivityTabs(
            labels = ActivityTabLabels,
            selected = uiState.selectedActivityTab,
            onSelect = onSelectActivityTab
        )
        if (activities.isEmpty()) {
            EmptyText("No recent activity.")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                activities.forEach { activity ->
                    RecentActivityCardItem(
                        activity = activity,
                        onAssetClick = onAssetClick,
                        onCustodianClick = onCustodianClick
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Building blocks
// ---------------------------------------------------------------------------

@Composable
private fun HomeHeader(
    greeting: String,
    userName: String,
    roles: List<String>,
    isSearchOpen: Boolean,
    onToggleSearch: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = greeting,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = TextMuted
            )
            Text(
                text = userName,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (roles.isNotEmpty()) {
                Text(
                    text = roles.joinToString(" • "),
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        IconButton(onClick = onToggleSearch) {
            Icon(
                imageVector = if (isSearchOpen) Icons.Default.Close else Icons.Default.Search,
                contentDescription = if (isSearchOpen) "Close search" else "Search",
                tint = TextPrimary
            )
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    CapsText(
        text = text,
        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
        color = TextMuted
    )
}

@Composable
private fun EmptyText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = TextMuted,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        textAlign = TextAlign.Center
    )
}

@Composable
private fun HomeCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, Border.copy(alpha = 0.3f)),
        colors = CardDefaults.cardColors(containerColor = SurfaceColor)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

@Composable
private fun ActivityTabs(
    labels: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Border.copy(alpha = 0.15f))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        labels.forEachIndexed { index, label ->
            val isSelected = index == selected
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (isSelected) SurfaceColor else Color.Transparent)
                    .clickable { onSelect(index) }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    ),
                    color = if (isSelected) TextPrimary else TextMuted
                )
            }
        }
    }
}

@Composable
private fun AuditRing(percent: Int, modifier: Modifier = Modifier) {
    val track = Border.copy(alpha = 0.2f)
    Box(modifier = modifier.size(88.dp), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = 10.dp.toPx()
            val topLeft = Offset(stroke / 2, stroke / 2)
            val arcSize = Size(size.width - stroke, size.height - stroke)
            drawArc(
                color = track,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke)
            )
            drawArc(
                color = Accent,
                startAngle = -90f,
                sweepAngle = percent.coerceIn(0, 100) * 3.6f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
        }
        Text(
            text = "$percent%",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary
        )
    }
}

@Composable
private fun StatusDonut(status: AssetStatusUi, total: Int, modifier: Modifier = Modifier) {
    val track = Border.copy(alpha = 0.2f)
    Box(modifier = modifier.size(96.dp), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = 14.dp.toPx()
            val topLeft = Offset(stroke / 2, stroke / 2)
            val arcSize = Size(size.width - stroke, size.height - stroke)
            drawArc(
                color = track,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke)
            )
            // "Attention" overlaps the other two, so never let the arcs pass 360 degrees.
            var start = -90f
            var remaining = 360f
            listOf(
                status.availablePct to PassColor,
                status.checkedOutPct to Accent,
                status.attentionPct to ErrorColor
            ).forEach { (pct, color) ->
                val sweep = minOf(pct.coerceIn(0, 100) * 3.6f, remaining)
                if (sweep > 0f) {
                    drawArc(
                        color = color,
                        startAngle = start,
                        sweepAngle = sweep,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(width = stroke)
                    )
                    start += sweep
                    remaining -= sweep
                }
            }
        }
        Text(
            text = total.toString(),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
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
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, Border.copy(alpha = 0.3f)),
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
                    color = TextMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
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
    icon: ImageVector,
    isHighlighted: Boolean = false,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.height(110.dp),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            width = if (isHighlighted) 1.5.dp else 1.dp,
            color = if (isHighlighted) Accent else Border.copy(alpha = 0.3f)
        ),
        colors = CardDefaults.cardColors(containerColor = SurfaceColor)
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
                    contentDescription = null,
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
            modifier = Modifier.width(84.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = count,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary,
            modifier = Modifier.width(32.dp),
            textAlign = TextAlign.End
        )
        Text(
            text = percentage,
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            modifier = Modifier.width(40.dp),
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
                .width(32.dp)
                .height(100.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(heightFraction.coerceIn(0.02f, 1f))
                    .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                    .background(if (isHighlighted) Accent else IconTile.copy(alpha = 0.35f))
            )
        }
        Text(
            text = month,
            style = MaterialTheme.typography.bodySmall,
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
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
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
                    .fillMaxWidth(progress.coerceIn(0f, 1f))
                    .clip(RoundedCornerShape(4.dp))
                    .background(Accent)
            )
        }
    }
}

@Composable
private fun Badge(text: String, background: Color, textColor: Color = Color.White, small: Boolean = false) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(background)
            .padding(horizontal = if (small) 5.dp else 8.dp, vertical = if (small) 1.dp else 2.dp)
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Bold,
                fontSize = if (small) 9.sp else 10.sp
            ),
            maxLines = 1
        )
    }
}

@Composable
fun AttentionItemCard(
    item: NeedsAttentionItem,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Border.copy(alpha = 0.2f)),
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
                        imageVector = iconFor(item.iconType),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        ),
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Badge(item.badge1, badgeColor(item.badge1Color))
                        Badge(item.badge2, badgeColor(item.badge2Color))
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.id,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMuted,
                            maxLines = 1
                        )
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMuted
                        )
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = TextMuted,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = item.location,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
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
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, Border.copy(alpha = 0.2f)),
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
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    ),
                    color = TextPrimary
                )
                Text(
                    text = activity.time,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    color = TextMuted
                )
            }

            activity.user?.let { user ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(enabled = user.holderId != null) {
                            user.holderId?.let { onCustodianClick?.invoke(it) }
                        }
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
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                        Text(
                            text = user.name,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            ),
                            color = TextPrimary
                        )
                        Text(
                            text = if (user.email.isNotEmpty()) "${user.email} • ${user.details}" else user.details,
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp),
                            color = TextMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            activity.assets.forEach { asset ->
                ActivityAssetRow(
                    asset = asset,
                    onClick = { asset.assetId?.let { onAssetClick?.invoke(it) } }
                )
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
                .padding(4.dp),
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
                    Icon(
                        imageVector = iconFor(asset.iconType),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = asset.title,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        ),
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Badge(asset.badge1, badgeColor(asset.badge1Color), small = true)
                        Text(
                            text = asset.subtitle,
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp),
                            color = TextMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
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

// ---------------------------------------------------------------------------
// Preview
// ---------------------------------------------------------------------------

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    SnapBoxTheme {
        HomeScreen(
            uiState = HomeUiState(
                totalAssets = 24,
                availableAssets = 14,
                checkedOutAssets = 7,
                needsAttentionAssets = 3,
                auditCoveragePercent = 82,
                assetStatus = AssetStatusUi(14, 58, 7, 29, 3, 12),
                verificationDueItems = listOf(VerificationDueItem("Media Room", 10, 0.6f)),
                approachingVerificationCount = 3,
                needsAttentionItems = listOf(
                    NeedsAttentionItem(
                        iconType = "camera",
                        title = "Sony A7 III",
                        badge1 = "Needs Repair",
                        badge1Color = "yellow",
                        badge2 = "Available",
                        badge2Color = "green",
                        id = "AST-101",
                        location = "Media Room",
                        assetId = 1L
                    )
                )
            ),
            onToggleSearch = {},
            onSearchQueryChange = {},
            onSelectActivityTab = {}
        )
    }
}