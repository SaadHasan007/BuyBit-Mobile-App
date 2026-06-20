package com.buybit.app.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import com.buybit.app.ui.theme.*

// ============================================================
// GRADIENT BUTTON
// ============================================================
@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    icon: ImageVector? = null,
    gradientColors: List<Color> = listOf(BuyBitOrange, BuyBitOrangeDark)
) {
    val scale by animateFloatAsState(
        targetValue = if (enabled && !isLoading) 1f else 0.97f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "button_scale"
    )

    Box(
        modifier = modifier
            .scale(scale)
            .height(54.dp)
            .clip(RoundedCornerShape(16.dp))
            .then(
                if (enabled && !isLoading) {
                    Modifier.background(
                        brush = Brush.horizontalGradient(gradientColors)
                    )
                } else {
                    Modifier.background(Color(0xFF555555))
                }
            )
            .clickable(enabled = enabled && !isLoading) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color = White,
                strokeWidth = 2.dp,
                modifier = Modifier.size(24.dp)
            )
        } else {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 24.dp)
            ) {
                if (icon != null) {
                    Icon(icon, contentDescription = null, tint = White, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(8.dp))
                }
                Text(
                    text = text,
                    color = White,
                    style = MaterialTheme.typography.labelLarge,
                    fontSize = 16.sp
                )
            }
        }
    }
}

// ============================================================
// OUTLINED BUTTON
// ============================================================
@Composable
fun BuyBitOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(54.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, BuyBitOrange),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = BuyBitOrange)
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
        }
        Text(text, style = MaterialTheme.typography.labelLarge)
    }
}

// ============================================================
// GRADIENT BACKGROUND
// ============================================================
@Composable
fun GradientBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(NavyDeep, NavyMedium, NavyDeep),
                    startY = 0f,
                    endY = Float.POSITIVE_INFINITY
                )
            ),
        content = content
    )
}

// ============================================================
// GLASS CARD
// ============================================================
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val cardModifier = modifier
        .clip(RoundedCornerShape(20.dp))
        .background(
            brush = Brush.linearGradient(
                colors = listOf(
                    Color(0x33FFFFFF),
                    Color(0x1AFFFFFF)
                )
            )
        )
        .border(
            width = 1.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color(0x40FFFFFF),
                    Color(0x10FFFFFF)
                )
            ),
            shape = RoundedCornerShape(20.dp)
        )
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)

    Column(modifier = cardModifier.padding(16.dp), content = content)
}

// ============================================================
// PREMIUM CARD
// ============================================================
@Composable
fun PremiumCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = NavyCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}

// ============================================================
// TOP APP BAR
// ============================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuyBitTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = White,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = White)
                }
            }
        },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = NavyDeep,
            titleContentColor = White
        )
    )
}

// ============================================================
// STAT CARD
// ============================================================
@Composable
fun StatCard(
    title: String,
    value: String,
    icon: ImageVector,
    iconTint: Color = BuyBitOrange,
    modifier: Modifier = Modifier
) {
    PremiumCard(modifier = modifier) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconTint.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(24.dp))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, style = MaterialTheme.typography.bodySmall, color = Gray400)
                Text(value, style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// ============================================================
// ORDER STATUS CHIP
// ============================================================
@Composable
fun OrderStatusChip(status: String, modifier: Modifier = Modifier) {
    val (text, color) = when (status.uppercase()) {
        "PENDING" -> Pair("Pending", WarningYellow)
        "ACCEPTED" -> Pair("Accepted", InfoBlue)
        "RIDER_ASSIGNED" -> Pair("Rider Assigned", InfoBlue)
        "RIDER_PICKED_UP" -> Pair("Picked Up", BuyBitOrange)
        "OUT_FOR_DELIVERY" -> Pair("On the Way", BuyBitOrange)
        "DELIVERED" -> Pair("Delivered", SuccessGreen)
        "CANCELLED" -> Pair("Cancelled", ErrorRed)
        "DISPUTED" -> Pair("Disputed", ErrorRed)
        else -> Pair(status, Gray400)
    }
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = color.copy(alpha = 0.15f),
        modifier = modifier
    ) {
        Text(
            text = text,
            color = color,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

// ============================================================
// RATING BAR
// ============================================================
@Composable
fun RatingBar(
    rating: Float,
    modifier: Modifier = Modifier,
    starCount: Int = 5,
    starSize: Dp = 20.dp,
    onRatingChanged: ((Float) -> Unit)? = null
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(2.dp)) {
        repeat(starCount) { index ->
            val isFilled = index < rating
            Icon(
                imageVector = if (isFilled) Icons.Default.Star else Icons.Default.StarBorder,
                contentDescription = null,
                tint = if (isFilled) BuyBitAmber else Gray600,
                modifier = Modifier
                    .size(starSize)
                    .then(
                        if (onRatingChanged != null) {
                            Modifier.clickable { onRatingChanged(index + 1f) }
                        } else Modifier
                    )
            )
        }
    }
}

// ============================================================
// BADGE
// ============================================================
@Composable
fun TrustedBadge(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(
                brush = Brush.horizontalGradient(
                    listOf(BuyBitAmber, BuyBitOrange)
                )
            )
            .padding(horizontal = 10.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Verified, contentDescription = null, tint = White, modifier = Modifier.size(14.dp))
        Text("Trusted", color = White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
    }
}

// ============================================================
// LOADING OVERLAY
// ============================================================
@Composable
fun LoadingOverlay(isLoading: Boolean) {
    AnimatedVisibility(
        visible = isLoading,
        enter = fadeIn(),
        exit = fadeOut()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.6f)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CircularProgressIndicator(color = BuyBitOrange)
                Text("Please wait...", color = White, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

// ============================================================
// EMPTY STATE
// ============================================================
@Composable
fun EmptyStateView(
    icon: ImageVector,
    title: String,
    subtitle: String,
    actionText: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(NavyCard),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = BuyBitOrange, modifier = Modifier.size(40.dp))
        }
        Text(title, style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Gray400)
        if (actionText != null && onAction != null) {
            GradientButton(text = actionText, onClick = onAction, modifier = Modifier.width(200.dp))
        }
    }
}

// ============================================================
// SECTION HEADER
// ============================================================
@Composable
fun SectionHeader(
    title: String,
    actionText: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium, color = White, fontWeight = FontWeight.Bold)
        if (actionText != null && onAction != null) {
            TextButton(onClick = onAction) {
                Text(actionText, color = BuyBitOrange, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

// ============================================================
// PHONE INPUT FIELD
// ============================================================
@Composable
fun PhoneInputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    errorText: String = ""
) {
    Column(modifier = modifier) {
        OutlinedTextField(
            value = value,
            onValueChange = { if (it.length <= 11) onValueChange(it) },
            label = { Text("Phone Number") },
            placeholder = { Text("03XX-XXXXXXX") },
            leadingIcon = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(start = 12.dp)
                ) {
                    Text("🇵🇰 +92", color = White, style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.width(8.dp))
                    VerticalDivider(
                        modifier = Modifier
                            .height(24.dp)
                            .width(1.dp),
                        color = Gray600
                    )
                }
            },
            isError = isError,
            modifier = Modifier.fillMaxWidth(),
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
                errorBorderColor = ErrorRed,
                errorTextColor = White
            )
        )
        if (isError && errorText.isNotEmpty()) {
            Text(errorText, color = ErrorRed, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(start = 4.dp, top = 4.dp))
        }
    }
}
