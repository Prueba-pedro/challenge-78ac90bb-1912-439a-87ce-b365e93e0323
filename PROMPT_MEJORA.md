# Prompt para Mejorar el Codigo Base

Copia y pega el siguiente contenido completo en un asistente de IA (Claude, ChatGPT, etc.)
para obtener un ZIP con el proyecto corregido y listo para compilar.

---

```
Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Exportación en ZIP
Empaqueta todos los archivos en un único archivo ZIP descargable respetando exactamente
la estructura de rutas indicada por los marcadores.
El ZIP debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: El ZIP debe estar listo para descargar al finalizar. No preguntes si el usuario
quiere generarlo. Simplemente genera el archivo y proporciona el enlace de descarga; No debes desplegar en el chat el resumen de lo que arreglaste al Zip, solo entregalo.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación o descripciones sin código, genera los archivos
correspondientes sin aplicar análisis de compilación
No agregues texto después del enlace de descarga del ZIP
No preguntes si el usuario quiere el ZIP: simplemente generalo siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:
// === ARCHIVO: build.gradle.kts ===
plugins {
    kotlin("jvm") version "1.5.31"
    id("io.ktor.plugin") version "1.6.4"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.ktor:ktor-server-core:1.6.4")
    implementation("io.ktor:ktor-server-netty:1.6.4")
    implementation("io.ktor:ktor-client-core:1.6.4")
    implementation("io.ktor:ktor-client-cio:1.6.4")
    implementation("io.github.resilience4j:resilience4j-kotlin:1.7.0")
    implementation("io.micrometer:micrometer-core:1.7.1")
    testImplementation("io.ktor:ktor-server-tests:1.6.4")
}

// === ARCHIVO: src/main/resources/application.conf ===
ktor {
    deployment {
        port = 8080
    }
}

// === ARCHIVO: src/main/kotlin/com/pragma/microservicio/Application.kt ===
package com.pragma.microservicio

import io.ktor.application.*
import io.ktor.features.*
import io.ktor.gson.*
import io.ktor.routing.*
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import com.pragma.microservicio.api.PurchaseController

fun main() {
    embeddedServer(Netty, port = 8080) {
        install(ContentNegotiation) {
            gson {}
        }
        routing {
            PurchaseController().route()
        }
    }.start(wait = true)
}

// === ARCHIVO: src/main/kotlin/com/pragma/microservicio/domain/PurchaseService.kt ===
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

// === ARCHIVO: src/main/kotlin/com/pragma/microservicio/infrastructure/PaymentClient.kt ===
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

// === ARCHIVO: src/main/kotlin/com/pragma/microservicio/infrastructure/InventoryClient.kt ===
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

// === ARCHIVO: src/main/kotlin/com/pragma/microservicio/api/PurchaseController.kt ===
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

// === ARCHIVO: src/test/kotlin/com/pragma/microservicio/PurchaseServiceTest.kt ===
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

// === ARCHIVO: src/test/kotlin/com/pragma/microservicio/PurchaseControllerTest.kt ===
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

// === ARCHIVO: src/main/kotlin/com/pragma/microservicio/infrastructure/ResilienceConfig.kt ===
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

// === ARCHIVO: src/main/kotlin/com/pragma/microservicio/infrastructure/MetricsConfig.kt ===
package com.pragma.microservicio.infrastructure

import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.binder.jvm.JvmMemoryMetrics
import io.micrometer.core.instrument.binder.jvm.JvmThreadMetrics
import io.micrometer.core.instrument.binder.system.ProcessorMetrics

object MetricsConfig {

    fun setupMetrics(registry: MeterRegistry) {
        JvmMemoryMetrics().bindTo(registry)
        JvmThreadMetrics().bindTo(registry)
        ProcessorMetrics().bindTo(registry)
    }
}

```
