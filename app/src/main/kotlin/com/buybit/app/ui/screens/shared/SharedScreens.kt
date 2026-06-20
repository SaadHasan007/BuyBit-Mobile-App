package com.buybit.app.ui.screens.shared

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.buybit.app.data.models.*
import com.buybit.app.ui.components.*
import com.buybit.app.ui.screens.auth.BuyBitTextField
import com.buybit.app.ui.theme.*

// ─── CHAT SCREEN ─────────────────────────────────────────────
@Composable
fun ChatScreen(chatId: String, receiverName: String, onBack: () -> Unit) {
    var message by remember { mutableStateOf("") }
    val msgs = listOf(
        Triple("them", "Hello! I got your broadcast request", false),
        Triple("me", "Great! Can you pick up from Model Town market?", true),
        Triple("them", "Yes, I'm 5 mins away. Delivery charge ₨80?", false),
        Triple("me", "Let's do ₨70, deal?", true),
        Triple("them", "Deal! On my way 🏍️", false)
    )

    Scaffold(
        containerColor = NavyDeep,
        topBar = {
            BuyBitTopBar(title = receiverName, onBack = onBack, actions = {
                IconButton(onClick = {}) { Icon(Icons.Default.Call, contentDescription = null, tint = SuccessGreen) }
            })
        },
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().background(NavyMedium).padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {}) { Icon(Icons.Default.Mic, contentDescription = null, tint = Gray400) }
                OutlinedTextField(
                    value = message, onValueChange = { message = it },
                    placeholder = { Text("Type a message...", color = Gray600) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BuyBitOrange, unfocusedBorderColor = NavyLight,
                        focusedTextColor = White, unfocusedTextColor = White,
                        focusedContainerColor = NavyCard, unfocusedContainerColor = NavyCard
                    )
                )
                IconButton(onClick = { message = "" }) {
                    Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(BuyBitOrange), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Send, contentDescription = null, tint = White, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            reverseLayout = false
        ) {
            // Offer card
            item {
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                        .background(BuyBitOrange.copy(alpha = 0.1f)).padding(12.dp)
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column { Text("Delivery Offer", color = Gray400, style = MaterialTheme.typography.bodySmall); Text("₨ 70", color = BuyBitOrange, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(shape = RoundedCornerShape(8.dp), color = ErrorRed.copy(alpha = 0.2f), onClick = {}) { Text("Reject", color = ErrorRed, modifier = Modifier.padding(8.dp), style = MaterialTheme.typography.labelSmall) }
                            Surface(shape = RoundedCornerShape(8.dp), color = SuccessGreen.copy(alpha = 0.2f), onClick = {}) { Text("Accept", color = SuccessGreen, modifier = Modifier.padding(8.dp), style = MaterialTheme.typography.labelSmall) }
                        }
                    }
                }
            }

            items(msgs) { (side, text, isMe) ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
                ) {
                    Box(
                        modifier = Modifier
                            .widthIn(max = 260.dp)
                            .clip(RoundedCornerShape(if (isMe) 16.dp else 4.dp, if (isMe) 4.dp else 16.dp, 16.dp, 16.dp))
                            .background(if (isMe) BuyBitOrange else NavyCard)
                            .padding(12.dp)
                    ) {
                        Text(text, color = White, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

// ─── PROFILE SCREEN ─────────────────────────────────────────
@Composable
fun ProfileScreen(
    onBack: () -> Unit, onEditProfile: () -> Unit,
    onAddressManagement: () -> Unit, onSettings: () -> Unit,
    onWallet: () -> Unit, onLogout: () -> Unit,
    userRole: String = "BUYER"
) {
    val roleBadgeLabel = when (userRole) {
        "BUYER"      -> "Buyer"
        "RIDER"      -> "Rider"
        "SHOP_OWNER" -> "Shop Owner"
        else         -> "User"
    }
    val roleBadgeColor = when (userRole) {
        "BUYER"      -> BuyerColor
        "RIDER"      -> RiderColor
        "SHOP_OWNER" -> ShopColor
        else         -> BuyBitOrange
    }

    val roleMenuItems: List<Triple<androidx.compose.ui.graphics.vector.ImageVector, String, () -> Unit>> = when (userRole) {
        "BUYER" -> listOf(
            Triple(Icons.Default.LocationOn, "Address Management", onAddressManagement),
            Triple(Icons.Default.AccountBalanceWallet, "My Wallet", onWallet),
            Triple(Icons.Default.History, "Order History", {}),
            Triple(Icons.Default.Favorite, "Favourite Riders", {}),
            Triple(Icons.Default.Star, "My Reviews", {})
        )
        "RIDER" -> listOf(
            Triple(Icons.Default.AccountBalanceWallet, "My Wallet / Earnings", onWallet),
            Triple(Icons.Default.History, "Delivery History", {}),
            Triple(Icons.Default.DirectionsBike, "Vehicle Details", {}),
            Triple(Icons.Default.Star, "My Ratings", {})
        )
        else -> listOf(
            Triple(Icons.Default.Store, "My Shop Profile", {}),
            Triple(Icons.Default.AccountBalanceWallet, "Sales & Earnings", onWallet),
            Triple(Icons.Default.Inventory, "Product Management", {}),
            Triple(Icons.Default.BarChart, "Sales Dashboard", {})
        )
    }

    val commonMenuItems: List<Triple<androidx.compose.ui.graphics.vector.ImageVector, String, () -> Unit>> = listOf(
        Triple(Icons.Default.Notifications, "Notifications", {}),
        Triple(Icons.Default.Settings, "Settings", onSettings),
        Triple(Icons.Default.HelpOutline, "Help & Support", {}),
        Triple(Icons.Default.PrivacyTip, "Privacy Policy", {})
    )

    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "My Profile", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(bottom = 32.dp)) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(NavyMedium, NavyDeep)))
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Box(
                            modifier = Modifier.size(90.dp).clip(CircleShape)
                                .background(roleBadgeColor.copy(alpha = 0.2f))
                                .border(3.dp, roleBadgeColor, CircleShape),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Default.Person, contentDescription = null, tint = roleBadgeColor, modifier = Modifier.size(50.dp)) }
                        Text("Ali Hassan", style = MaterialTheme.typography.titleLarge, color = White, fontWeight = FontWeight.Bold)
                        Text("+92 300-1234567", color = Gray400)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TrustedBadge()
                            Surface(shape = RoundedCornerShape(20.dp), color = roleBadgeColor.copy(alpha = 0.15f)) {
                                Text(roleBadgeLabel, color = roleBadgeColor, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                            }
                        }
                        RatingBar(rating = 4.5f)
                        GradientButton(text = "Edit Profile", onClick = onEditProfile, modifier = Modifier.width(160.dp), icon = Icons.Default.Edit)
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
            items(roleMenuItems) { (icon, label, action) ->
                PremiumCard(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp), onClick = action) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(icon, contentDescription = null, tint = roleBadgeColor, modifier = Modifier.size(22.dp))
                            Text(label, color = White, style = MaterialTheme.typography.bodyMedium)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Gray600)
                    }
                }
            }

            items(commonMenuItems) { (icon, label, action) ->
                PremiumCard(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp), onClick = action) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(icon, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(22.dp))
                            Text(label, color = White, style = MaterialTheme.typography.bodyMedium)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Gray600)
                    }
                }
            }

            item {
                PremiumCard(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp), onClick = onLogout) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Logout, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(22.dp))
                            Text("Logout", color = ErrorRed, style = MaterialTheme.typography.bodyMedium)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Gray600)
                    }
                }
            }
        }
    }
}

