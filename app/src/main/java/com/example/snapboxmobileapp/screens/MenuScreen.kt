package com.example.snapboxmobileapp.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.automirrored.outlined.ListAlt
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.LockReset
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Support
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.res.painterResource
import com.example.snapboxmobileapp.R
import com.example.snapboxmobileapp.ui.theme.Accent
import com.example.snapboxmobileapp.ui.theme.Border
import com.example.snapboxmobileapp.ui.theme.CapsText
import com.example.snapboxmobileapp.ui.theme.ErrorColor
import com.example.snapboxmobileapp.ui.theme.IconTile
import com.example.snapboxmobileapp.ui.theme.SurfaceColor
import com.example.snapboxmobileapp.ui.theme.TextMuted
import com.example.snapboxmobileapp.ui.theme.TextPrimary
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.snapboxmobileapp.ui.theme.SnapBoxTheme
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Support
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material.icons.automirrored.outlined.Assignment
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.ArrowCircleUp
import androidx.compose.material.icons.outlined.DisabledByDefault
import androidx.compose.material.icons.outlined.EventBusy
import androidx.compose.material.icons.outlined.GppMaybe

data class MenuItemData(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

data class NotificationToggleItem(
    val key: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

data class UserProfile(
    val fullName: String = "Laurence Ryan Cruz",
    val email: String = "laurenceryancruz@gmail.com",
    val mobileNumber: String = "",
    val position: String = "IT Support"
) {
    val initials: String
        get() {
            val parts = fullName.trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }
            return when {
                parts.size >= 2 -> "${parts.first().first()}${parts.last().first()}".uppercase()
                parts.size == 1 -> parts.first().take(2).uppercase()
                else -> "LC"
            }
        }
}

@Composable
fun MenuScreen() {
    var currentScreen by remember { mutableStateOf("main_menu") }

    val notificationSettings = remember {
        mutableStateMapOf(
            "checked_out" to true,
            "return_due" to true,
            "unusable_assets" to true,
            "audit_due" to false,
            "not_verified" to true,
            "app_updates" to true
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFF6D5B8)
    ) { innerPadding ->
        val pad = Modifier.padding(innerPadding)
        val goBack = { currentScreen = "main_menu" }

        when (currentScreen) {
            "main_menu" -> MainMenuScreen(
                onNavigateToNotifications = { currentScreen = "notifications" },
                onNavigateToManageLabels = { currentScreen = "manage_labels" },
                onNavigateToExportReports = { currentScreen = "export_reports" },
                onNavigateToManageLocations = { currentScreen = "manage_locations" },
                onNavigateToAboutUs = { currentScreen = "about_us" },
                onNavigateToPrivacyPolicy = { currentScreen = "privacy_policy" },
                onNavigateToHelpCenter = { currentScreen = "help_center" },
                modifier = pad
            )
            "notifications" -> NotificationsScreen(
                settings = notificationSettings,
                onToggle = { key, checked -> notificationSettings[key] = checked },
                onBack = goBack,
                modifier = pad
            )
            "manage_labels" -> ManageLabelsScreen(onBack = goBack, modifier = pad)
            "export_reports" -> ExportReportsScreen(onBack = goBack, modifier = pad)
            "manage_locations" -> ManageLocationsScreen(onBack = goBack, modifier = pad)
            "about_us" -> AboutUsScreen(onBack = goBack, modifier = pad)
            "privacy_policy" -> PrivacyPolicyScreen(onBack = goBack, modifier = pad)
            "help_center" -> HelpCenterScreen(onBack = goBack, modifier = pad)
        }
    }
}

@Composable
fun MainMenuScreen(
    onNavigateToNotifications: () -> Unit,
    onNavigateToManageLabels: () -> Unit,
    onNavigateToExportReports: () -> Unit,
    onNavigateToManageLocations: () -> Unit,
    onNavigateToAboutUs: () -> Unit,
    onNavigateToPrivacyPolicy: () -> Unit,
    onNavigateToHelpCenter: () -> Unit,
    modifier: Modifier = Modifier
) {
    val notificationItems = listOf(
        MenuItemData(
            "Notifications",
            "Choose which alerts and reminders you receive",
            Icons.Outlined.Notifications
        ) { onNavigateToNotifications() }
    )

    val workToolsItems = listOf(
        MenuItemData(
            "Manage Labels",
            "Browse, filter and export QR labels as a printable PDF",
            Icons.Outlined.EditNote
        ) { onNavigateToManageLabels() },
        MenuItemData(
            "Export Reports",
            "Download dashboard data or asset information as Excel",
            Icons.AutoMirrored.Outlined.ExitToApp
        ) { onNavigateToExportReports() },
        MenuItemData(
            "Manage Locations",
            "Add, rename or delete rooms like Yadah Room or Storage Room 1",
            Icons.Outlined.LocationOn
        ) { onNavigateToManageLocations() }
    )

    val supportItems = listOf(
        MenuItemData(
            "About Us",
            "Learn what SnapBox does and how to contact us",
            Icons.AutoMirrored.Outlined.ListAlt
        ) { onNavigateToAboutUs() },
        MenuItemData(
            "Privacy Policy",
            "See what we collect and how your data is used",
            Icons.Outlined.VerifiedUser
        ) { onNavigateToPrivacyPolicy() },
        MenuItemData(
            "Help Center",
            "Find answers or contact support",
            Icons.Outlined.Support
        ) { onNavigateToHelpCenter() }
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 32.dp)
    ) {
        Text(
            text = "MAIN MENU",
            color = Color(0xFF2B3044),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 6.sp,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
        )

        MenuSection(title = "NOTIFICATIONS", items = notificationItems)
        Spacer(Modifier.height(20.dp))
        MenuSection(title = "WORK TOOLS", items = workToolsItems)
        Spacer(Modifier.height(20.dp))
        MenuSection(title = "SUPPORT", items = supportItems)

        Spacer(Modifier.height(20.dp))
        Text(
            text = "Version 1.0.0",
            color = Color(0xFF5D606E),
            fontSize = 13.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun Header(
    profile: UserProfile,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFF6D5B8))
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        Text(
            text = "MAIN MENU",
            color = Color(0xFF2B3044),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 6.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFBF6F3)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = profile.initials,
                    color = Color(0xFF2B3044),
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = profile.fullName,
                    color = Color(0xFF2B3044),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = profile.email,
                    color = Color(0xFF6B6E7B),
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            RoleBadge(
                text = "Inventory Manager",
                backgroundColor = Color(0xFFFF8500),
                textColor = Color.White,
                modifier = Modifier.weight(1f)
            )
            RoleBadge(
                text = "Assignment Officer",
                backgroundColor = Color(0xFFFF8500),
                textColor = Color.White,
                modifier = Modifier.weight(1f)
            )
            RoleBadge(
                text = "Super Admin",
                backgroundColor = Color(0xFF2B3044),
                textColor = Color(0xFFFF8500),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun RoleBadge(
    text: String,
    backgroundColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
            .padding(vertical = 8.dp, horizontal = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            fontStyle = FontStyle.Italic,
            maxLines = 1
        )
    }
}

@Composable
fun MenuSection(
    title: String,
    items: List<MenuItemData>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = title,
            color = Color(0xFF5D606E),
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = Color(0xFFFBF6F3),
            border = BorderStroke(1.dp, Color(0xFF2B3044).copy(alpha = 0.5f))
        ) {
            Column {
                items.forEachIndexed { index, item ->
                    MenuRowItem(
                        title = item.title,
                        subtitle = item.subtitle,
                        icon = item.icon,
                        onClick = item.onClick
                    )
                    if (index < items.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            thickness = 1.dp,
                            color = Color(0xFF2B3044).copy(alpha = 0.15f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MenuRowItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF2B3044),
            modifier = Modifier.size(24.dp)
        )

        Spacer(Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = Color(0xFF2B3044),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = subtitle,
                color = Color(0xFF6B6E7B),
                fontSize = 11.sp,
                fontStyle = FontStyle.Italic,
                lineHeight = 14.sp
            )
        }

        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFF2B3044),
            modifier = Modifier.size(24.dp)
        )
    }
}

