package com.pragma.microservicio.api

import com.pragma.microservicio.domain.PurchaseService
import com.pragma.microservicio.infrastructure.PaymentClient
import com.pragma.microservicio.infrastructure.InventoryClient
import io.ktor.application.*
import io.ktor.routing.*
import io.ktor.request.*
import io.ktor.response.*

class PurchaseController(private val purchaseService: PurchaseService) {

    fun route() {
        post("/purchase") {
            val purchaseRequest = call.receive<PurchaseRequest>()
            try {
                val purchaseResponse = purchaseService.processPurchase(purchaseRequest)
                call.respond(purchaseResponse)
            } catch (e: Exception) {
                call.respond(HttpStatusCode.InternalServerError, e.message?: "Error processing purchase")
            }
        }
    }
}