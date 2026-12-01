// Build do projeto Kotlin com Gradle (Kotlin DSL). Diz: qual plugin compila Kotlin, de onde baixar
// dependências, qual JDK usar e qual é a classe de entrada para o "gradle run".
plugins {
    kotlin("jvm") version "2.1.0"
    application
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}

application {
    // o arquivo Main.kt vira a classe MainKt
    mainClass.set("br.com.estudos.MainKt")
}
