package com.pragma.microservicio.infrastructure

import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*

class InventoryClient {

    private val client = HttpClient(CIO) {
        defaultRequest {
            url("http://inventory-service/api/inventory")
        }
    }

    suspend fun checkInventory(productId: String): Boolean {
        val response: HttpResponse = client.get {
            url {
                parameters.append("productId", productId)
            }
        }
        return response.status == HttpStatusCode.OK
    }
}