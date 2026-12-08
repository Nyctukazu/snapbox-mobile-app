package com.example.snapboxmobileapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.snapboxmobileapp.data.local.*
import com.example.snapboxmobileapp.ui.components.*
import com.example.snapboxmobileapp.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun CustodianDetailScreen(
    viewModel: CustodianDetailViewModel,
    onBack: () -> Unit,
    onAssetClick: (Long) -> Unit,
    contentPadding: PaddingValues = PaddingValues()
) {
    val state by viewModel.uiState.collectAsState()
    val holder = state.holder

    if (holder == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Bg),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Accent)
        }
        return
    }

    if (state.isEditing) {
        CustodianEditScreen(
            holder = holder,
            onCancel = { viewModel.setEditing(false) },
            onSave = { updated -> viewModel.saveHolder(updated) },
            contentPadding = contentPadding
        )
    } else {
        CustodianInfoScreen(
            state = state,
            onBack = onBack,
            onEdit = { viewModel.setEditing(true) },
            onAssetClick = onAssetClick,
            contentPadding = contentPadding
        )
    }
}

@Composable
private fun CustodianInfoScreen(
    state: CustodianDetailUiState,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onAssetClick: (Long) -> Unit,
    contentPadding: PaddingValues
) {
    val holder = state.holder ?: return

    val initials = buildString {
        if (holder.firstName.isNotEmpty()) append(holder.firstName.first())
        if (holder.lastName.isNotEmpty()) append(holder.lastName.first())
    }.uppercase()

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
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = TextPrimary
                        )
                    }
                    Text(
                        text = "C U S T O D I A N",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp
                        ),
                        color = TextPrimary
                    )
                }

                Button(
                    onClick = onEdit,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = TextPrimary
                    ),
                    shape = RoundedCornerShape(50),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = TextPrimary
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Edit",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary
                    )
                }
            }
        }

        // Main Profile Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(IconTile),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = initials,
                                color = Color.White,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 22.sp
                                )
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "${holder.firstName} ${holder.lastName}",
                                color = TextPrimary,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                            )

                            if (!holder.ministry.isNullOrEmpty()) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .background(TextPrimary)
                                        .padding(horizontal = 10.dp, vertical = 3.dp)
                                ) {
                                    Text(
                                        text = holder.ministry,
                                        color = Color.White,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 11.sp
                                        )
                                    )
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = Border.copy(alpha = 0.2f))

                    // Email row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Email",
                                color = TextMuted,
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp)
                            )
                            Text(
                                text = holder.email ?: "None",
                                color = TextPrimary,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(IconTile)
                                .clickable { },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = "Email",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    // Phone row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Phone",
                                color = TextMuted,
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp)
                            )
                            Text(
                                text = holder.contactNumber ?: "None",
                                color = TextPrimary,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(IconTile)
                                .clickable { },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = "Call",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Text(
                        text = "You see Edit because you are an Assignment Officer.",
                        color = TextMuted,
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp)
                    )
                }
            }
        }

        // Stats Row (Holding, Overdue, Returned)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatCard(
                    number = state.holdingCount.toString(),
                    label = "Holding",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    number = state.overdueCount.toString(),
                    label = "Overdue",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    number = state.totalPastCount.toString(),
                    label = "Returned",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Overdue Warning Banner (if overdue assets exist)
        if (state.overdueCount > 0) {
            val overdueItem = state.overdueAssets.first()
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onAssetClick(overdueItem.assetId) },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = WarnColor)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(TextPrimary.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = null,
                                tint = TextPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${state.overdueCount} item is overdue",
                                color = TextPrimary,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "${overdueItem.assetName} - ${overdueItem.labelCode ?: ""} - due ${formatDateShort(overdueItem.dueDate)}",
                                color = TextPrimary,
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp)
                            )
                        }

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = TextPrimary
                        )
                    }
                }
            }
        }

        // Section: HOLDING NOW
        item {
            CapsText(
                text = "HOLDING NOW",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                if (state.holdingAssets.isEmpty()) {
                    Text(
                        text = "Not currently holding any assets.",
                        color = TextMuted,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(16.dp)
                    )
                } else {
                    Column {
                        state.holdingAssets.forEachIndexed { index, item ->
                            val dueDate = item.dueDate
                            val isOverdue = dueDate != null && dueDate < System.currentTimeMillis()
                            val daysOverdue = if (dueDate != null && isOverdue) calculateDaysOverdue(dueDate) else 0L
                            val daysDue = if (dueDate != null && !isOverdue) calculateDaysUntilDue(dueDate) else 0L

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onAssetClick(item.assetId) }
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(IconTile),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = getAssetIcon(item.assetName),
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = item.assetName,
                                        color = TextPrimary,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                    )
                                    Text(
                                        text = "${item.labelCode ?: ""} - since ${formatDateShort(item.assignedAt)}",
                                        color = TextMuted,
                                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp)
                                    )

                                    if (isOverdue) {
                                        Row(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(50))
                                                .background(ErrorColor)
                                                .padding(horizontal = 8.dp, vertical = 2.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Schedule,
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(10.dp)
                                            )
                                            Text(
                                                text = "Overdue $daysOverdue days",
                                                color = Color.White,
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            )
                                        }
                                    } else if (item.dueDate != null) {
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(50))
                                                .border(1.dp, TextMuted.copy(alpha = 0.4f), RoundedCornerShape(50))
                                                .padding(horizontal = 8.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = "Due in $daysDue days",
                                                color = TextMuted,
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            )
                                        }
                                    }
                                }

                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = null,
                                    tint = TextMuted
                                )
                            }

                            if (index < state.holdingAssets.size - 1) {
                                HorizontalDivider(color = Border.copy(alpha = 0.15f))
                            }
                        }
                    }
                }
            }
        }

        // Section: PAST ASSETS
        item {
            CapsText(
                text = "PAST ASSETS",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                if (state.pastAssets.isEmpty()) {
                    Text(
                        text = "No past assets recorded.",
                        color = TextMuted,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(16.dp)
                    )
                } else {
                    Column {
                        state.pastAssets.forEachIndexed { index, item ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onAssetClick(item.assetId) }
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(IconTile),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = getAssetIcon(item.assetName),
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = item.assetName,
                                        color = TextPrimary,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                    )
                                    Text(
                                        text = "${formatDateShort(item.assignedAt)} – ${formatDateShort(item.returnedAt)}",
                                        color = TextMuted,
                                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp)
                                    )
                                    ConditionBadge(item.returnCondition ?: AssetCondition.GOOD)
                                }

                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = null,
                                    tint = TextMuted
                                )
                            }

                            if (index < state.pastAssets.size - 1) {
                                HorizontalDivider(color = Border.copy(alpha = 0.15f))
                            }
                        }

                        HorizontalDivider(color = Border.copy(alpha = 0.15f))

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Showing ${state.pastAssets.size} of ${state.totalPastCount.coerceAtLeast(state.pastAssets.size)}",
                                color = TextMuted,
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp)
                            )
                            Text(
                                text = "Load more",
                                color = TextPrimary,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                modifier = Modifier.clickable { }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(number: String, label: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .padding(14.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = number,
                color = TextPrimary,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
            )
            Text(
                text = label,
                color = TextMuted,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp)
            )
        }
    }
}

