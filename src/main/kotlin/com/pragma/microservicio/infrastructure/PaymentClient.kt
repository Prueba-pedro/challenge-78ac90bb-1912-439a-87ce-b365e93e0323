package com.pragma.microservicio.infrastructure

import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*

class PaymentClient {

    private val client = HttpClient(CIO) {
        defaultRequest {
            url("http://payment-service/api/payment")
        }
    }

    suspend fun processPayment(paymentDetails: PaymentDetails): Boolean {
        val response: HttpResponse = client.post {
            contentType(ContentType.Application.Json)
            setBody(paymentDetails)
        }
        return response.status == HttpStatusCode.OK
    }
}