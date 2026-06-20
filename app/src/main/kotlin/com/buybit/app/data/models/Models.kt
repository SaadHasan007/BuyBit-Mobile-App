package com.buybit.app.data.models

import com.google.firebase.Timestamp
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// ============================================================
// USER MODEL
// ============================================================
@Parcelize
data class User(
    val uid: String = "",
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val profileImageUrl: String = "",
    val role: UserRole = UserRole.BUYER,
    val cnicNumber: String = "",
    val cnicFrontUrl: String = "",
    val cnicBackUrl: String = "",
    val isVerified: Boolean = false,
    val isBanned: Boolean = false,
    val rating: Double = 0.0,
    val totalRatings: Int = 0,
    val createdAt: Timestamp? = null,
    val fcmToken: String = "",
    val addresses: List<Address> = emptyList(),
    val walletBalance: Double = 0.0,
    val isTrustedBadge: Boolean = false
) : Parcelable

enum class UserRole { BUYER, RIDER, SHOP_OWNER, ADMIN }

// ============================================================
// ADDRESS MODEL
// ============================================================
@Parcelize
data class Address(
    val id: String = "",
    val label: String = "",          // Home, Work, Other
    val fullAddress: String = "",
    val city: String = "",
    val area: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val isDefault: Boolean = false
) : Parcelable

// ============================================================
// ORDER MODEL
// ============================================================
@Parcelize
data class Order(
    val orderId: String = "",
    val buyerId: String = "",
    val buyerName: String = "",
    val buyerPhone: String = "",
    val riderId: String = "",
    val riderName: String = "",
    val shopId: String = "",
    val shopName: String = "",
    val items: List<OrderItem> = emptyList(),
    val status: OrderStatus = OrderStatus.PENDING,
    val deliveryAddress: Address? = null,
    val totalAmount: Double = 0.0,
    val deliveryCharge: Double = 0.0,
    val platformFee: Double = 0.0,
    val paymentMethod: PaymentMethod = PaymentMethod.CASH,
    val isPaid: Boolean = false,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null,
    val estimatedTime: Int = 0,           // minutes
    val deliveryOtp: String = "",
    val isOtpVerified: Boolean = false,
    val buyerNote: String = "",
    val orderType: OrderType = OrderType.BROADCAST,
    val scheduledTime: Timestamp? = null,
    val proofImageUrl: String = "",
    val receiptUrl: String = "",
    val cancellationReason: String = ""
) : Parcelable

@Parcelize
data class OrderItem(
    val name: String = "",
    val quantity: String = "",
    val unit: String = "",
    val estimatedPrice: Double = 0.0,
    val actualPrice: Double = 0.0,
    val imageUrl: String = "",
    val category: String = "",
    val notes: String = ""
) : Parcelable

enum class OrderStatus {
    PENDING, ACCEPTED, RIDER_ASSIGNED, RIDER_PICKED_UP,
    OUT_FOR_DELIVERY, DELIVERED, CANCELLED, DISPUTED
}

enum class PaymentMethod { CASH, WALLET, JAZZCASH, EASYPAISA }

enum class OrderType { BROADCAST, SHOP_ORDER, SCHEDULED }

// ============================================================
// RIDER MODEL
// ============================================================
@Parcelize
data class Rider(
    val uid: String = "",
    val name: String = "",
    val phone: String = "",
    val profileImageUrl: String = "",
    val vehicleType: String = "",      // Bike, Car, Rickshaw
    val vehicleNumber: String = "",
    val cnicNumber: String = "",
    val isOnline: Boolean = false,
    val isApproved: Boolean = false,
    val currentLatitude: Double = 0.0,
    val currentLongitude: Double = 0.0,
    val rating: Double = 0.0,
    val totalDeliveries: Int = 0,
    val totalEarnings: Double = 0.0,
    val availableBalance: Double = 0.0,
    val isTrustedBadge: Boolean = false,
    val deliveryRadius: Int = 5,       // km
    val createdAt: Timestamp? = null
) : Parcelable

// ============================================================
// SHOP MODEL
// ============================================================
@Parcelize
data class Shop(
    val shopId: String = "",
    val ownerId: String = "",
    val name: String = "",
    val description: String = "",
    val category: ShopCategory = ShopCategory.GENERAL,
    val logoUrl: String = "",
    val bannerUrl: String = "",
    val phone: String = "",
    val address: Address? = null,
    val isPhysical: Boolean = true,
    val isVirtual: Boolean = false,
    val isApproved: Boolean = false,
    val isOpen: Boolean = true,
    val rating: Double = 0.0,
    val totalRatings: Int = 0,
    val deliveryRadius: Int = 5,       // km
    val minOrderAmount: Double = 0.0,
    val deliveryCharge: Double = 0.0,
    val isTrustedBadge: Boolean = false,
    val createdAt: Timestamp? = null,
    val openTime: String = "08:00",
    val closeTime: String = "22:00",
    val tags: List<String> = emptyList()
) : Parcelable

