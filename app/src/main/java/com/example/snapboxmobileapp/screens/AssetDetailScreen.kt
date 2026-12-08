package com.example.snapboxmobileapp.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.snapboxmobileapp.data.local.*
import com.example.snapboxmobileapp.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val assetCardShape = RoundedCornerShape(20.dp)
private val assetTabs = listOf("Custody", "Repairs", "Activity", "Label")

@Composable
fun AssetDetailScreen(
    viewModel: AssetDetailViewModel,
    onBack: () -> Unit,
    contentPadding: PaddingValues = PaddingValues()
) {
    val state by viewModel.state.collectAsState()
    val asset = state.asset
    var editing by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableIntStateOf(0) }
    var showReport by remember { mutableStateOf(false) }
    var isSearchOpen by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    if (asset == null) {
        Box(Modifier.fillMaxSize().background(Bg), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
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

@Composable
private fun AssetPhoto(uri: String?, modifier: Modifier = Modifier) {
    if (uri != null) AsyncImage(model = uri, contentDescription = "Asset photo", modifier = modifier, contentScale = ContentScale.Crop)
    else Box(modifier.background(IconTile), contentAlignment = Alignment.Center) { Icon(Icons.Default.QrCode2, null, tint = Color.White, modifier = Modifier.size(32.dp)) }
}

@Composable
private fun SmallPill(text: String, background: Color, foreground: Color, outlined: Boolean = false) {
    Text(text, color = foreground, fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
        modifier = Modifier.clip(CircleShape).background(background).then(if (outlined) Modifier.padding(1.dp).background(background, CircleShape) else Modifier).padding(horizontal = 9.dp, vertical = 4.dp))
}

@Composable
private fun DetailPair(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = TextMuted, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
        Text(value, color = TextPrimary, fontWeight = FontWeight.SemiBold)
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

@Composable
private fun InitialsAvatar(first: String, last: String) {
    Box(Modifier.size(44.dp).clip(CircleShape).background(IconTile), contentAlignment = Alignment.Center) {
        Text("${first.firstOrNull() ?: '?'}${last.firstOrNull() ?: ' '}", color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun RepairCard(repair: RepairLogEntity) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { SectionTitle(if (repair.repairedAt == null) "OPEN" else "REPAIRED"); Spacer(Modifier.weight(1f)); SmallPill(if (repair.repairedAt == null) "Open" else "Repaired", if (repair.repairedAt == null) WarnColor else PassColor, TextPrimary) }
        Text(repair.issue, color = TextPrimary, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 10.dp))
        Text("Reported ${formatAssetDate(repair.reportedAt)}${repair.repairedAt?.let { " · repaired ${formatAssetDate(it)}" } ?: ""}", color = TextMuted, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 6.dp))
    }
}

@Composable
private fun ConditionHistoryCard(state: AssetDetailState) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        SectionTitle("CONDITION HISTORY")
        DetailPair(state.asset?.condition?.displayName() ?: "Condition", "Current")
        state.assignments.filter { it.returnCondition != null }.forEach { DetailPair(it.returnCondition!!.displayName(), formatAssetDate(it.returnedAt ?: it.assignedAt)) }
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
    }
}

@Composable
private fun WarrantyCard(asset: AssetEntity) {
    Column(Modifier.fillMaxWidth().clip(assetCardShape).background(SurfaceColor).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { SectionTitle("WARRANTY AND TAGS"); Spacer(Modifier.weight(1f)); SmallPill(if (asset.warrantyExpiry == null) "No warranty" else "Active", if (asset.warrantyExpiry == null) Border else PassColor, TextPrimary) }
        DetailPair("Warranty expires", asset.warrantyExpiry?.let { formatAssetDate(it) } ?: "Not set")
        DetailPair("Serial number", asset.serialNumber ?: "Not set")
        DetailPair("Old tag number", asset.oldTagNumber ?: "None")
    }
}

@Composable
private fun SectionTitle(text: String) { Text(text, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.1.sp) }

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
}

@Composable
private fun AssetInput(label: String, value: String, onValueChange: (String) -> Unit, placeholder: String = "") {
    Column {
        Text(label, color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        Spacer(Modifier.height(5.dp))
        OutlinedTextField(value = value, onValueChange = onValueChange, modifier = Modifier.fillMaxWidth(), singleLine = true,
            placeholder = { if (placeholder.isNotEmpty()) Text(placeholder, color = TextMuted) },
            shape = CircleShape, colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = SurfaceColor, focusedContainerColor = SurfaceColor, unfocusedBorderColor = Border, focusedBorderColor = Accent))
    }
}

private fun AssetStatus.displayName() = when (this) { AssetStatus.AVAILABLE -> "Available"; AssetStatus.CHECKED_OUT -> "Checked Out"; AssetStatus.STORED -> "Stored"; AssetStatus.UNUSABLE -> "Unusable" }
private fun AssetCondition.displayName() = when (this) { AssetCondition.GOOD -> "Good"; AssetCondition.FAIR -> "Fair"; AssetCondition.NEEDS_REPAIR -> "Needs repair"; AssetCondition.DAMAGED -> "Damaged" }
private fun formatAssetDate(time: Long): String = SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(time))
