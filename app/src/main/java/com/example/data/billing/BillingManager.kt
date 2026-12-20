package com.example.data.billing

import android.app.Activity
import android.content.Context
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.example.domain.ProAccessPolicy
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class StoreStatus {
    CONNECTING,
    READY,
    UNAVAILABLE,
    PURCHASING,
    PENDING,
    OWNED,
    ERROR
}

data class BillingUiState(
    val isPro: Boolean = false,
    val formattedPrice: String = ProAccessPolicy.DISPLAY_FALLBACK_PRICE,
    val hasLiveStorePrice: Boolean = false,
    val storeStatus: StoreStatus = StoreStatus.CONNECTING,
    val statusMessage: String? = null
)

class BillingManager(context: Context) : PurchasesUpdatedListener {

    private val appContext = context.applicationContext
    private val prefs = appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _state = MutableStateFlow(
        BillingUiState(
            isPro = prefs.getBoolean(KEY_IS_PRO_CACHED, false),
            storeStatus = if (prefs.getBoolean(KEY_IS_PRO_CACHED, false)) StoreStatus.OWNED else StoreStatus.CONNECTING
        )
    )
    val state: StateFlow<BillingUiState> = _state.asStateFlow()

    @Volatile
    private var proProductDetails: ProductDetails? = null

    private val billingClient: BillingClient = BillingClient.newBuilder(appContext)
        .setListener(this)
        .enableAutoServiceReconnection()
        .enablePendingPurchases(
            PendingPurchasesParams.newBuilder()
                .enableOneTimeProducts()
                .build()
        )
        .build()