// ==========================================
// NOTIFICATIONS SCREEN
// ==========================================

@Composable
fun NotificationsScreen(
    settings: Map<String, Boolean>,
    onToggle: (String, Boolean) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val assetsItems = listOf(
        NotificationToggleItem(
            key = "checked_out",
            title = "Assets checked out to you",
            subtitle = "Receive notifications about the assets you hold",
            icon = Icons.AutoMirrored.Outlined.OpenInNew
        ),
        NotificationToggleItem(
            key = "return_due",
            title = "Return due or overdue",
            subtitle = "Notify you when an asset is overdue",
            icon = Icons.Outlined.EventBusy
        ),
        NotificationToggleItem(
            key = "unusable_assets",
            title = "Unusable assets",
            subtitle = "Receive notifications of assets that needs attention or unusable",
            icon = Icons.Outlined.DisabledByDefault
        )
    )

    val auditItems = listOf(
        NotificationToggleItem(
            key = "audit_due",
            title = "Audit due",
            subtitle = "Receive notifications about assets that are on due",
            icon = Icons.AutoMirrored.Outlined.Assignment
        ),
        NotificationToggleItem(
            key = "not_verified",
            title = "Not verified assets",
            subtitle = "Receive notifications of assets that are not verified within 90 days",
            icon = Icons.Outlined.GppMaybe
        )
    )

    val systemItems = listOf(
        NotificationToggleItem(
            key = "app_updates",
            title = "App Updates",
            subtitle = "Get notified when a new updates is released",
            icon = Icons.Outlined.ArrowCircleUp
        )
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 12.dp)
            .padding(bottom = 32.dp)
    ) {
        // Back arrow + title on one row
        Row(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Back",
                tint = Color(0xFF2B3044),
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .clickable { onBack() }
            )
            Spacer(Modifier.width(14.dp))
            Text(
                text = "NOTIFICATIONS",
                color = Color(0xFF2B3044),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp,
                maxLines = 1
            )
        }

        Spacer(Modifier.height(20.dp))

        NotificationSection("ASSETS", assetsItems, settings, onToggle)
        Spacer(Modifier.height(20.dp))
        NotificationSection("AUDIT", auditItems, settings, onToggle)
        Spacer(Modifier.height(20.dp))
        NotificationSection("SYSTEM", systemItems, settings, onToggle)
    }
}

