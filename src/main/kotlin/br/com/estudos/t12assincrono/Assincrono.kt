package br.com.estudos.t12assincrono

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

// Tópico 12: código assíncrono com corrotinas (biblioteca kotlinx-coroutines, ver build.gradle.kts).
// Uma função "suspend" pode pausar (esperar rede, disco) sem travar a thread. async começa uma tarefa em
// paralelo e await espera o resultado. runBlocking só liga o código normal ao mundo das corrotinas.

suspend fun buscarParecer(codigo: String): String {
    delay(300)                                 // pausa sem travar a thread (Thread.sleep travaria)
    return "$codigo: aprovado"
}

fun assincrono(): Unit = runBlocking {
    val inicio = System.currentTimeMillis()
    val pareceres = listOf("PRJ0101", "PRJ0102", "PRJ0103")
        .map { codigo -> async { buscarParecer(codigo) } }    // as 3 começam juntas
        .awaitAll()                                            // espera todas
    val emParalelo = System.currentTimeMillis() - inicio
    pareceres.forEach { println(it) }
    println("3 buscas de 300 ms em paralelo levaram menos de 900 ms? ${emParalelo < 900}")

    val inicio2 = System.currentTimeMillis()
    for (codigo in listOf("PRJ0101", "PRJ0102")) buscarParecer(codigo)   // uma depois da outra
    println("2 em sequência levaram 600 ms ou mais? ${System.currentTimeMillis() - inicio2 >= 600}")
}
