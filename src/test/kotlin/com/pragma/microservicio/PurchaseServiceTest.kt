package com.pragma.microservicio

import com.pragma.microservicio.domain.PurchaseService
import com.pragma.microservicio.infrastructure.InventoryClient
import com.pragma.microservicio.infrastructure.PaymentClient
import io.ktor.application.*
import io.ktor.test.dispatcher.*
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PurchaseServiceTest {

    private val inventoryClient = InventoryClient()
    private val paymentClient = PaymentClient()
    private val purchaseService = PurchaseService(inventoryClient, paymentClient)

    @Test
    fun `test process purchase`() = runTest {
        val purchaseRequest = PurchaseRequest("product1", PaymentDetails("card", "1234"))
        val purchaseResponse = purchaseService.processPurchase(purchaseRequest)
        assertTrue(purchaseResponse.success)
    }
}