@Composable
fun NotificationSection(
    title: String,
    items: List<NotificationToggleItem>,
    settings: Map<String, Boolean>,
    onToggle: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = title,
            color = Color(0xFF5D606E),
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = Color(0xFFFBF6F3),
            border = BorderStroke(1.dp, Color(0xFF2B3044).copy(alpha = 0.5f))
        ) {
            Column {
                items.forEachIndexed { index, item ->
                    val isChecked = settings[item.key] ?: false
                    NotificationToggleRow(
                        item = item,
                        checked = isChecked,
                        onCheckedChange = { onToggle(item.key, it) }
                    )
                    if (index < items.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            thickness = 1.dp,
                            color = Color(0xFF2B3044).copy(alpha = 0.15f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NotificationToggleRow(
    item: NotificationToggleItem,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = null,
            tint = Color(0xFF2B3044),
            modifier = Modifier.size(26.dp)
        )

        Spacer(Modifier.width(14.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp)
        ) {
            Text(
                text = item.title,
                color = Color(0xFF2B3044),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = item.subtitle,
                color = Color(0xFF6B6E7B),
                fontSize = 10.sp,
                fontStyle = FontStyle.Italic,
                lineHeight = 13.sp
            )
        }

        Text(
            text = if (checked) "On" else "Off",
            color = Color(0xFF2B3044),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .width(30.dp)
                .padding(end = 0.dp)
        )

        Spacer(Modifier.width(8.dp))

        CustomNotificationSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
fun CustomNotificationSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val trackColor by animateColorAsState(
        targetValue = if (checked) Color(0xFFFF8500) else Color(0xFF5A617A),
        label = "trackColor"
    )
    val thumbColor by animateColorAsState(
        targetValue = if (checked) Color.White else Color(0xFF2B3044),
        label = "thumbColor"
    )
    val thumbOffset by animateDpAsState(
        targetValue = if (checked) 24.dp else 4.dp,
        label = "thumbOffset"
    )

    Box(
        modifier = Modifier
            .width(52.dp)
            .height(30.dp)
            .clip(RoundedCornerShape(50))
            .background(trackColor)
            .clickable { onCheckedChange(!checked) },
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .offset(x = thumbOffset)
                .size(22.dp)
                .clip(CircleShape)
                .background(thumbColor)
        )
    }
}

@Composable
fun BackTopBar(onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable { onBack() }
            .padding(vertical = 4.dp, horizontal = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = "Back",
            tint = Color(0xFF2B3044),
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = "Back",
            color = Color(0xFF6B6E7B),
            fontSize = 13.sp,
            fontStyle = FontStyle.Italic
        )
    }
}

@Preview(showBackground = true, heightDp = 1200)
@Composable
fun NotificationsScreenPreview() {
    SnapBoxTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color(0xFFF6D5B8)
        ) { innerPadding ->
            NotificationsScreen(
                settings = mapOf(
                    "checked_out" to true,
                    "return_due" to true,
                    "unusable_assets" to true,
                    "audit_due" to false,
                    "not_verified" to true,
                    "role_changes" to false,
                    "login_another_device" to true,
                    "admin_mode_entered" to true,
                    "sync_offline" to false,
                    "app_updates" to true
                ),
                onToggle = { _, _ -> },
                onBack = {},
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

// ==========================================
// MANAGE LABELS SCREEN
// ==========================================

@Composable
fun ManageLabelsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableIntStateOf(0) }
    val selectedIds = remember { mutableStateMapOf(1L to true, 2L to true) }

    val qrList = remember {
        listOf(
            Triple(1L, "SB-000128", null to false),
            Triple(2L, "SB-000129", null to false),
            Triple(3L, "SB-000130", null to false),
            Triple(4L, "SB-000087", "Laptop - Yadah Room" to true),
            Triple(5L, "SB-000042", "Projector - Storage Room 1" to true)
        )
    }

    val selectedCount = selectedIds.count { it.value }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .padding(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BackTopBar(onBack = onBack)

        CapsText("MANAGE LABELS", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)

        // 2 Stats Cards
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Surface(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(20.dp),
                color = SurfaceColor,
                border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("128", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Text("Unused QR codes", fontSize = 12.sp, color = TextMuted)
                }
            }
            Surface(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(20.dp),
                color = SurfaceColor,
                border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("342", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Text("Used QR codes", fontSize = 12.sp, color = TextMuted)
                }
            }
        }

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search QR code or asset", color = TextMuted, fontSize = 14.sp) },
            leadingIcon = { Icon(Icons.Default.Search, null, tint = TextPrimary) },
            singleLine = true,
            shape = RoundedCornerShape(50),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = SurfaceColor,
                unfocusedContainerColor = SurfaceColor,
                focusedBorderColor = Accent,
                unfocusedBorderColor = TextPrimary.copy(alpha = 0.4f)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Filter Chips
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("All", "Unused", "Used").forEachIndexed { index, label ->
                val selected = selectedFilter == index
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(if (selected) TextPrimary else SurfaceColor)
                        .border(1.dp, if (selected) TextPrimary else TextPrimary.copy(alpha = 0.4f), RoundedCornerShape(50))
                        .clickable { selectedFilter = index }
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    Text(
                        label,
                        color = if (selected) Color.White else TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        CapsText("QR LABELS · $selectedCount SELECTED", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = TextMuted)

        // List Container Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
        ) {
            Column {
                val q = searchQuery.trim()
                val filtered = qrList.filter { (_, code, info) ->
                    val (assetInfo, isUsed) = info
                    val matchesFilter = when (selectedFilter) {
                        1 -> !isUsed
                        2 -> isUsed
                        else -> true
                    }
                    val matchesSearch = q.isEmpty() || code.contains(q, ignoreCase = true) || (assetInfo?.contains(q, ignoreCase = true) == true)
                    matchesFilter && matchesSearch
                }

                filtered.forEachIndexed { i, (id, code, infoPair) ->
                    val (assetInfo, isUsed) = infoPair
                    val isChecked = selectedIds[id] == true
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedIds[id] = !isChecked }
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = { selectedIds[id] = it },
                            colors = CheckboxDefaults.colors(checkedColor = TextPrimary, checkmarkColor = Color.White)
                        )

                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.Transparent)
                                .border(1.dp, TextPrimary.copy(alpha = 0.4f), RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.QrCode2, null, tint = TextPrimary, modifier = Modifier.size(24.dp))
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(code, fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 14.sp)
                            if (assetInfo != null) {
                                Text(assetInfo, color = TextMuted, fontSize = 11.sp)
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(if (isUsed) TextPrimary else Color(0xFFFFE5CD))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                if (isUsed) "Used" else "Unused",
                                color = if (isUsed) Color.White else TextPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                        }
                    }
                    if (i < filtered.size - 1) {
                        HorizontalDivider(color = Border.copy(alpha = 0.2f))
                    }
                }
            }
        }

        Text("Used labels can be reprinted if a label is damaged or unreadable.", color = TextMuted, fontSize = 12.sp)

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.White)
        ) {
            Text("EXPORT TO PDF ($selectedCount)", fontWeight = FontWeight.Bold, fontSize = 14.sp, letterSpacing = 1.sp)
        }
    }
}