    fun startConnection() {
        if (billingClient.isReady) {
            queryProProduct()
            queryExistingPurchases(userInitiated = false)
            return
        }
        _state.update {
            it.copy(
                storeStatus = if (it.isPro) StoreStatus.OWNED else StoreStatus.CONNECTING,
                statusMessage = null
            )
        }
        runCatching {
            billingClient.startConnection(object : BillingClientStateListener {
                override fun onBillingSetupFinished(billingResult: BillingResult) {
                    if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                        queryProProduct()
                        queryExistingPurchases(userInitiated = false)
                    } else {
                        _state.update {
                            it.copy(
                                storeStatus = if (it.isPro) StoreStatus.OWNED else StoreStatus.UNAVAILABLE,
                                hasLiveStorePrice = false,
                                statusMessage = if (it.isPro) {
                                    null
                                } else {
                                    "Google Play Billing is unavailable on this device right now. Once published on Google Play, live checkout activates automatically."
                                }
                            )
                        }
                    }
                }

                override fun onBillingServiceDisconnected() {
                    if (!_state.value.isPro) {
                        _state.update {
                            it.copy(
                                storeStatus = StoreStatus.UNAVAILABLE,
                                hasLiveStorePrice = false
                            )
                        }
                    }
                }
            })
        }.onFailure {
            _state.update {
                it.copy(
                    storeStatus = if (it.isPro) StoreStatus.OWNED else StoreStatus.UNAVAILABLE,
                    statusMessage = "Google Play Services not available for billing on this build."
                )
            }
        }
    }

    private fun queryProProduct() {
        val productList = listOf(
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId(ProAccessPolicy.PRO_PRODUCT_ID)
                .setProductType(BillingClient.ProductType.INAPP)
                .build()
        )
        val params = QueryProductDetailsParams.newBuilder()
            .setProductList(productList)
            .build()

        billingClient.queryProductDetailsAsync(params) { billingResult, queryProductDetailsResult ->
            if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                val details = queryProductDetailsResult.productDetailsList
                    .firstOrNull { it.productId == ProAccessPolicy.PRO_PRODUCT_ID }
                proProductDetails = details
                if (details != null) {
                    val offerPrice = details.oneTimePurchaseOfferDetails?.formattedPrice
                        ?: ProAccessPolicy.DISPLAY_FALLBACK_PRICE
                    _state.update {
                        it.copy(
                            formattedPrice = offerPrice,
                            hasLiveStorePrice = true,
                            storeStatus = if (it.isPro) StoreStatus.OWNED else StoreStatus.READY,
                            statusMessage = null
                        )
                    }
                } else {
                    _state.update {
                        it.copy(
                            hasLiveStorePrice = false,
                            storeStatus = if (it.isPro) StoreStatus.OWNED else StoreStatus.UNAVAILABLE,
                            statusMessage = if (it.isPro) {
                                null
                            } else {
                                "Product \"${ProAccessPolicy.PRO_PRODUCT_ID}\" isn't active in Google Play Console yet. Create it as a one-time in-app product to enable live purchases."
                            }
                        )
                    }
                }
            } else {
                _state.update {
                    it.copy(
                        hasLiveStorePrice = false,
                        storeStatus = if (it.isPro) StoreStatus.OWNED else StoreStatus.UNAVAILABLE,
                        statusMessage = if (it.isPro) null else "Could not reach Google Play Store (${billingResult.debugMessage.ifBlank { "error ${billingResult.responseCode}" }})."
                    )
                }
            }
        }
    }

    fun queryExistingPurchases(userInitiated: Boolean) {
        if (!billingClient.isReady) {
            if (userInitiated) {
                startConnection()
            }
            return
        }
        val params = QueryPurchasesParams.newBuilder()
            .setProductType(BillingClient.ProductType.INAPP)
            .build()

        billingClient.queryPurchasesAsync(params) { billingResult, purchasesList ->
            if (billingResult.responseCode != BillingClient.BillingResponseCode.OK) {
                if (userInitiated) {
                    _state.update {
                        it.copy(
                            statusMessage = "Unable to check purchases right now. Check your connection and try again."
                        )
                    }
                }
                return@queryPurchasesAsync
            }

            val proPurchase = purchasesList.firstOrNull {
                it.products.contains(ProAccessPolicy.PRO_PRODUCT_ID)
            }
            if (proPurchase != null) {
                handlePurchase(proPurchase, userInitiatedRestore = userInitiated)
            } else if (userInitiated) {
                _state.update {
                    it.copy(
                        statusMessage = if (it.isPro) {
                            "CoatLab Pro is already active on this device."
                        } else {
                            "No previous CoatLab Pro purchase found on this Google account."
                        }
                    )
                }
            } else {
                // Keep cached offline entitlement valid if offline; only revoke if Play explicitly returned empty on a connected verified check
                if (prefs.getBoolean(KEY_IS_PRO_CACHED, false)) {
                    setProUnlocked(false)
                }
            }
        }
    }

    fun launchProPurchase(activity: Activity) {
        if (_state.value.isPro) {
            _state.update { it.copy(storeStatus = StoreStatus.OWNED, statusMessage = "CoatLab Pro is already unlocked.") }
            return
        }
        val details = proProductDetails
        if (!billingClient.isReady || details == null) {
            startConnection()
            _state.update {
                it.copy(
                    storeStatus = StoreStatus.UNAVAILABLE,
                    statusMessage = "Live checkout requires product \"${ProAccessPolicy.PRO_PRODUCT_ID}\" active on Google Play Console. Tap Retry after publishing a test track."
                )
            }
            return
        }

        val offerToken = details.oneTimePurchaseOfferDetails?.offerToken
        val productDetailsParamsBuilder = BillingFlowParams.ProductDetailsParams.newBuilder()
            .setProductDetails(details)
        if (!offerToken.isNullOrEmpty()) {
            productDetailsParamsBuilder.setOfferToken(offerToken)
        }

        val flowParams = BillingFlowParams.newBuilder()
            .setProductDetailsParamsList(listOf(productDetailsParamsBuilder.build()))
            .build()

        _state.update { it.copy(storeStatus = StoreStatus.PURCHASING, statusMessage = null) }
        val result = billingClient.launchBillingFlow(activity, flowParams)
        if (result.responseCode != BillingClient.BillingResponseCode.OK) {
            _state.update {
                it.copy(
                    storeStatus = StoreStatus.ERROR,
                    statusMessage = "Checkout could not start (${result.debugMessage.ifBlank { "code ${result.responseCode}" }})."
                )
            }
        }
    }

    override fun onPurchasesUpdated(billingResult: BillingResult, purchases: List<Purchase>?) {
        when (billingResult.responseCode) {
            BillingClient.BillingResponseCode.OK -> {
                val proPurchase = purchases?.firstOrNull {
                    it.products.contains(ProAccessPolicy.PRO_PRODUCT_ID)
                }
                if (proPurchase != null) {
                    handlePurchase(proPurchase, userInitiatedRestore = false)
                } else {
                    _state.update {
                        it.copy(storeStatus = if (it.isPro) StoreStatus.OWNED else StoreStatus.READY)
                    }
                }
            }
            BillingClient.BillingResponseCode.USER_CANCELED -> {
                _state.update {
                    it.copy(
                        storeStatus = if (proProductDetails != null) StoreStatus.READY else StoreStatus.UNAVAILABLE,
                        statusMessage = "Purchase canceled."
                    )
                }
            }
            BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED -> {
                queryExistingPurchases(userInitiated = true)
            }
            else -> {
                _state.update {
                    it.copy(
                        storeStatus = StoreStatus.ERROR,
                        statusMessage = "Purchase did not complete (${billingResult.debugMessage.ifBlank { "code ${billingResult.responseCode}" }})."
                    )
                }
            }
        }
    }

    private fun handlePurchase(purchase: Purchase, userInitiatedRestore: Boolean) {
        when (purchase.purchaseState) {
            Purchase.PurchaseState.PURCHASED -> {
                if (purchase.isAcknowledged) {
                    setProUnlocked(true)
                    _state.update {
                        it.copy(
                            statusMessage = if (userInitiatedRestore) "CoatLab Pro restored!" else "CoatLab Pro unlocked!"
                        )
                    }
                } else {
                    val ackParams = AcknowledgePurchaseParams.newBuilder()
                        .setPurchaseToken(purchase.purchaseToken)
                        .build()
                    billingClient.acknowledgePurchase(ackParams) { ackResult ->
                        if (ackResult.responseCode == BillingClient.BillingResponseCode.OK) {
                            setProUnlocked(true)
                            _state.update {
                                it.copy(statusMessage = "CoatLab Pro unlocked! Everything works offline.")
                            }
                        } else {
                            // Grant locally while retrying acknowledgement on next launch so buyer is not blocked
                            setProUnlocked(true)
                            _state.update {
                                it.copy(statusMessage = "Purchase received — finalizing confirmation with Google Play.")
                            }
                        }
                    }
                }
            }
            Purchase.PurchaseState.PENDING -> {
                _state.update {
                    it.copy(
                        storeStatus = StoreStatus.PENDING,
                        statusMessage = "Payment pending. CoatLab Pro unlocks automatically as soon as Google Play completes it."
                    )
                }
            }
            else -> Unit
        }
    }

    private fun setProUnlocked(unlocked: Boolean) {
        prefs.edit().putBoolean(KEY_IS_PRO_CACHED, unlocked).apply()
        _state.update {
            it.copy(
                isPro = unlocked,
                storeStatus = if (unlocked) StoreStatus.OWNED else if (proProductDetails != null) StoreStatus.READY else StoreStatus.UNAVAILABLE
            )
        }
    }

    fun endConnection() {
        runCatching { billingClient.endConnection() }
    }

    companion object {
        private const val PREFS_NAME = "coatlab_billing_prefs"
        private const val KEY_IS_PRO_CACHED = "is_pro_entitlement_cached"
    }
}
