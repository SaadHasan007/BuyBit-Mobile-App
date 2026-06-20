package com.buybit.app.ui.screens.buyer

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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.buybit.app.data.models.*
import com.buybit.app.ui.components.*
import com.buybit.app.ui.theme.*

@Composable
fun OrderTrackingScreen(
    orderId: String,
    onBack: () -> Unit,
    onChatWithRider: (String, String) -> Unit,
    onVerifyDelivery: (String) -> Unit,
    onRateRider: (String, String) -> Unit
) {
    val currentStatus = OrderStatus.OUT_FOR_DELIVERY
    val statuses = listOf(
        OrderStatus.PENDING,
        OrderStatus.ACCEPTED,
        OrderStatus.RIDER_PICKED_UP,
        OrderStatus.OUT_FOR_DELIVERY,
        OrderStatus.DELIVERED
    )

    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Track Order #$orderId", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Map
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(NavyCard),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Map, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(48.dp))
                        Text("Live Rider Tracking", color = White, style = MaterialTheme.typography.titleSmall)
                        Text("Estimated arrival: 8 mins", color = BuyBitOrange, style = MaterialTheme.typography.bodySmall)
                    }

                    // Rider pin
                    Box(
                        modifier = Modifier.align(Alignment.Center).offset(x = 30.dp, y = (-20).dp).size(44.dp).clip(CircleShape).background(BuyBitOrange),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.TwoWheeler, contentDescription = null, tint = White, modifier = Modifier.size(22.dp))
                    }
                }
            }

            // Rider Info Card
            item {
                PremiumCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(48.dp).clip(CircleShape).background(RiderColor.copy(alpha = 0.15f)), contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Person, contentDescription = null, tint = RiderColor, modifier = Modifier.size(26.dp))
                            }
                            Column {
                                Text("Muhammad Usman", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.SemiBold)
                                Text("Rider • ⭐ 4.7", color = Gray400, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            IconButton(onClick = { onChatWithRider("chat_rider", "Muhammad Usman") }) {
                                Icon(Icons.Default.Chat, contentDescription = null, tint = InfoBlue)
                            }
                            IconButton(onClick = {}) {
                                Icon(Icons.Default.Call, contentDescription = null, tint = SuccessGreen)
                            }
                        }
                    }
                }
            }

            // Order Status Timeline
            item {
                PremiumCard {
                    Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                        Text("Order Status", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))

                        statuses.forEachIndexed { index, status ->
                            val isDone = statuses.indexOf(currentStatus) >= index
                            val isCurrent = status == currentStatus

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                // Timeline dot & line
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box(
                                        modifier = Modifier
                                            .size(if (isCurrent) 20.dp else 16.dp)
                                            .clip(CircleShape)
                                            .background(if (isDone) BuyBitOrange else NavyLight)
                                            .border(2.dp, if (isDone) BuyBitOrange else NavyLight, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isDone) Icon(Icons.Default.Check, contentDescription = null, tint = White, modifier = Modifier.size(10.dp))
                                    }
                                    if (index < statuses.size - 1) {
                                        Box(modifier = Modifier.width(2.dp).height(32.dp).background(if (isDone) BuyBitOrange else NavyLight))
                                    }
                                }

                                Column(modifier = Modifier.padding(bottom = 16.dp)) {
                                    Text(
                                        status.name.replace("_", " ").lowercase().replaceFirstChar { it.uppercase() },
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (isCurrent) BuyBitOrange else if (isDone) White else Gray600,
                                        fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal
                                    )
                                    if (isCurrent) Text("In progress", color = BuyBitOrange, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }

            // Order Summary
            item {
                PremiumCard {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Order Summary", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)
                        OrderSummaryRow("Milk 1L x2", "₨ 160")
                        OrderSummaryRow("Bread x1", "₨ 80")
                        HorizontalDivider(color = NavyLight)
                        OrderSummaryRow("Delivery Charge", "₨ 50")
                        OrderSummaryRow("Total", "₨ 290", isBold = true)
                    }
                }
            }

            // Action Buttons
            item {
                if (currentStatus == OrderStatus.OUT_FOR_DELIVERY) {
                    GradientButton(
                        text = "Verify Delivery (OTP)",
                        onClick = { onVerifyDelivery(orderId) },
                        modifier = Modifier.fillMaxWidth(),
                        icon = Icons.Default.VerifiedUser
                    )
                }
            }
        }
    }
}

@Composable
private fun OrderSummaryRow(label: String, value: String, isBold: Boolean = false) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = if (isBold) White else Gray400, style = MaterialTheme.typography.bodyMedium, fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal)
        Text(value, color = if (isBold) BuyBitOrange else White, style = MaterialTheme.typography.bodyMedium, fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal)
    }
}