enum class ShopCategory {
    GROCERY, PHARMACY, ELECTRONICS, CLOTHING, FOOD, BAKERY,
    GENERAL, HARDWARE, COSMETICS, STATIONARY, MEAT, VEGETABLES, OTHER
}

// ============================================================
// PRODUCT MODEL
// ============================================================
@Parcelize
data class Product(
    val productId: String = "",
    val shopId: String = "",
    val name: String = "",
    val description: String = "",
    val category: String = "",
    val imageUrl: String = "",
    val price: Double = 0.0,
    val discountedPrice: Double = 0.0,
    val unit: String = "",
    val stock: Int = 0,
    val isAvailable: Boolean = true,
    val tags: List<String> = emptyList(),
    val createdAt: Timestamp? = null
) : Parcelable

// ============================================================
// CHAT MESSAGE MODEL
// ============================================================
@Parcelize
data class ChatMessage(
    val messageId: String = "",
    val chatId: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val receiverId: String = "",
    val content: String = "",
    val messageType: MessageType = MessageType.TEXT,
    val voiceUrl: String = "",
    val imageUrl: String = "",
    val isRead: Boolean = false,
    val timestamp: Timestamp? = null,
    val offerAmount: Double = 0.0,
    val isOffer: Boolean = false,
    val offerStatus: OfferStatus = OfferStatus.NONE
) : Parcelable

enum class MessageType { TEXT, VOICE, IMAGE, OFFER }
enum class OfferStatus { NONE, PENDING, ACCEPTED, REJECTED, COUNTER }

// ============================================================
// RATING MODEL
// ============================================================
@Parcelize
data class Rating(
    val ratingId: String = "",
    val fromUserId: String = "",
    val fromUserName: String = "",
    val toUserId: String = "",
    val orderId: String = "",
    val stars: Float = 0f,
    val review: String = "",
    val createdAt: Timestamp? = null
) : Parcelable

// ============================================================
// NOTIFICATION MODEL
// ============================================================
@Parcelize
data class AppNotification(
    val notificationId: String = "",
    val userId: String = "",
    val title: String = "",
    val body: String = "",
    val type: NotificationType = NotificationType.GENERAL,
    val relatedId: String = "",       // orderId, chatId, etc.
    val isRead: Boolean = false,
    val createdAt: Timestamp? = null
) : Parcelable

enum class NotificationType {
    ORDER_UPDATE, CHAT_MESSAGE, PAYMENT, DELIVERY_UPDATE,
    PROMOTION, GENERAL, RATING_RECEIVED
}

// ============================================================
// WALLET / TRANSACTION MODEL
// ============================================================
@Parcelize
data class Transaction(
    val transactionId: String = "",
    val userId: String = "",
    val amount: Double = 0.0,
    val type: TransactionType = TransactionType.CREDIT,
    val method: PaymentMethod = PaymentMethod.WALLET,
    val description: String = "",
    val relatedOrderId: String = "",
    val status: TransactionStatus = TransactionStatus.COMPLETED,
    val createdAt: Timestamp? = null
) : Parcelable

enum class TransactionType { CREDIT, DEBIT, WITHDRAWAL, COMMISSION }
enum class TransactionStatus { PENDING, COMPLETED, FAILED, REFUNDED }

// ============================================================
// BROADCAST REQUEST MODEL
// ============================================================
@Parcelize
data class BroadcastRequest(
    val requestId: String = "",
    val buyerId: String = "",
    val buyerName: String = "",
    val buyerPhone: String = "",
    val buyerLatitude: Double = 0.0,
    val buyerLongitude: Double = 0.0,
    val items: List<OrderItem> = emptyList(),
    val note: String = "",
    val voiceNoteUrl: String = "",
    val shoppingListImageUrl: String = "",
    val maxBudget: Double = 0.0,
    val offeredDeliveryCharge: Double = 0.0,
    val status: BroadcastStatus = BroadcastStatus.ACTIVE,
    val createdAt: Timestamp? = null,
    val expiresAt: Timestamp? = null
) : Parcelable

enum class BroadcastStatus { ACTIVE, ACCEPTED, EXPIRED, CANCELLED }

// ============================================================
// PROMOTION MODEL
// ============================================================
@Parcelize
data class Promotion(
    val promoId: String = "",
    val shopId: String = "",
    val title: String = "",
    val description: String = "",
    val discountType: DiscountType = DiscountType.PERCENTAGE,
    val discountValue: Double = 0.0,
    val minOrderAmount: Double = 0.0,
    val promoCode: String = "",
    val startDate: Timestamp? = null,
    val endDate: Timestamp? = null,
    val isActive: Boolean = true,
    val usageCount: Int = 0,
    val maxUsage: Int = 0
) : Parcelable

enum class DiscountType { PERCENTAGE, FIXED_AMOUNT }
