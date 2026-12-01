// Build do projeto Kotlin com Gradle (Kotlin DSL). Diz: qual plugin compila Kotlin, de onde baixar
// dependências, qual JDK usar e qual é a classe de entrada para o "gradle run".
plugins {
    kotlin("jvm") version "2.1.0"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    // corrotinas (tópico 12): em Kotlin, async/await é biblioteca, não parte da linguagem
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")
    // testes (tópico 14): kotlin.test com o JUnit 5 por baixo
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(21)
}

application {
    // o arquivo Main.kt vira a classe MainKt
    mainClass.set("br.com.estudos.MainKt")
}