@Composable
fun BuyerOrderHistoryScreen(
    onBack: () -> Unit,
    onOrderDetail: (String) -> Unit
) {
    val orders = listOf(
        Order(orderId = "ORD001", status = OrderStatus.DELIVERED, items = listOf(OrderItem(name = "Grocery Items")), totalAmount = 450.0, deliveryCharge = 60.0),
        Order(orderId = "ORD002", status = OrderStatus.CANCELLED, items = listOf(OrderItem(name = "Medicines")), totalAmount = 350.0, deliveryCharge = 40.0),
        Order(orderId = "ORD003", status = OrderStatus.DELIVERED, items = listOf(OrderItem(name = "Electronics")), totalAmount = 2500.0, deliveryCharge = 100.0),
    )

    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Order History", onBack = onBack) }
    ) { padding ->
        if (orders.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                EmptyStateView(icon = Icons.Default.History, title = "No Orders Yet", subtitle = "Your order history will appear here")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(orders) { order ->
                    PremiumCard(onClick = { onOrderDetail(order.orderId) }) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("#${order.orderId}", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)
                                Text(order.items.firstOrNull()?.name ?: "", color = Gray400, style = MaterialTheme.typography.bodySmall)
                                Text("₨${(order.totalAmount + order.deliveryCharge).toInt()}", color = BuyBitOrange, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            }
                            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                OrderStatusChip(order.status.name)
                                if (order.status == OrderStatus.DELIVERED) {
                                    TextButton(onClick = {}, contentPadding = PaddingValues(0.dp)) {
                                        Text("Reorder", color = BuyBitOrange, style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BuyerOrderDetailScreen(orderId: String, onBack: () -> Unit, onReorder: () -> Unit) {
    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Order #$orderId", onBack = onBack) }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { PremiumCard { Text("Order details for #$orderId", color = White) } }
            item { GradientButton(text = "Reorder", onClick = onReorder, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Refresh) }
        }
    }
}

@Composable
fun FavoriteRidersScreen(onBack: () -> Unit) {
    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Favorite Riders", onBack = onBack) }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            EmptyStateView(
                icon = Icons.Default.FavoriteBorder,
                title = "No Favorites Yet",
                subtitle = "Add riders to your favorites after a delivery",
                actionText = "Find Riders",
                onAction = {}
            )
        }
    }
}

@Composable
fun OtpDeliveryVerificationScreen(orderId: String, onVerified: (String) -> Unit) {
    var otp by remember { mutableStateOf("") }
    Box(modifier = Modifier.fillMaxSize().background(NavyDeep), contentAlignment = Alignment.Center) {
        Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.VerifiedUser, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(80.dp))
            Text("Delivery Verification", style = MaterialTheme.typography.headlineSmall, color = White, fontWeight = FontWeight.Bold)
            Text("Share this OTP with the rider to confirm delivery", color = Gray400, textAlign = androidx.compose.ui.text.style.TextAlign.Center)

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(BuyBitOrange.copy(alpha = 0.15f))
                    .padding(24.dp)
            ) {
                Text("4 8 3 7", style = MaterialTheme.typography.displayMedium, color = BuyBitOrange, fontWeight = FontWeight.ExtraBold)
            }

            GradientButton(text = "Delivery Confirmed", onClick = { onVerified(orderId) }, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.CheckCircle)
        }
    }
}

@Composable
fun NearbyShopsScreen(onBack: () -> Unit, onShopDetail: (String) -> Unit) {
    val shops = listOf(
        Shop(shopId = "s1", name = "Al-Madina Grocery", category = ShopCategory.GROCERY, rating = 4.5, totalRatings = 120, isOpen = true),
        Shop(shopId = "s2", name = "City Pharmacy", category = ShopCategory.PHARMACY, rating = 4.8, totalRatings = 89, isOpen = true),
        Shop(shopId = "s3", name = "Fresh Vegetables", category = ShopCategory.VEGETABLES, rating = 4.2, totalRatings = 64, isOpen = false),
        Shop(shopId = "s4", name = "Metro Electronics", category = ShopCategory.ELECTRONICS, rating = 4.6, totalRatings = 203, isOpen = true),
        Shop(shopId = "s5", name = "Bakers Inn", category = ShopCategory.BAKERY, rating = 4.4, totalRatings = 77, isOpen = true)
    )

    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Nearby Shops", onBack = onBack) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Map view
            Box(
                modifier = Modifier.fillMaxWidth().height(200.dp).background(NavyCard),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Map, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(40.dp))
                    Text("Shops Map View", color = Gray400)
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(shops) { shop ->
                    NearbyShopCard(shop = shop, onClick = { onShopDetail(shop.shopId) }, modifier = Modifier)
                }
            }
        }
    }
}

