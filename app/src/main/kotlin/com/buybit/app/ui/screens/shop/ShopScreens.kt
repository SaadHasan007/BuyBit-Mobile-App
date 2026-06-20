package com.buybit.app.ui.screens.shop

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
fun ShopOwnerHomeScreen(
    onNavigateToShopRegistration: () -> Unit,
    onNavigateToProducts: () -> Unit,
    onNavigateToOrders: () -> Unit,
    onNavigateToSales: () -> Unit,
    onNavigateToPromotions: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToInventory: () -> Unit,
    onNavigateToNotifications: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val hasShop = true // In real impl: check from Firestore

    Scaffold(
        containerColor = NavyDeep,
        bottomBar = {
            ShopBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                onOrders = onNavigateToOrders,
                onProducts = onNavigateToProducts,
                onSales = onNavigateToSales,
                onProfile = onNavigateToProfile
            )
        }
    ) { padding ->
        if (!hasShop) {
            // Show register shop prompt
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.padding(24.dp)) {
                    Icon(Icons.Default.Store, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(80.dp))
                    Text("Register Your Shop", style = MaterialTheme.typography.headlineSmall, color = White, fontWeight = FontWeight.Bold)
                    Text("Start selling to local customers by registering your shop", color = Gray400, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                    GradientButton(text = "Register Shop", onClick = onNavigateToShopRegistration, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.AddBusiness)
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                item { ShopOwnerHeader(onNotifications = onNavigateToNotifications) }
                item { ShopDashboardStats() }
                item { ShopQuickActions(onNavigateToOrders, onNavigateToProducts, onNavigateToInventory, onNavigateToPromotions, onNavigateToSales) }
                item {
                    SectionHeader(
                        title = "Recent Orders",
                        actionText = "View All",
                        onAction = onNavigateToOrders,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
                items(listOf("Grocery Order" to OrderStatus.PENDING, "Medicine Pack" to OrderStatus.ACCEPTED, "Snacks Bundle" to OrderStatus.DELIVERED)) { (label, status) ->
                    PremiumCard(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column {
                                Text(label, color = White, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                Text("2 items • ₨450", color = Gray400, style = MaterialTheme.typography.bodySmall)
                            }
                            OrderStatusChip(status.name)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ShopOwnerHeader(onNotifications: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxWidth()
            .background(Brush.verticalGradient(listOf(NavyMedium, NavyDeep)))
            .padding(16.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("Good Morning! 🏪", color = Gray400, style = MaterialTheme.typography.bodySmall)
                Text("Al-Madina Grocery", color = White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(SuccessGreen))
                    Text("Shop is Open", color = SuccessGreen, style = MaterialTheme.typography.bodySmall)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (true) TrustedBadge()
                IconButton(onClick = onNotifications) {
                    BadgedBox(badge = { Badge { Text("5") } }) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = White)
                    }
                }
            }
        }
    }
}

@Composable
private fun ShopDashboardStats() {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatCard("Today's Revenue", "₨8,450", Icons.Default.AttachMoney, BuyBitOrange, Modifier.weight(1f))
            StatCard("Orders Today", "23", Icons.Default.ShoppingCart, InfoBlue, Modifier.weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatCard("Rating", "4.8 ⭐", Icons.Default.Star, BuyBitAmber, Modifier.weight(1f))
            StatCard("Low Stock Items", "3", Icons.Default.Warning, WarningYellow, Modifier.weight(1f))
        }
    }
}

@Composable
private fun ShopQuickActions(
    onOrders: () -> Unit, onProducts: () -> Unit,
    onInventory: () -> Unit, onPromos: () -> Unit, onSales: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Shop Management", style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ShopActionBtn("Orders", Icons.Default.ShoppingCart, BuyBitOrange, onOrders, Modifier.weight(1f))
            ShopActionBtn("Products", Icons.Default.Inventory, InfoBlue, onProducts, Modifier.weight(1f))
            ShopActionBtn("Promotions", Icons.Default.LocalOffer, SuccessGreen, onPromos, Modifier.weight(1f))
            ShopActionBtn("Sales", Icons.Default.BarChart, ShopColor, onSales, Modifier.weight(1f))
        }
    }
}


@Composable
private fun ShopActionBtn(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, onClick: () -> Unit, modifier: Modifier) {
    Column(
        modifier = modifier.clip(RoundedCornerShape(14.dp)).background(NavyCard).clickable(onClick = onClick).padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(color.copy(alpha = 0.15f)), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
        }
        Text(label, style = MaterialTheme.typography.labelSmall, color = Gray400)
    }
}