// ─── EDIT PROFILE ────────────────────────────────────────────
@Composable
fun EditProfileScreen(onBack: () -> Unit) {
    var name by remember { mutableStateOf("Ali Hassan") }
    var email by remember { mutableStateOf("ali@email.com") }
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Edit Profile", onBack = onBack) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(modifier = Modifier.align(Alignment.CenterHorizontally).size(90.dp).clip(CircleShape).background(BuyBitOrange.copy(alpha = 0.15f)).clickable {}, contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Person, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(50.dp))
            }
            BuyBitTextField("Full Name", name, { name = it }, Icons.Default.Person)
            BuyBitTextField("Email", email, { email = it }, Icons.Default.Email, keyboardType = KeyboardType.Email)
            GradientButton(text = "Save Changes", onClick = onBack, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Save)
        }
    }
}

// ─── ADDRESS MANAGEMENT ──────────────────────────────────────
@Composable
fun AddressManagementScreen(onBack: () -> Unit, onAddAddress: () -> Unit) {
    val addresses = listOf(Address(id = "1", label = "Home", fullAddress = "House 12, Block B, Model Town, Lahore", isDefault = true), Address(id = "2", label = "Work", fullAddress = "Office Park, Gulberg III, Lahore"))
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "My Addresses", onBack = onBack) }, floatingActionButton = { FloatingActionButton(onClick = onAddAddress, containerColor = BuyBitOrange) { Icon(Icons.Default.Add, contentDescription = "Add Address", tint = White) } }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(addresses) { addr ->
                PremiumCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Icon(if (addr.label == "Home") Icons.Default.Home else Icons.Default.Business, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(24.dp))
                            Column {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text(addr.label, color = White, fontWeight = FontWeight.Bold)
                                    if (addr.isDefault) Surface(shape = RoundedCornerShape(8.dp), color = BuyBitOrange.copy(alpha = 0.15f)) { Text("Default", color = BuyBitOrange, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)) }
                                }
                                Text(addr.fullAddress, color = Gray400, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        IconButton(onClick = {}, modifier = Modifier.size(32.dp)) { Icon(Icons.Default.Edit, contentDescription = null, tint = Gray600, modifier = Modifier.size(18.dp)) }
                    }
                }
            }
        }
    }
}