// ==========================================
// EXPORT REPORTS SCREEN
// ==========================================

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExportReportsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    var exportType by remember { mutableIntStateOf(1) }
    val columns = remember {
        mutableStateMapOf(
            "Asset name" to true,
            "Serial number" to true,
            "Custodian" to true,
            "Location" to true,
            "Status" to true,
            "Date acquired" to false,
            "Remarks" to false
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .padding(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BackTopBar(onBack = onBack)

        CapsText("EXPORT REPORTS", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)

        CapsText("WHAT TO EXPORT", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = TextMuted)

        Surface(
            onClick = { exportType = 0 },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(if (exportType == 0) 2.dp else 1.dp, if (exportType == 0) TextPrimary else TextPrimary.copy(alpha = 0.4f))
        ) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                RadioButton(selected = exportType == 0, onClick = { exportType = 0 }, colors = RadioButtonDefaults.colors(selectedColor = TextPrimary))
                Column {
                    Text("Dashboard data", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("Totals, status breakdown and activity shown on the dashboard", color = TextMuted, fontSize = 12.sp)
                }
            }
        }

        Surface(
            onClick = { exportType = 1 },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(if (exportType == 1) 2.dp else 1.dp, if (exportType == 1) TextPrimary else TextPrimary.copy(alpha = 0.4f))
        ) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                RadioButton(selected = exportType == 1, onClick = { exportType = 1 }, colors = RadioButtonDefaults.colors(selectedColor = TextPrimary))
                Column {
                    Text("Asset information", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("Full asset list with custodian, serial number, location and status", color = TextMuted, fontSize = 12.sp)
                }
            }
        }

        CapsText("COLUMNS TO INCLUDE", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = TextMuted)

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            columns.forEach { (col, isSelected) ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(if (isSelected) TextPrimary else SurfaceColor)
                        .border(1.dp, if (isSelected) TextPrimary else TextPrimary.copy(alpha = 0.4f), RoundedCornerShape(50))
                        .clickable { columns[col] = !isSelected }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(col, color = if (isSelected) Color.White else TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                }
            }
        }

        CapsText("FILTERS", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = TextMuted)

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Location", color = TextMuted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = SurfaceColor,
                    border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
                ) {
                    Text("All locations", modifier = Modifier.padding(16.dp), color = TextPrimary, fontSize = 14.sp)
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Status", color = TextMuted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = SurfaceColor,
                    border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
                ) {
                    Text("All statuses", modifier = Modifier.padding(16.dp), color = TextPrimary, fontSize = 14.sp)
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Date range", color = TextMuted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = SurfaceColor,
                    border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
                ) {
                    Text("Jan 1, 2026 – Dec 5, 2026", modifier = Modifier.padding(16.dp), color = TextPrimary, fontSize = 14.sp)
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
        ) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(Icons.Default.Description, null, tint = TextPrimary, modifier = Modifier.size(28.dp))
                Column {
                    Text("Excel spreadsheet", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text(".xlsx - opens in Excel and Google Sheets", color = TextMuted, fontSize = 12.sp)
                }
            }
        }

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.White)
        ) {
            Text("EXPORT TO EXCEL", fontWeight = FontWeight.Bold, fontSize = 14.sp, letterSpacing = 1.sp)
        }
    }
}

