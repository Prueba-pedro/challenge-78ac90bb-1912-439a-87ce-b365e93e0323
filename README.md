# Desarrollo de un microservicio en un sistema distribuido

El objetivo es desarrollar un microservicio en un sistema distribuido utilizando Kotlin. El microservicio debe implementar circuit breakers para manejar fallos y proporcionar observabilidad. El dominio elegido es el de una plataforma de comercio electrónico, donde el microservicio se encargará de gestionar las solicitudes de compra de productos. Los actores involucrados son el cliente, el sistema de pago y el inventario. El microservicio debe validar las solicitudes de compra, asegurarse de que el producto esté disponible en el inventario y realizar el pago a través del sistema de pago. Se espera que el microservicio maneje adecuadamente los fallos del sistema de pago y del inventario, implementando circuit breakers para evitar la propagación de fallos. Además, debe proporcionar información observable para monitorear el rendimiento y la salud del microservicio.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | microservicios |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Gradle 8+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `gradle build` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Definición del microservicio y circuit breakers

**Objetivo:** Definir las funcionalidades del microservicio y los circuit breakers necesarios para manejar fallos.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identificar las funcionalidades principales del microservicio en el dominio de comercio electrónico.
- Determinar los posibles puntos de fallo en el sistema y definir los circuit breakers necesarios para manejarlos.
- Establecer criterios de aceptación para validar el correcto funcionamiento de los circuit breakers.

**Entregable:** Especificación del microservicio y circuit breakers, incluyendo los criterios de aceptación.

<details>
<summary>Pistas de conocimiento</summary>

- Circuit breakers son mecanismos que permiten manejar fallos en sistemas distribuidos.
- Es importante identificar los puntos de fallo en el sistema para determinar dónde implementar los circuit breakers.

</details>

### Fase 2: Implementación del microservicio y circuit breakers

**Objetivo:** Implementar el microservicio y los circuit breakers definidos en la fase anterior.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Desarrollar el código del microservicio en Kotlin, siguiendo las especificaciones definidas en la fase anterior.
- Implementar los circuit breakers en el microservicio para manejar los fallos identificados.
- Realizar pruebas unitarias y de integración para validar el correcto funcionamiento del microservicio y los circuit breakers.

**Entregable:** Código del microservicio implementado y pruebas unitarias y de integración realizadas.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza Kotlin y Ktor para desarrollar el microservicio.
- Implementa los circuit breakers utilizando una biblioteca adecuada en Kotlin.
- Realiza pruebas unitarias y de integración para validar el funcionamiento del microservicio y los circuit breakers.

</details>

### Fase 3: Observabilidad del microservicio

**Objetivo:** Implementar mecanismos de observabilidad en el microservicio para monitorear su rendimiento y salud.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identificar métricas y logs relevantes para monitorear el rendimiento y la salud del microservicio.
- Implementar mecanismos de observabilidad en el microservicio, como el registro de métricas y logs.
- Configurar un sistema de monitoreo y alertas para visualizar y notificar los indicadores de rendimiento y salud del microservicio.

**Entregable:** Microservicio con mecanismos de observabilidad implementados y sistema de monitoreo y alertas configurado.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza herramientas de observabilidad como Prometheus y Grafana para registrar métricas y visualizar el rendimiento del microservicio.
- Implementa logs adecuados en el microservicio para monitorear su salud y detectar posibles problemas.
- Configura un sistema de monitoreo y alertas para notificar los indicadores de rendimiento y salud del microservicio.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son los circuit breakers y por qué son importantes en sistemas distribuidos?
- **paraQueSirve**: ¿Para qué se utilizan los circuit breakers en el microservicio desarrollado?
- **comoSeUsa**: ¿Cómo se implementan los circuit breakers en Kotlin?
- **erroresComunes**: ¿Cuáles son los errores comunes que pueden ocurrir al implementar circuit breakers en un microservicio?
- **queDecisionesImplica**: ¿Qué decisiones se deben tomar al implementar circuit breakers en un microservicio?

## Criterios de Evaluacion

- Definición clara de las funcionalidades del microservicio y los circuit breakers.
- Implementación correcta del microservicio y los circuit breakers en Kotlin.
- Pruebas unitarias y de integración realizadas para validar el funcionamiento del microservicio y los circuit breakers.
- Implementación de mecanismos de observabilidad en el microservicio.
- Configuración de un sistema de monitoreo y alertas para visualizar y notificar los indicadores de rendimiento y salud del microservicio.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
