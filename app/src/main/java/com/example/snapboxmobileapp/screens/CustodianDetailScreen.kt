package com.example.snapboxmobileapp.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Smartphone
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
import com.example.snapboxmobileapp.data.local.AssetCondition
import com.example.snapboxmobileapp.data.local.HolderEntity
import com.example.snapboxmobileapp.data.local.HolderAssetItem
import com.example.snapboxmobileapp.screens.CustodianDetailState
import com.example.snapboxmobileapp.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val cardShape = RoundedCornerShape(20.dp)
private val ministries = listOf("Media Ministry", "Music Ministry", "Ushering", "Youth Ministry", "Admin Office", "Worship Ministry", "Other")

@Composable
fun CustodianDetailScreen(
    viewModel: CustodianDetailViewModel,
    onBack: () -> Unit,
    onAssetClick: (Long) -> Unit,
    contentPadding: PaddingValues = PaddingValues()
) {
    val state by viewModel.state.collectAsState()
    val holder = state.holder
    var editing by remember { mutableStateOf(false) }
    if (holder == null) {
        Box(Modifier.fillMaxSize().background(Bg), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        return
    }
    if (editing) {
        CustodianEditContent(holder, onCancel = { editing = false }, onSave = { updated ->
            viewModel.save(updated) { editing = false }
        }, contentPadding = contentPadding)
    } else {
        CustodianInfoContent(
            holder = holder,
            state = state,
            onEdit = { editing = true },
            onBack = onBack,
            onAssetClick = onAssetClick,
            contentPadding = contentPadding
        )
    }
}

@Composable
private fun CustodianInfoContent(
    holder: HolderEntity,
    state: CustodianDetailState,
    onEdit: () -> Unit,
    onBack: () -> Unit,
    onAssetClick: (Long) -> Unit,
    contentPadding: PaddingValues
)  {
    var isSearchOpen by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val q = searchQuery.trim()
    val allAssets = if (q.isEmpty()) state.assets else state.assets.filter {
        it.name.contains(q, ignoreCase = true) || (it.labelCode?.contains(q, ignoreCase = true) == true)
    }

    val active = allAssets.filter { it.returnedAt == null }
    val past = allAssets.filter { it.returnedAt != null }
    val overdue = active.count { it.dueDate != null && it.dueDate < System.currentTimeMillis() }
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Bg),
        contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = contentPadding.calculateTopPadding() + 20.dp, bottom = contentPadding.calculateBottomPadding() + 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextPrimary) }
                    CapsText("CUSTODIAN", MaterialTheme.typography.headlineMedium, color = TextPrimary)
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
                            contentDescription = "Search custodian assets",
                            tint = if (isSearchOpen) Accent else Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    OutlinedButton(onClick = onEdit, contentPadding = PaddingValues(horizontal = 14.dp, vertical = 7.dp)) {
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
                            "Search assigned assets...",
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
        item {
            Column(Modifier.fillMaxWidth().clip(cardShape).background(SurfaceColor).padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ProfileAvatar(holder.photoUri, holder.firstName, holder.lastName, 72)
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text("${holder.firstName} ${holder.lastName}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Spacer(Modifier.height(5.dp))
                        Text(holder.ministry.orEmpty(), color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, modifier = Modifier.clip(CircleShape).background(TextPrimary).padding(horizontal = 11.dp, vertical = 4.dp))
                    }
                }
                HorizontalDivider(Modifier.padding(vertical = 14.dp), color = Border.copy(alpha = .35f))
                ContactLine("Email", holder.email ?: "Not provided", Icons.Default.Email)
                Spacer(Modifier.height(12.dp))
                ContactLine("Phone", holder.contactNumber ?: "Not provided", Icons.Default.Phone)
                Spacer(Modifier.height(12.dp))
                Text("You see Edit because you are an Assignment Officer.", color = TextMuted, style = MaterialTheme.typography.bodySmall)
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CountCard(active.size.toString(), "Holding", Modifier.weight(1f))
                CountCard(overdue.toString(), "Overdue", Modifier.weight(1f))
                CountCard(past.size.toString(), "Returned", Modifier.weight(1f))
            }
        }
        if (overdue > 0) item {
            Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(WarnColor).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Schedule, null, tint = TextPrimary)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("$overdue ${if (overdue == 1) "item is" else "items are"} overdue", fontWeight = FontWeight.Bold, color = TextPrimary)
                    Text(active.firstOrNull { it.dueDate != null && it.dueDate < System.currentTimeMillis() }?.let { "${it.name} · ${it.labelCode.orEmpty()}" } ?: "Please arrange return", color = TextPrimary, style = MaterialTheme.typography.bodySmall)
                }
                Icon(Icons.Default.ChevronRight, null, tint = TextPrimary)
            }
        }
        item {
            AssetSection("HOLDING NOW", active, true, onAssetClick)
        }

        item {
            AssetSection("PAST ASSETS", past, false, onAssetClick)
        }
    }
}

