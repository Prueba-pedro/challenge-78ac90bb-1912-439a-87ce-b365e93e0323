package com.pragma.microservicio

import com.pragma.microservicio.api.PurchaseController
import com.pragma.microservicio.domain.PurchaseService
import io.ktor.application.*
import io.ktor.http.*
import io.ktor.test.dispatcher.*
import io.ktor.utils.io.errors.IOException
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PurchaseControllerTest {

    private val purchaseService = PurchaseService(InventoryClient(), PaymentClient())
    private val purchaseController = PurchaseController(purchaseService)

    @Test
    fun `test purchase endpoint`() = runTest {
        val call = createTestApplication()
        call.request.method = HttpMethod.Post
        call.request.headers.append("Content-Type", "application/json")
        call.receive<PurchaseRequest>()
        purchaseController.route()
        assertEquals(HttpStatusCode.OK, call.response.status())
    }
}