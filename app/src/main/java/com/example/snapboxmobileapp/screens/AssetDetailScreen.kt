package com.example.snapboxmobileapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.snapboxmobileapp.R
import com.example.snapboxmobileapp.data.local.*
import com.example.snapboxmobileapp.ui.components.ConditionBadge
import com.example.snapboxmobileapp.ui.components.StatusBadge
import com.example.snapboxmobileapp.ui.components.*
import com.example.snapboxmobileapp.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

// ---- Design tokens from Figma (use your theme values where they already exist) ----
private val CardSurface = Color(0xFFFFF8F3)   // --surface
private val PassGreen = Color(0xFF6FBE33)     // --pass-color
private val WarnYellow = Color(0xFFFFC300)    // --warn-color
private val DividerColor = Color(0x4D676C8F)  // #676C8F @ 30%
private val OnAccent = Color(0xFFFFF8F3)

// ======================================================================
// Screen
// ======================================================================

@Composable
fun AssetDetailScreen(
    viewModel: AssetDetailViewModel,
    onBack: () -> Unit,
    onCustodianClick: (Long) -> Unit = {},
    contentPadding: PaddingValues = PaddingValues()
) {
    val state by viewModel.uiState.collectAsState()
    val asset = state.asset

    if (asset == null) {
        Box(modifier = Modifier.fillMaxSize().background(Bg), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = Accent)
        }
        return
    }

    if (state.isEditing) {
        AssetEditScreen(
            asset = asset,
            onCancel = { viewModel.setEditing(false) },
            onSave = { updated -> viewModel.saveAsset(updated) },
            contentPadding = contentPadding
        )
        return
    }
    if (editing) {
        AssetEditContent(asset, state.categories, onCancel = { editing = false }, onSave = { updated ->
            viewModel.save(updated) { editing = false }
        }, contentPadding = contentPadding)
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(Bg),
            contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = contentPadding.calculateTopPadding() + 20.dp, bottom = contentPadding.calculateBottomPadding() + 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Back", tint = TextPrimary) }
                        CapsText("ASSET", MaterialTheme.typography.headlineMedium, color = TextPrimary)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(if (isSearchOpen) TextPrimary else Accent)
                                .clickable { isSearchOpen = !isSearchOpen; if (!isSearchOpen) searchQuery = "" },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isSearchOpen) Icons.Default.Close else Icons.Default.Search,
                                contentDescription = "Search detail",
                                tint = if (isSearchOpen) Accent else Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        OutlinedButton(onClick = { editing = true }, contentPadding = PaddingValues(horizontal = 14.dp, vertical = 7.dp)) {
                            Icon(Icons.Default.Edit, null, Modifier.size(16.dp)); Spacer(Modifier.width(5.dp)); Text("Edit")
                        }
                    }
                }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Bg),
        contentPadding = PaddingValues(
            start = 24.dp,
            end = 24.dp,
            top = contentPadding.calculateTopPadding() + 24.dp,
            bottom = contentPadding.calculateBottomPadding() + 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Title row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AssetHeader(onBack = onBack, modifier = Modifier.weight(1f))
                PillButton(
                    text = "Edit",
                    icon = Icons.Default.Edit,
                    onClick = { viewModel.setEditing(true) },
                    container = CardSurface,
                    content = TextPrimary
                )
            }
        }

        // Summary card
        item { SummaryCard(state, asset, onCustodianClick = onCustodianClick) }

        // Actions
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    PillButton(
                        text = if (asset.status == AssetStatus.CHECKED_OUT) "Check in" else "Check out",
                        icon = Icons.AutoMirrored.Filled.Login,
                        onClick = { /* Check in / out action */ },
                        modifier = Modifier.weight(1f),
                        container = Accent,
                        content = OnAccent
                    )
                    PillButton(
                        text = "Verify",
                        icon = Icons.Default.VerifiedUser,
                        onClick = { viewModel.verify() },
                        modifier = Modifier.weight(1f),
                        container = TextPrimary,
                        content = OnAccent,
                        border = TextPrimary
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    PillButton(
                        text = "QR label",
                        icon = Icons.Default.QrCode2,
                        onClick = { /* QR Label */ },
                        modifier = Modifier.weight(1f),
                        container = Color.White,
                        content = TextPrimary,
                        border = TextPrimary
                    )
                    PillButton(
                        text = "Report problem",
                        icon = Icons.Default.Flag,
                        onClick = { /* Report problem */ },
                        modifier = Modifier.weight(1f),
                        container = CardSurface,
                        content = TextPrimary,
                        border = TextPrimary
                    )
                }
                Text(
                    text = "You see these because you are an Inventory Encoder and an Assignment Officer.",
                    color = TextMuted,
                    fontSize = 14.sp
                )
            }
        }

        // Tabs
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .background(CardSurface)
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                AssetDetailTab.entries.forEach { tab ->
                    val selected = state.selectedTab == tab
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(22.dp))
                            .background(if (selected) TextPrimary else Color.Transparent)
                            .then(
                                if (selected) Modifier.border(2.dp, Accent, RoundedCornerShape(22.dp))
                                else Modifier
                            )
                            .clickable { viewModel.selectTab(tab) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tab.name.lowercase().replaceFirstChar { it.uppercase() },
                            color = if (selected) Accent else TextPrimary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // Tab content
        when (state.selectedTab) {
            AssetDetailTab.CUSTODY -> item { CustodyTabContent(state, onCustodianClick = onCustodianClick) }
            AssetDetailTab.REPAIRS -> item { RepairsTabContent(state) }
            AssetDetailTab.ACTIVITY -> item { ActivityTabContent(state) }
            AssetDetailTab.LABEL -> item { LabelTabContent(asset) }
        }
    }
}

