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

data class MenuItemData(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

data class NotificationToggleItem(
    val key: String,
    val title: String,
    val subtitle: String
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
    var userProfile by remember { mutableStateOf(UserProfile()) }

    LaunchedEffect(Unit) {
        currentScreen = "main_menu"
    }

    // Default switch states matching your design
    val notificationSettings = remember {
        mutableStateMapOf(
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
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFF6D5B8)
    ) { innerPadding ->
        when (currentScreen) {
            "main_menu" -> {
                MainMenuScreen(
                    profile = userProfile,
                    onNavigateToManageProfile = { currentScreen = "manage_profile" },
                    onNavigateToSecurity = { currentScreen = "security" },
                    onNavigateToNotifications = { currentScreen = "notifications" },
                    onNavigateToManageLabels = { currentScreen = "manage_labels" },
                    onNavigateToExportReports = { currentScreen = "export_reports" },
                    onNavigateToManageLocations = { currentScreen = "manage_locations" },
                    onNavigateToAboutUs = { currentScreen = "about_us" },
                    onNavigateToPrivacyPolicy = { currentScreen = "privacy_policy" },
                    onNavigateToHelpCenter = { currentScreen = "help_center" },
                    modifier = Modifier.padding(innerPadding)
                )
            }
            "manage_profile" -> {
                ManageProfileScreen(
                    profile = userProfile,
                    onBack = { currentScreen = "main_menu" },
                    onSave = { updatedProfile ->
                        userProfile = updatedProfile
                        currentScreen = "main_menu"
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
            "security" -> {
                SecurityScreen(
                    onBack = { currentScreen = "main_menu" },
                    modifier = Modifier.padding(innerPadding)
                )
            }
            "notifications" -> {
                NotificationsScreen(
                    settings = notificationSettings,
                    onToggle = { key, isChecked ->
                        notificationSettings[key] = isChecked
                    },
                    onBack = { currentScreen = "main_menu" },
                    modifier = Modifier.padding(innerPadding)
                )
            }
            "manage_labels" -> ManageLabelsScreen(onBack = { currentScreen = "main_menu" }, modifier = Modifier.padding(innerPadding))
            "export_reports" -> ExportReportsScreen(onBack = { currentScreen = "main_menu" }, modifier = Modifier.padding(innerPadding))
            "manage_locations" -> ManageLocationsScreen(onBack = { currentScreen = "main_menu" }, modifier = Modifier.padding(innerPadding))
            "about_us" -> AboutUsScreen(onBack = { currentScreen = "main_menu" }, modifier = Modifier.padding(innerPadding))
            "privacy_policy" -> PrivacyPolicyScreen(onBack = { currentScreen = "main_menu" }, modifier = Modifier.padding(innerPadding))
            "help_center" -> HelpCenterScreen(onBack = { currentScreen = "main_menu" }, modifier = Modifier.padding(innerPadding))
        }
    }
}

@Composable
fun MainMenuScreen(
    profile: UserProfile,
    onNavigateToManageProfile: () -> Unit,
    onNavigateToSecurity: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToManageLabels: () -> Unit,
    onNavigateToExportReports: () -> Unit,
    onNavigateToManageLocations: () -> Unit,
    onNavigateToAboutUs: () -> Unit,
    onNavigateToPrivacyPolicy: () -> Unit,
    onNavigateToHelpCenter: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accountItems = listOf(
        MenuItemData("Manage Profile", Icons.Outlined.Person) { onNavigateToManageProfile() },
        MenuItemData("Password & Security", Icons.Outlined.Lock) { onNavigateToSecurity() },
        MenuItemData("Notifications", Icons.Outlined.Notifications) { onNavigateToNotifications() }
    )

    val workToolsItems = listOf(
        MenuItemData("Manage Labels", Icons.Outlined.EditNote) { onNavigateToManageLabels() },
        MenuItemData("Export Reports", Icons.Outlined.Description) { onNavigateToExportReports() },
        MenuItemData("Manage Locations", Icons.Outlined.Folder) { onNavigateToManageLocations() }
    )

    val supportItems = listOf(
        MenuItemData("About Us", Icons.AutoMirrored.Outlined.ListAlt) { onNavigateToAboutUs() },
        MenuItemData("Privacy Policy", Icons.AutoMirrored.Outlined.HelpOutline) { onNavigateToPrivacyPolicy() },
        MenuItemData("Help Center", Icons.AutoMirrored.Outlined.HelpOutline) { onNavigateToHelpCenter() }
    )

    val context = LocalContext.current
    val onItemClicked: (String) -> Unit = { title ->
        Toast.makeText(context, "Clicked: $title", Toast.LENGTH_SHORT).show()
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 32.dp)
    ) {
        Header(profile = profile)

        Spacer(modifier = Modifier.height(12.dp))

        MenuSection(title = "ACCOUNT", items = accountItems)

        Spacer(modifier = Modifier.height(20.dp))

        MenuSection(title = "WORK TOOLS", items = workToolsItems)

        Spacer(modifier = Modifier.height(20.dp))

        MenuSection(title = "SUPPORT", items = supportItems)

        Spacer(modifier = Modifier.height(20.dp))

        AdminSection(
            onAdminModeClick = { onItemClicked("Enter Admin Mode") }
        )

        Spacer(modifier = Modifier.height(28.dp))

        SignOutFooter(
            onSignOutClick = { onItemClicked("Sign Out") }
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
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = Color(0xFF2B3044),
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = title,
            color = Color(0xFF2B3044),
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFF2B3044),
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun AdminSection(
    onAdminModeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = "ADMIN-ONLY SECTION",
            color = Color(0xFF5D606E),
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = Color(0xFF2B3044)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onAdminModeClick)
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.HelpOutline,
                    contentDescription = "Enter Admin Mode",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = "Enter Admin Mode",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = null,
                    tint = Color(0xFFFF8500),
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
fun SignOutFooter(
    onSignOutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onSignOutClick,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF8500),
                contentColor = Color.White
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 2.dp
            ),
            modifier = Modifier
                .width(220.dp)
                .height(52.dp)
        ) {
            Text(
                text = "SIGN OUT",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Version 1.0.0",
            color = Color(0xFF5D606E),
            fontSize = 13.sp
        )
    }
}

// ==========================================
// MANAGE PROFILE SCREEN
// ==========================================

@Composable
fun ManageProfileScreen(
    profile: UserProfile,
    onBack: () -> Unit,
    onSave: (UserProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    BackHandler { onBack() }

    var fullName by remember { mutableStateOf(profile.fullName) }
    var email by remember { mutableStateOf(profile.email) }
    var mobileNumber by remember { mutableStateOf(profile.mobileNumber) }
    var position by remember { mutableStateOf(profile.position) }
    var positionDropdownExpanded by remember { mutableStateOf(false) }

    val positions = listOf(
        "IT Support",
        "Inventory Manager",
        "Assignment Officer",
        "System Administrator",
        "Media & Production"
    )

    val currentInitials = remember(fullName) {
        val parts = fullName.trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }
        when {
            parts.size >= 2 -> "${parts.first().first()}${parts.last().first()}".uppercase()
            parts.size == 1 -> parts.first().take(2).uppercase()
            else -> "LC"
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .padding(bottom = 32.dp)
    ) {
        BackTopBar(onBack = onBack)

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "MANAGE\nPROFILE",
            color = Color(0xFF2B3044),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 6.sp,
            lineHeight = 34.sp
        )

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(78.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFBF6F3))
                        .border(2.dp, Color(0xFFFF8500), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = currentInitials,
                        color = Color(0xFF2B3044),
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFF8500))
                        .clickable {
                            Toast.makeText(context, "Change photo clicked", Toast.LENGTH_SHORT).show()
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CameraAlt,
                        contentDescription = "Camera",
                        tint = Color(0xFF2B3044),
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = "PROFILE PHOTO",
                    color = Color(0xFF4A4D5C),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            Toast.makeText(context, "Change photo clicked", Toast.LENGTH_SHORT).show()
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFBF6F3),
                            contentColor = Color(0xFF2B3044)
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "Change photo",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            Toast.makeText(context, "Photo removed", Toast.LENGTH_SHORT).show()
                        },
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, Color(0xFF2B3044)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color(0xFF2B3044)
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "Remove",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        ProfileTextField(
            label = "Full name",
            value = fullName,
            onValueChange = { fullName = it },
            placeholder = "Enter your full name"
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileTextField(
            label = "Email",
            value = email,
            onValueChange = { email = it },
            placeholder = "Enter your email",
            keyboardType = KeyboardType.Email
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileTextField(
            label = "Mobile number (optional)",
            value = mobileNumber,
            onValueChange = { mobileNumber = it },
            placeholder = "+63 9XX XXX XXXX",
            keyboardType = KeyboardType.Phone
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Position or ministry",
            color = Color(0xFF2B3044),
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 6.dp)
        )

        Box {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { positionDropdownExpanded = true },
                shape = RoundedCornerShape(50),
                color = Color(0xFFFBF6F3),
                border = BorderStroke(1.dp, Color(0xFF2B3044).copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = position,
                        color = Color(0xFF3E4254),
                        fontSize = 15.sp,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.Rounded.KeyboardArrowDown,
                        contentDescription = "Select Position",
                        tint = Color(0xFF2B3044)
                    )
                }
            }

            DropdownMenu(
                expanded = positionDropdownExpanded,
                onDismissRequest = { positionDropdownExpanded = false },
                modifier = Modifier.background(Color(0xFFFBF6F3))
            ) {
                positions.forEach { item ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = item,
                                color = Color(0xFF2B3044),
                                fontSize = 14.sp
                            )
                        },
                        onClick = {
                            position = item
                            positionDropdownExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFFFBF6F3)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Lock,
                        contentDescription = "Locked",
                        tint = Color(0xFF2B3044),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Managed by an administrator",
                        color = Color(0xFF2B3044),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Roles",
                    color = Color(0xFF4A4D5C),
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AdminRoleChip("Viewer")
                    AdminRoleChip("Encoder")
                    AdminRoleChip("Assignment Officer")
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Status",
                        color = Color(0xFF4A4D5C),
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFF6BBF2A))
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Active",
                                tint = Color(0xFF1F3A0D),
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Active",
                                color = Color(0xFF1F3A0D),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { onBack() },
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, Color(0xFF2B3044)),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFF2B3044)
                ),
                modifier = Modifier
                    .weight(0.38f)
                    .height(50.dp)
            ) {
                Text(
                    text = "Cancel",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = {
                    Toast.makeText(context, "Profile saved!", Toast.LENGTH_SHORT).show()
                    onSave(
                        profile.copy(
                            fullName = fullName,
                            email = email,
                            mobileNumber = mobileNumber,
                            position = position
                        )
                    )
                },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF8500),
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .weight(0.62f)
                    .height(50.dp)
            ) {
                Text(
                    text = "Save changes",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun ProfileTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            color = Color(0xFF2B3044),
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 6.dp)
        )

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            placeholder = {
                Text(
                    text = placeholder,
                    color = Color(0xFF7B7E8C),
                    fontSize = 15.sp
                )
            },
            textStyle = TextStyle(
                color = Color(0xFF3E4254),
                fontSize = 15.sp
            ),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            shape = RoundedCornerShape(50),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFFBF6F3),
                unfocusedContainerColor = Color(0xFFFBF6F3),
                focusedBorderColor = Color(0xFFFF8500),
                unfocusedBorderColor = Color(0xFF2B3044).copy(alpha = 0.6f),
                cursorColor = Color(0xFF2B3044)
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun AdminRoleChip(text: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(Color(0xFFF9C87C))
            .padding(horizontal = 12.dp, vertical = 5.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color(0xFF2B3044),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

// ==========================================
// SECURITY SCREEN
// ==========================================

@Composable
fun SecurityScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    BackHandler { onBack() }

    val onSecurityItemClicked: (String) -> Unit = { title ->
        Toast.makeText(context, "Clicked: $title", Toast.LENGTH_SHORT).show()
    }

    val securityControlItems = listOf(
        MenuItemData("Active Sessions", Icons.Outlined.Person) { onSecurityItemClicked("Active Sessions") },
        MenuItemData("Login Alerts", Icons.Outlined.Person) { onSecurityItemClicked("Login Alerts") },
        MenuItemData("Recent Security Activity", Icons.Outlined.Person) { onSecurityItemClicked("Recent Security Activity") }
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 12.dp)
            .padding(bottom = 32.dp)
    ) {
        Box(modifier = Modifier.padding(horizontal = 24.dp)) {
            BackTopBar(onBack = onBack)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "SECURITY",
            color = Color(0xFF2B3044),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 6.sp,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(22.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = "LOGIN AND RECOVERY",
                color = Color(0xFF5D606E),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50),
                color = Color(0xFFFBF6F3),
                border = BorderStroke(1.dp, Color(0xFF2B3044).copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSecurityItemClicked("Change Password") }
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.LockReset,
                        contentDescription = "Change Password",
                        tint = Color(0xFF2B3044),
                        modifier = Modifier.size(28.dp)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = "Change Password",
                        color = Color(0xFF2B3044),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )

                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = null,
                        tint = Color(0xFF2B3044),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        MenuSection(
            title = "SECURITY CONTROLS",
            items = securityControlItems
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
            subtitle = "Receive notifications about the assets you hold"
        ),
        NotificationToggleItem(
            key = "return_due",
            title = "Return due or overdue",
            subtitle = "Notify you when an asset is overdue"
        ),
        NotificationToggleItem(
            key = "unusable_assets",
            title = "Unusable assets",
            subtitle = "Receive notifications of assets that needs attention or unusable"
        )
    )

    val auditItems = listOf(
        NotificationToggleItem(
            key = "audit_due",
            title = "Audit due",
            subtitle = "Receive notifications about assets that are on due"
        ),
        NotificationToggleItem(
            key = "not_verified",
            title = "Not verified assets",
            subtitle = "Receive notifications of assets that are not verified within 90 days"
        )
    )

    val accountAndRolesItems = listOf(
        NotificationToggleItem(
            key = "role_changes",
            title = "Role changes",
            subtitle = "Receive notifications about changes in your roles"
        ),
        NotificationToggleItem(
            key = "login_another_device",
            title = "Login on another device",
            subtitle = "Get notified when a new login is detected on another device"
        ),
        NotificationToggleItem(
            key = "admin_mode_entered",
            title = "Admin mode entered",
            subtitle = "Get notified when you or someone entered admin mode using your account"
        )
    )

    val systemItems = listOf(
        NotificationToggleItem(
            key = "sync_offline",
            title = "Sync or offline reminders",
            subtitle = "Receive offline notifications"
        ),
        NotificationToggleItem(
            key = "app_updates",
            title = "App Updates",
            subtitle = "Get notified when a new updates is released"
        )
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 12.dp)
            .padding(bottom = 32.dp)
    ) {
        Box(modifier = Modifier.padding(horizontal = 24.dp)) {
            BackTopBar(onBack = onBack)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "NOTIFICATIONS",
            color = Color(0xFF2B3044),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 5.sp,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        NotificationSection(
            title = "ASSETS",
            items = assetsItems,
            settings = settings,
            onToggle = onToggle
        )

        Spacer(modifier = Modifier.height(20.dp))

        NotificationSection(
            title = "AUDIT",
            items = auditItems,
            settings = settings,
            onToggle = onToggle
        )

        Spacer(modifier = Modifier.height(20.dp))

        NotificationSection(
            title = "ACCOUNT AND ROLES",
            items = accountAndRolesItems,
            settings = settings,
            onToggle = onToggle
        )

        Spacer(modifier = Modifier.height(20.dp))

        NotificationSection(
            title = "SYSTEM",
            items = systemItems,
            settings = settings,
            onToggle = onToggle
        )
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
            imageVector = Icons.AutoMirrored.Outlined.HelpOutline,
            contentDescription = item.title,
            tint = Color(0xFF2B3044),
            modifier = Modifier.size(28.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp)
        ) {
            Text(
                text = item.title,
                color = Color(0xFF2B3044),
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = item.subtitle,
                color = Color(0xFF6B6E7B),
                fontSize = 11.sp,
                fontStyle = FontStyle.Italic,
                lineHeight = 14.sp
            )
        }

        Text(
            text = if (checked) "On" else "Off",
            color = Color(0xFF2B3044),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(end = 8.dp)
        )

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

