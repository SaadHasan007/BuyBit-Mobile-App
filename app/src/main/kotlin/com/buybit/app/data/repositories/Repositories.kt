package com.buybit.app.data.repositories

import com.buybit.app.data.models.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.toObject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    val currentUserId get() = auth.currentUser?.uid ?: ""
    val isLoggedIn get() = auth.currentUser != null

    suspend fun getUser(uid: String): User? = try {
        firestore.collection("users").document(uid).get().await().toObject<User>()
    } catch (e: Exception) { Timber.e(e); null }

    suspend fun saveUser(user: User) {
        firestore.collection("users").document(user.uid).set(user).await()
    }

    fun observeUser(uid: String): Flow<User?> = callbackFlow {
        val listener = firestore.collection("users").document(uid)
            .addSnapshotListener { snap, e -> trySend(snap?.toObject<User>()) }
        awaitClose { listener.remove() }
    }

    suspend fun logout() = auth.signOut()
}

@Singleton
class OrderRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun createOrder(order: Order): String {
        val ref = firestore.collection("orders").document()
        firestore.collection("orders").document(ref.id).set(order.copy(orderId = ref.id)).await()
        return ref.id
    }

    suspend fun updateOrderStatus(orderId: String, status: OrderStatus) {
        firestore.collection("orders").document(orderId)
            .update("status", status.name).await()
    }

    fun observeOrder(orderId: String): Flow<Order?> = callbackFlow {
        val listener = firestore.collection("orders").document(orderId)
            .addSnapshotListener { snap, _ -> trySend(snap?.toObject<Order>()) }
        awaitClose { listener.remove() }
    }

    fun observeBuyerOrders(buyerId: String): Flow<List<Order>> = callbackFlow {
        val listener = firestore.collection("orders")
            .whereEqualTo("buyerId", buyerId)
            .addSnapshotListener { snap, _ ->
                trySend(snap?.documents?.mapNotNull { it.toObject<Order>() } ?: emptyList())
            }
        awaitClose { listener.remove() }
    }

    fun observeRiderOrders(riderId: String): Flow<List<Order>> = callbackFlow {
        val listener = firestore.collection("orders")
            .whereEqualTo("riderId", riderId)
            .addSnapshotListener { snap, _ ->
                trySend(snap?.documents?.mapNotNull { it.toObject<Order>() } ?: emptyList())
            }
        awaitClose { listener.remove() }
    }
}

@Singleton
class ShopRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun saveShop(shop: Shop) {
        firestore.collection("shops").document(shop.shopId).set(shop).await()
    }

    suspend fun getNearbyShops(): List<Shop> = try {
        firestore.collection("shops").whereEqualTo("isApproved", true)
            .get().await().mapNotNull { it.toObject<Shop>() }
    } catch (e: Exception) { emptyList() }

    suspend fun getShop(shopId: String): Shop? = try {
        firestore.collection("shops").document(shopId).get().await().toObject<Shop>()
    } catch (e: Exception) { null }

    fun observeShopOrders(shopId: String): Flow<List<Order>> = callbackFlow {
        val listener = firestore.collection("orders")
            .whereEqualTo("shopId", shopId)
            .addSnapshotListener { snap, _ ->
                trySend(snap?.documents?.mapNotNull { it.toObject<Order>() } ?: emptyList())
            }
        awaitClose { listener.remove() }
    }
}

@Singleton
class ChatRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    fun observeMessages(chatId: String): Flow<List<ChatMessage>> = callbackFlow {
        val listener = firestore.collection("chats").document(chatId)
            .collection("messages").orderBy("timestamp")
            .addSnapshotListener { snap, _ ->
                trySend(snap?.documents?.mapNotNull { it.toObject<ChatMessage>() } ?: emptyList())
            }
        awaitClose { listener.remove() }
    }

    suspend fun sendMessage(chatId: String, message: ChatMessage) {
        val ref = firestore.collection("chats").document(chatId).collection("messages").document()
        firestore.collection("chats").document(chatId).collection("messages")
            .document(ref.id).set(message.copy(messageId = ref.id)).await()
    }
}

@Singleton
class BroadcastRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun createBroadcast(request: BroadcastRequest): String {
        val ref = firestore.collection("broadcasts").document()
        firestore.collection("broadcasts").document(ref.id)
            .set(request.copy(requestId = ref.id)).await()
        return ref.id
    }

    fun observeNearbyBroadcasts(): Flow<List<BroadcastRequest>> = callbackFlow {
        val listener = firestore.collection("broadcasts")
            .whereEqualTo("status", BroadcastStatus.ACTIVE.name)
            .addSnapshotListener { snap, _ ->
                trySend(snap?.documents?.mapNotNull { it.toObject<BroadcastRequest>() } ?: emptyList())
            }
        awaitClose { listener.remove() }
    }
}