// ==========================================
// MANAGE LOCATIONS SCREEN
// ==========================================

@Composable
fun ManageLocationsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    var searchQuery by remember { mutableStateOf("") }
    val locations = remember {
        mutableStateListOf(
            "Yadah Room" to "24 assets",
            "Storage Room 1" to "12 assets",
            "Storage Room 2" to "8 assets"
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .padding(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BackTopBar(onBack = onBack)

        CapsText("MANAGE LOCATIONS", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search locations", color = TextMuted, fontSize = 14.sp) },
            leadingIcon = { Icon(Icons.Default.Search, null, tint = TextPrimary) },
            singleLine = true,
            shape = RoundedCornerShape(50),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = SurfaceColor,
                unfocusedContainerColor = SurfaceColor,
                focusedBorderColor = Accent,
                unfocusedBorderColor = TextPrimary.copy(alpha = 0.4f)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CapsText("LOCATIONS (${locations.size})", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = TextMuted)

            Button(
                onClick = {},
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.White)
            ) {
                Icon(Icons.Default.Add, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Add location", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
        ) {
            Column {
                val q = searchQuery.trim()
                val filtered = if (q.isEmpty()) locations else locations.filter { it.first.contains(q, ignoreCase = true) }
                filtered.forEachIndexed { i, (locName, assetCount) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Default.LocationOn, null, tint = TextPrimary, modifier = Modifier.size(24.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(locName, fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                            Text(assetCount, color = TextMuted, fontSize = 12.sp)
                        }

                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Edit, "Edit location", tint = TextPrimary, modifier = Modifier.size(20.dp))
                        }
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Delete, "Delete location", tint = ErrorColor, modifier = Modifier.size(20.dp))
                        }
                    }
                    if (i < filtered.size - 1) {
                        HorizontalDivider(color = Border.copy(alpha = 0.2f))
                    }
                }
            }
        }

        Text("Edit a location to rename it, or delete it when it is no longer used.", color = TextMuted, fontSize = 12.sp)
    }
}

