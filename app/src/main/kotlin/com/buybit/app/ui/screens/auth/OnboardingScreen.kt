package com.buybit.app.ui.screens.auth

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.*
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
import kotlinx.coroutines.launch

data class OnboardingPage(
    val icon: ImageVector,
    val title: String,
    val subtitle: String,
    val gradientColors: List<Color>
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(onGetStarted: () -> Unit) {
    val pages = listOf(
        OnboardingPage(
            Icons.Default.ShoppingBag,
            "Order Anything,\nAnywhere",
            "Send a request and our nearby riders will pick up and deliver your items from any local shop.",
            listOf(BuyBitOrange, Color(0xFFE55A28))
        ),
        OnboardingPage(
            Icons.Default.DeliveryDining,
            "Trusted Delivery\nRiders",
            "Our verified riders accept your requests, negotiate fairly, and deliver with full tracking.",
            listOf(Color(0xFF2196F3), Color(0xFF1565C0))
        ),
        OnboardingPage(
            Icons.Default.Store,
            "Local Shops\nNearby You",
            "Discover and order from verified local shops — groceries, pharmacy, electronics and more!",
            listOf(SuccessGreen, Color(0xFF2E7D32))
        )
    )

    val pagerState = rememberPagerState { pages.size }
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NavyDeep)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Pager
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                OnboardingPage(page = pages[page])
            }

            // Indicators & Buttons
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Page Indicators
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(pages.size) { index ->
                        val isSelected = pagerState.currentPage == index
                        AnimatedContent(
                            targetState = isSelected,
                            label = "indicator"
                        ) { selected ->
                            Box(
                                modifier = Modifier
                                    .height(8.dp)
                                    .width(if (selected) 28.dp else 8.dp)
                                    .clip(CircleShape)
                                    .background(if (selected) BuyBitOrange else NavyCard)
                            )
                        }
                    }
                }

                // Buttons
                if (pagerState.currentPage == pages.size - 1) {
                    GradientButton(
                        text = "Get Started",
                        onClick = onGetStarted,
                        modifier = Modifier.fillMaxWidth(),
                        icon = Icons.Default.ArrowForward
                    )
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = onGetStarted) {
                            Text("Skip", color = Gray400)
                        }
                        GradientButton(
                            text = "Next",
                            onClick = {
                                scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                            },
                            modifier = Modifier.width(140.dp),
                            icon = Icons.Default.ArrowForward
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OnboardingPage(page: OnboardingPage) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Animated icon container
        Box(
            modifier = Modifier
                .size(180.dp)
                .background(
                    brush = Brush.radialGradient(page.gradientColors),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = page.icon,
                contentDescription = null,
                tint = White,
                modifier = Modifier.size(90.dp)
            )
        }

        Spacer(Modifier.height(48.dp))

        Text(
            text = page.title,
            style = MaterialTheme.typography.headlineMedium,
            color = White,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = page.subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = Gray400,
            textAlign = TextAlign.Center,
            lineHeight = 24.sp
        )
    }
}