// ======================================================================
// Header + summary
// ======================================================================

@Composable
private fun AssetHeader(onBack: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_back),
            contentDescription = "Back",
            tint = TextPrimary,
            modifier = Modifier.size(24.dp).clickable(onClick = onBack)
        )
        CapsText(
            "Asset",
            MaterialTheme.typography.titleMedium.copy(
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.6.sp
            ),
            color = TextPrimary
        )
    }
}

@Composable
private fun SummaryCard(
    state: AssetDetailUiState,
    asset: AssetEntity,
    onCustodianClick: (Long) -> Unit
) {
    val assignment = state.activeAssignment
    AppCard {
        Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.Top) {
            // TODO: replace with the asset photo (e.g. Coil AsyncImage) when available
            Box(
                modifier = Modifier.size(88.dp).clip(RoundedCornerShape(18.dp)).background(IconTile),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Phone, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
            }
            item {
                AnimatedVisibility(visible = isSearchOpen) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = {
                            Text(
                                "Search custody, repairs, or logs...",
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
                            unfocusedBorderColor = Border.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            item { AssetSummaryCard(asset, state) }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { viewModel.checkIn() }, enabled = asset.status == AssetStatus.CHECKED_OUT,
                        modifier = Modifier.weight(1f).height(48.dp), shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.White)) {
                        Icon(Icons.Default.SwapHoriz, null); Spacer(Modifier.width(5.dp)); Text("Check in", fontWeight = FontWeight.SemiBold)
                    }
                    Button(onClick = { viewModel.verify() }, modifier = Modifier.weight(1f).height(48.dp), shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = TextPrimary, contentColor = Color.White)) {
                        Icon(Icons.Default.Shield, null); Spacer(Modifier.width(5.dp)); Text("Verify", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { selectedTab = 3 }, modifier = Modifier.weight(1f).height(48.dp), shape = CircleShape) {
                        Icon(Icons.Default.QrCode2, null); Spacer(Modifier.width(5.dp)); Text("QR label")
                    }
                    OutlinedButton(onClick = { showReport = true }, modifier = Modifier.weight(1f).height(48.dp), shape = CircleShape) {
                        Icon(Icons.Default.Flag, null); Spacer(Modifier.width(5.dp)); Text("Report problem")
                    }
                }
            }
            item { Text("You see these because you are an Inventory Encoder and an Assignment Officer.", color = TextMuted, style = MaterialTheme.typography.bodySmall) }
            item {
                Row(Modifier.fillMaxWidth().clip(CircleShape).background(SurfaceColor).padding(4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    assetTabs.forEachIndexed { index, tab ->
                        val selected = selectedTab == index
                        Box(Modifier.weight(1f).clip(CircleShape).background(if (selected) TextPrimary else Color.Transparent)
                            .then(if (selected) Modifier.padding(1.dp).background(TextPrimary, CircleShape) else Modifier)
                            .clickable { selectedTab = index }.padding(vertical = 12.dp), contentAlignment = Alignment.Center) {
                            Text(tab, color = if (selected) Accent else TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        }
                    }
                }
            }
            val q = searchQuery.trim()
            val filteredAssignments = if (q.isEmpty()) state.assignments else state.assignments.filter {
                "${it.holderFirstName} ${it.holderLastName}".contains(q, ignoreCase = true)
            }
            val filteredRepairs = if (q.isEmpty()) state.repairs else state.repairs.filter {
                it.issue.contains(q, ignoreCase = true)
            }
            val filteredActivities = if (q.isEmpty()) state.activities else state.activities.filter {
                it.title.contains(q, ignoreCase = true) || (it.note?.contains(q, ignoreCase = true) == true)
            }
            when (selectedTab) {
                0 -> {
                    item { CurrentCustodyCard(filteredAssignments.firstOrNull { it.returnedAt == null }) }
                    item { PastCustodyCard(filteredAssignments.filter { it.returnedAt != null }) }
                }
                1 -> {
                    items(filteredRepairs.size) { index -> RepairCard(filteredRepairs[index]) }
                    item { ConditionHistoryCard(state) }
                    item { OutlinedButton(onClick = { showReport = true }, modifier = Modifier.fillMaxWidth().height(48.dp), shape = CircleShape) { Icon(Icons.Default.Flag, null); Spacer(Modifier.width(8.dp)); Text("Report a problem") } }
                }
                2 -> item { ActivityLogCard(filteredActivities) }
                3 -> {
                    item { LabelCard(asset) }
                    item { WarrantyCard(asset) }
                }
            }
        }
    }
    if (showReport) {
        var issue by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showReport = false },
            title = { Text("Report a problem") },
            text = { OutlinedTextField(value = issue, onValueChange = { issue = it }, label = { Text("Describe the issue") }, modifier = Modifier.fillMaxWidth()) },
            confirmButton = { TextButton(onClick = { if (issue.isNotBlank()) { viewModel.reportProblem(issue); showReport = false } }) { Text("Submit") } },
            dismissButton = { TextButton(onClick = { showReport = false }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun AssetSummaryCard(asset: AssetEntity, state: AssetDetailState) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AssetPhoto(asset.photoUri, Modifier.size(88.dp).clip(RoundedCornerShape(18.dp)))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(asset.name, color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(asset.labelCode ?: "No asset label", color = TextMuted, style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.height(5.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    SmallPill(asset.status.displayName(), if (asset.status == AssetStatus.CHECKED_OUT) Accent else IconTile, Color.White)
                    SmallPill(asset.condition.displayName(), SurfaceColor, TextPrimary, true)
                }
            }
        }
        HorizontalDivider(Modifier.padding(vertical = 12.dp), color = Border.copy(alpha = .35f))
        DetailPair("Category", state.categories.firstOrNull { it.id == asset.categoryId }?.name ?: "Not set")
        DetailPair("Location", asset.location ?: "Not set")
        val current = state.assignments.firstOrNull { it.returnedAt == null }
        Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Custodian", color = TextMuted, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
            Text(current?.let { "${it.holderFirstName} ${it.holderLastName}" } ?: "Not assigned", color = TextPrimary, fontWeight = FontWeight.SemiBold)
            if (current != null) Icon(Icons.Default.ChevronRight, null, tint = TextMuted)
        }
        DetailPair("Last verified", asset.lastVerifiedAt?.let { formatAssetDate(it) } ?: "Not yet verified")
    }
}
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = asset.name.ifEmpty { asset.model ?: asset.unitNumber },
                    color = TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(text = asset.labelCode ?: "No label", color = TextMuted, fontSize = 14.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StatusBadge(asset.status)
                    ConditionBadge(asset.condition)
                }
            }
        }

        HorizontalDivider(color = DividerColor)

        // Category
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Category", color = TextMuted, fontSize = 14.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                // TODO: bind to the asset's real categories
                listOf("Phone", "Mobile device").forEach { CategoryTag(it) }
            }
        }

        DetailRow("Location", asset.location ?: "Not set", valueMuted = asset.location == null)

        // Custodian
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .then(
                    if (assignment != null) Modifier.clickable { onCustodianClick(assignment.holderId) } else Modifier
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Text("Custodian", color = TextMuted, fontSize = 14.sp)
            if (assignment != null) {
                Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "${assignment.firstName} ${assignment.lastName}",
                            color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold
                        )
                        Icon(
                            Icons.AutoMirrored.Filled.KeyboardArrowRight, null,
                            tint = TextPrimary, modifier = Modifier.size(18.dp)
                        )
                    }
                    val due = assignment.dueDate?.let { " · due ${formatShort(it)}" } ?: ""
                    Text("Since ${formatShort(assignment.assignedAt)}$due", color = TextMuted, fontSize = 14.sp)
                }
            } else {
                Text("None", color = TextMuted, fontSize = 16.sp)
            }
        }

        DetailRow(
            "Last verified",
            asset.lastVerifiedAt?.let { "${formatShort(it)} · ${daysAgo(it)}" } ?: "Never"
        )
    }
}

