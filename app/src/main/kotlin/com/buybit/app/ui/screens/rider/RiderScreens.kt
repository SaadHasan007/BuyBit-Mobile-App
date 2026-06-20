package com.buybit.app.ui.screens.rider

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.buybit.app.data.models.*
import com.buybit.app.ui.components.*
import com.buybit.app.ui.screens.auth.BuyBitTextField
import com.buybit.app.ui.theme.*

@Composable
fun RiderHomeScreen(
    onNavigateToRequests: () -> Unit,
    onNavigateToEarnings: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToNavigation: (String) -> Unit,
    onNavigateToChat: (String, String) -> Unit,
    onNavigateToNotifications: () -> Unit
) {
    var isOnline by remember { mutableStateOf(true) }
    var selectedTab by remember { mutableStateOf(0) }

    val pendingRequests = listOf(
        BroadcastRequest(requestId = "req1", buyerName = "Sara Khan", items = listOf(OrderItem(name = "Grocery Items", quantity = "5")), offeredDeliveryCharge = 80.0, buyerLatitude = 31.5204, buyerLongitude = 74.3587),
        BroadcastRequest(requestId = "req2", buyerName = "Ahmed Raza", items = listOf(OrderItem(name = "Medicines"), OrderItem(name = "Baby food")), offeredDeliveryCharge = 50.0, buyerLatitude = 31.5100, buyerLongitude = 74.3400),
        BroadcastRequest(requestId = "req3", buyerName = "Fatima Ali", items = listOf(OrderItem(name = "Pizza x2")), offeredDeliveryCharge = 60.0, buyerLatitude = 31.5300, buyerLongitude = 74.3600)
    )

    Scaffold(
        containerColor = NavyDeep,
        bottomBar = {
            RiderBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                onRequests = onNavigateToRequests,
                onEarnings = onNavigateToEarnings,
                onHistory = onNavigateToHistory,
                onProfile = onNavigateToProfile
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // Rider Header
            item { RiderHeader(isOnline = isOnline, onOnlineToggle = { isOnline = it }, onNotifications = onNavigateToNotifications) }

            // Earnings Summary
            item { RiderEarningsSummary(todayEarnings = 1850.0, totalDeliveries = 7, rating = 4.7f) }

            // Online/Offline Banner
            item {
                if (!isOnline) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(ErrorRed.copy(alpha = 0.15f))
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.OfflineBolt, contentDescription = null, tint = ErrorRed)
                            Text("You are Offline. Go online to receive requests.", color = ErrorRed, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            // Active Order (if any)
            if (isOnline) {
                item {
                    ActiveDeliveryCard(
                        onNavigate = { onNavigateToNavigation("active_order") },
                        onChat = { onNavigateToChat("chat_buyer", "Sara Khan") }
                    )
                }

                // Rider Quick Actions
                item {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Rider Features", style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = RiderColor.copy(alpha = 0.15f),
                                modifier = Modifier.weight(1f).aspectRatio(1.5f),
                                onClick = {}
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                    Icon(Icons.Default.LocalOffer, contentDescription = null, tint = RiderColor, modifier = Modifier.size(24.dp))
                                    Spacer(Modifier.height(4.dp))
                                    Text("Offers", style = MaterialTheme.typography.labelSmall, color = Gray400)
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = SuccessGreen.copy(alpha = 0.15f),
                                modifier = Modifier.weight(1f).aspectRatio(1.5f),
                                onClick = {}
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                    Icon(Icons.Default.Receipt, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(24.dp))
                                    Spacer(Modifier.height(4.dp))
                                    Text("Receipts", style = MaterialTheme.typography.labelSmall, color = Gray400)
                                }
                            }
                        }
                    }
                }

                // Pending Requests
                item {
                    SectionHeader(
                        title = "Nearby Requests (${pendingRequests.size})",
                        actionText = "See All",
                        onAction = onNavigateToRequests,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }

                items(pendingRequests) { request ->
                    BroadcastRequestCard(
                        request = request,
                        onAccept = { onNavigateToNavigation("order_${request.requestId}") },
                        onReject = {},
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun RiderHeader(isOnline: Boolean, onOnlineToggle: (Boolean) -> Unit, onNotifications: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.verticalGradient(listOf(NavyMedium, NavyDeep)))
            .padding(16.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("Welcome back! 🏍️", style = MaterialTheme.typography.bodySmall, color = Gray400)
                Text("Muhammad Usman", style = MaterialTheme.typography.titleLarge, color = White, fontWeight = FontWeight.Bold)
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(if (isOnline) "ONLINE" else "OFFLINE", color = if (isOnline) SuccessGreen else ErrorRed, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }
                Switch(
                    checked = isOnline,
                    onCheckedChange = onOnlineToggle,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = White,
                        checkedTrackColor = SuccessGreen,
                        uncheckedThumbColor = White,
                        uncheckedTrackColor = ErrorRed
                    )
                )
                IconButton(onClick = onNotifications) {
                    BadgedBox(badge = { Badge { Text("2") } }) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = White)
                    }
                }
            }
        }
    }
}

