package com.pragma.microservicio.infrastructure

import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig
import io.github.resilience4j.kotlin.circuitbreaker.CircuitBreaker
import io.github.resilience4j.retry.RetryConfig
import io.github.resilience4j.kotlin.retry.Retry

object ResilienceConfig {

    val purchaseCircuitBreaker = CircuitBreaker.of("purchaseCircuitBreaker", CircuitBreakerConfig.custom()
       .failureRateThreshold(50)
       .waitDurationInOpenState(10000)
       .ringBufferSizeInHalfOpenState(10)
       .build())

    val purchaseRetry = Retry.of("purchaseRetry", RetryConfig.custom()
       .maxAttempts(3)
       .waitDuration(1000)
       .build())
}