@Composable
private fun AssetSection(
    title: String,
    assets: List<HolderAssetItem>,
    active: Boolean,
    onAssetClick: (Long) -> Unit
) {
    Column(Modifier.fillMaxWidth().clip(cardShape).background(SurfaceColor).padding(horizontal = 16.dp, vertical = 14.dp)) {
        Text(title, color = TextPrimary, fontWeight = FontWeight.SemiBold, letterSpacing = 1.2.sp, fontSize = 14.sp)
        if (assets.isEmpty()) {
            Text(if (active) "No assets currently assigned." else "No returned assets yet.", color = TextMuted, modifier = Modifier.padding(top = 14.dp))
        } else assets.forEachIndexed { index, asset ->
            if (index > 0) HorizontalDivider(Modifier.padding(vertical = 12.dp), color = Border.copy(alpha = .35f))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable {
                        onAssetClick(asset.assetId)
                    }
                    .padding(vertical = 4.dp)
            ) {
                Box(Modifier.size(44.dp).clip(RoundedCornerShape(13.dp)).background(IconTile), contentAlignment = Alignment.Center) {
                    Icon(if (asset.name.contains("phone", true)) Icons.Default.Smartphone else Icons.Default.CameraAlt, null, tint = Color.White)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(asset.name, color = TextPrimary, fontWeight = FontWeight.SemiBold)
                    Text("${asset.labelCode ?: "No asset code"} · ${if (active) "since" else "returned"} ${formatDate(if (active) asset.assignedAt else asset.returnedAt ?: asset.assignedAt)}", color = TextMuted, style = MaterialTheme.typography.bodySmall)
                    val overdue = active && asset.dueDate != null && asset.dueDate < System.currentTimeMillis()
                    val badge = when { overdue -> "Overdue"; active && asset.dueDate != null -> "Due ${formatDate(asset.dueDate)}"; asset.condition == AssetCondition.GOOD -> "Good"; asset.condition == AssetCondition.FAIR -> "Fair"; else -> asset.condition.name.replace('_', ' ').lowercase().replaceFirstChar { it.uppercase() } }
                    Text(badge, color = if (overdue) Color.White else TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 3.dp).clip(CircleShape).background(if (overdue) ErrorColor else SurfaceColor).then(if (!overdue) Modifier.background(Color.Transparent) else Modifier).padding(horizontal = 8.dp, vertical = 2.dp))
                }
                Icon(Icons.Default.ChevronRight, null, tint = TextMuted)
            }
        }
    }
}

@Composable
private fun CountCard(value: String, label: String, modifier: Modifier = Modifier) {
    Column(modifier.clip(RoundedCornerShape(16.dp)).background(SurfaceColor).padding(12.dp)) {
        Text(value, fontSize = 25.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        Text(label, fontSize = 12.sp, color = TextMuted)
    }
}

@Composable
private fun ContactLine(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(label, color = TextMuted, style = MaterialTheme.typography.bodySmall)
            Text(value, color = TextPrimary, fontWeight = FontWeight.SemiBold)
        }
        Box(Modifier.size(44.dp).clip(CircleShape).background(IconTile), contentAlignment = Alignment.Center) { Icon(icon, null, tint = Color.White) }
    }
}