@Composable
private fun RiderEarningsSummary(todayEarnings: Double, totalDeliveries: Int, rating: Float) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StatCard(title = "Today's Earnings", value = "₨${todayEarnings.toInt()}", icon = Icons.Default.AccountBalanceWallet, iconTint = BuyBitOrange, modifier = Modifier.weight(1f))
        StatCard(title = "Deliveries", value = "$totalDeliveries", icon = Icons.Default.DeliveryDining, iconTint = SuccessGreen, modifier = Modifier.weight(1f))
        StatCard(title = "My Rating", value = "$rating ⭐", icon = Icons.Default.Star, iconTint = BuyBitAmber, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ActiveDeliveryCard(onNavigate: () -> Unit, onChat: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Brush.linearGradient(listOf(SuccessGreen, Color(0xFF2E7D32))))
            .clickable(onClick = onNavigate)
            .padding(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Active Delivery 🚀", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)
                    Text("Sara Khan • 0.8 km away", color = White.copy(alpha = 0.8f), style = MaterialTheme.typography.bodySmall)
                }
                OrderStatusChip("OUT_FOR_DELIVERY")
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(shape = RoundedCornerShape(10.dp), color = White, onClick = onNavigate) {
                    Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Default.Navigation, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
                        Text("Navigate", color = SuccessGreen, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    }
                }
                Surface(shape = RoundedCornerShape(10.dp), color = White.copy(alpha = 0.2f), onClick = onChat) {
                    Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Default.Chat, contentDescription = null, tint = White, modifier = Modifier.size(16.dp))
                        Text("Chat", color = White, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun BroadcastRequestCard(
    request: BroadcastRequest,
    onAccept: () -> Unit,
    onReject: () -> Unit,
    modifier: Modifier = Modifier
) {
    PremiumCard(modifier = modifier) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(request.buyerName, style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.SemiBold)
                    Text("${request.items.size} item(s)", color = Gray400, style = MaterialTheme.typography.bodySmall)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Delivery Offer", color = Gray600, style = MaterialTheme.typography.labelSmall)
                    Text("₨${request.offeredDeliveryCharge.toInt()}", color = BuyBitOrange, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                }
            }

            // Items
            request.items.take(3).forEach { item ->
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(BuyBitOrange))
                    Text(item.name, color = Gray400, style = MaterialTheme.typography.bodySmall)
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BuyBitOutlinedButton(text = "Counter", onClick = onReject, modifier = Modifier.weight(1f), icon = Icons.Default.Handshake)
                GradientButton(text = "Accept", onClick = onAccept, modifier = Modifier.weight(1f), icon = Icons.Default.CheckCircle)
            }
        }
    }
}