@Composable
private fun CustodianEditScreen(
    holder: HolderEntity,
    onCancel: () -> Unit,
    onSave: (HolderEntity) -> Unit,
    contentPadding: PaddingValues
) {
    var firstName by remember { mutableStateOf(holder.firstName) }
    var lastName by remember { mutableStateOf(holder.lastName) }
    var email by remember { mutableStateOf(holder.email ?: "") }
    var phone by remember { mutableStateOf(holder.contactNumber ?: "") }
    var ministry by remember { mutableStateOf(holder.ministry ?: "") }
    var ministryExpanded by remember { mutableStateOf(false) }

    val ministryOptions = listOf(
        "Media Ministry",
        "Music Ministry",
        "Ushering",
        "Youth Ministry",
        "Admin Office"
    )

    val initials = buildString {
        if (firstName.isNotEmpty()) append(firstName.first())
        if (lastName.isNotEmpty()) append(lastName.first())
    }.uppercase()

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
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Top Header
        item {
            Text(
                text = "C U S T O D I A N",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                ),
                color = TextPrimary,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        // Profile Photo Section
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "PROFILE PHOTO",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        letterSpacing = 1.sp
                    ),
                    color = TextMuted
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(modifier = Modifier.size(64.dp)) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(IconTile),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = initials,
                                color = Color.White,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                )
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .align(Alignment.BottomEnd)
                                .clip(CircleShape)
                                .background(WarnColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.CameraAlt,
                                contentDescription = null,
                                tint = TextPrimary,
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = { },
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.White,
                                contentColor = TextPrimary
                            ),
                            border = BorderStroke(1.dp, Border.copy(alpha = 0.4f)),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "Change photo",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold)
                            )
                        }

                        OutlinedButton(
                            onClick = { },
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.White,
                                contentColor = TextPrimary
                            ),
                            border = BorderStroke(1.dp, Border.copy(alpha = 0.4f)),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "Remove",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                    }
                }
            }
        }

        // Form Fields
        item {
            OutlinedTextField(
                value = firstName,
                onValueChange = { firstName = it },
                label = { Text("First name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Accent,
                    unfocusedBorderColor = Border.copy(alpha = 0.4f)
                )
            )
        }

        item {
            OutlinedTextField(
                value = lastName,
                onValueChange = { lastName = it },
                label = { Text("Last name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Accent,
                    unfocusedBorderColor = Border.copy(alpha = 0.4f)
                )
            )
        }

        item {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Accent,
                    unfocusedBorderColor = Border.copy(alpha = 0.4f)
                )
            )
        }

        item {
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Phone") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Accent,
                    unfocusedBorderColor = Border.copy(alpha = 0.4f)
                )
            )
        }

        item {
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = ministry,
                    onValueChange = { },
                    readOnly = true,
                    enabled = false,
                    label = { Text("Ministry") },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Select Ministry",
                            tint = TextPrimary
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledTextColor = TextPrimary,
                        disabledContainerColor = Color.White,
                        disabledBorderColor = Border.copy(alpha = 0.4f),
                        disabledLabelColor = TextMuted,
                        disabledTrailingIconColor = TextPrimary
                    )
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { ministryExpanded = !ministryExpanded }
                )

                DropdownMenu(
                    expanded = ministryExpanded,
                    onDismissRequest = { ministryExpanded = false }
                ) {
                    ministryOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                ministry = option
                                ministryExpanded = false
                            }
                        )
                    }
                }
            }
        }

        // Info Callout Box
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Contact details only. Assets are managed through check out and check in.",
                        color = TextMuted,
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp)
                    )
                }
            }
        }

        // Action Buttons Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White,
                        contentColor = TextPrimary
                    ),
                    border = BorderStroke(1.dp, Border.copy(alpha = 0.4f)),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    Text(
                        text = "Cancel",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }

                Button(
                    onClick = {
                        onSave(
                            holder.copy(
                                firstName = firstName,
                                lastName = lastName,
                                email = email.ifEmpty { null },
                                contactNumber = phone.ifEmpty { null },
                                ministry = ministry.ifEmpty { null }
                            )
                        )
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Accent,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color.White
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Save changes",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }
        }
    }
}