@Composable
private fun CustodianEditContent(holder: HolderEntity, onCancel: () -> Unit, onSave: (HolderEntity) -> Unit, contentPadding: PaddingValues) {
    var firstName by remember(holder.id) { mutableStateOf(holder.firstName) }
    var lastName by remember(holder.id) { mutableStateOf(holder.lastName) }
    var email by remember(holder.id) { mutableStateOf(holder.email.orEmpty()) }
    var phone by remember(holder.id) { mutableStateOf(holder.contactNumber.orEmpty()) }
    var ministry by remember(holder.id) { mutableStateOf(holder.ministry ?: ministries.first()) }
    var photoUri by remember(holder.id) { mutableStateOf(holder.photoUri) }
    var ministryExpanded by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) } catch (_: Exception) { }
            photoUri = uri.toString()
        }
    }
    LazyColumn(Modifier.fillMaxSize().background(Bg), contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = contentPadding.calculateTopPadding() + 20.dp, bottom = contentPadding.calculateBottomPadding() + 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { CapsText("CUSTODIAN", MaterialTheme.typography.headlineMedium, color = TextPrimary) }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box {
                    ProfileAvatar(photoUri, firstName, lastName, 64)
                    Box(Modifier.align(Alignment.BottomEnd).size(24.dp).clip(CircleShape).background(Accent), contentAlignment = Alignment.Center) { Icon(Icons.Default.CameraAlt, null, tint = TextPrimary, modifier = Modifier.size(15.dp)) }
                }
                Spacer(Modifier.width(14.dp))
                Column {
                    Text("PROFILE PHOTO", color = TextPrimary, fontWeight = FontWeight.SemiBold, letterSpacing = 1.sp, fontSize = 13.sp)
                    Spacer(Modifier.height(5.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { photoPicker.launch(arrayOf("image/*")) }, colors = ButtonDefaults.buttonColors(containerColor = SurfaceColor, contentColor = TextPrimary), contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)) { Text("Change photo") }
                        OutlinedButton(onClick = { photoUri = null }, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)) { Text("Remove") }
                    }
                }
            }
        }
        item { LabeledInput("First name", firstName, { firstName = it }) }
        item { LabeledInput("Last name", lastName, { lastName = it }) }
        item { LabeledInput("Email", email, { email = it }, KeyboardType.Email) }
        item { LabeledInput("Phone", phone, { phone = it }, KeyboardType.Phone) }
        item {
            Column {
                Text("Ministry", color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Spacer(Modifier.height(5.dp))
                Box {
                    OutlinedButton(onClick = { ministryExpanded = true }, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(28.dp), colors = ButtonDefaults.outlinedButtonColors(containerColor = SurfaceColor), contentPadding = PaddingValues(horizontal = 16.dp)) {
                        Text(ministry, modifier = Modifier.weight(1f), color = TextPrimary); Text("⌄", color = TextPrimary, fontSize = 20.sp)
                    }
                    DropdownMenu(expanded = ministryExpanded, onDismissRequest = { ministryExpanded = false }) {
                        ministries.forEach { option -> DropdownMenuItem(text = { Text(option) }, onClick = { ministry = option; ministryExpanded = false }) }
                    }
                }
            }
        }
        item {
            Row(Modifier.fillMaxWidth().clip(cardShape).background(SurfaceColor).padding(12.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.Info, null, tint = TextPrimary, modifier = Modifier.padding(end = 8.dp).size(18.dp))
                Text("Contact details only. Assets are managed through check out and check in.", color = TextPrimary, style = MaterialTheme.typography.bodySmall)
            }
        }
        item {
            if (error != null) Text(error!!, color = ErrorColor, style = MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f).height(48.dp), shape = RoundedCornerShape(28.dp)) { Text("Cancel") }
                Button(onClick = {
                    when {
                        firstName.isBlank() || lastName.isBlank() -> error = "First and last name are required."
                        email.isNotBlank() && !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> error = "Enter a valid email address."
                        else -> onSave(holder.copy(firstName = firstName.trim(), lastName = lastName.trim(), email = email.trim().ifBlank { null }, contactNumber = phone.trim().ifBlank { null }, ministry = ministry, photoUri = photoUri))
                    }
                }, modifier = Modifier.weight(1.7f).height(48.dp), shape = RoundedCornerShape(28.dp), colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.White)) {
                    Icon(Icons.Default.Check, null); Spacer(Modifier.width(6.dp)); Text("Save changes", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun LabeledInput(label: String, value: String, onChange: (String) -> Unit, keyboard: KeyboardType = KeyboardType.Text) {
    Column {
        Text(label, color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        Spacer(Modifier.height(4.dp))
        OutlinedTextField(value = value, onValueChange = onChange, modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(28.dp), keyboardOptions = KeyboardOptions(keyboardType = keyboard), colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = SurfaceColor, unfocusedContainerColor = SurfaceColor, focusedBorderColor = Border, unfocusedBorderColor = Border, focusedTextColor = TextPrimary, unfocusedTextColor = TextPrimary))
    }
}

@Composable
private fun ProfileAvatar(uri: String?, first: String, last: String, size: Int) {
    Box(Modifier.size(size.dp).clip(CircleShape).background(IconTile), contentAlignment = Alignment.Center) {
        if (uri != null) AsyncImage(model = uri, contentDescription = "Custodian profile photo", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        else Text((first.firstOrNull()?.toString() ?: "") + (last.firstOrNull()?.toString() ?: ""), color = Color.White, fontWeight = FontWeight.Bold, fontSize = (size / 3).sp)
    }
}

private fun formatDate(time: Long): String = SimpleDateFormat("MMM d", Locale.getDefault()).format(Date(time))