// ======================================================================
// Tabs
// ======================================================================

@Composable
private fun CustodyTabContent(state: AssetDetailUiState, onCustodianClick: (Long) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Current custodian
        AppCard(gap = 10.dp) {
            CardHeader("Current custodian") {
                if (state.activeAssignment != null) StatusBadge(AssetStatus.CHECKED_OUT)
            }
            val assignment = state.activeAssignment
            if (assignment != null) {
                PersonRow(
                    initials = "${assignment.firstName.firstOrNull() ?: ""}${assignment.lastName.firstOrNull() ?: ""}",
                    title = "${assignment.firstName} ${assignment.lastName}",
                    subtitle = assignment.ministry ?: "",
                    modifier = Modifier.clickable { onCustodianClick(assignment.holderId) },
                    trailing = {
                        Icon(
                            Icons.AutoMirrored.Filled.KeyboardArrowRight, null,
                            tint = TextPrimary, modifier = Modifier.size(18.dp)
                        )
                    }
                )
                HorizontalDivider(color = DividerColor)
                DetailRow("Checked out", formatLong(assignment.assignedAt))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Return by", color = TextMuted, fontSize = 14.sp)
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            assignment.dueDate?.let { formatLong(it) } ?: "No due date",
                            color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold
                        )
                        assignment.dueDate?.let { due ->
                            val days = daysUntil(due)
                            AppChip(
                                text = if (days >= 0) "Due in $days days" else "Overdue ${-days}d",
                                icon = Icons.Default.Schedule,
                                borderColor = TextMuted,
                                contentColor = TextPrimary
                            )
                        }
                    }
                }
            } else {
                Text("Asset is currently not checked out.", color = TextMuted, fontSize = 14.sp)
            }
        }

        // Past custodians
        AppCard(gap = 10.dp) {
            CardHeader("Past custodians")
            if (state.pastAssignments.isEmpty()) {
                Text("No past custodians recorded.", color = TextMuted, fontSize = 14.sp)
            } else {
                state.pastAssignments.forEachIndexed { index, past ->
                    if (index > 0) HorizontalDivider(color = DividerColor)
                    val dates = "${formatShort(past.assignedAt)} – ${past.returnedAt?.let { formatShort(it) } ?: ""}"
                    PersonRow(
                        initials = past.holderName.split(" ")
                            .filter { it.isNotBlank() }.take(2)
                            .joinToString("") { it.first().uppercase() },
                        title = past.holderName,
                        subtitle = dates,
                        modifier = Modifier.clickable { onCustodianClick(past.holderId) },
                        trailing = {
                            if (past.returnCondition != null) {
                                Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text("Returned", color = TextMuted, fontSize = 12.sp)
                                    ConditionBadge(past.returnCondition)
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun AssetPhoto(uri: String?, modifier: Modifier = Modifier) {
    if (uri != null) AsyncImage(model = uri, contentDescription = "Asset photo", modifier = modifier, contentScale = ContentScale.Crop)
    else Box(modifier.background(IconTile), contentAlignment = Alignment.Center) { Icon(Icons.Default.QrCode2, null, tint = Color.White, modifier = Modifier.size(32.dp)) }
private fun RepairsTabContent(state: AssetDetailUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        if (state.repairLogs.isEmpty()) {
            AppCard(gap = 10.dp) {
                CardHeader("Repairs")
                Text("No repair logs recorded.", color = TextMuted, fontSize = 14.sp)
            }
        } else {
            state.repairLogs.forEach { log ->
                // TODO: if your RepairLog has a status / repairedAt, switch between the
                // "Repaired" (green) card and this "Open" (yellow) card.
                AppCard(gap = 10.dp) {
                    CardHeader("Open") {
                        AppChip("Open", Icons.Default.Schedule, container = WarnYellow, contentColor = TextPrimary)
                    }
                    Text(log.issue, color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Text("Reported ${formatShort(log.reportedAt)}", color = TextMuted, fontSize = 14.sp)
                }
            }
        }

        // Condition history (derived from returns)
        if (state.pastAssignments.any { it.returnCondition != null }) {
            AppCard(gap = 10.dp) {
                CardHeader("Condition history")
                val rows = state.pastAssignments.filter { it.returnCondition != null }
                rows.forEachIndexed { index, past ->
                    if (index > 0) HorizontalDivider(color = DividerColor)
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ConditionBadge(past.returnCondition!!)
                        Text(
                            "${past.returnedAt?.let { formatShort(it) } ?: ""} · after return",
                            color = TextMuted, fontSize = 14.sp
                        )
                    }
                }
            }
        }

        PillButton(
            text = "Report a problem",
            icon = Icons.Default.Flag,
            onClick = { /* Report problem */ },
            modifier = Modifier.fillMaxWidth(),
            container = CardSurface,
            content = TextPrimary,
            border = TextPrimary,
            textSize = 16.sp
        )
    }
}

@Composable
private fun SmallPill(text: String, background: Color, foreground: Color, outlined: Boolean = false) {
    Text(text, color = foreground, fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
        modifier = Modifier.clip(CircleShape).background(background).then(if (outlined) Modifier.padding(1.dp).background(background, CircleShape) else Modifier).padding(horizontal = 9.dp, vertical = 4.dp))
private fun ActivityTabContent(state: AssetDetailUiState) {
    AppCard(gap = 10.dp) {
        CardHeader("Activity log")
        // TODO: render a real activity list (checked out, verified, edited, returned, moved, registered)
        ActivityRow(
            icon = Icons.Default.Add,
            title = "Registered",
            subtitle = state.asset?.createdAt?.let { formatShort(it) } ?: "Unknown date"
        )
    }
}

@Composable
private fun DetailPair(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = TextMuted, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
        Text(value, color = TextPrimary, fontWeight = FontWeight.SemiBold)
private fun ActivityRow(icon: ImageVector, title: String, subtitle: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(40.dp).clip(CircleShape).background(TextMuted),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = OnAccent, modifier = Modifier.size(20.dp))
        }
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = TextMuted, fontSize = 14.sp)
        }
    }
}

@Composable
private fun CurrentCustodyCard(current: AssetAssignmentDetail?) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { SectionTitle("CURRENT CUSTODIAN"); Spacer(Modifier.weight(1f)); if (current != null) SmallPill("Checked Out", Accent, Color.White) }
        if (current == null) Text("This asset is not currently checked out.", color = TextMuted, modifier = Modifier.padding(top = 14.dp))
        else {
            Row(Modifier.padding(top = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                InitialsAvatar(current.holderFirstName, current.holderLastName)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("${current.holderFirstName} ${current.holderLastName}", color = TextPrimary, fontWeight = FontWeight.Bold)
                    Text("Assigned ${formatAssetDate(current.assignedAt)}", color = TextMuted, style = MaterialTheme.typography.bodySmall)
                }
                Icon(Icons.Default.ChevronRight, null, tint = TextMuted)
            }
            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = Border.copy(alpha = .35f))
            DetailPair("Checked out", formatAssetDate(current.assignedAt))
            DetailPair("Return by", current.dueDate?.let { formatAssetDate(it) } ?: "Not set")
        }
    }
}
private fun LabelTabContent(asset: AssetEntity) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        AppCard(gap = 10.dp) {
            CardHeader("QR label") {
                if (asset.labelCode != null) {
                    AppChip("Active", Icons.Default.Check, container = PassGreen, contentColor = TextPrimary)
                }
            }
            DetailRow("Label code", asset.labelCode ?: "None")
            DetailRow("Linked", formatLong(asset.createdAt))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PillButton(
                    text = "View label", icon = Icons.Default.QrCode2, onClick = { /* View label */ },
                    modifier = Modifier.weight(1f),
                    container = Color.Transparent, content = TextPrimary, border = TextPrimary
                )
                PillButton(
                    text = "Replace label", icon = Icons.Default.Sell, onClick = { /* Replace label */ },
                    modifier = Modifier.weight(1f),
                    container = Color.Transparent, content = TextPrimary, border = TextPrimary
                )
            }
        }

        AppCard(gap = 10.dp) {
            CardHeader("Warranty and tags")
            // TODO: add "Warranty expires" + "About N months left" once the asset has a warranty field
            DetailRow("Serial number", asset.serialNumber ?: "None")
            DetailRow("Old tag number", asset.oldTagNumber ?: "None", valueMuted = asset.oldTagNumber == null)
        }
    }
}

