package com.buybit.app.ui.screens.buyer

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
import com.buybit.app.data.models.*
import com.buybit.app.ui.components.*
import com.buybit.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuyerHomeScreen(
    onNavigateToBroadcast: () -> Unit,
    onNavigateToNearbyRiders: () -> Unit,
    onNavigateToNearbyShops: () -> Unit,
    onNavigateToOrderHistory: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToWallet: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToOrderTracking: (String) -> Unit,
    onNavigateToShopDetail: (String) -> Unit,
    onNavigateToCart: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }

    // Sample data
    val activeOrders = listOf(
        Order(orderId = "1", status = OrderStatus.OUT_FOR_DELIVERY, buyerName = "Ali Hassan",
            items = listOf(OrderItem(name = "Milk 1L", quantity = "2")), totalAmount = 280.0, deliveryCharge = 50.0),
        Order(orderId = "2", status = OrderStatus.ACCEPTED, buyerName = "Ali Hassan",
            items = listOf(OrderItem(name = "Bread", quantity = "1")), totalAmount = 120.0, deliveryCharge = 30.0)
    )

    val nearbyShops = listOf(
        Shop(shopId = "s1", name = "Al-Madina Grocery", category = ShopCategory.GROCERY, rating = 4.5, totalRatings = 120, isOpen = true),
        Shop(shopId = "s2", name = "City Pharmacy", category = ShopCategory.PHARMACY, rating = 4.8, totalRatings = 89, isOpen = true),
        Shop(shopId = "s3", name = "Fresh Vegetables", category = ShopCategory.VEGETABLES, rating = 4.2, totalRatings = 64, isOpen = false),
        Shop(shopId = "s4", name = "Metro Electronics", category = ShopCategory.ELECTRONICS, rating = 4.6, totalRatings = 203, isOpen = true)
    )

    Scaffold(
        containerColor = NavyDeep,
        bottomBar = {
            BuyerBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                onNavigateToOrderHistory = onNavigateToOrderHistory,
                onNavigateToNearbyShops = onNavigateToNearbyShops,
                onNavigateToProfile = onNavigateToProfile,
                onNavigateToWallet = onNavigateToWallet
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // Header
            item {
                BuyerHeader(
                    onNotifications = onNavigateToNotifications,
                    onCart = onNavigateToCart,
                    walletBalance = 1250.0
                )
            }

            // Broadcast Action Card (Hero)
            item {
                BroadcastHeroCard(
                    onBroadcast = onNavigateToBroadcast,
                    onFindRiders = onNavigateToNearbyRiders
                )
            }

            // Active Orders
            if (activeOrders.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = "Active Orders",
                        actionText = "See All",
                        onAction = onNavigateToOrderHistory,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
                items(activeOrders) { order ->
                    ActiveOrderCard(
                        order = order,
                        onTrack = { onNavigateToOrderTracking(order.orderId) },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                }
            }

            // Quick Actions
            item {
                QuickActionsRow(
                    onBroadcast = onNavigateToBroadcast,
                    onNearbyRiders = onNavigateToNearbyRiders,
                    onNearbyShops = onNavigateToNearbyShops,
                    onOrderHistory = onNavigateToOrderHistory
                )
            }

            // Nearby Shops
            item {
                SectionHeader(
                    title = "Nearby Shops",
                    actionText = "See All",
                    onAction = onNavigateToNearbyShops,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            items(nearbyShops) { shop ->
                NearbyShopCard(
                    shop = shop,
                    onClick = { onNavigateToShopDetail(shop.shopId) },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun BuyerHeader(
    onNotifications: () -> Unit,
    onCart: () -> Unit,
    walletBalance: Double
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(NavyMedium, NavyDeep)
                )
            )
            .padding(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Top Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Good Morning! 👋", style = MaterialTheme.typography.bodySmall, color = Gray400)
                    Text("Ali Hassan", style = MaterialTheme.typography.titleLarge, color = White, fontWeight = FontWeight.Bold)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Wallet
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = BuyBitOrange.copy(alpha = 0.15f),
                        onClick = {}
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(16.dp))
                            Text("₨${walletBalance.toInt()}", color = BuyBitOrange, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        }
                    }

                    IconButton(onClick = onNotifications) {
                        BadgedBox(badge = { Badge { Text("3") } }) {
                            Icon(Icons.Default.Notifications, contentDescription = null, tint = White)
                        }
                    }

                    IconButton(onClick = onCart) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = White)
                    }
                }
            }

            // Location Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(16.dp))
                Text("Model Town, Lahore", color = Gray400, style = MaterialTheme.typography.bodySmall)
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(16.dp))
            }

            // Search Bar
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = NavyCard,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Search, contentDescription = null, tint = Gray600, modifier = Modifier.size(20.dp))
                    Text("Search items, shops, riders...", color = Gray600, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
private fun BroadcastHeroCard(
    onBroadcast: () -> Unit,
    onFindRiders: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(BuyBitOrange, BuyBitOrangeDark)
                )
            )
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Need something\ndelivered? 📦", style = MaterialTheme.typography.titleLarge, color = White, fontWeight = FontWeight.ExtraBold)
                Text("Broadcast your request to nearby riders", style = MaterialTheme.typography.bodySmall, color = White.copy(alpha = 0.8f))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = White,
                        onClick = onBroadcast
                    ) {
                        Text("Broadcast Now", color = BuyBitOrange, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp))
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = White.copy(alpha = 0.2f),
                        onClick = onFindRiders
                    ) {
                        Text("Find Riders", color = White, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp))
                    }
                }
            }
            Icon(Icons.Default.DeliveryDining, contentDescription = null, tint = White.copy(alpha = 0.3f), modifier = Modifier.size(80.dp))
        }
    }
}

