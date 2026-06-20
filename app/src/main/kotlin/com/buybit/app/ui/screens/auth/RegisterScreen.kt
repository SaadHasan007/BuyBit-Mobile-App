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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.*
import com.buybit.app.ui.components.*
import com.buybit.app.ui.theme.*

@Composable
fun RegisterScreen(
    role: String,
    onNavigateToLogin: () -> Unit,
    onNavigateToOtp: (String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var vehicleType by remember { mutableStateOf("Bike") }
    var vehicleNumber by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf("") }

    val roleTitle = when (role) {
        "BUYER" -> "Buyer"
        "RIDER" -> "Rider"
        "SHOP_OWNER" -> "Shop Owner"
        else -> "User"
    }
    val roleColor = when (role) {
        "BUYER" -> BuyerColor
        "RIDER" -> RiderColor
        "SHOP_OWNER" -> ShopColor
        else -> BuyBitOrange
    }

    Box(modifier = Modifier.fillMaxSize().background(NavyDeep)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(48.dp))

            // Header
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(shape = RoundedCornerShape(12.dp), color = roleColor.copy(alpha = 0.15f)) {
                    Text(
                        "Registering as $roleTitle",
                        color = roleColor,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
                Text("Create Account", style = MaterialTheme.typography.headlineMedium, color = White, fontWeight = FontWeight.ExtraBold)
                Text("Fill in your details to get started", style = MaterialTheme.typography.bodyMedium, color = Gray400)
            }

            // Fields
            BuyBitTextField(label = "Full Name", value = name, onValueChange = { name = it }, icon = Icons.Default.Person)
            PhoneInputField(value = phone, onValueChange = { phone = it; phoneError = "" }, isError = phoneError.isNotEmpty(), errorText = phoneError)
            BuyBitTextField(label = "Email (Optional)", value = email, onValueChange = { email = it }, icon = Icons.Default.Email, keyboardType = KeyboardType.Email)

            // Rider-specific fields
            if (role == "RIDER") {
                Spacer(Modifier.height(8.dp))
                Text("Vehicle Information", style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.SemiBold)

                // Vehicle Type Selector
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Bike", "Car", "Rickshaw").forEach { type ->
                        FilterChip(
                            selected = vehicleType == type,
                            onClick = { vehicleType = type },
                            label = { Text(type) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BuyBitOrange,
                                selectedLabelColor = White
                            )
                        )
                    }
                }

                BuyBitTextField(label = "Vehicle Number", value = vehicleNumber, onValueChange = { vehicleNumber = it }, icon = Icons.Default.DirectionsCar)
            }

            Spacer(Modifier.height(8.dp))

            GradientButton(
                text = "Send Verification OTP",
                onClick = {
                    if (name.isEmpty()) return@GradientButton
                    if (phone.length < 10) { phoneError = "Invalid phone number"; return@GradientButton }
                    isLoading = true
                    // In real impl: save user data then trigger OTP
                    isLoading = false
                    onNavigateToOtp(phone, "demo_verification_id")
                },
                modifier = Modifier.fillMaxWidth(),
                isLoading = isLoading,
                icon = Icons.Default.Send
            )

            // Terms
            Text(
                "By registering, you agree to BuyBit's Terms of Service and Privacy Policy",
                style = MaterialTheme.typography.bodySmall,
                color = Gray600,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Already registered? ", color = Gray400, style = MaterialTheme.typography.bodyMedium)
                TextButton(onClick = onNavigateToLogin) {
                    Text("Login", color = BuyBitOrange, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(Modifier.height(40.dp))
        }
    }

    LoadingOverlay(isLoading = isLoading)
}

@Composable
fun BuyBitTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    maxLines: Int = 1,
    minLines: Int = 1
) {
    var showPassword by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = if (icon != null) {
            { Icon(icon, contentDescription = null, tint = BuyBitOrange) }
        } else null,
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = null,
                        tint = Gray600
                    )
                }
            }
        } else null,
        visualTransformation = if (isPassword && !showPassword) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = singleLine,
        maxLines = maxLines,
        minLines = minLines,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = BuyBitOrange,
            unfocusedBorderColor = Gray600,
            focusedTextColor = White,
            unfocusedTextColor = White,
            focusedLabelColor = BuyBitOrange,
            unfocusedLabelColor = Gray400,
            cursorColor = BuyBitOrange,
            focusedContainerColor = NavyCard,
            unfocusedContainerColor = NavyCard,
            focusedLeadingIconColor = BuyBitOrange,
            unfocusedLeadingIconColor = Gray600
        )
    )
}

@Composable
fun CnicVerificationScreen(
    onVerified: () -> Unit,
    onSkip: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize().background(NavyDeep)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Spacer(Modifier.height(48.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("CNIC Verification 🪪", style = MaterialTheme.typography.headlineMedium, color = White, fontWeight = FontWeight.ExtraBold)
                Text("Upload your CNIC for account verification (optional but recommended)", style = MaterialTheme.typography.bodyMedium, color = Gray400)
            }

            // CNIC Front Upload
            CnicUploadCard(label = "CNIC Front Side", icon = Icons.Default.CreditCard)
            CnicUploadCard(label = "CNIC Back Side", icon = Icons.Default.CreditCard)

            BuyBitTextField(label = "CNIC Number (XXXXX-XXXXXXX-X)", value = "", onValueChange = {}, icon = Icons.Default.Numbers)

            GradientButton(text = "Submit for Verification", onClick = onVerified, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Verified)

            BuyBitOutlinedButton(text = "Skip for Now", onClick = onSkip, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun CnicUploadCard(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(NavyCard, RoundedCornerShape(16.dp))
            .border(2.dp, NavyLight, RoundedCornerShape(16.dp))
            .clickable { /* camera/gallery */ },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(icon, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(32.dp))
            Text(label, color = Gray400, style = MaterialTheme.typography.bodyMedium)
            Text("Tap to upload", color = BuyBitOrange, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun AccountRecoveryScreen(onBack: () -> Unit) {
    var phone by remember { mutableStateOf("") }
    Box(modifier = Modifier.fillMaxSize().background(NavyDeep)) {
        Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Spacer(Modifier.height(48.dp))
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = null, tint = White) }
            Text("Account Recovery", style = MaterialTheme.typography.headlineMedium, color = White, fontWeight = FontWeight.ExtraBold)
            Text("Enter your registered phone number to recover your account", color = Gray400, style = MaterialTheme.typography.bodyMedium)
            PhoneInputField(value = phone, onValueChange = { phone = it })
            GradientButton(text = "Send Recovery OTP", onClick = {}, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Send)
        }
    }
}
