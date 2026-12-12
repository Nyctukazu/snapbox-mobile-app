package com.example.myapplication

import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.Launch
import androidx.compose.material.icons.automirrored.outlined.Login
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.ArrowCircleUp
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.GppMaybe
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.ListAlt
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.LockReset
import androidx.compose.material.icons.outlined.Monitor
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Smartphone
import androidx.compose.material.icons.outlined.Support
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.UUID

// Color Palette
val PeachBackground = Color(0xFFFCD9B8)
val CardSurfaceColor = Color(0xFFFFF8F2)
val DarkNavyText = Color(0xFF343546)
val MutedGreyText = Color(0xFF706B68)
val CardBorderColor = Color(0xFF8B8480)
val DividerColor = Color(0xFFE0D6CE)
val SwitchActiveOrange = Color(0xFFF48200)
val SwitchInactiveTrack = Color(0xFF63647A)
val UnusedBadgePeach = Color(0xFFFCE0B2)
val DeleteRedColor = Color(0xFFE5534B)
val DeleteConfirmCrimson = Color(0xFFB3261E)
val LogoTopPeach = Color(0xFFF6B76B)
val LogoFrameOrange = Color(0xFFF6A55B)
val RoleYellowColor = Color(0xFFF8C61E)
val RoleSuperAdminBorder = Color(0xFFB45E14)
val StatusActiveGreen = Color(0xFF63B838)
val ModalIconBadgeSlate = Color(0xFF5D6178)

enum class AppScreen {
    MainMenu,
    ManageProfile,
    PasswordSecurity,
    ActiveSessions,
    Notifications,
    ManageLabels,
    ExportReports,
    ManageLocations,
    AboutUs,
    PrivacyPolicy,
    HelpCenter
}

enum class LabelFilter(val label: String) {
    All("All"),
    Unused("Unused"),
    Used("Used")
}

enum class LabelSelectionMode {
    ByRange,
    Selected
}

enum class ExportReportType(val title: String, val subtitle: String) {
    DashboardData(
        title = "Dashboard data",
        subtitle = "Totals, status breakdown and activity shown on the dashboard"
    ),
    AssetInformation(
        title = "Asset information",
        subtitle = "Full asset list with custodian, serial number, location and status"
    )
}

data class RoleBadgeData(
    val title: String,
    val containerColor: Color,
    val textColor: Color,
    val borderColor: Color? = null
)

data class MenuItemData(
    val icon: ImageVector,
    val title: String,
    val onClick: () -> Unit
)

data class SecurityMenuItemData(
    val icon: ImageVector,
    val title: String,
    val subtitle: String,
    val onClick: () -> Unit
)

data class NotificationToggleData(
    val icon: ImageVector,
    val title: String,
    val subtitle: String,
    val checked: Boolean,
    val onCheckedChange: (Boolean) -> Unit
)

data class FeatureItemData(
    val icon: ImageVector,
    val title: String,
    val subtitle: String
)

data class PolicySectionData(
    val title: String,
    val description: String
)

data class HelpTopicData(
    val question: String,
    val answer: String
)

data class QrLabelItem(
    val id: String,
    val code: String,
    val assetDetail: String? = null,
    val isUsed: Boolean
)

data class LocationItem(
    val id: String,
    val name: String,
    val description: String = "",
    val assetCount: Int = 0
)

data class ActiveSessionItem(
    val id: String,
    val deviceTitle: String,
    val subtitle: String,
    val isDesktop: Boolean
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppContent()
            }
        }
    }
}

@Composable
fun AppContent() {
    val context = LocalContext.current
    var currentScreen by remember { mutableStateOf(AppScreen.MainMenu) }

    // User profile states
    var firstName by remember { mutableStateOf("Laurence Ryan") }
    var lastName by remember { mutableStateOf("Cruz") }
    var email by remember { mutableStateOf("laurenceryancruz@gmail.com") }
    var profilePhotoUri by remember { mutableStateOf<Uri?>(null) }
    var isAdminMode by remember { mutableStateOf(false) }
    var showEnterAdminDialog by remember { mutableStateOf(false) }
    val fullName = "$firstName $lastName".trim()

    // Notification switch states
    var emailNotifications by remember { mutableStateOf(true) }
    var assetsCheckedOut by remember { mutableStateOf(true) }
    var returnDue by remember { mutableStateOf(true) }
    var unusableAssets by remember { mutableStateOf(true) }
    var auditDue by remember { mutableStateOf(false) }
    var notVerifiedAssets by remember { mutableStateOf(true) }
    var roleChanges by remember { mutableStateOf(false) }
    var loginOnAnotherDevice by remember { mutableStateOf(true) }
    var syncOfflineReminders by remember { mutableStateOf(false) }
    var appUpdates by remember { mutableStateOf(true) }
    var repeatedFailedAttempts by remember { mutableStateOf(true) }
    var passwordChanged by remember { mutableStateOf(true) }
    var adminModeEntered by remember { mutableStateOf(true) }

    // Shared locations list
    val locations = remember {
        mutableStateListOf(
            LocationItem(
                id = "1",
                name = "Yadah Room",
                description = "Main fellowship hall, ground floor",
                assetCount = 24
            ),
            LocationItem(
                id = "2",
                name = "Storage Room 1",
                description = "Second floor, near the stairs",
                assetCount = 12
            ),
            LocationItem(
                id = "3",
                name = "Storage Room 2",
                description = "Basement equipment room",
                assetCount = 8
            )
        )
    }

    val showToast: (String) -> Unit = { message ->
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    val openEmailSupport: (String) -> Unit = { subject ->
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:support@snapbox.app")
            putExtra(Intent.EXTRA_SUBJECT, subject)
        }
        try {
            context.startActivity(intent)
        } catch (_: Exception) {
            showToast("Contact: support@snapbox.app")
        }
    }

    if (showEnterAdminDialog) {
        EnterAdminModeDialog(
            email = email,
            onDismiss = { showEnterAdminDialog = false },
            onAdminVerified = {
                showEnterAdminDialog = false
                isAdminMode = true
                showToast("Admin Mode enabled")
            },
            onResendCode = {
                showToast("Verification code resent to $email")
            }
        )
    }

    when (currentScreen) {
        AppScreen.MainMenu -> {
            MainMenuScreen(
                fullName = fullName,
                email = email,
                photoUri = profilePhotoUri,
                isAdminMode = isAdminMode,
                onManageProfileClick = { currentScreen = AppScreen.ManageProfile },
                onPasswordSecurityClick = { currentScreen = AppScreen.PasswordSecurity },
                onNotificationsClick = { currentScreen = AppScreen.Notifications },
                onManageLabelsClick = { currentScreen = AppScreen.ManageLabels },
                onExportReportsClick = { currentScreen = AppScreen.ExportReports },
                onManageLocationsClick = { currentScreen = AppScreen.ManageLocations },
                onAboutUsClick = { currentScreen = AppScreen.AboutUs },
                onPrivacyPolicyClick = { currentScreen = AppScreen.PrivacyPolicy },
                onHelpCenterClick = { currentScreen = AppScreen.HelpCenter },
                onToggleAdminModeClick = {
                    if (isAdminMode) {
                        isAdminMode = false
                        showToast("Exited Admin Mode")
                    } else {
                        showEnterAdminDialog = true
                    }
                },
                onSignOutConfirmed = {
                    showToast("Signed out")
                }
            )
        }

        AppScreen.ManageProfile -> {
            BackHandler { currentScreen = AppScreen.MainMenu }
            ManageProfileScreen(
                firstName = firstName,
                lastName = lastName,
                email = email,
                photoUri = profilePhotoUri,
                onSaveProfile = { updatedFirst, updatedLast, updatedEmail, updatedPhoto ->
                    firstName = updatedFirst
                    lastName = updatedLast
                    email = updatedEmail
                    profilePhotoUri = updatedPhoto
                    showToast("Profile updated")
                    currentScreen = AppScreen.MainMenu
                },
                onBackClick = { currentScreen = AppScreen.MainMenu }
            )
        }

        AppScreen.PasswordSecurity -> {
            BackHandler { currentScreen = AppScreen.MainMenu }
            PasswordSecurityScreen(
                email = email,
                onPasswordUpdated = {
                    showToast("Password updated")
                },
                onActiveSessionsClick = {
                    currentScreen = AppScreen.ActiveSessions
                },
                onActionMessage = { msg -> showToast(msg) },
                onBackClick = { currentScreen = AppScreen.MainMenu }
            )
        }

        AppScreen.ActiveSessions -> {
            BackHandler { currentScreen = AppScreen.PasswordSecurity }
            ActiveSessionsScreen(
                onBackClick = { currentScreen = AppScreen.PasswordSecurity },
                onActionMessage = { msg -> showToast(msg) }
            )
        }

        AppScreen.Notifications -> {
            BackHandler { currentScreen = AppScreen.MainMenu }
            NotificationsScreen(
                emailNotifications = emailNotifications,
                onEmailNotificationsChange = { emailNotifications = it },
                assetsCheckedOut = assetsCheckedOut,
                onAssetsCheckedOutChange = { assetsCheckedOut = it },
                returnDue = returnDue,
                onReturnDueChange = { returnDue = it },
                unusableAssets = unusableAssets,
                onUnusableAssetsChange = { unusableAssets = it },
                auditDue = auditDue,
                onAuditDueChange = { auditDue = it },
                notVerifiedAssets = notVerifiedAssets,
                onNotVerifiedAssetsChange = { notVerifiedAssets = it },
                roleChanges = roleChanges,
                onRoleChangesChange = { roleChanges = it },
                loginOnAnotherDevice = loginOnAnotherDevice,
                onLoginOnAnotherDeviceChange = { loginOnAnotherDevice = it },
                syncOfflineReminders = syncOfflineReminders,
                onSyncOfflineRemindersChange = { syncOfflineReminders = it },
                appUpdates = appUpdates,
                onAppUpdatesChange = { appUpdates = it },
                repeatedFailedAttempts = repeatedFailedAttempts,
                onRepeatedFailedAttemptsChange = { repeatedFailedAttempts = it },
                passwordChanged = passwordChanged,
                onPasswordChangedChange = { passwordChanged = it },
                adminModeEntered = adminModeEntered,
                onAdminModeEnteredChange = { adminModeEntered = it },
                onBackClick = { currentScreen = AppScreen.MainMenu }
            )
        }

        AppScreen.ManageLabels -> {
            BackHandler { currentScreen = AppScreen.MainMenu }
            ManageLabelsScreen(
                onBackClick = { currentScreen = AppScreen.MainMenu },
                onPreviewPdfClick = { summary ->
                    showToast(summary)
                }
            )
        }

        AppScreen.ExportReports -> {
            BackHandler { currentScreen = AppScreen.MainMenu }
            ExportReportsScreen(
                availableLocations = locations.map { it.name },
                onBackClick = { currentScreen = AppScreen.MainMenu },
                onExportExcelClick = { summary ->
                    showToast(summary)
                }
            )
        }

        AppScreen.ManageLocations -> {
            BackHandler { currentScreen = AppScreen.MainMenu }
            ManageLocationsScreen(
                locations = locations,
                onAddLocation = { name, description ->
                    locations.add(
                        LocationItem(
                            id = UUID.randomUUID().toString(),
                            name = name,
                            description = description,
                            assetCount = 0
                        )
                    )
                    showToast("Added \"$name\"")
                },
                onUpdateLocation = { id, newName, newDescription ->
                    val index = locations.indexOfFirst { it.id == id }
                    if (index != -1) {
                        locations[index] = locations[index].copy(
                            name = newName,
                            description = newDescription
                        )
                        showToast("Saved \"$newName\"")
                    }
                },
                onDeleteLocation = { id ->
                    val deletedName = locations.firstOrNull { it.id == id }?.name
                    locations.removeAll { it.id == id }
                    if (deletedName != null) {
                        showToast("Deleted \"$deletedName\"")
                    }
                },
                onBackClick = { currentScreen = AppScreen.MainMenu }
            )
        }

        AppScreen.AboutUs -> {
            BackHandler { currentScreen = AppScreen.MainMenu }
            AboutUsScreen(
                onBackClick = { currentScreen = AppScreen.MainMenu },
                onEmailClick = { openEmailSupport("SnapBox Support Inquiry") }
            )
        }

        AppScreen.PrivacyPolicy -> {
            BackHandler { currentScreen = AppScreen.MainMenu }
            PrivacyPolicyScreen(
                onBackClick = { currentScreen = AppScreen.MainMenu },
                onContactClick = { currentScreen = AppScreen.HelpCenter }
            )
        }

        AppScreen.HelpCenter -> {
            BackHandler { currentScreen = AppScreen.MainMenu }
            HelpCenterScreen(
                onBackClick = { currentScreen = AppScreen.MainMenu },
                onEmailSupportClick = { openEmailSupport("SnapBox Help Request") },
                onReportSubmitted = { report ->
                    showToast("Problem reported: $report")
                }
            )
        }
    }
}