@Composable
private fun ActiveOrderCard(
    order: Order,
    onTrack: () -> Unit,
    modifier: Modifier = Modifier
) {
    PremiumCard(modifier = modifier, onClick = onTrack) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    order.items.firstOrNull()?.name ?: "Order",
                    style = MaterialTheme.typography.titleSmall,
                    color = White,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "₨${(order.totalAmount + order.deliveryCharge).toInt()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = BuyBitOrange,
                    fontWeight = FontWeight.Bold
                )
            }
            OrderStatusChip(order.status.name)
        }
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(14.dp))
                Text("Tracking available", color = Gray400, style = MaterialTheme.typography.bodySmall)
            }
            TextButton(onClick = onTrack, contentPadding = PaddingValues(0.dp)) {
                Text("Track Order →", color = BuyBitOrange, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun QuickActionsRow(
    onBroadcast: () -> Unit,
    onNearbyRiders: () -> Unit,
    onNearbyShops: () -> Unit,
    onOrderHistory: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Buyer Features", style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            QuickActionButton("Voice Request", Icons.Default.Mic, BuyBitOrange, onBroadcast, Modifier.weight(1f))
            QuickActionButton("Upload List", Icons.Default.ReceiptLong, BuyerColor, {}, Modifier.weight(1f))
            QuickActionButton("Find Riders", Icons.Default.DeliveryDining, RiderColor, onNearbyRiders, Modifier.weight(1f))
            QuickActionButton("Live Chat", Icons.Default.Chat, InfoBlue, {}, Modifier.weight(1f))
        }
    }
}

@Composable
private fun QuickActionButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(NavyCard)
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(22.dp))
        }
        Text(label, style = MaterialTheme.typography.labelSmall, color = Gray400)
    }
}

@Composable
fun NearbyShopCard(
    shop: Shop,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    PremiumCard(modifier = modifier, onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Shop icon
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        when (shop.category) {
                            ShopCategory.GROCERY -> SuccessGreen.copy(alpha = 0.15f)
                            ShopCategory.PHARMACY -> InfoBlue.copy(alpha = 0.15f)
                            ShopCategory.ELECTRONICS -> BuyBitOrange.copy(alpha = 0.15f)
                            else -> BuyBitOrange.copy(alpha = 0.15f)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    when (shop.category) {
                        ShopCategory.GROCERY -> Icons.Default.ShoppingBasket
                        ShopCategory.PHARMACY -> Icons.Default.LocalPharmacy
                        ShopCategory.ELECTRONICS -> Icons.Default.Devices
                        ShopCategory.FOOD -> Icons.Default.Fastfood
                        else -> Icons.Default.Store
                    },
                    contentDescription = null,
                    tint = when (shop.category) {
                        ShopCategory.GROCERY -> SuccessGreen
                        ShopCategory.PHARMACY -> InfoBlue
                        else -> BuyBitOrange
                    },
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(shop.name, style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.SemiBold)
                    if (shop.isTrustedBadge) TrustedBadge()
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = BuyBitAmber, modifier = Modifier.size(14.dp))
                    Text("${shop.rating}", color = Gray400, style = MaterialTheme.typography.bodySmall)
                    Text("(${shop.totalRatings})", color = Gray600, style = MaterialTheme.typography.bodySmall)
                    Text("•", color = Gray600)
                    Text(shop.category.name.lowercase().replaceFirstChar { it.uppercase() }, color = Gray600, style = MaterialTheme.typography.bodySmall)
                }
            }

            // Open/Closed badge
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (shop.isOpen) SuccessGreen.copy(alpha = 0.15f) else ErrorRed.copy(alpha = 0.15f)
            ) {
                Text(
                    if (shop.isOpen) "Open" else "Closed",
                    color = if (shop.isOpen) SuccessGreen else ErrorRed,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun BuyerBottomBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    onNavigateToOrderHistory: () -> Unit,
    onNavigateToNearbyShops: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToWallet: () -> Unit
) {
    NavigationBar(
        containerColor = NavyMedium,
        tonalElevation = 0.dp
    ) {
        listOf(
            Triple(0, Icons.Default.Home, "Home"),
            Triple(1, Icons.Default.Store, "Shops"),
            Triple(2, Icons.Default.History, "Orders"),
            Triple(3, Icons.Default.AccountBalanceWallet, "Wallet"),
            Triple(4, Icons.Default.Person, "Profile")
        ).forEach { (index, icon, label) ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = {
                    onTabSelected(index)
                    when (index) {
                        1 -> onNavigateToNearbyShops()
                        2 -> onNavigateToOrderHistory()
                        3 -> onNavigateToWallet()
                        4 -> onNavigateToProfile()
                    }
                },
                icon = {
                    Icon(icon, contentDescription = label,
                        modifier = if (selectedTab == index) Modifier.size(26.dp) else Modifier.size(22.dp))
                },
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
