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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.buybit.app.data.models.*
import com.buybit.app.ui.components.*
import com.buybit.app.ui.screens.auth.BuyBitTextField
import com.buybit.app.ui.theme.*

@Composable
fun BroadcastRequestScreen(
    onBack: () -> Unit,
    onRequestSent: () -> Unit
) {
    var requestText by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("") }
    var deliveryCharge by remember { mutableStateOf("") }
    var isVoiceMode by remember { mutableStateOf(false) }
    var isRecording by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    val items = remember { mutableStateListOf<String>() }
    var newItem by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize().background(NavyDeep)) {
        Column(modifier = Modifier.fillMaxSize()) {
            BuyBitTopBar(title = "Broadcast Request", onBack = onBack)

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Mode Toggle
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(NavyCard)
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        listOf("Text Request" to false, "Voice Request" to true).forEach { (label, isVoice) ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (isVoiceMode == isVoice) BuyBitOrange else Color.Transparent)
                                    .clickable { isVoiceMode = isVoice }
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(label, color = if (isVoiceMode == isVoice) White else Gray400, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }

                if (!isVoiceMode) {
                    // Text mode: shopping list
                    item {
                        PremiumCard {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text("Shopping List", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)

                                // Add item row
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    OutlinedTextField(
                                        value = newItem,
                                        onValueChange = { newItem = it },
                                        placeholder = { Text("e.g. Milk 1L, Sugar 2kg", color = Gray600) },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = BuyBitOrange,
                                            unfocusedBorderColor = NavyLight,
                                            focusedTextColor = White,
                                            unfocusedTextColor = White,
                                            focusedContainerColor = NavyDeep,
                                            unfocusedContainerColor = NavyDeep
                                        )
                                    )
                                    IconButton(
                                        onClick = { if (newItem.isNotBlank()) { items.add(newItem); newItem = "" } }
                                    ) {
                                        Box(
                                            modifier = Modifier.size(40.dp).clip(CircleShape).background(BuyBitOrange),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(Icons.Default.Add, contentDescription = null, tint = White)
                                        }
                                    }
                                }

                                // Items list
                                items.forEachIndexed { index, item ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(BuyBitOrange))
                                            Text(item, color = White, style = MaterialTheme.typography.bodyMedium)
                                        }
                                        IconButton(onClick = { items.removeAt(index) }, modifier = Modifier.size(32.dp)) {
                                            Icon(Icons.Default.Close, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }

                                // Upload shopping list image
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(80.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(NavyDeep)
                                        .border(1.dp, NavyLight, RoundedCornerShape(12.dp))
                                        .clickable { },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.CameraAlt, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(20.dp))
                                        Text("Upload shopping list photo", color = BuyBitOrange, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Voice mode
                    item {
                        PremiumCard {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text("Voice Request", style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.Bold)
                                Text("Hold the button and say your items", color = Gray400, style = MaterialTheme.typography.bodySmall)

                                Box(
                                    modifier = Modifier
                                        .size(100.dp)
                                        .clip(CircleShape)
                                        .background(if (isRecording) ErrorRed else BuyBitOrange)
                                        .clickable { isRecording = !isRecording },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        if (isRecording) Icons.Default.Stop else Icons.Default.Mic,
                                        contentDescription = null,
                                        tint = White,
                                        modifier = Modifier.size(48.dp)
                                    )
                                }

                                if (isRecording) {
                                    Text("🔴 Recording...", color = ErrorRed, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }

                // Notes
                item {
                    BuyBitTextField(
                        label = "Additional Notes (Optional)",
                        value = requestText,
                        onValueChange = { requestText = it },
                        icon = Icons.Default.Notes,
                        singleLine = false,
                        maxLines = 4,
                        minLines = 3
                    )
                }

                // Budget & Delivery Charge
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        BuyBitTextField(
                            label = "Max Budget (₨)",
                            value = budget,
                            onValueChange = { budget = it },
                            icon = Icons.Default.AttachMoney,
                            modifier = Modifier.weight(1f)
                        )
                        BuyBitTextField(
                            label = "Delivery Offer (₨)",
                            value = deliveryCharge,
                            onValueChange = { deliveryCharge = it },
                            icon = Icons.Default.DeliveryDining,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Bottom Button
            Box(modifier = Modifier.padding(16.dp)) {
                GradientButton(
                    text = "Broadcast to Nearby Riders",
                    onClick = {
                        isLoading = true
                        // In real impl: save to Firestore
                        onRequestSent()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    isLoading = isLoading,
                    icon = Icons.Default.Campaign
                )
            }
        }
    }
}

@Composable
fun NearbyRidersScreen(
    onBack: () -> Unit,
    onChatWithRider: (String, String) -> Unit,
    onTrackRider: (String) -> Unit
) {
    val riders = listOf(
        Triple("r1", "Muhammad Usman", 4.7),
        Triple("r2", "Hassan Ali", 4.5),
        Triple("r3", "Bilal Ahmed", 4.9),
        Triple("r4", "Zain Malik", 4.3)
    )

    Scaffold(
        containerColor = NavyDeep,
        topBar = { BuyBitTopBar(title = "Nearby Riders", onBack = onBack) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Map placeholder
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .background(NavyCard),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Map, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(48.dp))
                    Text("Live Map — Nearby Riders", color = Gray400, style = MaterialTheme.typography.bodyMedium)
                    Text("${riders.size} riders available near you", color = SuccessGreen, style = MaterialTheme.typography.bodySmall)
                }

                // Rider pins (mock)
                riders.forEachIndexed { index, (id, name, _) ->
                    Box(
                        modifier = Modifier
                            .offset(x = (index * 60 - 90).dp, y = (index * 30 - 60).dp)
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(BuyBitOrange)
                            .border(2.dp, White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.TwoWheeler, contentDescription = null, tint = White, modifier = Modifier.size(20.dp))
                    }
                }
            }

            Text(
                "Available Riders",
                style = MaterialTheme.typography.titleMedium,
                color = White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(riders) { (id, name, rating) ->
                    RiderCard(
                        riderId = id,
                        name = name,
                        rating = rating.toFloat(),
                        onChat = { onChatWithRider("chat_$id", name) },
                        onRequest = { onTrackRider("order_$id") }
                    )
                }
            }
        }
    }
}

@Composable
private fun RiderCard(
    riderId: String,
    name: String,
    rating: Float,
    onChat: () -> Unit,
    onRequest: () -> Unit
) {
    PremiumCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(52.dp).clip(CircleShape).background(RiderColor.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = RiderColor, modifier = Modifier.size(28.dp))
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(name, style = MaterialTheme.typography.titleSmall, color = White, fontWeight = FontWeight.SemiBold)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    RatingBar(rating = rating, starSize = 14.dp)
                    Text("$rating", color = Gray400, style = MaterialTheme.typography.bodySmall)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(SuccessGreen))
                    Text("Online • 0.8 km away", color = Gray400, style = MaterialTheme.typography.bodySmall)
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(onClick = onChat, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.Default.Chat, contentDescription = null, tint = InfoBlue, modifier = Modifier.size(20.dp))
                }
                Surface(shape = RoundedCornerShape(10.dp), color = BuyBitOrange, onClick = onRequest) {
                    Text("Request", color = White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))
                }
            }
        }
    }
}