/**
 * 2-Step Enter Admin Mode Modal (Step 1: Admin Password -> Step 2: Verify Email)
 */
@Composable
fun EnterAdminModeDialog(
    email: String,
    onDismiss: () -> Unit,
    onAdminVerified: () -> Unit,
    onResendCode: () -> Unit
) {
    var step by remember { mutableStateOf(1) }

    var adminPassword by remember { mutableStateOf("") }
    var adminPasswordVisible by remember { mutableStateOf(false) }

    val otpDigits = remember { mutableStateListOf("", "", "", "", "", "") }
    val otpFocusRequesters = remember { List(6) { FocusRequester() } }
    val otpPlaceholders = remember { listOf("4", "8", "1", "", "", "") }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp),
            shape = RoundedCornerShape(30.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    (1..2).forEach { index ->
                        Box(
                            modifier = Modifier
                                .width(28.dp)
                                .height(3.5.dp)
                                .clip(CircleShape)
                                .background(
                                    if (index <= step) DarkNavyText
                                    else DarkNavyText.copy(alpha = 0.25f)
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "STEP $step OF 2",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.5.sp,
                    color = MutedGreyText
                )

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(ModalIconBadgeSlate)
                ) {
                    Icon(
                        imageVector = if (step == 1) Icons.Outlined.AdminPanelSettings else Icons.Outlined.Email,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (step == 1) {
                    Text(
                        text = "Enter admin mode",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavyText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Enter your admin password to continue.",
                        fontSize = 12.sp,
                        color = MutedGreyText,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Password",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = MutedGreyText
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        PasswordPillField(
                            value = adminPassword,
                            onValueChange = { adminPassword = it },
                            placeholderDots = "••••••••",
                            isVisible = adminPasswordVisible,
                            onToggleVisibility = { adminPasswordVisible = !adminPasswordVisible }
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = { step = 2 },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SwitchActiveOrange,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text(
                            text = "CONTINUE",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedPillDialogButton(
                        text = "CANCEL",
                        onClick = onDismiss
                    )
                } else {
                    Text(
                        text = "Verify your email",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavyText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "We sent a 6-digit code to\n$email",
                        fontSize = 12.sp,
                        lineHeight = 17.sp,
                        color = MutedGreyText,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        (0..5).forEach { idx ->
                            val digit = otpDigits[idx]
                            val isFocusedCell = idx == 3 && otpDigits.all { it.isEmpty() }
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { otpFocusRequesters[idx].requestFocus() },
                                shape = RoundedCornerShape(14.dp),
                                color = CardSurfaceColor,
                                border = BorderStroke(
                                    width = if (isFocusedCell || digit.isNotEmpty()) 1.8.dp else 1.dp,
                                    color = DarkNavyText
                                )
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.fillMaxSize()
                                ) {
                                    if (digit.isEmpty() && otpPlaceholders[idx].isNotEmpty()) {
                                        Text(
                                            text = otpPlaceholders[idx],
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = DarkNavyText.copy(alpha = 0.72f)
                                        )
                                    }
                                    BasicTextField(
                                        value = digit,
                                        onValueChange = { incoming ->
                                            val clean = incoming.filter { it.isDigit() }.takeLast(1)
                                            otpDigits[idx] = clean
                                            if (clean.isNotEmpty() && idx < 5) {
                                                otpFocusRequesters[idx + 1].requestFocus()
                                            }
                                        },
                                        singleLine = true,
                                        textStyle = TextStyle(
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = DarkNavyText,
                                            textAlign = TextAlign.Center
                                        ),
                                        keyboardOptions = KeyboardOptions(
                                            keyboardType = KeyboardType.Number
                                        ),
                                        cursorBrush = SolidColor(DarkNavyText),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .focusRequester(otpFocusRequesters[idx])
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Resend code in 0:45",
                        fontSize = 12.sp,
                        color = MutedGreyText,
                        modifier = Modifier.clickable { onResendCode() }
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = onAdminVerified,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SwitchActiveOrange,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text(
                            text = "VERIFY",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedPillDialogButton(
                        text = "BACK",
                        onClick = { step = 1 }
                    )
                }
            }
        }
    }
}

/**
 * Reusable interactive search bar used across Manage Labels, Manage Locations, and Help Center.
 */
@Composable
fun SearchPillBar(
    query: String,
    onQueryChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(CircleShape)
            .clickable {
                focusRequester.requestFocus()
                keyboardController?.show()
            },
        shape = CircleShape,
        color = CardSurfaceColor,
        border = BorderStroke(1.dp, DarkNavyText)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = placeholder,
                tint = DarkNavyText,
                modifier = Modifier.size(22.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                if (query.isEmpty()) {
                    Text(
                        text = placeholder,
                        fontSize = 14.sp,
                        color = MutedGreyText
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 14.sp,
                        color = DarkNavyText
                    ),
                    cursorBrush = SolidColor(DarkNavyText),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            keyboardController?.hide()
                            focusManager.clearFocus()
                        }
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )
            }

            if (query.isNotEmpty()) {
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.Outlined.Close,
                    contentDescription = "Clear search",
                    tint = MutedGreyText,
                    modifier = Modifier
                        .size(18.dp)
                        .clip(CircleShape)
                        .clickable { onQueryChange("") }
                )
            }
        }
    }
}

@Composable
fun MainMenuScreen(
    fullName: String = "Laurence Ryan Cruz",
    email: String = "laurenceryancruz@gmail.com",
    photoUri: Uri? = null,
    isAdminMode: Boolean = false,
    onManageProfileClick: () -> Unit = {},
    onPasswordSecurityClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onManageLabelsClick: () -> Unit = {},
    onExportReportsClick: () -> Unit = {},
    onManageLocationsClick: () -> Unit = {},
    onAboutUsClick: () -> Unit = {},
    onPrivacyPolicyClick: () -> Unit = {},
    onHelpCenterClick: () -> Unit = {},
    onToggleAdminModeClick: () -> Unit = {},
    onSignOutConfirmed: () -> Unit = {}
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    var showSignOutDialog by remember { mutableStateOf(false) }

    val avatarBitmap = remember(photoUri) {
        photoUri?.let { uri ->
            try {
                context.contentResolver.openInputStream(uri)?.use { stream ->
                    BitmapFactory.decodeStream(stream)?.asImageBitmap()
                }
            } catch (_: Exception) {
                null
            }
        }
    }

    val initials = remember(fullName) {
        val parts = fullName.trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }
        when {
            parts.size >= 2 -> "${parts.first().first()}${parts.last().first()}".uppercase()
            parts.size == 1 -> parts.first().take(2).uppercase()
            else -> "LC"
        }
    }

    val roleBadges = remember {
        listOf(
            RoleBadgeData(
                title = "Inventory Manager",
                containerColor = SwitchActiveOrange,
                textColor = Color.White
            ),
            RoleBadgeData(
                title = "Assignment Officer",
                containerColor = RoleYellowColor,
                textColor = DarkNavyText
            ),
            RoleBadgeData(
                title = "Super Admin",
                containerColor = DarkNavyText,
                textColor = SwitchActiveOrange,
                borderColor = RoleSuperAdminBorder
            )
        )
    }

    if (showSignOutDialog) {
        AlertDialog(
            onDismissRequest = { showSignOutDialog = false },
            containerColor = CardSurfaceColor,
            title = {
                Text(
                    text = "Sign out",
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to sign out of SnapBox?",
                    color = MutedGreyText
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSignOutDialog = false
                        onSignOutConfirmed()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SwitchActiveOrange,
                        contentColor = Color.White
                    )
                ) {
                    Text("Sign Out", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSignOutDialog = false }) {
                    Text("Cancel", color = MutedGreyText)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Text(
            text = "MAIN  MENU",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 5.sp,
            color = DarkNavyText
        )

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable { onManageProfileClick() }
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(CardSurfaceColor)
            ) {
                if (avatarBitmap != null) {
                    Image(
                        bitmap = avatarBitmap,
                        contentDescription = "Profile photo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text(
                        text = initials,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavyText
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = fullName,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = email,
                    fontSize = 13.sp,
                    color = MutedGreyText
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            roleBadges.forEach { badge ->
                Surface(
                    shape = CircleShape,
                    color = badge.containerColor,
                    border = badge.borderColor?.let { BorderStroke(1.5.dp, it) },
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 7.dp)
                    ) {
                        Text(
                            text = badge.title,
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Italic,
                            color = badge.textColor,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "ACCOUNT")
        Spacer(modifier = Modifier.height(10.dp))
        GroupedMenuCard(
            items = listOf(
                MenuItemData(
                    icon = Icons.Outlined.PersonOutline,
                    title = "Manage Profile",
                    onClick = onManageProfileClick
                ),
                MenuItemData(
                    icon = Icons.Outlined.Lock,
                    title = "Password & Security",
                    onClick = onPasswordSecurityClick
                ),
                MenuItemData(
                    icon = Icons.Outlined.Notifications,
                    title = "Notifications",
                    onClick = onNotificationsClick
                )
            )
        )

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "WORK TOOLS")
        Spacer(modifier = Modifier.height(10.dp))
        GroupedMenuCard(
            items = listOf(
                MenuItemData(
                    icon = Icons.Outlined.EditNote,
                    title = "Manage Labels",
                    onClick = onManageLabelsClick
                ),
                MenuItemData(
                    icon = Icons.Outlined.Description,
                    title = "Export Reports",
                    onClick = onExportReportsClick
                ),
                MenuItemData(
                    icon = Icons.Outlined.LocationOn,
                    title = "Manage Locations",
                    onClick = onManageLocationsClick
                )
            )
        )

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "SUPPORT")
        Spacer(modifier = Modifier.height(10.dp))
        GroupedMenuCard(
            items = listOf(
                MenuItemData(
                    icon = Icons.Outlined.ListAlt,
                    title = "About Us",
                    onClick = onAboutUsClick
                ),
                MenuItemData(
                    icon = Icons.Outlined.VerifiedUser,
                    title = "Privacy Policy",
                    onClick = onPrivacyPolicyClick
                ),
                MenuItemData(
                    icon = Icons.Outlined.Support,
                    title = "Help Center",
                    onClick = onHelpCenterClick
                )
            )
        )

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "ADMIN-ONLY SECTION")
        Spacer(modifier = Modifier.height(10.dp))
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(CircleShape)
                .clickable { onToggleAdminModeClick() },
            shape = CircleShape,
            color = DarkNavyText
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.AdminPanelSettings,
                    contentDescription = "Enter Admin Mode",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = if (isAdminMode) "Exit Admin Mode" else "Enter Admin Mode",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Enter Admin Mode",
                    tint = SwitchActiveOrange,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { showSignOutDialog = true },
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = SwitchActiveOrange,
                contentColor = Color.White
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 1.dp
            ),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .fillMaxWidth(0.75f)
                .height(54.dp)
        ) {
            Text(
                text = "SIGN OUT",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.8.sp
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Version 1.0.0",
            fontSize = 12.sp,
            color = MutedGreyText,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun ManageProfileScreen(
    firstName: String = "Laurence Ryan",
    lastName: String = "Cruz",
    email: String = "laurenceryancruz@gmail.com",
    photoUri: Uri? = null,
    onSaveProfile: (String, String, String, Uri?) -> Unit,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    var firstNameInput by remember { mutableStateOf(firstName) }
    var lastNameInput by remember { mutableStateOf(lastName) }
    var emailInput by remember { mutableStateOf(email) }
    var currentPhotoUri by remember { mutableStateOf(photoUri) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            currentPhotoUri = uri
        }
    }

    val avatarBitmap = remember(currentPhotoUri) {
        currentPhotoUri?.let { uri ->
            try {
                context.contentResolver.openInputStream(uri)?.use { stream ->
                    BitmapFactory.decodeStream(stream)?.asImageBitmap()
                }
            } catch (_: Exception) {
                null
            }
        }
    }

    val initials = remember(firstNameInput, lastNameInput) {
        val f = firstNameInput.trim().firstOrNull()?.uppercaseChar()?.toString() ?: ""
        val l = lastNameInput.trim().firstOrNull()?.uppercaseChar()?.toString() ?: ""
        (f + l).ifEmpty { "LC" }
    }

    val roleBadges = remember {
        listOf(
            RoleBadgeData(
                title = "Inventory Manager",
                containerColor = SwitchActiveOrange,
                textColor = Color.White
            ),
            RoleBadgeData(
                title = "Assignment Officer",
                containerColor = RoleYellowColor,
                textColor = DarkNavyText
            ),
            RoleBadgeData(
                title = "Super Admin",
                containerColor = DarkNavyText,
                textColor = SwitchActiveOrange,
                borderColor = RoleSuperAdminBorder
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back to Main Menu",
                    tint = DarkNavyText,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "MANAGE  PROFILE",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.5.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clickable { photoPickerLauncher.launch("image/*") }
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .background(CardSurfaceColor)
                        .border(2.dp, SwitchActiveOrange, CircleShape)
                ) {
                    if (avatarBitmap != null) {
                        Image(
                            bitmap = avatarBitmap,
                            contentDescription = "Profile photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Text(
                            text = initials,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkNavyText
                        )
                    }
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(26.dp)
                        .align(Alignment.BottomEnd)
                        .clip(CircleShape)
                        .background(SwitchActiveOrange)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.PhotoCamera,
                        contentDescription = "Change profile photo",
                        tint = Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "PROFILE PHOTO",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    color = MutedGreyText
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { photoPickerLauncher.launch("image/*") },
                        shape = CircleShape,
                        color = CardSurfaceColor
                    ) {
                        Text(
                            text = "Change photo",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkNavyText,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                        )
                    }

                    Surface(
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { currentPhotoUri = null },
                        shape = CircleShape,
                        color = CardSurfaceColor,
                        border = BorderStroke(1.dp, DarkNavyText)
                    ) {
                        Text(
                            text = "Remove",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkNavyText,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        ProfileFieldLabel(text = "First name")
        Spacer(modifier = Modifier.height(8.dp))
        ProfilePillTextField(
            value = firstNameInput,
            onValueChange = { firstNameInput = it },
            placeholder = "First name"
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProfileFieldLabel(text = "Last name")
        Spacer(modifier = Modifier.height(8.dp))
        ProfilePillTextField(
            value = lastNameInput,
            onValueChange = { lastNameInput = it },
            placeholder = "Last name"
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProfileFieldLabel(text = "Email")
        Spacer(modifier = Modifier.height(8.dp))
        ProfilePillTextField(
            value = emailInput,
            onValueChange = { emailInput = it },
            placeholder = "Email address"
        )

        Spacer(modifier = Modifier.height(22.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = CardSurfaceColor
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Lock,
                        contentDescription = "Managed by an administrator",
                        tint = DarkNavyText,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Managed by an administrator",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavyText
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Roles",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = MutedGreyText
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    roleBadges.forEach { badge ->
                        Surface(
                            shape = CircleShape,
                            color = badge.containerColor,
                            border = badge.borderColor?.let { BorderStroke(1.5.dp, it) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 7.dp)
                            ) {
                                Text(
                                    text = badge.title,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontStyle = FontStyle.Italic,
                                    color = badge.textColor,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Status",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = MutedGreyText
                    )

                    Spacer(modifier = Modifier.width(14.dp))

                    Surface(
                        shape = CircleShape,
                        color = StatusActiveGreen
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = "Active",
                                tint = DarkNavyText,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Active",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkNavyText
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier
                    .weight(0.38f)
                    .height(52.dp)
                    .clip(CircleShape)
                    .clickable { onBackClick() },
                shape = CircleShape,
                color = CardSurfaceColor,
                border = BorderStroke(1.2.dp, DarkNavyText)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "Cancel",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavyText
                    )
                }
            }

            Button(
                onClick = {
                    onSaveProfile(
                        firstNameInput.trim(),
                        lastNameInput.trim(),
                        emailInput.trim(),
                        currentPhotoUri
                    )
                },
                enabled = firstNameInput.trim().isNotEmpty() &&
                        lastNameInput.trim().isNotEmpty() &&
                        emailInput.trim().isNotEmpty(),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = SwitchActiveOrange,
                    contentColor = Color.White,
                    disabledContainerColor = SwitchActiveOrange.copy(alpha = 0.45f),
                    disabledContentColor = Color.White.copy(alpha = 0.8f)
                ),
                modifier = Modifier
                    .weight(0.62f)
                    .height(52.dp)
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
fun ProfileFieldLabel(text: String) {
    Text(
        text = text,
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        color = DarkNavyText
    )
}

@Composable
fun ProfilePillTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CircleShape)
            .clickable {
                focusRequester.requestFocus()
                keyboardController?.show()
            },
        shape = CircleShape,
        color = CardSurfaceColor,
        border = BorderStroke(1.dp, DarkNavyText)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            if (value.isEmpty()) {
                Text(
                    text = placeholder,
                    fontSize = 14.sp,
                    color = MutedGreyText
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 14.sp,
                    color = DarkNavyText
                ),
                cursorBrush = SolidColor(DarkNavyText),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )
        }
    }
}

@Composable
fun PasswordSecurityScreen(
    email: String = "laurenceryancruz@gmail.com",
    onPasswordUpdated: () -> Unit,
    onActiveSessionsClick: () -> Unit = {},
    onActionMessage: (String) -> Unit = {},
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    var showChangePasswordDialog by remember { mutableStateOf(false) }

    var showLoginAlertsDialog by remember { mutableStateOf(false) }
    var emailLoginAlerts by remember { mutableStateOf(true) }
    var pushLoginAlerts by remember { mutableStateOf(true) }

    var showRecentActivityDialog by remember { mutableStateOf(false) }

    if (showChangePasswordDialog) {
        ChangePasswordDialog(
            email = email,
            onDismiss = { showChangePasswordDialog = false },
            onPasswordUpdated = {
                showChangePasswordDialog = false
                onPasswordUpdated()
            },
            onResendCode = {
                onActionMessage("Verification code resent to $email")
            }
        )
    }

    if (showLoginAlertsDialog) {
        AlertDialog(
            onDismissRequest = { showLoginAlertsDialog = false },
            containerColor = CardSurfaceColor,
            title = {
                Text(
                    text = "Login Alerts",
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "In-app notifications",
                            fontSize = 14.sp,
                            color = DarkNavyText,
                            modifier = Modifier.weight(1f)
                        )
                        Switch(
                            checked = pushLoginAlerts,
                            onCheckedChange = { pushLoginAlerts = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = SwitchActiveOrange,
                                uncheckedThumbColor = DarkNavyText,
                                uncheckedTrackColor = SwitchInactiveTrack,
                                uncheckedBorderColor = Color.Transparent
                            )
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Email alerts ($email)",
                            fontSize = 14.sp,
                            color = DarkNavyText,
                            modifier = Modifier.weight(1f)
                        )
                        Switch(
                            checked = emailLoginAlerts,
                            onCheckedChange = { emailLoginAlerts = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = SwitchActiveOrange,
                                uncheckedThumbColor = DarkNavyText,
                                uncheckedTrackColor = SwitchInactiveTrack,
                                uncheckedBorderColor = Color.Transparent
                            )
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showLoginAlertsDialog = false
                        onActionMessage("Login alert preferences saved")
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SwitchActiveOrange,
                        contentColor = Color.White
                    )
                ) {
                    Text("Save", fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    if (showRecentActivityDialog) {
        AlertDialog(
            onDismissRequest = { showRecentActivityDialog = false },
            containerColor = CardSurfaceColor,
            title = {
                Text(
                    text = "Recent Security Activity",
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Column {
                        Text(
                            text = "Signed in on Samsung Galaxy A54",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkNavyText
                        )
                        Text(
                            text = "Manila, Philippines · Active now",
                            fontSize = 12.sp,
                            color = MutedGreyText
                        )
                    }
                    HorizontalDivider(color = DividerColor)
                    Column {
                        Text(
                            text = "Admin Mode permissions verified",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkNavyText
                        )
                        Text(
                            text = "Super Admin role check passed",
                            fontSize = 12.sp,
                            color = MutedGreyText
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { showRecentActivityDialog = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SwitchActiveOrange,
                        contentColor = Color.White
                    )
                ) {
                    Text("Close", fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    val securityControls = remember {
        listOf(
            SecurityMenuItemData(
                icon = Icons.Outlined.Monitor,
                title = "Active Sessions",
                subtitle = "See the devices signed in to your account and sign them out",
                onClick = onActiveSessionsClick
            ),
            SecurityMenuItemData(
                icon = Icons.AutoMirrored.Outlined.Login,
                title = "Login Alerts",
                subtitle = "Choose when to be notified about sign-ins to your account",
                onClick = { showLoginAlertsDialog = true }
            ),
            SecurityMenuItemData(
                icon = Icons.Outlined.MonitorHeart,
                title = "Recent Security Activity",
                subtitle = "Review password changes, sign-ins and admin mode access",
                onClick = { showRecentActivityDialog = true }
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back to Main Menu",
                    tint = DarkNavyText,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "S E C U R I T Y",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.5.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionLabel(text = "LOGIN AND RECOVERY")
        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(CircleShape)
                .clickable { showChangePasswordDialog = true },
            shape = CircleShape,
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            SecurityRowContent(
                item = SecurityMenuItemData(
                    icon = Icons.Outlined.LockReset,
                    title = "Change Password",
                    subtitle = "Update your password. We verify your email before you set a new one.",
                    onClick = { showChangePasswordDialog = true }
                )
            )
        }

        Spacer(modifier = Modifier.height(26.dp))

        SectionLabel(text = "SECURITY CONTROLS")
        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Column {
                securityControls.forEachIndexed { index, item ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { item.onClick() }
                    ) {
                        SecurityRowContent(item = item)
                    }

                    if (index < securityControls.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 20.dp),
                            thickness = 1.dp,
                            color = DividerColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ActiveSessionsScreen(
    onBackClick: () -> Unit,
    onActionMessage: (String) -> Unit = {}
) {
    val scrollState = rememberScrollState()

    val otherDevices = remember {
        mutableStateListOf(
            ActiveSessionItem(
                id = "1",
                deviceTitle = "Chrome on Windows",
                subtitle = "Quezon City, Philippines · Last active 2 hours ago",
                isDesktop = true
            ),
            ActiveSessionItem(
                id = "2",
                deviceTitle = "iPhone 13 · Safari",
                subtitle = "Makati, Philippines · Last active 3 days ago",
                isDesktop = false
            )
        )
    }

    var pendingSingleSignOut by remember { mutableStateOf<ActiveSessionItem?>(null) }
    var showSignOutAllDialog by remember { mutableStateOf(false) }

    pendingSingleSignOut?.let { target ->
        AlertDialog(
            onDismissRequest = { pendingSingleSignOut = null },
            containerColor = CardSurfaceColor,
            title = {
                Text(
                    text = "Sign out device?",
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText
                )
            },
            text = {
                Text(
                    text = "Sign out \"${target.deviceTitle}\"? It will need your password to sign in again.",
                    color = MutedGreyText
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        otherDevices.removeAll { it.id == target.id }
                        onActionMessage("Signed out of ${target.deviceTitle}")
                        pendingSingleSignOut = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SwitchActiveOrange,
                        contentColor = Color.White
                    )
                ) {
                    Text("Sign out", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingSingleSignOut = null }) {
                    Text("Cancel", color = MutedGreyText)
                }
            }
        )
    }

    if (showSignOutAllDialog) {
        AlertDialog(
            onDismissRequest = { showSignOutAllDialog = false },
            containerColor = CardSurfaceColor,
            title = {
                Text(
                    text = "Sign out of all other devices?",
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText
                )
            },
            text = {
                Text(
                    text = "All other devices will be signed out and will need your password to sign in again.",
                    color = MutedGreyText
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        otherDevices.clear()
                        showSignOutAllDialog = false
                        onActionMessage("Signed out of all other devices")
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SwitchActiveOrange,
                        contentColor = Color.White
                    )
                ) {
                    Text("Sign out all", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSignOutAllDialog = false }) {
                    Text("Cancel", color = MutedGreyText)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back to Security",
                    tint = DarkNavyText,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "ACTIVE  SESSIONS",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.5.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionLabel(text = "THIS DEVICE")
        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(36.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Smartphone,
                    contentDescription = "This device",
                    tint = DarkNavyText,
                    modifier = Modifier.size(28.dp)
                )

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Samsung Galaxy A54 ·\nSnapBox app",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        lineHeight = 20.sp,
                        color = DarkNavyText
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "Manila, Philippines · Active now",
                        fontSize = 11.5.sp,
                        fontStyle = FontStyle.Italic,
                        color = MutedGreyText
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Surface(
                    shape = CircleShape,
                    color = DarkNavyText
                ) {
                    Text(
                        text = "This device",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionLabel(text = "OTHER DEVICES")
        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            if (otherDevices.isEmpty()) {
                Text(
                    text = "No other devices are currently signed in.",
                    fontSize = 13.5.sp,
                    color = MutedGreyText,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 22.dp)
                )
            } else {
                Column {
                    otherDevices.forEachIndexed { index, device ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (device.isDesktop) {
                                    Icons.Outlined.Monitor
                                } else {
                                    Icons.Outlined.Smartphone
                                },
                                contentDescription = device.deviceTitle,
                                tint = DarkNavyText,
                                modifier = Modifier.size(28.dp)
                            )

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = device.deviceTitle,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = DarkNavyText
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = device.subtitle,
                                    fontSize = 11.5.sp,
                                    fontStyle = FontStyle.Italic,
                                    lineHeight = 15.sp,
                                    color = MutedGreyText
                                )
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            IconButton(
                                onClick = { pendingSingleSignOut = device },
                                modifier = Modifier.size(34.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = "Sign out ${device.deviceTitle}",
                                    tint = DarkNavyText,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }

                        if (index < otherDevices.lastIndex) {
                            HorizontalDivider(
                                modifier = Modifier.padding(horizontal = 20.dp),
                                thickness = 1.dp,
                                color = DividerColor
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Tap the X to sign out a device. It will need your password to sign in again.",
            fontSize = 12.sp,
            fontStyle = FontStyle.Italic,
            lineHeight = 16.sp,
            color = MutedGreyText
        )

        Spacer(modifier = Modifier.height(22.dp))

        Button(
            onClick = { showSignOutAllDialog = true },
            enabled = otherDevices.isNotEmpty(),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = SwitchActiveOrange,
                contentColor = Color.White,
                disabledContainerColor = SwitchActiveOrange.copy(alpha = 0.45f),
                disabledContentColor = Color.White.copy(alpha = 0.85f)
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 1.dp
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Text(
                text = "SIGN OUT OF ALL OTHER DEVICES",
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )
        }
    }
}

@Composable
fun ChangePasswordDialog(
    email: String,
    onDismiss: () -> Unit,
    onPasswordUpdated: () -> Unit,
    onResendCode: () -> Unit
) {
    var step by remember { mutableStateOf(1) }

    var currentPassword by remember { mutableStateOf("") }
    var currentPasswordVisible by remember { mutableStateOf(false) }

    val otpDigits = remember { mutableStateListOf("", "", "", "", "", "") }
    val otpFocusRequesters = remember { List(6) { FocusRequester() } }
    val otpPlaceholders = remember { listOf("4", "8", "1", "", "", "") }

    var newPassword by remember { mutableStateOf("") }
    var newPasswordVisible by remember { mutableStateOf(false) }
    var confirmPassword by remember { mutableStateOf("") }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    val hasMinLength = newPassword.isEmpty() || newPassword.length >= 8
    val hasUpperAndNumber = newPassword.isEmpty() ||
            (newPassword.any { it.isUpperCase() } && newPassword.any { it.isDigit() })
    val passwordsMatch = (newPassword.isEmpty() && confirmPassword.isEmpty()) ||
            (newPassword.isNotEmpty() && newPassword == confirmPassword)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp),
            shape = RoundedCornerShape(30.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    (1..3).forEach { index ->
                        Box(
                            modifier = Modifier
                                .width(28.dp)
                                .height(3.5.dp)
                                .clip(CircleShape)
                                .background(
                                    if (index <= step) DarkNavyText
                                    else DarkNavyText.copy(alpha = 0.25f)
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "STEP $step OF 3",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.5.sp,
                    color = MutedGreyText
                )

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(ModalIconBadgeSlate)
                ) {
                    Icon(
                        imageVector = when (step) {
                            1 -> Icons.Outlined.LockReset
                            2 -> Icons.Outlined.Email
                            else -> Icons.Outlined.Lock
                        },
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                when (step) {
                    1 -> {
                        Text(
                            text = "Confirm your password",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkNavyText
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Enter your current password to continue.",
                            fontSize = 12.sp,
                            color = MutedGreyText,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "Current password",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = MutedGreyText
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            PasswordPillField(
                                value = currentPassword,
                                onValueChange = { currentPassword = it },
                                placeholderDots = "••••••••",
                                isVisible = currentPasswordVisible,
                                onToggleVisibility = { currentPasswordVisible = !currentPasswordVisible }
                            )
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            onClick = { step = 2 },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SwitchActiveOrange,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Text(
                                text = "CONTINUE",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedPillDialogButton(
                            text = "CANCEL",
                            onClick = onDismiss
                        )
                    }

                    2 -> {
                        Text(
                            text = "Verify your email",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkNavyText
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "We sent a 6-digit code to\n$email",
                            fontSize = 12.sp,
                            lineHeight = 17.sp,
                            color = MutedGreyText,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            (0..5).forEach { idx ->
                                val digit = otpDigits[idx]
                                val isFocusedCell = idx == 3 && otpDigits.all { it.isEmpty() }
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { otpFocusRequesters[idx].requestFocus() },
                                    shape = RoundedCornerShape(14.dp),
                                    color = CardSurfaceColor,
                                    border = BorderStroke(
                                        width = if (isFocusedCell || digit.isNotEmpty()) 1.8.dp else 1.dp,
                                        color = DarkNavyText
                                    )
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.fillMaxSize()
                                    ) {
                                        if (digit.isEmpty() && otpPlaceholders[idx].isNotEmpty()) {
                                            Text(
                                                text = otpPlaceholders[idx],
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = DarkNavyText.copy(alpha = 0.72f)
                                            )
                                        }
                                        BasicTextField(
                                            value = digit,
                                            onValueChange = { incoming ->
                                                val clean = incoming.filter { it.isDigit() }.takeLast(1)
                                                otpDigits[idx] = clean
                                                if (clean.isNotEmpty() && idx < 5) {
                                                    otpFocusRequesters[idx + 1].requestFocus()
                                                }
                                            },
                                            singleLine = true,
                                            textStyle = TextStyle(
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = DarkNavyText,
                                                textAlign = TextAlign.Center
                                            ),
                                            keyboardOptions = KeyboardOptions(
                                                keyboardType = KeyboardType.Number
                                            ),
                                            cursorBrush = SolidColor(DarkNavyText),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .focusRequester(otpFocusRequesters[idx])
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Resend code in 0:45",
                            fontSize = 12.sp,
                            color = MutedGreyText,
                            modifier = Modifier.clickable { onResendCode() }
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            onClick = { step = 3 },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SwitchActiveOrange,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Text(
                                text = "VERIFY",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedPillDialogButton(
                            text = "BACK",
                            onClick = { step = 1 }
                        )
                    }

                    else -> {
                        Text(
                            text = "Create new password",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkNavyText
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Choose a strong password you have not used\nbefore.",
                            fontSize = 12.sp,
                            lineHeight = 17.sp,
                            color = MutedGreyText,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "New password",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = MutedGreyText
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            PasswordPillField(
                                value = newPassword,
                                onValueChange = { newPassword = it },
                                placeholderDots = "•••••••••••",
                                isVisible = newPasswordVisible,
                                onToggleVisibility = { newPasswordVisible = !newPasswordVisible }
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = "Confirm password",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = MutedGreyText
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            PasswordPillField(
                                value = confirmPassword,
                                onValueChange = { confirmPassword = it },
                                placeholderDots = "•••••••••••",
                                isVisible = confirmPasswordVisible,
                                onToggleVisibility = { confirmPasswordVisible = !confirmPasswordVisible }
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            PasswordRuleRow(
                                satisfied = hasMinLength,
                                text = "8 or more characters"
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            PasswordRuleRow(
                                satisfied = hasUpperAndNumber,
                                text = "One uppercase letter and one number"
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            PasswordRuleRow(
                                satisfied = passwordsMatch,
                                text = "Both passwords match"
                            )
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            onClick = { onPasswordUpdated() },
                            enabled = hasMinLength && hasUpperAndNumber && passwordsMatch,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SwitchActiveOrange,
                                contentColor = Color.White,
                                disabledContainerColor = SwitchActiveOrange.copy(alpha = 0.45f),
                                disabledContentColor = Color.White.copy(alpha = 0.85f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Text(
                                text = "UPDATE PASSWORD",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.4.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedPillDialogButton(
                            text = "CANCEL",
                            onClick = onDismiss
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PasswordPillField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholderDots: String,
    isVisible: Boolean,
    onToggleVisibility: () -> Unit
) {
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable {
                focusRequester.requestFocus()
                keyboardController?.show()
            },
        shape = RoundedCornerShape(16.dp),
        color = CardSurfaceColor,
        border = BorderStroke(1.dp, DarkNavyText)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.Lock,
                contentDescription = null,
                tint = DarkNavyText,
                modifier = Modifier.size(20.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                if (value.isEmpty()) {
                    Text(
                        text = placeholderDots,
                        fontSize = 15.sp,
                        letterSpacing = 1.5.sp,
                        color = DarkNavyText.copy(alpha = 0.75f)
                    )
                }
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 15.sp,
                        color = DarkNavyText
                    ),
                    visualTransformation = if (isVisible) {
                        VisualTransformation.None
                    } else {
                        PasswordVisualTransformation()
                    },
                    cursorBrush = SolidColor(DarkNavyText),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Icon(
                imageVector = if (isVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                contentDescription = if (isVisible) "Hide password" else "Show password",
                tint = DarkNavyText,
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .clickable { onToggleVisibility() }
            )
        }
    }
}

@Composable
fun PasswordRuleRow(
    satisfied: Boolean,
    text: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = if (satisfied) {
                Icons.Outlined.CheckCircle
            } else {
                Icons.Outlined.RadioButtonUnchecked
            },
            contentDescription = null,
            tint = if (satisfied) DarkNavyText else MutedGreyText,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            fontSize = 11.5.sp,
            color = MutedGreyText
        )
    }
}

@Composable
fun OutlinedPillDialogButton(
    text: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(CircleShape)
            .clickable { onClick() },
        shape = CircleShape,
        color = CardSurfaceColor,
        border = BorderStroke(1.2.dp, DarkNavyText)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = text,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp,
                color = DarkNavyText
            )
        }
    }
}

@Composable
fun SecurityRowContent(item: SecurityMenuItemData) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.title,
            tint = DarkNavyText,
            modifier = Modifier.size(28.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = DarkNavyText
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = item.subtitle,
                fontSize = 11.5.sp,
                fontStyle = FontStyle.Italic,
                lineHeight = 15.sp,
                color = MutedGreyText
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = item.title,
            tint = DarkNavyText,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun NotificationsScreen(
    emailNotifications: Boolean,
    onEmailNotificationsChange: (Boolean) -> Unit,
    assetsCheckedOut: Boolean,
    onAssetsCheckedOutChange: (Boolean) -> Unit,
    returnDue: Boolean,
    onReturnDueChange: (Boolean) -> Unit,
    unusableAssets: Boolean,
    onUnusableAssetsChange: (Boolean) -> Unit,
    auditDue: Boolean,
    onAuditDueChange: (Boolean) -> Unit,
    notVerifiedAssets: Boolean,
    onNotVerifiedAssetsChange: (Boolean) -> Unit,
    roleChanges: Boolean,
    onRoleChangesChange: (Boolean) -> Unit,
    loginOnAnotherDevice: Boolean,
    onLoginOnAnotherDeviceChange: (Boolean) -> Unit,
    syncOfflineReminders: Boolean,
    onSyncOfflineRemindersChange: (Boolean) -> Unit,
    appUpdates: Boolean,
    onAppUpdatesChange: (Boolean) -> Unit,
    repeatedFailedAttempts: Boolean,
    onRepeatedFailedAttemptsChange: (Boolean) -> Unit,
    passwordChanged: Boolean,
    onPasswordChangedChange: (Boolean) -> Unit,
    adminModeEntered: Boolean,
    onAdminModeEnteredChange: (Boolean) -> Unit,
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back to Main Menu",
                    tint = DarkNavyText,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "N O T I F I C A T I O N S",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "RECEIVE NOTIFICATION BY")
        Spacer(modifier = Modifier.height(10.dp))
        SinglePillToggleCard(
            item = NotificationToggleData(
                icon = Icons.Outlined.Email,
                title = "Email",
                subtitle = "Get notified in your email",
                checked = emailNotifications,
                onCheckedChange = onEmailNotificationsChange
            )
        )

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "ASSETS")
        Spacer(modifier = Modifier.height(10.dp))
        GroupedToggleCard(
            items = listOf(
                NotificationToggleData(
                    icon = Icons.AutoMirrored.Outlined.Launch,
                    title = "Assets checked out to you",
                    subtitle = "Receive notifications about the assets you hold",
                    checked = assetsCheckedOut,
                    onCheckedChange = onAssetsCheckedOutChange
                ),
                NotificationToggleData(
                    icon = Icons.Outlined.DateRange,
                    title = "Return due or overdue",
                    subtitle = "Notify you when an asset is overdue",
                    checked = returnDue,
                    onCheckedChange = onReturnDueChange
                ),
                NotificationToggleData(
                    icon = Icons.Outlined.Cancel,
                    title = "Unusable assets",
                    subtitle = "Receive notifications of assets that needs attention or unusable",
                    checked = unusableAssets,
                    onCheckedChange = onUnusableAssetsChange
                )
            )
        )

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "AUDIT")
        Spacer(modifier = Modifier.height(10.dp))
        GroupedToggleCard(
            items = listOf(
                NotificationToggleData(
                    icon = Icons.Outlined.ListAlt,
                    title = "Audit due",
                    subtitle = "Receive notifications about assets that are on due",
                    checked = auditDue,
                    onCheckedChange = onAuditDueChange
                ),
                NotificationToggleData(
                    icon = Icons.Outlined.GppMaybe,
                    title = "Not verified assets",
                    subtitle = "Receive notifications of assets that are not verified within 90 days",
                    checked = notVerifiedAssets,
                    onCheckedChange = onNotVerifiedAssetsChange
                )
            )
        )

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "ACCOUNT AND ROLES")
        Spacer(modifier = Modifier.height(10.dp))
        GroupedToggleCard(
            items = listOf(
                NotificationToggleData(
                    icon = Icons.Outlined.SwapHoriz,
                    title = "Role changes",
                    subtitle = "Receive notifications about changes in your roles",
                    checked = roleChanges,
                    onCheckedChange = onRoleChangesChange
                ),
                NotificationToggleData(
                    icon = Icons.Outlined.Smartphone,
                    title = "Login on another device",
                    subtitle = "Get notified when a new login is detected on another device",
                    checked = loginOnAnotherDevice,
                    onCheckedChange = onLoginOnAnotherDeviceChange
                )
            )
        )

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "SYSTEM")
        Spacer(modifier = Modifier.height(10.dp))
        GroupedToggleCard(
            items = listOf(
                NotificationToggleData(
                    icon = Icons.Outlined.CloudOff,
                    title = "Sync or offline reminders",
                    subtitle = "Receive offline notifications",
                    checked = syncOfflineReminders,
                    onCheckedChange = onSyncOfflineRemindersChange
                ),
                NotificationToggleData(
                    icon = Icons.Outlined.ArrowCircleUp,
                    title = "App Updates",
                    subtitle = "Get notified when a new updates is released",
                    checked = appUpdates,
                    onCheckedChange = onAppUpdatesChange
                )
            )
        )

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "SECURITY")
        Spacer(modifier = Modifier.height(10.dp))
        GroupedToggleCard(
            items = listOf(
                NotificationToggleData(
                    icon = Icons.Outlined.WarningAmber,
                    title = "Repeated failed attempts",
                    subtitle = "Notify me after several incorrect password tries",
                    checked = repeatedFailedAttempts,
                    onCheckedChange = onRepeatedFailedAttemptsChange
                ),
                NotificationToggleData(
                    icon = Icons.Outlined.LockReset,
                    title = "Password changed",
                    subtitle = "Notify me right after my password is updated",
                    checked = passwordChanged,
                    onCheckedChange = onPasswordChangedChange
                ),
                NotificationToggleData(
                    icon = Icons.Outlined.Shield,
                    title = "Admin mode entered",
                    subtitle = "Get notified when you or someone entered admin mode using your account",
                    checked = adminModeEntered,
                    onCheckedChange = onAdminModeEnteredChange
                )
            )
        )
    }
}

@Composable
fun ManageLabelsScreen(
    onBackClick: () -> Unit,
    onPreviewPdfClick: (String) -> Unit
) {
    val scrollState = rememberScrollState()

    val allLabels = remember {
        listOf(
            QrLabelItem(id = "1", code = "SB-00128", isUsed = false),
            QrLabelItem(id = "2", code = "SB-00129", isUsed = false),
            QrLabelItem(id = "3", code = "SB-00130", isUsed = false),
            QrLabelItem(id = "4", code = "SB-00087", assetDetail = "Laptop · Yadah Room", isUsed = true),
            QrLabelItem(id = "5", code = "SB-00042", assetDetail = "Projector · Storage Room 1", isUsed = true)
        )
    }

    val unusedTotalCount = 99657
    val usedTotalCount = 342

    var selectionMode by remember { mutableStateOf(LabelSelectionMode.ByRange) }
    var fromCode by remember { mutableStateOf("SB-000120") }
    var toCode by remember { mutableStateOf("SB-000140") }
    var includeUnused by remember { mutableStateOf(true) }
    var includeUsed by remember { mutableStateOf(false) }

    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(LabelFilter.All) }
    val selectedIds = remember { mutableStateListOf("1", "2") }

    val filteredLabels = allLabels.filter { item ->
        val matchesFilter = when (selectedFilter) {
            LabelFilter.All -> true
            LabelFilter.Unused -> !item.isUsed
            LabelFilter.Used -> item.isUsed
        }
        val matchesSearch = searchQuery.isBlank() ||
                item.code.contains(searchQuery, ignoreCase = true) ||
                (item.assetDetail?.contains(searchQuery, ignoreCase = true) == true)
        matchesFilter && matchesSearch
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back to Main Menu",
                    tint = DarkNavyText,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "MANAGE  LABELS",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.5.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatSummaryCard(
                count = unusedTotalCount.toString(),
                label = "Unused QR codes",
                onClick = { selectedFilter = LabelFilter.Unused },
                modifier = Modifier.weight(1f)
            )
            StatSummaryCard(
                count = usedTotalCount.toString(),
                label = "Used QR codes",
                onClick = { selectedFilter = LabelFilter.Used },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = CircleShape,
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val isByRange = selectionMode == LabelSelectionMode.ByRange
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clip(CircleShape)
                        .background(if (isByRange) DarkNavyText else Color.Transparent)
                        .clickable { selectionMode = LabelSelectionMode.ByRange }
                        .padding(vertical = 10.dp)
                ) {
                    Text(
                        text = "By range",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isByRange) Color.White else DarkNavyText
                    )
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clip(CircleShape)
                        .background(if (!isByRange) DarkNavyText else Color.Transparent)
                        .clickable { selectionMode = LabelSelectionMode.Selected }
                        .padding(vertical = 10.dp)
                ) {
                    Text(
                        text = "Selected (${selectedIds.size})",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (!isByRange) Color.White else DarkNavyText
                    )
                }
            }
        }

        if (selectionMode == LabelSelectionMode.ByRange) {
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "From",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MutedGreyText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LabelRangeTextField(
                        value = fromCode,
                        onValueChange = { fromCode = it },
                        placeholder = "SB-000120"
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "To",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MutedGreyText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LabelRangeTextField(
                        value = toCode,
                        onValueChange = { toCode = it },
                        placeholder = "SB-000140"
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            SectionLabel(text = "INCLUDE")
            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { includeUnused = !includeUnused },
                    shape = CircleShape,
                    color = if (includeUnused) DarkNavyText else CardSurfaceColor,
                    border = BorderStroke(1.dp, DarkNavyText)
                ) {
                    Text(
                        text = "Unused",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (includeUnused) Color.White else DarkNavyText,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                    )
                }

                Surface(
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { includeUsed = !includeUsed },
                    shape = CircleShape,
                    color = if (includeUsed) DarkNavyText else CardSurfaceColor,
                    border = BorderStroke(1.dp, DarkNavyText)
                ) {
                    Text(
                        text = "Used",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (includeUsed) Color.White else DarkNavyText,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        SearchPillBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            placeholder = "Search QR code or asset"
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LabelFilter.entries.forEach { filter ->
                val isSelected = selectedFilter == filter
                Surface(
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { selectedFilter = filter },
                    shape = CircleShape,
                    color = if (isSelected) DarkNavyText else CardSurfaceColor,
                    border = BorderStroke(
                        width = if (isSelected) 1.5.dp else 0.dp,
                        color = if (isSelected) SwitchActiveOrange else Color.Transparent
                    )
                ) {
                    Text(
                        text = filter.label,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isSelected) SwitchActiveOrange else DarkNavyText,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        SectionLabel(text = "QR LABELS · ${selectedIds.size} SELECTED")

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            if (filteredLabels.isEmpty()) {
                Text(
                    text = "No matching QR labels found.",
                    fontSize = 14.sp,
                    color = MutedGreyText,
                    modifier = Modifier.padding(24.dp)
                )
            } else {
                Column {
                    filteredLabels.forEachIndexed { index, item ->
                        val isChecked = item.id in selectedIds
                        val toggleSelection = {
                            if (isChecked) {
                                selectedIds.remove(item.id)
                            } else {
                                selectedIds.add(item.id)
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { toggleSelection() }
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RoundedSquareCheckbox(checked = isChecked)

                            Spacer(modifier = Modifier.width(12.dp))

                            QrCodeThumbnail()

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.code,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = DarkNavyText
                                )
                                if (item.assetDetail != null) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = item.assetDetail,
                                        fontSize = 11.sp,
                                        color = MutedGreyText
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            StatusPillBadge(isUsed = item.isUsed)
                        }

                        if (index < filteredLabels.lastIndex) {
                            HorizontalDivider(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                thickness = 1.dp,
                                color = DividerColor
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Used labels can be reprinted if a label is damaged or unreadable.",
            fontSize = 12.sp,
            lineHeight = 16.sp,
            color = MutedGreyText
        )

        Spacer(modifier = Modifier.height(18.dp))

        Button(
            onClick = {
                val summary = if (selectionMode == LabelSelectionMode.ByRange) {
                    "Previewing PDF for range ${fromCode.trim()} to ${toCode.trim()}"
                } else {
                    val chosenCodes = allLabels.filter { it.id in selectedIds }.map { it.code }
                    "Previewing PDF for ${chosenCodes.size} selected label(s): ${chosenCodes.joinToString()}"
                }
                onPreviewPdfClick(summary)
            },
            enabled = if (selectionMode == LabelSelectionMode.ByRange) {
                fromCode.trim().isNotEmpty() && toCode.trim().isNotEmpty() && (includeUnused || includeUsed)
            } else {
                selectedIds.isNotEmpty()
            },
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = SwitchActiveOrange,
                contentColor = Color.White,
                disabledContainerColor = SwitchActiveOrange.copy(alpha = 0.45f),
                disabledContentColor = Color.White.copy(alpha = 0.8f)
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 1.dp
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Text(
                text = "PREVIEW PDF",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.8.sp
            )
        }
    }
}

@Composable
fun LabelRangeTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable {
                focusRequester.requestFocus()
                keyboardController?.show()
            },
        shape = RoundedCornerShape(16.dp),
        color = CardSurfaceColor,
        border = BorderStroke(1.dp, DarkNavyText)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            if (value.isEmpty()) {
                Text(
                    text = placeholder,
                    fontSize = 14.sp,
                    color = MutedGreyText
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 14.sp,
                    color = DarkNavyText
                ),
                cursorBrush = SolidColor(DarkNavyText),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )
        }
    }
}

@Composable
fun StatSummaryCard(
    count: String,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        color = CardSurfaceColor,
        border = BorderStroke(1.dp, DarkNavyText)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp)
        ) {
            Text(
                text = count,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = DarkNavyText
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                fontSize = 12.sp,
                color = MutedGreyText
            )
        }
    }
}

@Composable
fun RoundedSquareCheckbox(checked: Boolean) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(22.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(if (checked) DarkNavyText else Color.Transparent)
            .border(
                width = 1.5.dp,
                color = DarkNavyText,
                shape = RoundedCornerShape(6.dp)
            )
    ) {
        if (checked) {
            Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = "Selected",
                tint = Color.White,
                modifier = Modifier.size(15.dp)
            )
        }
    }
}

@Composable
fun QrCodeThumbnail() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White)
            .border(1.dp, DarkNavyText, RoundedCornerShape(10.dp))
            .padding(7.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = 2.dp.toPx()
            val gap = 3.dp.toPx()
            val cell = (size.width - gap) / 2f
            val corner = CornerRadius(2.dp.toPx(), 2.dp.toPx())

            drawRoundRect(
                color = DarkNavyText,
                topLeft = Offset.Zero,
                size = Size(cell, cell),
                cornerRadius = corner,
                style = Stroke(width = strokePx)
            )
            drawRoundRect(
                color = DarkNavyText,
                topLeft = Offset(cell + gap, 0f),
                size = Size(cell, cell),
                cornerRadius = corner,
                style = Stroke(width = strokePx)
            )
            drawRoundRect(
                color = DarkNavyText,
                topLeft = Offset(0f, cell + gap),
                size = Size(cell, cell),
                cornerRadius = corner,
                style = Stroke(width = strokePx)
            )
            val dot = (cell - 2.dp.toPx()) / 2f
            drawRect(
                color = DarkNavyText,
                topLeft = Offset(cell + gap, cell + gap),
                size = Size(dot, dot)
            )
            drawRect(
                color = DarkNavyText,
                topLeft = Offset(cell + gap + dot + 2.dp.toPx(), cell + gap + dot + 2.dp.toPx()),
                size = Size(dot, dot)
            )
        }
    }
}

@Composable
fun StatusPillBadge(isUsed: Boolean) {
    Surface(
        shape = CircleShape,
        color = if (isUsed) DarkNavyText else UnusedBadgePeach
    ) {
        Text(
            text = if (isUsed) "Used" else "Unused",
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isUsed) Color.White else DarkNavyText,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun PrivacyPolicyScreen(
    onBackClick: () -> Unit,
    onContactClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    val policySections = remember {
        listOf(
            PolicySectionData(
                title = "Information we collect",
                description = "Account details such as your name and email, and the asset records you create or update, including serial numbers, locations and custodians."
            ),
            PolicySectionData(
                title = "How we use it",
                description = "To manage assets, generate QR labels and reports, send the notifications you choose, and keep admin actions secure."
            ),
            PolicySectionData(
                title = "Sharing",
                description = "We do not sell your data. Information is visible only to members of your organization, based on their role."
            ),
            PolicySectionData(
                title = "Retention",
                description = "Records are kept while your organization uses SnapBox and are removed on request afterwards."
            ),
            PolicySectionData(
                title = "Your choices",
                description = "You can update your profile, manage notifications, and ask for your data to be exported or deleted."
            ),
            PolicySectionData(
                title = "Contact",
                description = "Questions about privacy? Reach out through the Help Center."
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back to Main Menu",
                    tint = DarkNavyText,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "PRIVACY  POLICY",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.5.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Last updated December 5, 2026",
            fontSize = 12.sp,
            color = MutedGreyText
        )

        Spacer(modifier = Modifier.height(14.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Column {
                policySections.forEachIndexed { index, section ->
                    val isContactRow = section.title == "Contact"
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(
                                if (isContactRow) {
                                    Modifier.clickable { onContactClick() }
                                } else {
                                    Modifier
                                }
                            )
                            .padding(horizontal = 20.dp, vertical = 16.dp)
                    ) {
                        Text(
                            text = section.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkNavyText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = section.description,
                            fontSize = 12.sp,
                            lineHeight = 17.sp,
                            color = MutedGreyText
                        )
                    }

                    if (index < policySections.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 20.dp),
                            thickness = 1.dp,
                            color = DividerColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HelpCenterScreen(
    onBackClick: () -> Unit,
    onEmailSupportClick: () -> Unit,
    onReportSubmitted: (String) -> Unit
) {
    val scrollState = rememberScrollState()
    var searchQuery by remember { mutableStateOf("") }
    var selectedTopic by remember { mutableStateOf<HelpTopicData?>(null) }

    var showReportDialog by remember { mutableStateOf(false) }
    var problemText by remember { mutableStateOf("") }

    val allTopics = remember {
        listOf(
            HelpTopicData(
                question = "How do I scan a QR label?",
                answer = "Open the SnapBox scanner from the bottom navigation bar and point your camera at the 5-digit QR code sticker on the asset until the asset record loads."
            ),
            HelpTopicData(
                question = "Reprint or export QR labels",
                answer = "Go to Main Menu > Manage Labels, check the QR labels you need (both Unused and Used labels can be selected), and tap Preview PDF."
            ),
            HelpTopicData(
                question = "Check out and return an asset",
                answer = "Scan the asset's QR label or open its record, tap Check Out to assign a custodian and due date, or tap Return when the item is brought back."
            ),
            HelpTopicData(
                question = "Report an unusable asset",
                answer = "Open the asset's detail page, change its status to Unusable, and add remarks describing the issue so admins are notified."
            ),
            HelpTopicData(
                question = "Export asset data to Excel",
                answer = "Go to Main Menu > Export Reports, select Dashboard data or Asset information, choose your columns and filters, and tap Export to Excel."
            )
        )
    }

    val filteredTopics = allTopics.filter { topic ->
        searchQuery.isBlank() ||
                topic.question.contains(searchQuery, ignoreCase = true) ||
                topic.answer.contains(searchQuery, ignoreCase = true)
    }

    selectedTopic?.let { topic ->
        AlertDialog(
            onDismissRequest = { selectedTopic = null },
            containerColor = CardSurfaceColor,
            title = {
                Text(
                    text = topic.question,
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText
                )
            },
            text = {
                Text(
                    text = topic.answer,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = MutedGreyText
                )
            },
            confirmButton = {
                Button(
                    onClick = { selectedTopic = null },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SwitchActiveOrange,
                        contentColor = Color.White
                    )
                ) {
                    Text("Got it", fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    if (showReportDialog) {
        AlertDialog(
            onDismissRequest = {
                showReportDialog = false
                problemText = ""
            },
            containerColor = CardSurfaceColor,
            title = {
                Text(
                    text = "Report a problem",
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText
                )
            },
            text = {
                OutlinedTextField(
                    value = problemText,
                    onValueChange = { problemText = it },
                    placeholder = { Text("Describe what went wrong...") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val trimmed = problemText.trim()
                        if (trimmed.isNotEmpty()) {
                            onReportSubmitted(trimmed)
                            problemText = ""
                            showReportDialog = false
                        }
                    },
                    enabled = problemText.trim().isNotEmpty(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SwitchActiveOrange,
                        contentColor = Color.White
                    )
                ) {
                    Text("Submit", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showReportDialog = false
                        problemText = ""
                    }
                ) {
                    Text("Cancel", color = MutedGreyText)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back to Main Menu",
                    tint = DarkNavyText,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "HELP  CENTER",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.5.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        SearchPillBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            placeholder = "Search help topics"
        )

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "POPULAR TOPICS")
        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            if (filteredTopics.isEmpty()) {
                Text(
                    text = "No help topics match \"$searchQuery\".",
                    fontSize = 14.sp,
                    color = MutedGreyText,
                    modifier = Modifier.padding(24.dp)
                )
            } else {
                Column {
                    filteredTopics.forEachIndexed { index, topic ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedTopic = topic }
                                .padding(horizontal = 20.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = topic.question,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = DarkNavyText,
                                modifier = Modifier.weight(1f)
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = topic.question,
                                tint = DarkNavyText,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        if (index < filteredTopics.lastIndex) {
                            HorizontalDivider(
                                modifier = Modifier.padding(horizontal = 20.dp),
                                thickness = 1.dp,
                                color = DividerColor
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionLabel(text = "STILL NEED HELP?")
        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onEmailSupportClick() }
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Email,
                        contentDescription = "Email support",
                        tint = DarkNavyText,
                        modifier = Modifier.size(26.dp)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Email support",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = DarkNavyText
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "support@snapbox.app",
                            fontSize = 11.sp,
                            color = MutedGreyText
                        )
                    }
                }

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    thickness = 1.dp,
                    color = DividerColor
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            problemText = ""
                            showReportDialog = true
                        }
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = "Report a problem",
                        tint = DarkNavyText,
                        modifier = Modifier.size(26.dp)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Report a problem",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = DarkNavyText
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Tell us what went wrong",
                            fontSize = 11.sp,
                            color = MutedGreyText
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Report a problem",
                        tint = DarkNavyText,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun AboutUsScreen(
    onBackClick: () -> Unit,
    onEmailClick: (String) -> Unit
) {
    val scrollState = rememberScrollState()

    val features = remember {
        listOf(
            FeatureItemData(
                icon = Icons.Outlined.Inventory2,
                title = "Track every asset",
                subtitle = "See where each asset is and who is holding it"
            ),
            FeatureItemData(
                icon = Icons.Outlined.AssignmentTurnedIn,
                title = "Audit with confidence",
                subtitle = "Verify assets and spot what has not been checked"
            ),
            FeatureItemData(
                icon = Icons.Outlined.ListAlt,
                title = "Keep a full history",
                subtitle = "Check-outs, returns and changes are all recorded"
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back to Main Menu",
                    tint = DarkNavyText,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "ABOUT  US",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 26.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SnapBoxLogoMark(modifier = Modifier.size(86.dp))

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "SnapBox",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Asset tracking made simple",
                    fontSize = 13.sp,
                    color = MutedGreyText
                )

                Spacer(modifier = Modifier.height(12.dp))

                Surface(
                    shape = CircleShape,
                    color = DarkNavyText
                ) {
                    Text(
                        text = "Version 1.0.0",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionLabel(text = "WHAT SNAPBOX DOES")
        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Column {
                features.forEachIndexed { index, feature ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = feature.icon,
                            contentDescription = feature.title,
                            tint = DarkNavyText,
                            modifier = Modifier.size(26.dp)
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = feature.title,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium,
                                color = DarkNavyText
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = feature.subtitle,
                                fontSize = 11.sp,
                                lineHeight = 14.sp,
                                color = MutedGreyText
                            )
                        }
                    }

                    if (index < features.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 20.dp),
                            thickness = 1.dp,
                            color = DividerColor
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionLabel(text = "CONTACT")
        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(CircleShape)
                .clickable { onEmailClick("support@snapbox.app") },
            shape = CircleShape,
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Email,
                    contentDescription = "Email us",
                    tint = DarkNavyText,
                    modifier = Modifier.size(26.dp)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Email us",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = DarkNavyText
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "support@snapbox.app",
                        fontSize = 12.sp,
                        color = MutedGreyText
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "© 2026 SnapBox. All rights reserved.",
            fontSize = 11.sp,
            color = MutedGreyText,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun SnapBoxLogoMark(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(8.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val bracketLen = w * 0.22f
            val bracketStroke = 2.5.dp.toPx()
            val bracketRadius = 6.dp.toPx()

            val topLeft = Path().apply {
                moveTo(0f, bracketLen)
                lineTo(0f, bracketRadius)
                quadraticTo(0f, 0f, bracketRadius, 0f)
                lineTo(bracketLen, 0f)
            }
            val topRight = Path().apply {
                moveTo(w - bracketLen, 0f)
                lineTo(w - bracketRadius, 0f)
                quadraticTo(w, 0f, w, bracketRadius)
                lineTo(w, bracketLen)
            }
            val bottomLeft = Path().apply {
                moveTo(0f, h - bracketLen)
                lineTo(0f, h - bracketRadius)
                quadraticTo(0f, h, bracketRadius, h)
                lineTo(bracketLen, h)
            }
            val bottomRight = Path().apply {
                moveTo(w - bracketLen, h)
                lineTo(w - bracketRadius, h)
                quadraticTo(w, h, w, h - bracketRadius)
                lineTo(w, h - bracketLen)
            }
            listOf(topLeft, topRight, bottomLeft, bottomRight).forEach { path ->
                drawPath(
                    path = path,
                    color = LogoFrameOrange,
                    style = Stroke(width = bracketStroke, cap = StrokeCap.Round)
                )
            }

            val cx = w * 0.50f
            val topY = h * 0.16f
            val midY = h * 0.36f
            val botY = h * 0.84f
            val leftX = w * 0.16f
            val rightX = w * 0.84f

            val topFace = Path().apply {
                moveTo(cx, topY)
                lineTo(rightX, midY)
                lineTo(cx, midY + (midY - topY))
                lineTo(leftX, midY)
                close()
            }
            drawPath(path = topFace, color = LogoTopPeach)

            val leftFace = Path().apply {
                moveTo(leftX, midY + 2.dp.toPx())
                lineTo(cx - 1.5.dp.toPx(), midY + (midY - topY) + 2.dp.toPx())
                lineTo(cx - 1.5.dp.toPx(), botY)
                lineTo(leftX, botY - (midY - topY))
                close()
            }
            drawPath(path = leftFace, color = SwitchActiveOrange)

            val qrStroke = 1.6.dp.toPx()
            val qSize = w * 0.085f
            val qStartX = leftX + w * 0.07f
            val qStartY = midY + h * 0.11f
            drawRect(
                color = Color.White,
                topLeft = Offset(qStartX, qStartY),
                size = Size(qSize, qSize),
                style = Stroke(width = qrStroke)
            )
            drawRect(
                color = Color.White,
                topLeft = Offset(qStartX + qSize + 3.dp.toPx(), qStartY + 2.dp.toPx()),
                size = Size(qSize, qSize),
                style = Stroke(width = qrStroke)
            )
            drawRect(
                color = Color.White,
                topLeft = Offset(qStartX, qStartY + qSize + 3.dp.toPx()),
                size = Size(qSize, qSize),
                style = Stroke(width = qrStroke)
            )
            drawRect(
                color = Color.White,
                topLeft = Offset(qStartX + qSize + 3.dp.toPx(), qStartY + qSize + 5.dp.toPx()),
                size = Size(qSize * 0.55f, qSize * 0.55f)
            )

            val binder1 = Path().apply {
                moveTo(cx + 2.dp.toPx(), midY + (midY - topY) + 2.dp.toPx())
                lineTo(cx + w * 0.13f, midY + (midY - topY) * 0.62f)
                lineTo(cx + w * 0.13f, botY - (midY - topY) * 0.38f)
                lineTo(cx + 2.dp.toPx(), botY)
                close()
            }
            drawPath(path = binder1, color = DarkNavyText)

            val binder2 = Path().apply {
                moveTo(cx + w * 0.16f, midY + (midY - topY) * 0.52f)
                lineTo(cx + w * 0.26f, midY + (midY - topY) * 0.22f)
                lineTo(cx + w * 0.26f, botY - (midY - topY) * 0.78f)
                lineTo(cx + w * 0.16f, botY - (midY - topY) * 0.48f)
                close()
            }
            drawPath(path = binder2, color = DarkNavyText)

            val binder3 = Path().apply {
                moveTo(cx + w * 0.29f, midY + (midY - topY) * 0.14f)
                lineTo(rightX, midY + 2.dp.toPx())
                lineTo(rightX, botY - (midY - topY))
                lineTo(cx + w * 0.29f, botY - (midY - topY) * 0.86f)
                close()
            }
            drawPath(path = binder3, color = DarkNavyText)

            drawCircle(
                color = Color.White,
                radius = 1.6.dp.toPx(),
                center = Offset(cx + w * 0.075f, midY + h * 0.22f)
            )
            drawCircle(
                color = Color.White,
                radius = 1.5.dp.toPx(),
                center = Offset(cx + w * 0.21f, midY + h * 0.18f)
            )
        }
    }
}

@Composable
fun ManageLocationsScreen(
    locations: List<LocationItem>,
    onAddLocation: (String, String) -> Unit,
    onUpdateLocation: (String, String, String) -> Unit,
    onDeleteLocation: (String) -> Unit,
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()
    var searchQuery by remember { mutableStateOf("") }

    var showAddSheet by remember { mutableStateOf(false) }
    var editingLocation by remember { mutableStateOf<LocationItem?>(null) }
    var deletingLocation by remember { mutableStateOf<LocationItem?>(null) }

    val filteredLocations = locations.filter {
        searchQuery.isBlank() ||
                it.name.contains(searchQuery, ignoreCase = true) ||
                it.description.contains(searchQuery, ignoreCase = true)
    }

    if (showAddSheet) {
        LocationFormSheetDialog(
            title = "Add location",
            initialName = "",
            initialDescription = "",
            onDismiss = { showAddSheet = false },
            onSave = { name, description ->
                onAddLocation(name, description)
                showAddSheet = false
            }
        )
    }

    editingLocation?.let { target ->
        LocationFormSheetDialog(
            title = "Edit location",
            initialName = target.name,
            initialDescription = target.description,
            onDismiss = { editingLocation = null },
            onSave = { newName, newDescription ->
                onUpdateLocation(target.id, newName, newDescription)
                editingLocation = null
            }
        )
    }

    deletingLocation?.let { target ->
        DeleteLocationDialog(
            location = target,
            onDismiss = { deletingLocation = null },
            onConfirmDelete = {
                onDeleteLocation(target.id)
                deletingLocation = null
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back to Main Menu",
                    tint = DarkNavyText,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "MANAGE  LOCATIONS",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        SearchPillBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            placeholder = "Search locations"
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            SectionLabel(text = "LOCATIONS (${locations.size})")

            Surface(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable { showAddSheet = true },
                shape = CircleShape,
                color = SwitchActiveOrange
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Add location",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Add location",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            if (locations.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Outlined.LocationOn,
                        contentDescription = null,
                        tint = MutedGreyText,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No locations yet",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = DarkNavyText
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Tap + Add location to create your first room.",
                        fontSize = 12.sp,
                        color = MutedGreyText
                    )
                }
            } else if (filteredLocations.isEmpty()) {
                Text(
                    text = "No locations match \"$searchQuery\".",
                    fontSize = 14.sp,
                    color = MutedGreyText,
                    modifier = Modifier.padding(24.dp)
                )
            } else {
                Column {
                    filteredLocations.forEachIndexed { index, location ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.LocationOn,
                                contentDescription = location.name,
                                tint = DarkNavyText,
                                modifier = Modifier.size(24.dp)
                            )

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = location.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = DarkNavyText
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (location.description.isNotBlank()) {
                                        "${location.assetCount} assets · ${location.description}"
                                    } else {
                                        "${location.assetCount} assets"
                                    },
                                    fontSize = 12.sp,
                                    color = MutedGreyText
                                )
                            }

                            IconButton(
                                onClick = { editingLocation = location },
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.EditNote,
                                    contentDescription = "Edit ${location.name}",
                                    tint = DarkNavyText,
                                    modifier = Modifier.size(24.dp)
                                )
                            }

                            IconButton(
                                onClick = { deletingLocation = location },
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Delete,
                                    contentDescription = "Delete ${location.name}",
                                    tint = DeleteRedColor,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }

                        if (index < filteredLocations.lastIndex) {
                            HorizontalDivider(
                                modifier = Modifier.padding(horizontal = 18.dp),
                                thickness = 1.dp,
                                color = DividerColor
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Edit a location to rename it, or delete it when it is no longer used.",
            fontSize = 12.sp,
            lineHeight = 16.sp,
            color = MutedGreyText
        )
    }
}

/**
 * Add / Edit Location bottom-sheet-styled modal matching the Manage Locations design.
 */
@Composable
fun LocationFormSheetDialog(
    title: String,
    initialName: String,
    initialDescription: String,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var locationName by remember { mutableStateOf(initialName) }
    var description by remember { mutableStateOf(initialDescription) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = onDismiss),
            contentAlignment = Alignment.BottomCenter
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = false) {},
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                color = CardSurfaceColor,
                border = BorderStroke(1.dp, DarkNavyText.copy(alpha = 0.25f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 14.dp)
                ) {
                    // Top drag handle bar
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .width(42.dp)
                            .height(4.dp)
                            .clip(CircleShape)
                            .background(DarkNavyText.copy(alpha = 0.45f))
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavyText
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "Location name",
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = MutedGreyText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LocationSheetInputField(
                        value = locationName,
                        onValueChange = { locationName = it },
                        placeholder = "e.g. Storage Room 1"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Description (optional)",
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = MutedGreyText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LocationSheetInputField(
                        value = description,
                        onValueChange = { description = it },
                        placeholder = "e.g. Second floor, near the stairs"
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    Button(
                        onClick = {
                            val trimmedName = locationName.trim()
                            if (trimmedName.isNotEmpty()) {
                                onSave(trimmedName, description.trim())
                            }
                        },
                        enabled = locationName.trim().isNotEmpty(),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SwitchActiveOrange,
                            contentColor = Color.White,
                            disabledContainerColor = SwitchActiveOrange.copy(alpha = 0.45f),
                            disabledContentColor = Color.White.copy(alpha = 0.85f)
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 4.dp,
                            pressedElevation = 1.dp
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        Text(
                            text = "SAVE LOCATION",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedPillDialogButton(
                        text = "CANCEL",
                        onClick = onDismiss
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
fun LocationSheetInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable {
                focusRequester.requestFocus()
                keyboardController?.show()
            },
        shape = RoundedCornerShape(18.dp),
        color = CardSurfaceColor,
        border = BorderStroke(1.dp, DarkNavyText)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            if (value.isEmpty()) {
                Text(
                    text = placeholder,
                    fontSize = 14.sp,
                    color = MutedGreyText
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 14.sp,
                    color = DarkNavyText
                ),
                cursorBrush = SolidColor(DarkNavyText),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )
        }
    }
}

/**
 * Delete Location confirmation modal matching the Manage Locations design.
 */
@Composable
fun DeleteLocationDialog(
    location: LocationItem,
    onDismiss: () -> Unit,
    onConfirmDelete: () -> Unit
) {
    val assetPhrase = if (location.assetCount == 1) {
        "The 1 asset assigned to it"
    } else {
        "The ${location.assetCount} assets assigned to it"
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            shape = RoundedCornerShape(30.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 26.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(ModalIconBadgeSlate)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.WarningAmber,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Delete ${location.name}?",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkNavyText,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "This removes the location. $assetPhrase will need a new location.",
                    fontSize = 12.5.sp,
                    lineHeight = 18.sp,
                    color = MutedGreyText,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(22.dp))

                Button(
                    onClick = onConfirmDelete,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeleteConfirmCrimson,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(
                        text = "DELETE",
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedPillDialogButton(
                    text = "CANCEL",
                    onClick = onDismiss
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ExportReportsScreen(
    availableLocations: List<String> = emptyList(),
    onBackClick: () -> Unit,
    onExportExcelClick: (String) -> Unit
) {
    val scrollState = rememberScrollState()

    var selectedReportType by remember { mutableStateOf<ExportReportType?>(ExportReportType.AssetInformation) }

    val allColumns = remember {
        listOf(
            "Asset name",
            "Serial number",
            "Custodian",
            "Location",
            "Status",
            "Date acquired",
            "Remarks"
        )
    }
    val selectedColumns = remember {
        mutableStateListOf(
            "Asset name",
            "Serial number",
            "Custodian",
            "Location",
            "Status"
        )
    }

    val locationOptions = remember(availableLocations) {
        listOf("All locations") + availableLocations
    }
    var selectedLocation by remember { mutableStateOf("All locations") }
    var locationExpanded by remember { mutableStateOf(false) }

    val statusOptions = remember { listOf("All statuses", "Available", "Checked out", "Unusable") }
    var selectedStatus by remember { mutableStateOf("All statuses") }
    var statusExpanded by remember { mutableStateOf(false) }

    var startDateMillis by remember { mutableStateOf<Long?>(1767225600000L) }
    var endDateMillis by remember { mutableStateOf<Long?>(1796428800000L) }
    var showDatePicker by remember { mutableStateOf(false) }

    val formattedDateRange = remember(startDateMillis, endDateMillis) {
        if (startDateMillis == null) {
            ""
        } else {
            val formatter = SimpleDateFormat("MMM d, yyyy", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }
            val startStr = formatter.format(Date(startDateMillis!!))
            if (endDateMillis != null && endDateMillis != startDateMillis) {
                "$startStr – ${formatter.format(Date(endDateMillis!!))}"
            } else {
                startStr
            }
        }
    }

    if (showDatePicker) {
        val dateRangePickerState = rememberDateRangePickerState(
            initialSelectedStartDateMillis = startDateMillis,
            initialSelectedEndDateMillis = endDateMillis
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        startDateMillis = dateRangePickerState.selectedStartDateMillis
                        endDateMillis = dateRangePickerState.selectedEndDateMillis
                        showDatePicker = false
                    }
                ) {
                    Text("OK", color = DarkNavyText, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel", color = MutedGreyText)
                }
            }
        ) {
            DateRangePicker(
                state = dateRangePickerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(460.dp)
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PeachBackground)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back to Main Menu",
                    tint = DarkNavyText,
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "EXPORT  REPORTS",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.5.sp,
                color = DarkNavyText
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        SectionLabel(text = "WHAT TO EXPORT")
        Spacer(modifier = Modifier.height(12.dp))

        ExportReportType.entries.forEachIndexed { index, reportType ->
            val isSelected = selectedReportType == reportType
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .clickable {
                        selectedReportType = reportType
                    },
                shape = RoundedCornerShape(24.dp),
                color = CardSurfaceColor,
                border = BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color = DarkNavyText
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CustomRadioCircle(selected = isSelected)

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = reportType.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkNavyText
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = reportType.subtitle,
                            fontSize = 11.sp,
                            lineHeight = 14.sp,
                            color = MutedGreyText
                        )
                    }
                }
            }

            if (index < ExportReportType.entries.lastIndex) {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "COLUMNS TO INCLUDE")
        Spacer(modifier = Modifier.height(12.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            allColumns.forEach { column ->
                val isSelected = column in selectedColumns
                Surface(
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable {
                            if (isSelected) {
                                selectedColumns.remove(column)
                            } else {
                                selectedColumns.add(column)
                            }
                        },
                    shape = CircleShape,
                    color = if (isSelected) DarkNavyText else CardSurfaceColor,
                    border = BorderStroke(
                        width = 1.dp,
                        color = DarkNavyText
                    )
                ) {
                    Text(
                        text = column,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isSelected) Color.White else DarkNavyText,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        SectionLabel(text = "FILTERS")
        Spacer(modifier = Modifier.height(12.dp))

        FilterFieldLabel(text = "Location")
        Spacer(modifier = Modifier.height(6.dp))
        Box(modifier = Modifier.fillMaxWidth()) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(CircleShape)
                    .clickable { locationExpanded = true },
                shape = CircleShape,
                color = CardSurfaceColor,
                border = BorderStroke(1.dp, DarkNavyText)
            ) {
                Text(
                    text = selectedLocation,
                    fontSize = 14.sp,
                    color = DarkNavyText,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)
                )
            }
            DropdownMenu(
                expanded = locationExpanded,
                onDismissRequest = { locationExpanded = false }
            ) {
                locationOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option, color = DarkNavyText) },
                        onClick = {
                            selectedLocation = option
                            locationExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        FilterFieldLabel(text = "Status")
        Spacer(modifier = Modifier.height(6.dp))
        Box(modifier = Modifier.fillMaxWidth()) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(CircleShape)
                    .clickable { statusExpanded = true },
                shape = CircleShape,
                color = CardSurfaceColor,
                border = BorderStroke(1.dp, DarkNavyText)
            ) {
                Text(
                    text = selectedStatus,
                    fontSize = 14.sp,
                    color = DarkNavyText,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)
                )
            }
            DropdownMenu(
                expanded = statusExpanded,
                onDismissRequest = { statusExpanded = false }
            ) {
                statusOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option, color = DarkNavyText) },
                        onClick = {
                            selectedStatus = option
                            statusExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        FilterFieldLabel(text = "Date range")
        Spacer(modifier = Modifier.height(6.dp))
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(CircleShape)
                .clickable { showDatePicker = true },
            shape = CircleShape,
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = formattedDateRange,
                    fontSize = 14.sp,
                    color = DarkNavyText,
                    modifier = Modifier.weight(1f)
                )
                if (formattedDateRange.isNotEmpty()) {
                    Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = "Clear date range",
                        tint = MutedGreyText,
                        modifier = Modifier
                            .size(18.dp)
                            .clickable {
                                startDateMillis = null
                                endDateMillis = null
                            }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = CardSurfaceColor,
            border = BorderStroke(1.dp, DarkNavyText)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Description,
                    contentDescription = "Excel spreadsheet",
                    tint = DarkNavyText,
                    modifier = Modifier.size(26.dp)
                )

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Excel spreadsheet",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkNavyText
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = ".xlsx · opens in Excel and Google Sheets",
                        fontSize = 11.sp,
                        color = MutedGreyText
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Button(
            onClick = {
                val reportLabel = selectedReportType?.title ?: "Report"
                val colsText = if (selectedColumns.isEmpty()) "default columns" else "${selectedColumns.size} columns"
                onExportExcelClick("Exporting $reportLabel ($colsText) to Excel")
            },
            enabled = selectedReportType != null,
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = SwitchActiveOrange,
                contentColor = Color.White,
                disabledContainerColor = SwitchActiveOrange.copy(alpha = 0.45f),
                disabledContentColor = Color.White.copy(alpha = 0.8f)
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 1.dp
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Text(
                text = "EXPORT TO EXCEL",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.6.sp
            )
        }
    }
}

@Composable
fun FilterFieldLabel(text: String) {
    Text(
        text = text,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        color = MutedGreyText
    )
}

@Composable
fun CustomRadioCircle(selected: Boolean) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(22.dp)
            .clip(CircleShape)
            .border(
                width = 1.8.dp,
                color = DarkNavyText,
                shape = CircleShape
            )
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .size(11.dp)
                    .clip(CircleShape)
                    .background(DarkNavyText)
            )
        }
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(
        text = text,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 1.5.sp,
        color = MutedGreyText
    )
}

@Composable
fun GroupedMenuCard(items: List<MenuItemData>) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = CardSurfaceColor,
        border = BorderStroke(1.dp, CardBorderColor)
    ) {
        Column {
            items.forEachIndexed { index, item ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { item.onClick() }
                ) {
                    MenuRowContent(item = item)
                }

                if (index < items.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 24.dp),
                        thickness = 1.dp,
                        color = DividerColor
                    )
                }
            }
        }
    }
}

@Composable
fun MenuRowContent(item: MenuItemData) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.title,
            tint = DarkNavyText,
            modifier = Modifier.size(26.dp)
        )

        Spacer(modifier = Modifier.width(18.dp))

        Text(
            text = item.title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = DarkNavyText,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "Navigate to ${item.title}",
            tint = DarkNavyText,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun SinglePillToggleCard(item: NotificationToggleData) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CircleShape)
            .clickable { item.onCheckedChange(!item.checked) },
        shape = CircleShape,
        color = CardSurfaceColor,
        border = BorderStroke(1.dp, DarkNavyText)
    ) {
        ToggleRowContent(item = item)
    }
}

@Composable
fun GroupedToggleCard(items: List<NotificationToggleData>) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = CardSurfaceColor,
        border = BorderStroke(1.dp, DarkNavyText)
    ) {
        Column {
            items.forEachIndexed { index, item ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { item.onCheckedChange(!item.checked) }
                ) {
                    ToggleRowContent(item = item)
                }

                if (index < items.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 20.dp),
                        thickness = 1.dp,
                        color = DividerColor
                    )
                }
            }
        }
    }
}

@Composable
fun ToggleRowContent(item: NotificationToggleData) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.title,
            tint = DarkNavyText,
            modifier = Modifier.size(26.dp)
        )

        Spacer(modifier = Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = item.title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = DarkNavyText
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = item.subtitle,
                fontSize = 11.sp,
                fontStyle = FontStyle.Italic,
                lineHeight = 14.sp,
                color = MutedGreyText
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            text = if (item.checked) "On" else "Off",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = DarkNavyText
        )

        Spacer(modifier = Modifier.width(8.dp))

        Switch(
            checked = item.checked,
            onCheckedChange = item.onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = SwitchActiveOrange,
                uncheckedThumbColor = DarkNavyText,
                uncheckedTrackColor = SwitchInactiveTrack,
                uncheckedBorderColor = Color.Transparent
            )
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 820)
@Composable
fun MainMenuPreview() {
    MaterialTheme {
        AppContent()
    }
}
