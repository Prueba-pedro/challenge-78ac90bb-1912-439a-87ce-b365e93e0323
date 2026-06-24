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