// ======================================================================
// Edit mode
// ======================================================================

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PastCustodyCard(past: List<AssetAssignmentDetail>) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        SectionTitle("PAST CUSTODIANS")
        if (past.isEmpty()) Text("No previous custodians.", color = TextMuted, modifier = Modifier.padding(top = 12.dp))
        past.forEachIndexed { index, assignment ->
            if (index > 0) HorizontalDivider(Modifier.padding(vertical = 10.dp), color = Border.copy(alpha = .35f))
            Row(verticalAlignment = Alignment.CenterVertically) {
                InitialsAvatar(assignment.holderFirstName, assignment.holderLastName)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("${assignment.holderFirstName} ${assignment.holderLastName}", color = TextPrimary, fontWeight = FontWeight.SemiBold)
                    Text("${formatAssetDate(assignment.assignedAt)} – ${assignment.returnedAt?.let { formatAssetDate(it) } ?: ""}", color = TextMuted, style = MaterialTheme.typography.bodySmall)
                }
                Text("Returned", color = TextMuted, fontSize = 11.sp)
            }
        }
    }
}
private fun AssetEditScreen(
    asset: AssetEntity,
    onCancel: () -> Unit,
    onSave: (AssetEntity) -> Unit,
    contentPadding: PaddingValues
) {
    var name by remember { mutableStateOf(asset.name) }
    var serialNumber by remember { mutableStateOf(asset.serialNumber ?: "") }
    var oldTagNumber by remember { mutableStateOf(asset.oldTagNumber ?: "") }
    var location by remember { mutableStateOf(asset.location ?: "") }
    var condition by remember { mutableStateOf(asset.condition) }
    // TODO: persist these when the entity supports them
    var warranty by remember { mutableStateOf("") }
    var categories by remember { mutableStateOf(listOf("Phone", "Mobile device")) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Bg),
        contentPadding = PaddingValues(
            start = 24.dp,
            end = 24.dp,
            top = contentPadding.calculateTopPadding() + 24.dp,
            bottom = contentPadding.calculateBottomPadding() + 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { AssetHeader(onBack = onCancel) }

        // Photo
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(88.dp).clip(RoundedCornerShape(18.dp)).background(IconTile),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Phone, null, tint = Color.White, modifier = Modifier.size(40.dp))
                }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    PillButton("Change photo", Icons.Default.CameraAlt, { /* change photo */ },
                        container = CardSurface, content = TextPrimary)
                    PillButton("Remove photo", Icons.Default.Close, { /* remove photo */ },
                        container = CardSurface, content = TextPrimary)
                }
            }
        }

        item { PillField("Name or model", name, { name = it }, placeholder = "Name or model") }

        // Categories
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                FieldLabel("Categories")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    categories.forEach { cat ->
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .background(CardSurface)
                                .padding(start = 10.dp, end = 8.dp, top = 4.dp, bottom = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(cat, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                            Icon(
                                Icons.Default.Close, "Remove $cat", tint = TextPrimary,
                                modifier = Modifier.size(14.dp).clickable { categories = categories - cat }
                            )
                        }
                    }
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .background(TextPrimary)
                            .border(1.5.dp, CardSurface, RoundedCornerShape(14.dp))
                            .clickable { /* TODO: add category picker */ }
                            .padding(start = 8.dp, end = 10.dp, top = 4.dp, bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Default.Add, null, tint = OnAccent, modifier = Modifier.size(14.dp))
                        Text("Add", color = OnAccent, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        item { PillField("Serial number", serialNumber, { serialNumber = it }, placeholder = "Serial number") }
        item { PillField("Old tag number (optional)", oldTagNumber, { oldTagNumber = it }, placeholder = "Add the old tag") }
        item {
            PillField(
                "Location (optional)", location, { location = it },
                placeholder = "Add a location", trailingIcon = Icons.Default.LocationOn
            )
        }

        // Condition
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                FieldLabel("Condition")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AssetCondition.entries.forEach { option ->
                        val selected = option == condition
                        Row(
                            modifier = Modifier
                                .height(44.dp)
                                .clip(RoundedCornerShape(22.dp))
                                .background(if (selected) TextPrimary else CardSurface)
                                .then(
                                    if (selected) Modifier.border(2.dp, Accent, RoundedCornerShape(22.dp))
                                    else Modifier
                                )
                                .clickable { condition = option }
                                .padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (selected) Icon(Icons.Default.Check, null, tint = Accent, modifier = Modifier.size(16.dp))
                            Text(
                                text = option.name.lowercase().replace('_', ' ').replaceFirstChar { it.uppercase() },
                                color = if (selected) Accent else TextPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }

        item {
            PillField(
                "Warranty expires (optional)", warranty, { warranty = it },
                placeholder = "Pick a date", trailingIcon = Icons.Default.CalendarMonth
            )
        }

        // Locked note
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardSurface)
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.Lock, null, tint = TextPrimary, modifier = Modifier.size(18.dp))
                Text(
                    "The asset ID and status can't be edited here. Status changes through check out, check in, or storage.",
                    color = TextPrimary, fontSize = 14.sp
                )
            }
        }

        // Actions
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                PillButton(
                    text = "Cancel", icon = null, onClick = onCancel,
                    modifier = Modifier.width(110.dp),
                    container = CardSurface, content = TextPrimary, border = TextPrimary, textSize = 16.sp
                )
                PillButton(
                    text = "Save changes", icon = Icons.Default.Check,
                    onClick = {
                        onSave(
                            asset.copy(
                                name = name,
                                serialNumber = serialNumber.ifEmpty { null },
                                oldTagNumber = oldTagNumber.ifEmpty { null },
                                location = location.ifEmpty { null },
                                condition = condition
                            )
                        )
                    },
                    modifier = Modifier.weight(1f),
                    container = Accent, content = OnAccent, textSize = 16.sp
                )
            }
        }
    }
}

