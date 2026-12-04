package com.example.snapboxmobileapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.snapboxmobileapp.data.local.ActivityListItem
import com.example.snapboxmobileapp.data.local.ActivityType
import com.example.snapboxmobileapp.data.local.AssetCondition
import com.example.snapboxmobileapp.data.local.AssetStatus
import com.example.snapboxmobileapp.ui.theme.Border
import com.example.snapboxmobileapp.ui.theme.CapsText
import com.example.snapboxmobileapp.ui.theme.IconTile
import com.example.snapboxmobileapp.ui.theme.SnapBoxTheme
import com.example.snapboxmobileapp.ui.theme.SurfaceColor
import com.example.snapboxmobileapp.ui.theme.TextMuted
import com.example.snapboxmobileapp.ui.theme.TextPrimary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ActivityCard(
    item: ActivityListItem,
    onAssetClick: (Long) -> Unit,
    onCustodianClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val timeText = remember(item.occurredAt) {
        SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date(item.occurredAt))
    }

    val holderFullName = remember(item.holderFirstName, item.holderLastName) {
        listOfNotNull(item.holderFirstName, item.holderLastName)
            .joinToString(" ")
            .trim()
            .takeIf { it.isNotEmpty() }
    }

    val displayTitle = remember(item.type, item.title, holderFullName) {
        when (item.type) {
            ActivityType.CHECKED_OUT if holderFullName != null ->
                "CHECKED OUT AN ASSET TO $holderFullName"

            ActivityType.CHECKED_IN if holderFullName != null ->
                "CHECKED IN AN ASSET FROM $holderFullName"

            else -> item.title
        }
    }

    val hasAsset = item.assetId != null &&
        item.assetName != null &&
        item.assetStatus != null &&
        item.assetCondition != null
    val hasHolder = item.holderId != null && holderFullName != null

    val cardShape = RoundedCornerShape(20.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(SurfaceColor)
            .border(1.dp, Border.copy(alpha = 0.45f), cardShape)
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = timeText,
                color = TextMuted,
                style = MaterialTheme.typography.bodyMedium
            )
            CapsText(
                text = displayTitle,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary
            )
        }

        if (hasAsset) {
            ActivityAssetRow(
                name = item.assetName,
                labelCode = item.assetLabelCode,
                status = item.assetStatus,
                condition = item.assetCondition,
                location = item.assetLocation,
                onClick = { onAssetClick(item.assetId) }
            )
        }

        if (hasAsset && hasHolder) {
            HorizontalDivider(color = Border.copy(alpha = 0.15f))
        }

        if (hasHolder) {
            ActivityCustodianRow(
                firstName = item.holderFirstName.orEmpty(),
                lastName = item.holderLastName.orEmpty(),
                email = item.holderEmail,
                ministry = item.holderMinistry,
                contactNumber = item.holderContactNumber,
                assetCount = item.holderAssetCount,
                onClick = { onCustodianClick(item.holderId) }
            )
        }

        if (!item.note.isNullOrBlank()) {
            Text(
                text = item.note,
                color = TextMuted,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun ActivityAssetRow(
    name: String,
    labelCode: String?,
    status: AssetStatus,
    condition: AssetCondition,
    location: String?,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(IconTile),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Build,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = name,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                StatusBadge(status)
                ConditionBadge(condition)
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = labelCode ?: "No label",
                    color = TextMuted,
                    style = MaterialTheme.typography.bodyMedium
                )
                if (!location.isNullOrBlank()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = TextPrimary,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = location,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }
                }
            }
        }

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = TextPrimary
        )
    }
}

@Composable
private fun ActivityCustodianRow(
    firstName: String,
    lastName: String,
    email: String?,
    ministry: String?,
    contactNumber: String?,
    assetCount: Int?,
    onClick: () -> Unit
) {
    val initials = buildString {
        if (firstName.isNotEmpty()) append(firstName.first())
        if (lastName.isNotEmpty()) append(lastName.first())
    }.uppercase()

    val details = buildString {
        if (!ministry.isNullOrEmpty()) {
            append(ministry)
            if (!contactNumber.isNullOrEmpty()) append(" · ")
        }
        if (!contactNumber.isNullOrEmpty()) {
            append(contactNumber)
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(IconTile),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials,
                color = Color.White,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, fontSize = 16.sp)
            )
        }

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$firstName $lastName".trim(),
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold),
                    modifier = Modifier.weight(1f)
                )

                if (assetCount != null) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .border(1.dp, TextPrimary.copy(alpha = 0.3f), RoundedCornerShape(50))
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Build,
                            contentDescription = null,
                            tint = TextPrimary,
                            modifier = Modifier.size(10.dp)
                        )
                        Text(
                            text = "$assetCount ${if (assetCount == 1) "asset" else "assets"}",
                            color = TextPrimary,
                            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
                        )
                    }
                }
            }

            if (!email.isNullOrEmpty()) {
                Text(
                    text = email,
                    color = TextMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp)
                )
            }

            if (details.isNotEmpty()) {
                Text(
                    text = details,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp, fontWeight = FontWeight.Medium)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ActivityCardPreview() {
    SnapBoxTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ActivityCard(
                item = ActivityListItem(
                    id = 1,
                    type = ActivityType.ENCODED_ASSET,
                    title = "ENCODED A NEW ASSET",
                    occurredAt = System.currentTimeMillis(),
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
                onAssetClick = {},
                onCustodianClick = {}
            )
            ActivityCard(
                item = ActivityListItem(
                    id = 2,
                    type = ActivityType.ADDED_CUSTODIAN,
                    title = "ADDED A NEW CUSTODIAN",
                    occurredAt = System.currentTimeMillis(),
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
                ),
                onAssetClick = {},
                onCustodianClick = {}
            )
        }
    }
}
