package com.buybit.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.buybit.app.ui.screens.auth.*
import com.buybit.app.ui.screens.buyer.*
import com.buybit.app.ui.screens.rider.*
import com.buybit.app.ui.screens.shop.*
import com.buybit.app.ui.screens.shared.*

@Composable
fun BuyBitNavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Splash.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // ============================================================
        // AUTH FLOW
        // ============================================================
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToOnboarding = { navController.navigate(Screen.Onboarding.route) { popUpTo(0) } },
                onNavigateToHome = { role ->
                    val destination = when (role) {
                        "BUYER" -> Screen.BuyerHome.route
                        "RIDER" -> Screen.RiderHome.route
                        "SHOP_OWNER" -> Screen.ShopOwnerHome.route
                        else -> Screen.RoleSelection.route
                    }
                    navController.navigate(destination) { popUpTo(0) }
                }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onGetStarted = { navController.navigate(Screen.RoleSelection.route) { popUpTo(Screen.Onboarding.route) { inclusive = true } } }
            )
        }

        composable(Screen.RoleSelection.route) {
            RoleSelectionScreen(
                onRoleSelected = { role -> navController.navigate(Screen.Register.createRoute(role)) },
                onNavigateToLogin = { navController.navigate(Screen.Login.route) }
            )
        }

        composable(
            route = Screen.Login.route,
            arguments = listOf(navArgument("role") { type = NavType.StringType; defaultValue = "BUYER" })
        ) { backStackEntry ->
            val loginRole = backStackEntry.arguments?.getString("role") ?: "BUYER"
            LoginScreen(
                onNavigateToOtp = { phone, verificationId, role ->
                    navController.navigate(Screen.OtpVerification.createRoute(phone, verificationId, role))
                },
                onNavigateToRegister = { navController.navigate(Screen.RoleSelection.route) },
                onNavigateToRecovery = { navController.navigate(Screen.AccountRecovery.route) }
            )
        }

        composable(
            route = Screen.OtpVerification.route,
            arguments = listOf(
                navArgument("phone") { type = NavType.StringType },
                navArgument("verificationId") { type = NavType.StringType },
                navArgument("role") { type = NavType.StringType; defaultValue = "BUYER" }
            )
        ) { backStackEntry ->
            OtpVerificationScreen(
                phone = backStackEntry.arguments?.getString("phone") ?: "",
                verificationId = backStackEntry.arguments?.getString("verificationId") ?: "",
                role = backStackEntry.arguments?.getString("role") ?: "BUYER",
                onVerified = { role ->
                    val destination = when (role) {
                        "BUYER"      -> Screen.BuyerHome.route
                        "RIDER"      -> Screen.RiderHome.route
                        "SHOP_OWNER" -> Screen.ShopOwnerHome.route
                        else         -> Screen.BuyerHome.route
                    }
                    navController.navigate(destination) { popUpTo(0) }
                }
            )
        }

        composable(
            route = Screen.Register.route,
            arguments = listOf(navArgument("role") { type = NavType.StringType })
        ) { backStackEntry ->
            val registerRole = backStackEntry.arguments?.getString("role") ?: "BUYER"
            RegisterScreen(
                role = registerRole,
                onNavigateToLogin = { navController.navigate(Screen.Login.route) },
                onNavigateToOtp = { phone, verificationId ->
                    navController.navigate(Screen.OtpVerification.createRoute(phone, verificationId, registerRole))
                }
            )
        }

        composable(
            route = Screen.CnicVerification.route,
            arguments = listOf(navArgument("role") { type = NavType.StringType; defaultValue = "BUYER" })
        ) { backStackEntry ->
            val cnicRole = backStackEntry.arguments?.getString("role") ?: "BUYER"
            val cnicDest = when (cnicRole) {
                "RIDER"      -> Screen.RiderHome.route
                "SHOP_OWNER" -> Screen.ShopOwnerHome.route
                else         -> Screen.BuyerHome.route
            }
            CnicVerificationScreen(
                onVerified = { navController.navigate(cnicDest) { popUpTo(0) } },
                onSkip    = { navController.navigate(cnicDest) { popUpTo(0) } }
            )
        }

        composable(Screen.AccountRecovery.route) {
            AccountRecoveryScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // ============================================================
        // BUYER FLOW
        // ============================================================
        composable(Screen.BuyerHome.route) {
            BuyerHomeScreen(
                onNavigateToBroadcast = { navController.navigate(Screen.BroadcastRequest.route) },
                onNavigateToNearbyRiders = { navController.navigate(Screen.NearbyRiders.route) },
                onNavigateToNearbyShops = { navController.navigate(Screen.NearbyShops.route) },
                onNavigateToOrderHistory = { navController.navigate(Screen.BuyerOrderHistory.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToWallet = { navController.navigate(Screen.Wallet.route) },
                onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) },
                onNavigateToOrderTracking = { orderId -> navController.navigate(Screen.OrderTracking.createRoute(orderId)) },
                onNavigateToShopDetail = { shopId -> navController.navigate(Screen.ShopDetail.createRoute(shopId)) },
                onNavigateToCart = { navController.navigate(Screen.Cart.route) }
            )
        }

        composable(Screen.BroadcastRequest.route) {
            BroadcastRequestScreen(
                onBack = { navController.popBackStack() },
                onRequestSent = { navController.navigate(Screen.NearbyRiders.route) }
            )
        }

        composable(Screen.NearbyRiders.route) {
            NearbyRidersScreen(
                onBack = { navController.popBackStack() },
                onChatWithRider = { chatId, riderName -> navController.navigate(Screen.Chat.createRoute(chatId, riderName)) },
                onTrackRider = { orderId -> navController.navigate(Screen.OrderTracking.createRoute(orderId)) }
            )
        }

        composable(
            route = Screen.OrderTracking.route,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType })
        ) { backStackEntry ->
            OrderTrackingScreen(
                orderId = backStackEntry.arguments?.getString("orderId") ?: "",
                onBack = { navController.popBackStack() },
                onChatWithRider = { chatId, riderName -> navController.navigate(Screen.Chat.createRoute(chatId, riderName)) },
                onVerifyDelivery = { orderId -> navController.navigate(Screen.OtpDeliveryVerification.createRoute(orderId)) },
                onRateRider = { orderId, riderId -> navController.navigate(Screen.RateAndReview.createRoute(orderId, riderId)) }
            )
        }

        composable(
            route = Screen.Chat.route,
            arguments = listOf(
                navArgument("chatId") { type = NavType.StringType },
                navArgument("receiverName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            ChatScreen(
                chatId = backStackEntry.arguments?.getString("chatId") ?: "",
                receiverName = backStackEntry.arguments?.getString("receiverName") ?: "",
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.BuyerOrderHistory.route) {
            BuyerOrderHistoryScreen(
                onBack = { navController.popBackStack() },
                onOrderDetail = { orderId -> navController.navigate(Screen.BuyerOrderDetail.createRoute(orderId)) }
            )
        }

        composable(
            route = Screen.BuyerOrderDetail.route,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType })
        ) { backStackEntry ->
            BuyerOrderDetailScreen(
                orderId = backStackEntry.arguments?.getString("orderId") ?: "",
                onBack = { navController.popBackStack() },
                onReorder = { navController.navigate(Screen.BroadcastRequest.route) }
            )
        }

        composable(Screen.FavoriteRiders.route) {
            FavoriteRidersScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Payment.route,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType })
        ) { backStackEntry ->
            PaymentScreen(
                orderId = backStackEntry.arguments?.getString("orderId") ?: "",
                onBack = { navController.popBackStack() },
                onPaymentSuccess = { navController.navigate(Screen.BuyerHome.route) { popUpTo(Screen.BuyerHome.route) } }
            )
        }

        composable(
            route = Screen.OtpDeliveryVerification.route,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType })
        ) { backStackEntry ->
            OtpDeliveryVerificationScreen(
                orderId = backStackEntry.arguments?.getString("orderId") ?: "",
                onVerified = { orderId -> navController.navigate(Screen.RateAndReview.createRoute(orderId, "")) }
            )
        }

        composable(Screen.NearbyShops.route) {
            NearbyShopsScreen(
                onBack = { navController.popBackStack() },
                onShopDetail = { shopId -> navController.navigate(Screen.ShopDetail.createRoute(shopId)) }
            )
        }

        composable(
            route = Screen.ShopDetail.route,
            arguments = listOf(navArgument("shopId") { type = NavType.StringType })
        ) { backStackEntry ->
            ShopDetailScreen(
                shopId = backStackEntry.arguments?.getString("shopId") ?: "",
                onBack = { navController.popBackStack() },
                onProductDetail = { productId -> navController.navigate(Screen.ProductDetail.createRoute(productId)) },
                onCart = { navController.navigate(Screen.Cart.route) }
            )
        }

        composable(Screen.Cart.route) {
            CartScreen(
                onBack = { navController.popBackStack() },
                onCheckout = { navController.navigate(Screen.Checkout.route) }
            )
        }

        composable(Screen.Checkout.route) {
            CheckoutScreen(
                onBack = { navController.popBackStack() },
                onOrderPlaced = { orderId -> navController.navigate(Screen.OrderTracking.createRoute(orderId)) { popUpTo(Screen.BuyerHome.route) } }
            )
        }

        // ============================================================
        // RIDER FLOW
        // ============================================================
        composable(Screen.RiderHome.route) {
            RiderHomeScreen(
                onNavigateToRequests = { navController.navigate(Screen.RiderRequests.route) },
                onNavigateToEarnings = { navController.navigate(Screen.EarningsDashboard.route) },
                onNavigateToHistory = { navController.navigate(Screen.RiderOrderHistory.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToNavigation = { orderId -> navController.navigate(Screen.RiderNavigation.createRoute(orderId)) },
                onNavigateToChat = { chatId, name -> navController.navigate(Screen.Chat.createRoute(chatId, name)) },
                onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) }
            )
        }

        composable(Screen.RiderRequests.route) {
            RiderRequestsScreen(
                onBack = { navController.popBackStack() },
                onRequestDetail = { requestId -> navController.navigate(Screen.RequestDetail.createRoute(requestId)) }
            )
        }

        composable(
            route = Screen.RequestDetail.route,
            arguments = listOf(navArgument("requestId") { type = NavType.StringType })
        ) { backStackEntry ->
            RequestDetailScreen(
                requestId = backStackEntry.arguments?.getString("requestId") ?: "",
                onBack = { navController.popBackStack() },
                onAccepted = { orderId -> navController.navigate(Screen.RiderNavigation.createRoute(orderId)) },
                onChat = { chatId, name -> navController.navigate(Screen.Chat.createRoute(chatId, name)) }
            )
        }

        composable(
            route = Screen.RiderNavigation.route,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType })
        ) { backStackEntry ->
            RiderNavigationScreen(
                orderId = backStackEntry.arguments?.getString("orderId") ?: "",
                onBack = { navController.popBackStack() },
                onUploadReceipt = { orderId -> navController.navigate(Screen.ReceiptUpload.createRoute(orderId)) },
                onDelivered = { orderId, buyerId -> navController.navigate(Screen.RateAndReview.createRoute(orderId, buyerId)) }
            )
        }

        composable(
            route = Screen.ReceiptUpload.route,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType })
        ) { backStackEntry ->
            ReceiptUploadScreen(
                orderId = backStackEntry.arguments?.getString("orderId") ?: "",
                onBack = { navController.popBackStack() },
                onUploaded = { navController.popBackStack() }
            )
        }

        composable(Screen.EarningsDashboard.route) {
            EarningsDashboardScreen(
                onBack = { navController.popBackStack() },
                onWithdraw = { navController.navigate(Screen.WithdrawalRequest.route) }
            )
        }

        composable(Screen.WithdrawalRequest.route) {
            WithdrawalRequestScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.RiderOrderHistory.route) {
            RiderOrderHistoryScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // ============================================================
        // SHOP FLOW
        // ============================================================
        composable(Screen.ShopOwnerHome.route) {
            ShopOwnerHomeScreen(
                onNavigateToShopRegistration = { navController.navigate(Screen.ShopRegistration.route) },
                onNavigateToProducts = { navController.navigate(Screen.ProductManagement.route) },
                onNavigateToOrders = { navController.navigate(Screen.IncomingOrders.route) },
                onNavigateToSales = { navController.navigate(Screen.SalesDashboard.route) },
                onNavigateToPromotions = { navController.navigate(Screen.PromotionsManagement.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToInventory = { navController.navigate(Screen.InventoryManagement.route) },
                onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) }
            )
        }

        composable(Screen.ShopRegistration.route) {
            ShopRegistrationScreen(
                onBack = { navController.popBackStack() },
                onRegistered = { navController.navigate(Screen.ShopOwnerHome.route) { popUpTo(0) } }
            )
        }

        composable(Screen.ProductManagement.route) {
            ProductManagementScreen(
                onBack = { navController.popBackStack() },
                onAddProduct = { shopId -> navController.navigate(Screen.AddProduct.createRoute(shopId)) },
                onEditProduct = { productId -> navController.navigate(Screen.EditProduct.createRoute(productId)) }
            )
        }

        composable(
            route = Screen.AddProduct.route,
            arguments = listOf(navArgument("shopId") { type = NavType.StringType })
        ) { backStackEntry ->
            AddEditProductScreen(
                shopId = backStackEntry.arguments?.getString("shopId") ?: "",
                productId = null,
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.EditProduct.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            AddEditProductScreen(
                shopId = "",
                productId = backStackEntry.arguments?.getString("productId"),
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() }
            )
        }

        composable(Screen.InventoryManagement.route) {
            InventoryManagementScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.IncomingOrders.route) {
            IncomingOrdersScreen(
                onBack = { navController.popBackStack() },
                onChat = { chatId, name -> navController.navigate(Screen.Chat.createRoute(chatId, name)) }
            )
        }

        composable(Screen.SalesDashboard.route) {
            SalesDashboardScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.PromotionsManagement.route) {
            PromotionsManagementScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // ============================================================
        // SHARED SCREENS
        // ============================================================
        composable(Screen.Profile.route) {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onEditProfile = { navController.navigate(Screen.EditProfile.route) },
                onAddressManagement = { navController.navigate(Screen.AddressManagement.route) },
                onSettings = { navController.navigate(Screen.Settings.route) },
                onWallet = { navController.navigate(Screen.Wallet.route) },
                onLogout = { navController.navigate(Screen.RoleSelection.route) { popUpTo(0) } }
            )
        }

        composable(Screen.EditProfile.route) {
            EditProfileScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.AddressManagement.route) {
            AddressManagementScreen(
                onBack = { navController.popBackStack() },
                onAddAddress = { navController.navigate(Screen.AddAddress.route) }
            )
        }

        composable(Screen.AddAddress.route) {
            AddAddressScreen(
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() }
            )
        }

        composable(Screen.Wallet.route) {
            WalletScreen(
                onBack = { navController.popBackStack() },
                onTransactionHistory = { navController.navigate(Screen.TransactionHistory.route) }
            )
        }

        composable(Screen.TransactionHistory.route) {
            TransactionHistoryScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Notifications.route) {
            NotificationsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.RateAndReview.route,
            arguments = listOf(
                navArgument("orderId") { type = NavType.StringType },
                navArgument("targetUserId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            RateAndReviewScreen(
                orderId = backStackEntry.arguments?.getString("orderId") ?: "",
                targetUserId = backStackEntry.arguments?.getString("targetUserId") ?: "",
                onSubmitted = { navController.popBackStack() }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onLogout = { navController.navigate(Screen.RoleSelection.route) { popUpTo(0) } }
            )
        }
    }
}