// ======================================================================
// Reusable pieces
// ======================================================================

@Composable
private fun InitialsAvatar(first: String, last: String) {
    Box(Modifier.size(44.dp).clip(CircleShape).background(IconTile), contentAlignment = Alignment.Center) {
        Text("${first.firstOrNull() ?: '?'}${last.firstOrNull() ?: ' '}", color = Color.White, fontWeight = FontWeight.Bold)
    }
}
private fun AppCard(
    gap: Dp = 12.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(CardSurface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(gap),
        content = content
    )
}

@Composable
private fun RepairCard(repair: RepairLogEntity) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { SectionTitle(if (repair.repairedAt == null) "OPEN" else "REPAIRED"); Spacer(Modifier.weight(1f)); SmallPill(if (repair.repairedAt == null) "Open" else "Repaired", if (repair.repairedAt == null) WarnColor else PassColor, TextPrimary) }
        Text(repair.issue, color = TextPrimary, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 10.dp))
        Text("Reported ${formatAssetDate(repair.reportedAt)}${repair.repairedAt?.let { " · repaired ${formatAssetDate(it)}" } ?: ""}", color = TextMuted, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 6.dp))
    }
private fun CardHeader(title: String, trailing: @Composable () -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title.uppercase(),
            color = TextPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.4.sp
        )
        trailing()
    }
}

