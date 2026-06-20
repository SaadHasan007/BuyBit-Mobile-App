package com.buybit.app.ui.screens.auth

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.buybit.app.ui.components.GradientButton
import com.buybit.app.ui.theme.*

data class RoleCard(
    val role: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val color: Color,
    val features: List<String>
)

@Composable
fun RoleSelectionScreen(
    onRoleSelected: (String) -> Unit,
    onNavigateToLogin: () -> Unit = {}
) {
    val roles = listOf(
        RoleCard(
            role = "BUYER",
            title = "I'm a Buyer",
            subtitle = "Order anything from local shops",
            icon = Icons.Default.ShoppingBag,
            color = BuyerColor,
            features = listOf("Broadcast requests", "Track orders live", "Chat with riders")
        ),
        RoleCard(
            role = "RIDER",
            title = "I'm a Rider",
            subtitle = "Earn by delivering orders",
            icon = Icons.Default.DeliveryDining,
            color = RiderColor,
            features = listOf("Accept nearby requests", "Negotiate charges", "Daily earnings")
        ),
        RoleCard(
            role = "SHOP_OWNER",
            title = "I'm a Shop Owner",
            subtitle = "Sell to local customers",
            icon = Icons.Default.Store,
            color = ShopColor,
            features = listOf("List your products", "Receive orders", "Track sales")
        )
    )

    var selectedRole by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NavyDeep)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Spacer(Modifier.height(48.dp))

            // Header
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Join BuyBit",
                    style = MaterialTheme.typography.headlineLarge,
                    color = White,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Choose how you want to use the app",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Gray400,
                    textAlign = TextAlign.Center
                )
            }

            // Role Cards
            roles.forEach { roleCard ->
                RoleSelectionCard(
                    roleCard = roleCard,
                    isSelected = selectedRole == roleCard.role,
                    onClick = { selectedRole = roleCard.role }
                )
            }

            Spacer(Modifier.height(8.dp))

            // Continue Button
            GradientButton(
                text = "Continue",
                onClick = { selectedRole?.let { onRoleSelected(it) } },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedRole != null,
                icon = Icons.Default.ArrowForward
            )

            // Already have account
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Already have an account? ", color = Gray400, style = MaterialTheme.typography.bodyMedium)
                TextButton(onClick = onNavigateToLogin) {
                    Text("Login", color = BuyBitOrange, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun RoleSelectionCard(
    roleCard: RoleCard,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (isSelected) roleCard.color else Color.Transparent
    val bgAlpha = if (isSelected) 0.15f else 0.05f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) roleCard.color else NavyCard,
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = roleCard.color.copy(alpha = bgAlpha))
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Icon
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(roleCard.color.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(roleCard.icon, contentDescription = null, tint = roleCard.color, modifier = Modifier.size(32.dp))
            }

            // Content
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(roleCard.title, style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)
                Text(roleCard.subtitle, style = MaterialTheme.typography.bodySmall, color = Gray400)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    roleCard.features.forEach { feature ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = roleCard.color.copy(alpha = 0.2f)
                        ) {
                            Text(
                                feature,
                                style = MaterialTheme.typography.labelSmall,
                                color = roleCard.color,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
            }

            // Radio
            RadioButton(
                selected = isSelected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(selectedColor = roleCard.color)
            )
        }
    }
}
