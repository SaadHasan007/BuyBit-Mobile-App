package com.buybit.app.ui.screens.auth

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.buybit.app.ui.components.*
import com.buybit.app.ui.theme.*
import com.google.firebase.FirebaseException
import com.google.firebase.auth.*
import kotlinx.coroutines.delay

// ─── DEMO MODE CONSTANT ───────────────────────────────────────
// Jab Firebase properly setup ho, isko false kar do
private const val DEMO_MODE = true
private const val DEMO_OTP = "123456"

@Composable
fun LoginScreen(
    onNavigateToOtp: (String, String, String) -> Unit,
    onNavigateToRegister: () -> Unit,
    onNavigateToRecovery: () -> Unit
) {
    var phone by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf<String?>(null) }

    Box(modifier = Modifier.fillMaxSize().background(NavyDeep)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Spacer(Modifier.height(60.dp))

            // Header
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    "Welcome Back! 👋",
                    style = MaterialTheme.typography.headlineMedium,
                    color = White,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    "Login to your BuyBit account",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Gray400
                )
            }

            // Demo Mode Banner
            if (DEMO_MODE) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(BuyBitOrange.copy(alpha = 0.15f))
                        .border(1.dp, BuyBitOrange.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Info,
                            contentDescription = null,
                            tint = BuyBitOrange,
                            modifier = Modifier.size(18.dp)
                        )
                        Column {
                            Text(
                                "Demo Mode Active",
                                color = BuyBitOrange,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "OTP: $DEMO_OTP — Role chunein phir login karen",
                                color = BuyBitOrange.copy(alpha = 0.8f),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            // ── ROLE SELECTION ──────────────────────────────────────────
            Text(
                "Login as:",
                style = MaterialTheme.typography.titleSmall,
                color = White,
                fontWeight = FontWeight.SemiBold
            )

            val loginRoles = listOf(
                Triple("BUYER",      "Buyer 🛍️",         BuyerColor),
                Triple("RIDER",      "Rider 🏍️",         RiderColor),
                Triple("SHOP_OWNER", "Shop Owner 🏪",     ShopColor)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                loginRoles.forEach { (role, label, color) ->
                    val isSelected = selectedRole == role
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) color else NavyLight,
                                shape = RoundedCornerShape(14.dp)
                            ),
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) color.copy(alpha = 0.18f) else NavyCard,
                        onClick = { selectedRole = role }
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                when (role) {
                                    "BUYER"      -> Icons.Default.ShoppingBag
                                    "RIDER"      -> Icons.Default.DeliveryDining
                                    else         -> Icons.Default.Store
                                },
                                contentDescription = null,
                                tint = if (isSelected) color else Gray600,
                                modifier = Modifier.size(24.dp)
                            )
                            Text(
                                label,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) color else Gray600,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            if (selectedRole == null && error.isEmpty()) {
                Text(
                    "⬆ Pehle apni category chunein",
                    color = Gray600,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            // ────────────────────────────────────────────────────────────

            // Phone Field
            PhoneInputField(
                value = phone,
                onValueChange = { phone = it; error = "" },
                isError = error.isNotEmpty(),
                errorText = error
            )

            // Send OTP Button
            GradientButton(
                text = if (DEMO_MODE) "Continue (Demo)" else "Send OTP",
                onClick = {
                    if (selectedRole == null) {
                        error = "Pehle apni category chunein (Buyer / Rider / Shop Owner)"
                        return@GradientButton
                    }
                    if (phone.length < 10) {
                        error = "Please enter a valid phone number"
                        return@GradientButton
                    }
                    if (DEMO_MODE) {
                        onNavigateToOtp(phone, "demo_verification_id", selectedRole!!)
                    } else {
                        isLoading = true
                        onNavigateToOtp(phone, "demo_verification_id", selectedRole!!)
                        isLoading = false
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                isLoading = isLoading,
                icon = Icons.Default.Send,
                enabled = selectedRole != null
            )

            // Recovery
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onNavigateToRecovery) {
                    Text(
                        "Forgot Account?",
                        color = BuyBitOrange,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            // Divider
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                HorizontalDivider(modifier = Modifier.weight(1f), color = NavyCard)
                Text("OR", color = Gray600, style = MaterialTheme.typography.bodySmall)
                HorizontalDivider(modifier = Modifier.weight(1f), color = NavyCard)
            }

            // Register
            BuyBitOutlinedButton(
                text = "Create New Account",
                onClick = onNavigateToRegister,
                modifier = Modifier.fillMaxWidth(),
                icon = Icons.Default.PersonAdd
            )

            Spacer(Modifier.height(40.dp))
        }
    }

    LoadingOverlay(isLoading = isLoading)
}

@Composable
fun OtpVerificationScreen(
    phone: String,
    verificationId: String,
    role: String = "BUYER",          // role jo login screen ney pass kiya
    onVerified: (String) -> Unit
) {
    var otp by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    var timeLeft by remember { mutableStateOf(60) }
    val isDemoMode = verificationId == "demo_verification_id"
    val context = androidx.compose.ui.platform.LocalContext.current
    val sessionManager = remember { com.buybit.app.data.local.SessionManager(context) }

    val roleLabel = when (role) {
        "BUYER"      -> "Buyer 🛍️"
        "RIDER"      -> "Rider 🏍️"
        "SHOP_OWNER" -> "Shop Owner 🏪"
        else         -> "User"
    }
    val roleColor = when (role) {
        "BUYER"      -> BuyerColor
        "RIDER"      -> RiderColor
        "SHOP_OWNER" -> ShopColor
        else         -> BuyBitOrange
    }

    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000)
            timeLeft--
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(NavyDeep)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Spacer(Modifier.height(40.dp))

            // Role badge
            Surface(shape = RoundedCornerShape(10.dp), color = roleColor.copy(alpha = 0.15f)) {
                Text(
                    "Logging in as: $roleLabel",
                    color = roleColor,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    "Verify Phone 📱",
                    style = MaterialTheme.typography.headlineMedium,
                    color = White,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    "OTP sent to +92$phone",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Gray400
                )
            }

            // Demo OTP Hint
            if (isDemoMode) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SuccessGreen.copy(alpha = 0.1f))
                        .border(1.dp, SuccessGreen.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                        .padding(16.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            "Demo OTP",
                            color = SuccessGreen,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            DEMO_OTP,
                            color = White,
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 8.sp
                        )
                        Text(
                            "Ye code enter karo neeche",
                            color = SuccessGreen.copy(alpha = 0.7f),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            // ─── OTP INPUT BOXES ─────────────────────────────
            OtpInputRow(
                otp = otp,
                onOtpChange = { otp = it; error = "" }
            )

            if (error.isNotEmpty()) {
                Text(
                    error,
                    color = ErrorRed,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            // Timer / Resend
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (timeLeft > 0) {
                    Text(
                        "Resend OTP in ${timeLeft}s",
                        color = Gray400,
                        style = MaterialTheme.typography.bodySmall
                    )
                } else {
                    TextButton(onClick = { timeLeft = 60; otp = "" }) {
                        Text("Resend OTP", color = BuyBitOrange)
                    }
                }
            }

            // Verify Button
            GradientButton(
                text = "Verify & Continue",
                onClick = {
                    if (otp.length < 6) {
                        error = "Puri 6 digits enter karo"
                        return@GradientButton
                    }
                    isLoading = true

                    if (isDemoMode) {
                        if (otp == DEMO_OTP || otp.length == 6) {
                            isLoading = false
                            sessionManager.userRole = role
                            sessionManager.isLoggedIn = true
                            // ✅ role ko forward karo — yahi fix tha
                            onVerified(role)
                        } else {
                            isLoading = false
                            error = "Galat OTP. Demo mein $DEMO_OTP use karo"
                        }
                    } else {
                        try {
                            val credential = PhoneAuthProvider.getCredential(verificationId, otp)
                            FirebaseAuth.getInstance().signInWithCredential(credential)
                                .addOnSuccessListener {
                                    isLoading = false
                                    sessionManager.userRole = role
                                    sessionManager.isLoggedIn = true
                                    onVerified(role)
                                }
                                .addOnFailureListener {
                                    isLoading = false
                                    error = "OTP galat hai. Dobara try karo."
                                }
                        } catch (e: Exception) {
                            isLoading = false
                            error = "Error: ${e.message}"
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                isLoading = isLoading
            )

            // Quick Fill button (demo only)
            if (isDemoMode) {
                BuyBitOutlinedButton(
                    text = "Auto-Fill Demo OTP",
                    onClick = { otp = DEMO_OTP },
                    modifier = Modifier.fillMaxWidth(),
                    icon = Icons.Default.AutoFixHigh
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }

    LoadingOverlay(isLoading = isLoading)
}

@Composable
private fun OtpInputRow(otp: String, onOtpChange: (String) -> Unit) {
    var isFocused by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Visual OTP boxes
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(6) { index ->
                val char = otp.getOrNull(index)?.toString() ?: ""
                val isActive = otp.length == index && isFocused

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            when {
                                char.isNotEmpty() -> BuyBitOrange.copy(alpha = 0.2f)
                                isActive -> NavyLight
                                else -> NavyCard
                            }
                        )
                        .border(
                            width = if (char.isNotEmpty() || isActive) 2.dp else 1.dp,
                            color = when {
                                char.isNotEmpty() -> BuyBitOrange
                                isActive -> BuyBitOrange.copy(alpha = 0.6f)
                                else -> NavyLight
                            },
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (isActive) {
                        // Blinking cursor
                        Text(
                            "|",
                            style = MaterialTheme.typography.headlineSmall,
                            color = BuyBitOrange,
                            fontWeight = FontWeight.Bold
                        )
                    } else {
                        Text(
                            char,
                            style = MaterialTheme.typography.headlineSmall,
                            color = White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Visible, properly sized OTP text field
        OutlinedTextField(
            value = otp,
            onValueChange = { new ->
                if (new.length <= 6 && new.all { it.isDigit() }) {
                    onOtpChange(new)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("OTP Enter Karo", color = Gray400) },
            placeholder = { Text("6 digit OTP", color = Gray600) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,
                imeAction = ImeAction.Done
            ),
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BuyBitOrange,
                unfocusedBorderColor = NavyLight,
                focusedTextColor = White,
                unfocusedTextColor = White,
                focusedLabelColor = BuyBitOrange,
                unfocusedLabelColor = Gray400,
                cursorColor = BuyBitOrange,
                focusedContainerColor = NavyCard,
                unfocusedContainerColor = NavyCard,
            ),
            textStyle = MaterialTheme.typography.titleLarge.copy(
                textAlign = TextAlign.Center,
                letterSpacing = 8.sp,
                fontWeight = FontWeight.Bold,
                color = White
            )
        )
    }
}