private fun formatDateShort(timestamp: Long?): String {
    if (timestamp == null) return ""
    val sdf = SimpleDateFormat("MMM d", Locale.getDefault())
    return sdf.format(Date(timestamp))
}

private fun calculateDaysOverdue(dueDate: Long): Long {
    val diff = System.currentTimeMillis() - dueDate
    val days = diff / (1000 * 60 * 60 * 24L)
    return if (days <= 0) 1 else days
}

private fun calculateDaysUntilDue(dueDate: Long): Long {
    val diff = dueDate - System.currentTimeMillis()
    val days = diff / (1000 * 60 * 60 * 24L)
    return if (days <= 0) 0 else days
}

@Composable
private fun getAssetIcon(assetName: String): ImageVector {
    val lower = assetName.lowercase()
    return when {
        lower.contains("phone") || lower.contains("samsung") || lower.contains("a53") -> Icons.Default.Smartphone
        lower.contains("tripod") || lower.contains("camera") -> Icons.Default.PhotoCamera
        lower.contains("mic") || lower.contains("wireless") -> Icons.Default.Mic
        lower.contains("projector") || lower.contains("epson") -> Icons.Default.Videocam
        lower.contains("chair") || lower.contains("set") -> Icons.Default.EventSeat
        else -> Icons.Default.Build
    }
}