@Composable
fun AddAddressScreen(onBack: () -> Unit, onSaved: () -> Unit) {
    var label by remember { mutableStateOf("Home") }
    var fullAddress by remember { mutableStateOf("") }
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Add Address", onBack = onBack) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Home", "Work", "Other").forEach { l -> FilterChip(selected = label == l, onClick = { label = l }, label = { Text(l) }, colors = FilterChipDefaults.filterChipColors(selectedContainerColor = BuyBitOrange, selectedLabelColor = White)) }
            }
            BuyBitTextField("Full Address", fullAddress, { fullAddress = it }, Icons.Default.LocationOn, singleLine = false, maxLines = 3, minLines = 2)
            Box(modifier = Modifier.fillMaxWidth().height(160.dp).clip(RoundedCornerShape(16.dp)).background(NavyCard).clickable {}, contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Map, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(40.dp))
                    Text("Tap to pin on map", color = BuyBitOrange, style = MaterialTheme.typography.bodySmall)
                }
            }
            Spacer(Modifier.weight(1f))
            GradientButton(text = "Save Address", onClick = onSaved, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Save)
        }
    }
}

// ─── WALLET SCREEN ───────────────────────────────────────────
@Composable
fun WalletScreen(onBack: () -> Unit, onTransactionHistory: () -> Unit) {
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "My Wallet", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Brush.linearGradient(listOf(BuyBitOrange, BuyBitOrangeDark))).padding(28.dp)) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, tint = White.copy(alpha = 0.7f), modifier = Modifier.size(40.dp))
                        Text("Wallet Balance", color = White.copy(alpha = 0.8f))
                        Text("₨ 1,250.00", style = MaterialTheme.typography.displaySmall, color = White, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Add Money" to Icons.Default.Add, "Transfer" to Icons.Default.SwapHoriz, "Pay" to Icons.Default.Payment).forEach { (label, icon) ->
                        Column(
                            modifier = Modifier.weight(1f).clip(RoundedCornerShape(14.dp)).background(NavyCard).clickable {}.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(icon, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(24.dp))
                            Text(label, color = White, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatCard("Total Spent", "₨24,500", Icons.Default.ShoppingBag, ErrorRed, Modifier.weight(1f))
                    StatCard("Total Saved", "₨2,100", Icons.Default.Savings, SuccessGreen, Modifier.weight(1f))
                }
            }
            item {
                SectionHeader(title = "Recent Transactions", actionText = "See All", onAction = onTransactionHistory)
            }
            items(listOf(Triple("Order Payment", -290, "Today"), Triple("Wallet Recharge", 500, "Yesterday"), Triple("Refund", 120, "3 days ago"))) { (label, amt, date) ->
                PremiumCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(if (amt > 0) SuccessGreen.copy(alpha = 0.15f) else ErrorRed.copy(alpha = 0.15f)), contentAlignment = Alignment.Center) {
                                Icon(if (amt > 0) Icons.Default.Add else Icons.Default.Remove, contentDescription = null, tint = if (amt > 0) SuccessGreen else ErrorRed, modifier = Modifier.size(20.dp))
                            }
                            Column { Text(label, color = White, style = MaterialTheme.typography.bodyMedium); Text(date, color = Gray600, style = MaterialTheme.typography.bodySmall) }
                        }
                        Text("${if (amt > 0) "+" else ""}₨${Math.abs(amt)}", color = if (amt > 0) SuccessGreen else ErrorRed, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun TransactionHistoryScreen(onBack: () -> Unit) {
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Transaction History", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(10) { i ->
                PremiumCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column { Text("Transaction #TXN00${i+1}", color = White, fontWeight = FontWeight.SemiBold); Text("${if (i % 2 == 0) "Payment" else "Recharge"} • ${i + 1} days ago", color = Gray400, style = MaterialTheme.typography.bodySmall) }
                        Text("${if (i % 2 == 0) "-" else "+"}₨${(i + 1) * 150}", color = if (i % 2 == 0) ErrorRed else SuccessGreen, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// ─── NOTIFICATIONS ───────────────────────────────────────────
@Composable
fun NotificationsScreen(onBack: () -> Unit) {
    val notifs = listOf(
        Triple(Icons.Default.DeliveryDining, "Your order is on the way!", "Rider Muhammad is 5 mins away"),
        Triple(Icons.Default.CheckCircle, "Order Delivered", "Order #ORD001 delivered successfully"),
        Triple(Icons.Default.Chat, "New Message", "Sara Khan: I'll be there in 10 mins"),
        Triple(Icons.Default.LocalOffer, "New Promotion", "Al-Madina Grocery: 20% off today!"),
        Triple(Icons.Default.Star, "Rate your experience", "How was your last delivery?")
    )
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Notifications", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(notifs) { (icon, title, body) ->
                PremiumCard {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.Top) {
                        Box(modifier = Modifier.size(44.dp).clip(CircleShape).background(BuyBitOrange.copy(alpha = 0.15f)), contentAlignment = Alignment.Center) {
                            Icon(icon, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(22.dp))
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(title, color = White, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyMedium)
                            Text(body, color = Gray400, style = MaterialTheme.typography.bodySmall)
                            Text("Just now", color = Gray600, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
    }
}

// ─── RATE & REVIEW ───────────────────────────────────────────
@Composable
fun RateAndReviewScreen(orderId: String, targetUserId: String, onSubmitted: () -> Unit) {
    var rating by remember { mutableStateOf(0f) }
    var review by remember { mutableStateOf("") }
    Scaffold(containerColor = NavyDeep) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(24.dp)) {
            Spacer(Modifier.height(32.dp))
            Icon(Icons.Default.Star, contentDescription = null, tint = BuyBitAmber, modifier = Modifier.size(80.dp))
            Text("Rate Your Experience", style = MaterialTheme.typography.headlineSmall, color = White, fontWeight = FontWeight.Bold)
            RatingBar(rating = rating, starSize = 40.dp, onRatingChanged = { rating = it })
            BuyBitTextField("Write a review (optional)", review, { review = it }, Icons.Default.Edit, singleLine = false, maxLines = 4, minLines = 3)
            Spacer(Modifier.weight(1f))
            GradientButton(text = "Submit Review", onClick = onSubmitted, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Send)
        }
    }
}

// ─── SETTINGS ────────────────────────────────────────────────
@Composable
fun SettingsScreen(onBack: () -> Unit, onLogout: () -> Unit) {
    var darkMode by remember { mutableStateOf(true) }
    var notifications by remember { mutableStateOf(true) }
    var locationSharing by remember { mutableStateOf(true) }

    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Settings", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item { Text("Preferences", color = Gray400, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(vertical = 8.dp)) }
            item {
                PremiumCard {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        SettingToggle("Dark Mode", Icons.Default.DarkMode, darkMode) { darkMode = it }
                        SettingToggle("Push Notifications", Icons.Default.Notifications, notifications) { notifications = it }
                        SettingToggle("Location Sharing", Icons.Default.LocationOn, locationSharing) { locationSharing = it }
                    }
                }
            }
            item { Text("Account", color = Gray400, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(vertical = 8.dp)) }
            item {
                PremiumCard {
                    Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                        listOf("Change Language" to Icons.Default.Language, "Privacy Policy" to Icons.Default.PrivacyTip, "Terms of Service" to Icons.Default.Article, "About BuyBit" to Icons.Default.Info).forEach { (label, icon) ->
                            Row(modifier = Modifier.fillMaxWidth().clickable {}.padding(vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(icon, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(20.dp))
                                    Text(label, color = White, style = MaterialTheme.typography.bodyMedium)
                                }
                                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Gray600)
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(8.dp)) }
            item {
                BuyBitOutlinedButton(text = "Logout", onClick = onLogout, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Logout)
            }
        }
    }
}

@Composable
private fun SettingToggle(label: String, icon: ImageVector, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(20.dp))
            Text(label, color = White, style = MaterialTheme.typography.bodyMedium)
        }
        Switch(checked = checked, onCheckedChange = onChecked, colors = SwitchDefaults.colors(checkedTrackColor = BuyBitOrange))
    }
}