// ==========================================
// ABOUT US SCREEN
// ==========================================

@Composable
fun AboutUsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .padding(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BackTopBar(onBack = onBack)

        CapsText("ABOUT US", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(IconTile),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_home),
                        contentDescription = "SnapBox Logo",
                        tint = Color.White,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Text("SnapBox", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Text("Asset tracking made simple", fontSize = 13.sp, color = TextMuted)

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(TextPrimary)
                        .padding(horizontal = 14.dp, vertical = 5.dp)
                ) {
                    Text("Version 1.0.0", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }

        CapsText("WHAT SNAPBOX DOES", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = TextMuted)

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.Inventory2, null, tint = TextPrimary, modifier = Modifier.size(24.dp))
                    Column {
                        Text("Track every asset", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                        Text("See where each asset is and who is holding it", color = TextMuted, fontSize = 12.sp)
                    }
                }
                HorizontalDivider(color = Border.copy(alpha = 0.2f))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.AssignmentTurnedIn, null, tint = TextPrimary, modifier = Modifier.size(24.dp))
                    Column {
                        Text("Audit with confidence", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                        Text("Verify assets and spot what has not been checked", color = TextMuted, fontSize = 12.sp)
                    }
                }
                HorizontalDivider(color = Border.copy(alpha = 0.2f))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.History, null, tint = TextPrimary, modifier = Modifier.size(24.dp))
                    Column {
                        Text("Keep a full history", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                        Text("Check-outs, returns and changes are all recorded", color = TextMuted, fontSize = 12.sp)
                    }
                }
            }
        }

        CapsText("CONTACT", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = TextMuted)

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(Icons.Default.Email, null, tint = TextPrimary, modifier = Modifier.size(24.dp))
                Column {
                    Text("Email us", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("support@snapbox.app", color = TextMuted, fontSize = 12.sp)
                }
            }
        }

        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text("© 2026 SnapBox. All rights reserved.", color = TextMuted, fontSize = 11.sp)
        }
    }
}

// ==========================================
// PRIVACY POLICY SCREEN
// ==========================================