@Composable
private fun RiderBottomBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    onRequests: () -> Unit,
    onEarnings: () -> Unit,
    onHistory: () -> Unit,
    onProfile: () -> Unit
) {
    NavigationBar(containerColor = NavyMedium, tonalElevation = 0.dp) {
        listOf(
            Triple(0, Icons.Default.Home, "Home"),
            Triple(1, Icons.Default.Campaign, "Requests"),
            Triple(2, Icons.Default.AccountBalanceWallet, "Earnings"),
            Triple(3, Icons.Default.History, "History"),
            Triple(4, Icons.Default.Person, "Profile")
        ).forEach { (index, icon, label) ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = {
                    onTabSelected(index)
                    when (index) {
                        1 -> onRequests()
                        2 -> onEarnings()
                        3 -> onHistory()
                        4 -> onProfile()
                    }
                },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = BuyBitOrange,
                    selectedTextColor = BuyBitOrange,
                    indicatorColor = BuyBitOrange.copy(alpha = 0.15f),
                    unselectedIconColor = Gray600,
                    unselectedTextColor = Gray600
                )
            )
        }
    }
}

@Composable
fun RiderRequestsScreen(onBack: () -> Unit, onRequestDetail: (String) -> Unit) {
    val requests = listOf(
        BroadcastRequest(requestId = "r1", buyerName = "Sara Khan", items = listOf(OrderItem("Grocery"), OrderItem("Milk")), offeredDeliveryCharge = 80.0),
        BroadcastRequest(requestId = "r2", buyerName = "Ahmed Raza", items = listOf(OrderItem("Medicines")), offeredDeliveryCharge = 50.0),
        BroadcastRequest(requestId = "r3", buyerName = "Fatima Ali", items = listOf(OrderItem("Pizza x2")), offeredDeliveryCharge = 60.0)
    )

    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Nearby Requests", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(requests) { request ->
                BroadcastRequestCard(request = request, onAccept = { onRequestDetail(request.requestId) }, onReject = {}, modifier = Modifier)
            }
        }
    }
}

@Composable
fun RequestDetailScreen(requestId: String, onBack: () -> Unit, onAccepted: (String) -> Unit, onChat: (String, String) -> Unit) {
    var counterOffer by remember { mutableStateOf("") }
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Request Details", onBack = onBack) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            PremiumCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Sara Khan", style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)
                    Text("Items: Milk 1L, Bread, Sugar 1kg", color = Gray400)
                    Text("Budget: ₨500", color = White)
                    Text("Delivery Offer: ₨80", color = BuyBitOrange, fontWeight = FontWeight.Bold)
                    Text("Distance: 1.2 km from you", color = SuccessGreen, style = MaterialTheme.typography.bodySmall)
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BuyBitTextField(label = "Counter Offer (₨)", value = counterOffer, onValueChange = { counterOffer = it }, icon = Icons.Default.AttachMoney, modifier = Modifier.weight(1f))
                GradientButton(text = "Counter", onClick = {}, modifier = Modifier.weight(1f).height(56.dp), icon = Icons.Default.Handshake)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BuyBitOutlinedButton(text = "Chat with Buyer", onClick = { onChat("chat_buyer", "Sara Khan") }, modifier = Modifier.weight(1f), icon = Icons.Default.Chat)
                GradientButton(text = "Accept Request", onClick = { onAccepted("order_$requestId") }, modifier = Modifier.weight(1f), icon = Icons.Default.CheckCircle)
            }
        }
    }
}

@Composable
fun RiderNavigationScreen(orderId: String, onBack: () -> Unit, onUploadReceipt: (String) -> Unit, onDelivered: (String, String) -> Unit) {
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Navigation", onBack = onBack) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Map
            Box(modifier = Modifier.weight(1f).fillMaxWidth().background(NavyCard), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Navigation, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(64.dp))
                    Text("Turn-by-Turn Navigation", color = White, style = MaterialTheme.typography.titleMedium)
                    Text("Head north on Main Boulevard", color = Gray400)
                    Text("ETA: 8 minutes • 1.2 km", color = BuyBitOrange, style = MaterialTheme.typography.bodyMedium)
                }
            }

            // Action buttons
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    BuyBitOutlinedButton(text = "Upload Receipt", onClick = { onUploadReceipt(orderId) }, modifier = Modifier.weight(1f), icon = Icons.Default.Receipt)
                    GradientButton(text = "Delivered ✓", onClick = { onDelivered(orderId, "buyer123") }, modifier = Modifier.weight(1f), icon = Icons.Default.CheckCircle)
                }
            }
        }
    }
}

