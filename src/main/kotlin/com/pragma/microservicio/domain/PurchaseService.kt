package com.pragma.microservicio.domain

import com.pragma.microservicio.infrastructure.InventoryClient
import com.pragma.microservicio.infrastructure.PaymentClient
import io.github.resilience4j.kotlin.circuitbreaker.CircuitBreaker
import io.github.resilience4j.kotlin.retry.Retry

class PurchaseService(private val inventoryClient: InventoryClient, private val paymentClient: PaymentClient) {

    @CircuitBreaker(name = "purchaseCircuitBreaker")
    @Retry(name = "purchaseRetry")
    suspend fun processPurchase(purchaseRequest: PurchaseRequest): PurchaseResponse {
        val inventoryAvailable = inventoryClient.checkInventory(purchaseRequest.productId)
        if (!inventoryAvailable) {
            throw Exception("Product not available")
        }
        val paymentSuccessful = paymentClient.processPayment(purchaseRequest.paymentDetails)
        if (!paymentSuccessful) {
            throw Exception("Payment failed")
        }
        return PurchaseResponse(true)
    }
}