@Preview(showBackground = true)
@Composable
private fun CustodianInfoScreenPreview() {
    SnapBoxTheme {
        CustodianInfoScreen(
            state = CustodianDetailUiState(
                holder = HolderEntity(
                    id = 1,
                    firstName = "Flora Mayumi",
                    lastName = "Sakura",
                    email = "floramsakura@gmail.com",
                    ministry = "Media Ministry",
                    contactNumber = "0917 123 4567"
                ),
                holdingAssets = listOf(
                    CustodianHoldingItem(
                        assignmentId = 1,
                        assetId = 1,
                        assetName = "Samsung A53",
                        labelCode = "SAM-00012",
                        assignedAt = System.currentTimeMillis() - 5 * 86400000L,
                        dueDate = System.currentTimeMillis() + 7 * 86400000L,
                        condition = AssetCondition.GOOD
                    ),
                    CustodianHoldingItem(
                        assignmentId = 2,
                        assetId = 2,
                        assetName = "Tripod",
                        labelCode = "SAM-00019",
                        assignedAt = System.currentTimeMillis() - 14 * 86400000L,
                        dueDate = System.currentTimeMillis() - 3 * 86400000L,
                        condition = AssetCondition.NEEDS_REPAIR
                    )
                ),
                pastAssets = listOf(
                    CustodianPastItem(
                        assignmentId = 3,
                        assetId = 3,
                        assetName = "Wireless Mic Set",
                        assignedAt = System.currentTimeMillis() - 40 * 86400000L,
                        returnedAt = System.currentTimeMillis() - 23 * 86400000L,
                        returnCondition = AssetCondition.GOOD
                    ),
                    CustodianPastItem(
                        assignmentId = 4,
                        assetId = 4,
                        assetName = "Epson Projector",
                        assignedAt = System.currentTimeMillis() - 75 * 86400000L,
                        returnedAt = System.currentTimeMillis() - 72 * 86400000L,
                        returnCondition = AssetCondition.GOOD
                    ),
                    CustodianPastItem(
                        assignmentId = 5,
                        assetId = 5,
                        assetName = "Folding Chairs (set)",
                        assignedAt = System.currentTimeMillis() - 95 * 86400000L,
                        returnedAt = System.currentTimeMillis() - 93 * 86400000L,
                        returnCondition = AssetCondition.FAIR
                    )
                ),
                returnedCount = 14,
                isEditing = false,
                isLoading = false
            ),
            onBack = {},
            onEdit = {},
            onAssetClick = {},
            contentPadding = PaddingValues()
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CustodianEditScreenPreview() {
    SnapBoxTheme {
        CustodianEditScreen(
            holder = HolderEntity(
                id = 1,
                firstName = "Flora Mayumi",
                lastName = "Sakura",
                email = "floramsakura@gmail.com",
                ministry = "Media Ministry",
                contactNumber = "0917 123 4567"
            ),
            onCancel = {},
            onSave = {},
            contentPadding = PaddingValues()
        )
    }
}