@Composable
private fun ConditionHistoryCard(state: AssetDetailState) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        SectionTitle("CONDITION HISTORY")
        DetailPair(state.asset?.condition?.displayName() ?: "Condition", "Current")
        state.assignments.filter { it.returnCondition != null }.forEach { DetailPair(it.returnCondition!!.displayName(), formatAssetDate(it.returnedAt ?: it.assignedAt)) }
private fun DetailRow(label: String, value: String, valueMuted: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = TextMuted, fontSize = 14.sp)
        Text(
            value,
            color = if (valueMuted) TextMuted else TextPrimary,
            fontSize = 16.sp,
            fontWeight = if (valueMuted) FontWeight.Normal else FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun ActivityLogCard(activities: List<ActivityEntity>) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        SectionTitle("ACTIVITY LOG")
        if (activities.isEmpty()) Text("No activity recorded yet.", color = TextMuted, modifier = Modifier.padding(top = 12.dp))
        activities.forEachIndexed { index, activity ->
            if (index > 0) HorizontalDivider(Modifier.padding(vertical = 10.dp), color = Border.copy(alpha = .35f))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(40.dp).clip(CircleShape).background(IconTile), contentAlignment = Alignment.Center) { Icon(Icons.Default.Check, null, tint = Color.White) }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(activity.title.lowercase().replaceFirstChar { it.uppercase() }, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                    Text(formatAssetDate(activity.occurredAt) + (activity.note?.let { " · $it" } ?: ""), color = TextMuted, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
private fun PersonRow(
    initials: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    trailing: @Composable () -> Unit = {}
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(44.dp).clip(CircleShape).background(TextMuted),
            contentAlignment = Alignment.Center
        ) {
            Text(initials, color = OnAccent, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = TextMuted, fontSize = 14.sp)
        }
        trailing()
    }
}

@Composable
private fun LabelCard(asset: AssetEntity) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { SectionTitle("QR LABEL"); Spacer(Modifier.weight(1f)); SmallPill("Active", PassColor, TextPrimary) }
        DetailPair("Label code", asset.labelCode ?: "Not linked")
        DetailPair("Printed in", "—")
        DetailPair("Linked", formatAssetDate(asset.createdAt))
        OutlinedButton(onClick = { }, enabled = false, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.QrCode2, null); Spacer(Modifier.width(6.dp)); Text("Label preview available when QR printing is connected") }