@Composable
private fun ShopBottomBar(
    selectedTab: Int, onTabSelected: (Int) -> Unit,
    onOrders: () -> Unit, onProducts: () -> Unit, onSales: () -> Unit, onProfile: () -> Unit
) {
    NavigationBar(containerColor = NavyMedium, tonalElevation = 0.dp) {
        listOf(Triple(0, Icons.Default.Home, "Home"), Triple(1, Icons.Default.ShoppingCart, "Orders"), Triple(2, Icons.Default.Inventory, "Products"), Triple(3, Icons.Default.BarChart, "Sales"), Triple(4, Icons.Default.Person, "Profile")).forEach { (index, icon, label) ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = { onTabSelected(index); when (index) { 1 -> onOrders(); 2 -> onProducts(); 3 -> onSales(); 4 -> onProfile() } },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                colors = NavigationBarItemDefaults.colors(selectedIconColor = BuyBitOrange, selectedTextColor = BuyBitOrange, indicatorColor = BuyBitOrange.copy(alpha = 0.15f), unselectedIconColor = Gray600, unselectedTextColor = Gray600)
            )
        }
    }
}

@Composable
fun ShopRegistrationScreen(onBack: () -> Unit, onRegistered: () -> Unit) {
    var shopName by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var isPhysical by remember { mutableStateOf(true) }
    var selectedCategory by remember { mutableStateOf(ShopCategory.GROCERY) }

    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Register Shop", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Logo upload
            item {
                Box(modifier = Modifier.fillMaxWidth().height(120.dp).clip(RoundedCornerShape(20.dp)).background(NavyCard).border(2.dp, NavyLight, RoundedCornerShape(20.dp)).clickable {}, contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.AddAPhoto, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(32.dp))
                        Text("Upload Shop Logo & Banner", color = Gray400)
                    }
                }
            }

            item { BuyBitTextField("Shop Name", shopName, { shopName = it }, Icons.Default.Store) }
            item { BuyBitTextField("Description", description, { description = it }, Icons.Default.Description, singleLine = false, maxLines = 3, minLines = 2) }
            item { BuyBitTextField("Phone Number", phone, { phone = it }, Icons.Default.Phone) }

            // Shop Type
            item {
                Text("Shop Type", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(top = 8.dp)) {
                    listOf(true to "Physical Shop", false to "Virtual Shop").forEach { (isPhys, label) ->
                        FilterChip(
                            selected = isPhysical == isPhys,
                            onClick = { isPhysical = isPhys },
                            label = { Text(label) },
                            leadingIcon = { Icon(if (isPhys) Icons.Default.Store else Icons.Default.Language, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = BuyBitOrange, selectedLabelColor = White)
                        )
                    }
                }
            }

            // Category
            item {
                Text("Category", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
                    items(ShopCategory.values().toList()) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat.name.lowercase().replaceFirstChar { it.uppercase() }) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = BuyBitOrange, selectedLabelColor = White)
                        )
                    }
                }
            }

            // Map location
            item {
                PremiumCard {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Shop Location", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)
                        Box(modifier = Modifier.fillMaxWidth().height(120.dp).clip(RoundedCornerShape(12.dp)).background(NavyDeep).border(1.dp, NavyLight, RoundedCornerShape(12.dp)).clickable {}, contentAlignment = Alignment.Center) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LocationOn, contentDescription = null, tint = BuyBitOrange)
                                Text("Tap to set location on map", color = BuyBitOrange, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }

            item { GradientButton(text = "Register Shop", onClick = onRegistered, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.CheckCircle) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun ProductManagementScreen(onBack: () -> Unit, onAddProduct: (String) -> Unit, onEditProduct: (String) -> Unit) {
    val products = listOf(
        Product("p1", name = "Basmati Rice 5kg", price = 850.0, stock = 50, isAvailable = true),
        Product("p2", name = "Cooking Oil 1L", price = 320.0, stock = 30, isAvailable = true),
        Product("p3", name = "Sugar 1kg", price = 120.0, stock = 0, isAvailable = false)
    )

    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Product Management", onBack = onBack) },
        floatingActionButton = {
            FloatingActionButton(onClick = { onAddProduct("shop123") }, containerColor = BuyBitOrange) {
                Icon(Icons.Default.Add, contentDescription = "Add Product", tint = White)
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(products) { product ->
                PremiumCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                            Text(product.name, color = White, fontWeight = FontWeight.SemiBold)
                            Text("₨${product.price} • Stock: ${product.stock}", color = Gray400, style = MaterialTheme.typography.bodySmall)
                            if (!product.isAvailable) Surface(shape = RoundedCornerShape(6.dp), color = ErrorRed.copy(alpha = 0.15f)) { Text("Out of Stock", color = ErrorRed, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)) }
                        }
                        Row {
                            IconButton(onClick = { onEditProduct(product.productId) }) { Icon(Icons.Default.Edit, contentDescription = null, tint = BuyBitOrange) }
                            IconButton(onClick = {}) { Icon(Icons.Default.Delete, contentDescription = null, tint = ErrorRed) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AddEditProductScreen(shopId: String, productId: String?, onBack: () -> Unit, onSaved: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("") }

    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = if (productId == null) "Add Product" else "Edit Product", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Box(modifier = Modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(16.dp)).background(NavyCard).border(2.dp, NavyLight, RoundedCornerShape(16.dp)).clickable {}, contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.AddAPhoto, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(32.dp))
                        Text("Product Image", color = Gray400)
                    }
                }
            }
            item { BuyBitTextField("Product Name", name, { name = it }, Icons.Default.Inventory) }
            item { BuyBitTextField("Description", description, { description = it }, Icons.Default.Description, singleLine = false, maxLines = 3, minLines = 2) }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    BuyBitTextField("Price (₨)", price, { price = it }, Icons.Default.AttachMoney, modifier = Modifier.weight(1f))
                    BuyBitTextField("Stock Qty", stock, { stock = it }, Icons.Default.Warehouse, modifier = Modifier.weight(1f))
                }
            }
            item { BuyBitTextField("Unit (e.g. 1L, 5kg)", unit, { unit = it }, Icons.Default.Scale) }
            item { GradientButton(text = "Save Product", onClick = onSaved, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.Save) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun InventoryManagementScreen(onBack: () -> Unit) {
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Inventory", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item { PremiumCard { Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Total Products", color = Gray400); Text("24", color = White, fontWeight = FontWeight.Bold) } } }
            item { PremiumCard { Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Low Stock (< 5)", color = WarningYellow); Text("3", color = WarningYellow, fontWeight = FontWeight.Bold) } } }
            item { PremiumCard { Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Out of Stock", color = ErrorRed); Text("1", color = ErrorRed, fontWeight = FontWeight.Bold) } } }
            items(listOf("Basmati Rice 5kg" to 50, "Cooking Oil 1L" to 30, "Sugar 1kg" to 3, "Flour 10kg" to 0)) { (name, stock) ->
                PremiumCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(name, color = White, style = MaterialTheme.typography.bodyMedium)
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LinearProgressIndicator(
                                progress = { (stock.toFloat() / 50f).coerceIn(0f, 1f) },
                                modifier = Modifier.width(80.dp).height(6.dp).clip(RoundedCornerShape(3.dp)),
                                color = if (stock == 0) ErrorRed else if (stock < 5) WarningYellow else SuccessGreen,
                                trackColor = NavyLight
                            )
                            Text("$stock", color = if (stock == 0) ErrorRed else if (stock < 5) WarningYellow else White, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun IncomingOrdersScreen(onBack: () -> Unit, onChat: (String, String) -> Unit) {
    val orders = listOf(
        Order(orderId = "O1", buyerName = "Sara", status = OrderStatus.PENDING, items = listOf(OrderItem("Rice 5kg"), OrderItem("Oil")), totalAmount = 1170.0),
        Order(orderId = "O2", buyerName = "Ahmed", status = OrderStatus.ACCEPTED, items = listOf(OrderItem("Medicines")), totalAmount = 350.0)
    )

    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Incoming Orders", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(orders) { order ->
                PremiumCard {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(order.buyerName, color = White, fontWeight = FontWeight.Bold)
                            OrderStatusChip(order.status.name)
                        }
                        order.items.forEach { Text("• ${it.name}", color = Gray400, style = MaterialTheme.typography.bodySmall) }
                        Text("Total: ₨${order.totalAmount.toInt()}", color = BuyBitOrange, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (order.status == OrderStatus.PENDING) {
                                BuyBitOutlinedButton(text = "Reject", onClick = {}, modifier = Modifier.weight(1f))
                                GradientButton(text = "Accept", onClick = {}, modifier = Modifier.weight(1f), icon = Icons.Default.Check)
                            } else {
                                BuyBitOutlinedButton(text = "Chat", onClick = { onChat("chat_${order.orderId}", order.buyerName) }, modifier = Modifier.weight(1f), icon = Icons.Default.Chat)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SalesDashboardScreen(onBack: () -> Unit) {
    Scaffold(containerColor = NavyDeep, topBar = { BuyBitTopBar(title = "Sales Dashboard", onBack = onBack) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(Brush.linearGradient(listOf(BuyBitOrange, BuyBitOrangeDark))).padding(24.dp)) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Text("Total Revenue", color = White.copy(alpha = 0.8f))
                        Text("₨ 1,24,500", style = MaterialTheme.typography.displaySmall, color = White, fontWeight = FontWeight.ExtraBold)
                        Text("This Month", color = White.copy(alpha = 0.7f), style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatCard("Daily", "₨8,450", Icons.Default.TrendingUp, BuyBitOrange, Modifier.weight(1f))
                    StatCard("Orders", "23", Icons.Default.ShoppingBag, InfoBlue, Modifier.weight(1f))
                    StatCard("Clients", "18", Icons.Default.Person, SuccessGreen, Modifier.weight(1f))
                }
            }
            item {
                PremiumCard {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Revenue Chart", color = White, fontWeight = FontWeight.Bold)
                        Box(modifier = Modifier.fillMaxWidth().height(120.dp).background(NavyDeep, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                            Text("📊 Revenue Graph (Chart Library)", color = Gray600)
                        }
                    }
                }
            }
            item { SectionHeader(title = "Top Products") }
            items(listOf("Basmati Rice 5kg" to 45, "Cooking Oil" to 38, "Sugar 1kg" to 62)) { (name, count) ->
                PremiumCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(name, color = White)
                        Text("$count sold", color = BuyBitOrange, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun PromotionsManagementScreen(onBack: () -> Unit) {
    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Promotions", onBack = onBack) },
        floatingActionButton = {
            FloatingActionButton(onClick = {}, containerColor = BuyBitOrange) {
                Icon(Icons.Default.Add, contentDescription = "Add Promotion", tint = White)
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(listOf(
                Triple("Summer Sale", "20% off on all grocery items", true),
                Triple("New Customer", "₨50 off on first order", false)
            )) { (title, desc, isActive) ->
                PremiumCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(title, color = White, fontWeight = FontWeight.Bold)
                            Text(desc, color = Gray400, style = MaterialTheme.typography.bodySmall)
                        }
                        Switch(checked = isActive, onCheckedChange = {}, colors = SwitchDefaults.colors(checkedTrackColor = SuccessGreen))
                    }
                }
            }
        }
    }
}