@Composable
fun ReceiptUploadScreen(orderId: String, onBack: () -> Unit, onUploaded: () -> Unit) {
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Upload Receipt", onBack = onBack) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier.fillMaxWidth().height(200.dp).clip(RoundedCornerShape(20.dp)).background(NavyCard).border(2.dp, NavyLight, RoundedCornerShape(20.dp)).clickable {},
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.CameraAlt, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(48.dp))
                    Text("Take Photo of Receipt", color = Gray400)
                    Text("or tap to upload from gallery", color = BuyBitOrange, style = MaterialTheme.typography.bodySmall)
                }
            }
            GradientButton(text = "Upload Receipt", onClick = onUploaded, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Upload)
        }
    }
}

@Composable
fun EarningsDashboardScreen(onBack: () -> Unit, onWithdraw: () -> Unit) {
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Earnings Dashboard", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
                        .background(Brush.linearGradient(listOf(BuyBitOrange, BuyBitOrangeDark))).padding(24.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Available Balance", color = White.copy(alpha = 0.8f), style = MaterialTheme.typography.bodyMedium)
                        Text("₨ 12,450", style = MaterialTheme.typography.displaySmall, color = White, fontWeight = FontWeight.ExtraBold)
                        GradientButton(text = "Withdraw Funds", onClick = onWithdraw, modifier = Modifier.fillMaxWidth(), gradientColors = listOf(White.copy(alpha = 0.3f), White.copy(alpha = 0.1f)))
                    }
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatCard("Daily", "₨1,850", Icons.Default.TrendingUp, BuyBitOrange, Modifier.weight(1f))
                    StatCard("Weekly", "₨9,200", Icons.Default.Timeline, InfoBlue, Modifier.weight(1f))
                    StatCard("Monthly", "₨38,500", Icons.Default.BarChart, SuccessGreen, Modifier.weight(1f))
                }
            }

            item { SectionHeader(title = "Recent Transactions") }

            items(listOf("Delivery #D001" to 150, "Delivery #D002" to 80, "Delivery #D003" to 200, "Withdrawal" to -5000)) { (label, amount) ->
                PremiumCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(label, color = White, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            "${if (amount > 0) "+" else ""}₨${Math.abs(amount)}",
                            color = if (amount > 0) SuccessGreen else ErrorRed,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WithdrawalRequestScreen(onBack: () -> Unit) {
    var amount by remember { mutableStateOf("") }
    var method by remember { mutableStateOf("JAZZCASH") }
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Withdraw Funds", onBack = onBack) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Available Balance: ₨12,450", style = MaterialTheme.typography.titleMedium, color = BuyBitOrange, fontWeight = FontWeight.Bold)
            BuyBitTextField(label = "Withdrawal Amount (₨)", value = amount, onValueChange = { amount = it }, icon = Icons.Default.AttachMoney)
            listOf("JAZZCASH" to "JazzCash", "EASYPAISA" to "Easypaisa").forEach { (m, label) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = method == m, onClick = { method = m }, colors = RadioButtonDefaults.colors(selectedColor = BuyBitOrange))
                    Text(label, color = White, style = MaterialTheme.typography.bodyMedium)
                }
            }
            Spacer(Modifier.weight(1f))
            GradientButton(text = "Request Withdrawal", onClick = {}, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.AccountBalance)
        }
    }
}

@Composable
fun RiderOrderHistoryScreen(onBack: () -> Unit) {
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Delivery History", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(listOf("Grocery Delivery" to 150, "Medicine Run" to 80, "Food Delivery" to 60, "Electronics" to 200)) { (label, earning) ->
                PremiumCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(label, color = White, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            OrderStatusChip("DELIVERED")
                        }
                        Text("+₨$earning", color = SuccessGreen, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