private fun CategoryTag(text: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(TextMuted)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(text, color = OnAccent, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
    }
}

/** Small status chip (Open / Repaired / Active / Due in 7 days). */
@Composable
private fun WarrantyCard(asset: AssetEntity) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { SectionTitle("WARRANTY AND TAGS"); Spacer(Modifier.weight(1f)); SmallPill(if (asset.warrantyExpiry == null) "No warranty" else "Active", if (asset.warrantyExpiry == null) Border else PassColor, TextPrimary) }
        DetailPair("Warranty expires", asset.warrantyExpiry?.let { formatAssetDate(it) } ?: "Not set")
        DetailPair("Serial number", asset.serialNumber ?: "Not set")
        DetailPair("Old tag number", asset.oldTagNumber ?: "None")
private fun AppChip(
    text: String,
    icon: ImageVector? = null,
    container: Color = Color.Transparent,
    contentColor: Color = TextPrimary,
    borderColor: Color? = null
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(container)
            .then(if (borderColor != null) Modifier.border(1.dp, borderColor, RoundedCornerShape(12.dp)) else Modifier)
            .padding(horizontal = 8.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (icon != null) Icon(icon, null, tint = contentColor, modifier = Modifier.size(12.dp))
        Text(text, color = contentColor, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1)
    }
}

@Composable
private fun SectionTitle(text: String) { Text(text, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.1.sp) }
private fun PillButton(
    text: String,
    icon: ImageVector?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    container: Color,
    content: Color,
    border: Color? = null,
    textSize: androidx.compose.ui.unit.TextUnit = 14.sp
) {
    val shape = RoundedCornerShape(24.dp)
    Row(
        modifier = modifier
            .height(48.dp)
            .clip(shape)
            .background(container)
            .then(if (border != null) Modifier.border(BorderStroke(1.5.dp, border), shape) else Modifier)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) Icon(icon, null, tint = content, modifier = Modifier.size(18.dp))
        Text(text, color = content, fontSize = textSize, fontWeight = FontWeight.SemiBold, maxLines = 1)
    }
}

