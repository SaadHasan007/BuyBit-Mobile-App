package com.buybit.app.navigation

// ============================================================
// All Navigation Routes
// ============================================================
sealed class Screen(val route: String) {

    // Auth Flow
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object RoleSelection : Screen("role_selection")
    object Login : Screen("login")
    object OtpVerification : Screen("otp_verification/{phone}/{verificationId}/{role}") {
        fun createRoute(phone: String, verificationId: String, role: String = "BUYER") =
            "otp_verification/$phone/$verificationId/$role"
    }
    object Register : Screen("register/{role}") {
        fun createRoute(role: String) = "register/$role"
    }
    object CnicVerification : Screen("cnic_verification")
    object AccountRecovery : Screen("account_recovery")

    // Buyer Flow
    object BuyerHome : Screen("buyer_home")
    object BroadcastRequest : Screen("broadcast_request")
    object NearbyRiders : Screen("nearby_riders")
    object OrderTracking : Screen("order_tracking/{orderId}") {
        fun createRoute(orderId: String) = "order_tracking/$orderId"
    }
    object Chat : Screen("chat/{chatId}/{receiverName}") {
        fun createRoute(chatId: String, receiverName: String) = "chat/$chatId/$receiverName"
    }
    object BuyerOrderHistory : Screen("buyer_order_history")
    object BuyerOrderDetail : Screen("buyer_order_detail/{orderId}") {
        fun createRoute(orderId: String) = "buyer_order_detail/$orderId"
    }
    object FavoriteRiders : Screen("favorite_riders")
    object Payment : Screen("payment/{orderId}") {
        fun createRoute(orderId: String) = "payment/$orderId"
    }
    object OtpDeliveryVerification : Screen("otp_delivery/{orderId}") {
        fun createRoute(orderId: String) = "otp_delivery/$orderId"
    }
    object NearbyShops : Screen("nearby_shops")
    object ShopDetail : Screen("shop_detail/{shopId}") {
        fun createRoute(shopId: String) = "shop_detail/$shopId"
    }
    object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")

    // Rider Flow
    object RiderHome : Screen("rider_home")
    object RiderRequests : Screen("rider_requests")
    object RequestDetail : Screen("request_detail/{requestId}") {
        fun createRoute(requestId: String) = "request_detail/$requestId"
    }
    object RiderNavigation : Screen("rider_navigation/{orderId}") {
        fun createRoute(orderId: String) = "rider_navigation/$orderId"
    }
    object ReceiptUpload : Screen("receipt_upload/{orderId}") {
        fun createRoute(orderId: String) = "receipt_upload/$orderId"
    }
    object EarningsDashboard : Screen("earnings_dashboard")
    object WithdrawalRequest : Screen("withdrawal_request")
    object RiderOrderHistory : Screen("rider_order_history")

    // Shop Flow
    object ShopOwnerHome : Screen("shop_owner_home")
    object ShopRegistration : Screen("shop_registration")
    object ShopProfile : Screen("shop_profile")
    object ProductManagement : Screen("product_management")
    object AddProduct : Screen("add_product/{shopId}") {
        fun createRoute(shopId: String) = "add_product/$shopId"
    }
    object EditProduct : Screen("edit_product/{productId}") {
        fun createRoute(productId: String) = "edit_product/$productId"
    }
    object InventoryManagement : Screen("inventory_management")
    object IncomingOrders : Screen("incoming_orders")
    object SalesDashboard : Screen("sales_dashboard")
    object PromotionsManagement : Screen("promotions_management")
    object ShopMapSetup : Screen("shop_map_setup")

    // Shared Screens
    object Profile : Screen("profile")
    object EditProfile : Screen("edit_profile")
    object AddressManagement : Screen("address_management")
    object AddAddress : Screen("add_address")
    object Wallet : Screen("wallet")
    object TransactionHistory : Screen("transaction_history")
    object Notifications : Screen("notifications")
    object RateAndReview : Screen("rate_and_review/{orderId}/{targetUserId}") {
        fun createRoute(orderId: String, targetUserId: String) = "rate_and_review/$orderId/$targetUserId"
    }
    object Settings : Screen("settings")
    object HelpAndSupport : Screen("help_support")
    object UserReport : Screen("user_report/{userId}") {
        fun createRoute(userId: String) = "user_report/$userId"
    }
}