@Composable
fun PrivacyPolicyScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .padding(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BackTopBar(onBack = onBack)

        CapsText("PRIVACY POLICY", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)

        Text("Last updated December 5, 2026", color = TextMuted, fontSize = 12.sp)

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Information we collect", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("Account details such as your name and email, and the asset records you create or update, including serial numbers, locations and custodians.", color = TextMuted, fontSize = 12.sp, lineHeight = 16.sp)
                }
                HorizontalDivider(color = Border.copy(alpha = 0.2f))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("How we use it", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("To manage assets, generate QR labels and reports, send the notifications you choose, and keep admin actions secure.", color = TextMuted, fontSize = 12.sp, lineHeight = 16.sp)
                }
                HorizontalDivider(color = Border.copy(alpha = 0.2f))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Sharing", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("We do not sell your data. Information is visible only to members of your organization, based on their role.", color = TextMuted, fontSize = 12.sp, lineHeight = 16.sp)
                }
                HorizontalDivider(color = Border.copy(alpha = 0.2f))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Retention", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("Records are kept while your organization uses SnapBox and are removed on request afterwards.", color = TextMuted, fontSize = 12.sp, lineHeight = 16.sp)
                }
                HorizontalDivider(color = Border.copy(alpha = 0.2f))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Your choices", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("You can update your profile, manage notifications, and ask for your data to be exported or deleted.", color = TextMuted, fontSize = 12.sp, lineHeight = 16.sp)
                }
                HorizontalDivider(color = Border.copy(alpha = 0.2f))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Contact", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                    Text("Questions about privacy? Reach out through the Help Center.", color = TextMuted, fontSize = 12.sp, lineHeight = 16.sp)
                }
            }
        }
    }
}

// ==========================================
// HELP CENTER SCREEN
// ==========================================

@Composable
fun HelpCenterScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    var searchQuery by remember { mutableStateOf("") }
    val context = LocalContext.current

    val helpTopics = listOf(
        "How do I scan a QR label?",
        "Reprint or export QR labels",
        "Check out and return an asset",
        "Report an unusable asset",
        "Export asset data to Excel"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .padding(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BackTopBar(onBack = onBack)

        CapsText("HELP CENTER", style = MaterialTheme.typography.headlineLarge, color = TextPrimary)

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search help topics", color = TextMuted, fontSize = 14.sp) },
            leadingIcon = { Icon(Icons.Default.Search, null, tint = TextPrimary) },
            singleLine = true,
            shape = RoundedCornerShape(50),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = SurfaceColor,
                unfocusedContainerColor = SurfaceColor,
                focusedBorderColor = Accent,
                unfocusedBorderColor = TextPrimary.copy(alpha = 0.4f)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        CapsText("POPULAR TOPICS", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = TextMuted)

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
        ) {
            Column {
                val q = searchQuery.trim()
                val filtered = if (q.isEmpty()) helpTopics else helpTopics.filter { it.contains(q, ignoreCase = true) }
                filtered.forEachIndexed { i, topic ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { Toast.makeText(context, topic, Toast.LENGTH_SHORT).show() }
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(topic, fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp, modifier = Modifier.weight(1f))
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = TextPrimary)
                    }
                    if (i < filtered.size - 1) {
                        HorizontalDivider(color = Border.copy(alpha = 0.2f))
                    }
                }
            }
        }

        CapsText("STILL NEED HELP?", style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = TextMuted)

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = SurfaceColor,
            border = BorderStroke(1.dp, TextPrimary.copy(alpha = 0.4f))
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.Email, null, tint = TextPrimary, modifier = Modifier.size(24.dp))
                    Column {
                        Text("Email support", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                        Text("support@snapbox.app", color = TextMuted, fontSize = 12.sp)
                    }
                }
                HorizontalDivider(color = Border.copy(alpha = 0.2f))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { Toast.makeText(context, "Report a problem", Toast.LENGTH_SHORT).show() }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.Support, null, tint = TextPrimary, modifier = Modifier.size(24.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Report a problem", fontWeight = FontWeight.Bold, color = TextPrimary, fontSize = 15.sp)
                        Text("Tell us what went wrong", color = TextMuted, fontSize = 12.sp)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = TextPrimary)
                }
            }
        }
    }
}