@Composable
fun ShopDetailScreen(shopId: String, onBack: () -> Unit, onProductDetail: (String) -> Unit, onCart: () -> Unit) {
    val products = listOf(
        Product(productId = "p1", name = "Basmati Rice 5kg", price = 850.0, discountedPrice = 780.0, unit = "5kg bag", stock = 50, isAvailable = true),
        Product(productId = "p2", name = "Cooking Oil 1L", price = 320.0, unit = "1 Litre", stock = 30, isAvailable = true),
        Product(productId = "p3", name = "Sugar 1kg", price = 120.0, unit = "1kg", stock = 100, isAvailable = true),
        Product(productId = "p4", name = "Flour 10kg", price = 650.0, unit = "10kg bag", stock = 20, isAvailable = false)
    )

    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Shop Details", onBack = onBack, actions = {
            IconButton(onClick = onCart) { BadgedBox(badge = { Badge { Text("2") } }) { Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = White) } }
        }) }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(bottom = 16.dp)) {
            // Shop Header
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .background(Brush.linearGradient(listOf(BuyBitOrange, BuyBitOrangeDark))),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Al-Madina Grocery", style = MaterialTheme.typography.headlineSmall, color = White, fontWeight = FontWeight.ExtraBold)
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = BuyBitAmber, modifier = Modifier.size(16.dp))
                            Text("4.5 (120 reviews)", color = White.copy(alpha = 0.8f), style = MaterialTheme.typography.bodySmall)
                            Text("•", color = White.copy(alpha = 0.5f))
                            Text("Open Now", color = SuccessGreen, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            // Products
            item { SectionHeader(title = "Products", modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) }

            items(products) { product ->
                ProductCard(product = product, onClick = { onProductDetail(product.productId) }, modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp))
            }
        }
    }
}

@Composable
private fun ProductCard(product: Product, onClick: () -> Unit, modifier: Modifier = Modifier) {
    PremiumCard(modifier = modifier, onClick = onClick) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(60.dp).clip(RoundedCornerShape(12.dp)).background(BuyBitOrange.copy(alpha = 0.1f)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.ShoppingBasket, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(30.dp))
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(product.name, style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.SemiBold)
                Text(product.unit, color = Gray400, style = MaterialTheme.typography.bodySmall)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("₨${product.discountedPrice.takeIf { it > 0 } ?: product.price}", color = BuyBitOrange, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                    if (product.discountedPrice > 0) Text("₨${product.price}", color = Gray600, style = MaterialTheme.typography.bodySmall)
                }
            }
            if (!product.isAvailable) {
                Surface(shape = RoundedCornerShape(8.dp), color = ErrorRed.copy(alpha = 0.15f)) {
                    Text("Out of Stock", color = ErrorRed, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(6.dp))
                }
            } else {
                IconButton(onClick = onClick) {
                    Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(BuyBitOrange), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun CartScreen(onBack: () -> Unit, onCheckout: () -> Unit) {
    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "My Cart", onBack = onBack) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            PremiumCard { Text("Basmati Rice 5kg - ₨780", color = White) }
            PremiumCard { Text("Cooking Oil 1L - ₨320", color = White) }
            Spacer(Modifier.weight(1f))
            GradientButton(text = "Checkout — ₨1,100", onClick = onCheckout, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.ShoppingCartCheckout)
        }
    }
}

@Composable
fun CheckoutScreen(onBack: () -> Unit, onOrderPlaced: (String) -> Unit) {
    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Checkout", onBack = onBack) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            PremiumCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Delivery Address", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)
                    Text("Model Town, Lahore, Punjab", color = Gray400, style = MaterialTheme.typography.bodyMedium)
                }
            }
            PremiumCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Payment Method", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)
                    Text("Cash on Delivery", color = Gray400, style = MaterialTheme.typography.bodyMedium)
                }
            }
            Spacer(Modifier.weight(1f))
            GradientButton(text = "Place Order", onClick = { onOrderPlaced("ORD_NEW") }, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.CheckCircle)
        }
    }
}

@Composable
fun PaymentScreen(orderId: String, onBack: () -> Unit, onPaymentSuccess: () -> Unit) {
    var selectedMethod by remember { mutableStateOf("CASH") }

    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Payment", onBack = onBack) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Select Payment Method", style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)

            listOf(
                Triple("CASH", "Cash on Delivery", Icons.Default.Money),
                Triple("WALLET", "BuyBit Wallet (₨1,250)", Icons.Default.AccountBalanceWallet),
                Triple("JAZZCASH", "JazzCash", Icons.Default.PhoneAndroid),
                Triple("EASYPAISA", "Easypaisa", Icons.Default.PhoneIphone)
            ).forEach { (method, label, icon) ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { selectedMethod = method }.border(
                        width = if (selectedMethod == method) 2.dp else 1.dp,
                        color = if (selectedMethod == method) BuyBitOrange else NavyCard,
                        shape = RoundedCornerShape(16.dp)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = if (selectedMethod == method) BuyBitOrange.copy(alpha = 0.1f) else NavyCard)
                ) {
                    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(icon, contentDescription = null, tint = if (selectedMethod == method) BuyBitOrange else Gray400, modifier = Modifier.size(24.dp))
                        Text(label, color = if (selectedMethod == method) White else Gray400, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.weight(1f))
                        RadioButton(selected = selectedMethod == method, onClick = { selectedMethod = method }, colors = RadioButtonDefaults.colors(selectedColor = BuyBitOrange))
                    }
                }
            }

            Spacer(Modifier.weight(1f))
            GradientButton(text = "Pay ₨290", onClick = onPaymentSuccess, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Payment)
        }
    }
}