@Composable
private fun AssetEditContent(asset: AssetEntity, categories: List<CategoryEntity>, onCancel: () -> Unit, onSave: (AssetEntity) -> Unit, contentPadding: PaddingValues) {
    var name by remember(asset.id) { mutableStateOf(asset.name) }
    var serial by remember(asset.id) { mutableStateOf(asset.serialNumber.orEmpty()) }
    var oldTag by remember(asset.id) { mutableStateOf(asset.oldTagNumber.orEmpty()) }
    var location by remember(asset.id) { mutableStateOf(asset.location.orEmpty()) }
    var photoUri by remember(asset.id) { mutableStateOf(asset.photoUri) }
    var categoryId by remember(asset.id) { mutableStateOf(asset.categoryId) }
    var condition by remember(asset.id) { mutableStateOf(asset.condition) }
    var warranty by remember(asset.id) { mutableStateOf(asset.warrantyExpiry?.let { SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(it)) }.orEmpty()) }
    var categoryExpanded by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) } catch (_: Exception) { }
            photoUri = uri.toString()
        }
    }
    LazyColumn(Modifier.fillMaxSize().background(Bg), contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = contentPadding.calculateTopPadding() + 20.dp, bottom = contentPadding.calculateBottomPadding() + 28.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { CapsText("ASSET", MaterialTheme.typography.headlineMedium, color = TextPrimary) }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AssetPhoto(photoUri, Modifier.size(88.dp).clip(RoundedCornerShape(16.dp)))
                Spacer(Modifier.width(12.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedButton(onClick = { picker.launch(arrayOf("image/*")) }) { Text("Change photo") }
                    TextButton(onClick = { photoUri = null }) { Text("Remove photo") }
                }
            }
        }
        item { AssetInput("Name or model", name, { name = it }) }
        item {
            Column {
                Text("Category", color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Spacer(Modifier.height(5.dp))
                OutlinedButton(onClick = { categoryExpanded = true }, modifier = Modifier.fillMaxWidth().height(50.dp), shape = CircleShape, colors = ButtonDefaults.outlinedButtonColors(containerColor = SurfaceColor)) {
                    Text(categories.firstOrNull { it.id == categoryId }?.name ?: "Choose category", modifier = Modifier.weight(1f), color = TextPrimary)
                    Text("⌄", color = TextPrimary, fontSize = 20.sp)
                }
                DropdownMenu(expanded = categoryExpanded, onDismissRequest = { categoryExpanded = false }) {
                    categories.forEach { cat -> DropdownMenuItem(text = { Text(cat.name) }, onClick = { categoryId = cat.id; categoryExpanded = false }) }
                }
            }
        }
        item { AssetInput("Serial number", serial, { serial = it }) }
        item { AssetInput("Old tag number (optional)", oldTag, { oldTag = it }, placeholder = "Add the old tag") }
        item { AssetInput("Location (optional)", location, { location = it }, placeholder = "Add a location") }
        item {
            Column {
                Text("Condition", color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Spacer(Modifier.height(7.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                    AssetCondition.entries.forEach { option ->
                        val selected = condition == option
                        Box(Modifier.weight(1f).clip(CircleShape).background(if (selected) TextPrimary else SurfaceColor).clickable { condition = option }.padding(vertical = 11.dp), contentAlignment = Alignment.Center) {
                            Text(option.displayName(), color = if (selected) Accent else TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
        item { AssetInput("Warranty expires (optional)", warranty, { warranty = it }, placeholder = "MMM d, yyyy") }
        item {
            Row(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(12.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.Lock, null, tint = TextPrimary, modifier = Modifier.padding(end = 8.dp).size(18.dp))
                Text("The asset ID and status can't be edited here. Status changes through check out, check in, or storage.", color = TextPrimary, style = MaterialTheme.typography.bodySmall)
            }
        }
        item {
            if (error != null) Text(error!!, color = ErrorColor)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f).height(50.dp), shape = CircleShape) { Text("Cancel") }
                Button(onClick = {
                    if (name.isBlank()) error = "Please enter an asset name."
                    else {
                        val expiry = try { if (warranty.isBlank()) null else SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).parse(warranty)?.time } catch (_: Exception) { null }
                        onSave(asset.copy(name = name.trim(), categoryId = categoryId, serialNumber = serial.ifBlank { null }, oldTagNumber = oldTag.ifBlank { null }, location = location.ifBlank { null }, condition = condition, warrantyExpiry = expiry, photoUri = photoUri))
                    }
                }, modifier = Modifier.weight(2f).height(50.dp), shape = CircleShape, colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.White)) { Icon(Icons.Default.Check, null); Spacer(Modifier.width(6.dp)); Text("Save changes") }
            }
        }
    }
private fun FieldLabel(text: String) {
    Text(text, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
}

@Composable
private fun PillField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    trailingIcon: ImageVector? = null
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        FieldLabel(label)
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = TextStyle(color = TextPrimary, fontSize = 16.sp),
            cursorBrush = SolidColor(Accent),
            modifier = Modifier.fillMaxWidth().height(50.dp),
            decorationBox = { inner ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(24.dp))
                        .background(CardSurface)
                        .border(1.dp, TextMuted, RoundedCornerShape(24.dp))
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        if (value.isEmpty()) Text(placeholder, color = TextMuted, fontSize = 16.sp)
                        inner()
                    }
                    if (trailingIcon != null) {
                        Icon(trailingIcon, null, tint = TextPrimary, modifier = Modifier.size(20.dp))
                    }
                }
            }
        )
    }
}

// ======================================================================
// Date helpers
// ======================================================================

private const val DAY_MS = 86_400_000L

private fun formatShort(timestamp: Long): String =
    SimpleDateFormat("MMM d", Locale.getDefault()).format(Date(timestamp))

private fun formatLong(timestamp: Long): String =
    SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(timestamp))

private fun daysAgo(timestamp: Long): String {
    val days = ((System.currentTimeMillis() - timestamp) / DAY_MS).toInt()
    return when (days) {
        0 -> "today"
        1 -> "1 day ago"
        else -> "$days days ago"
    }
}

private fun daysUntil(timestamp: Long): Int =
    ((timestamp - System.currentTimeMillis()) / DAY_MS).toInt()