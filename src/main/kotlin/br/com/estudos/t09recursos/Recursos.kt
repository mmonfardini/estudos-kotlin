package br.com.estudos.t09recursos

import java.io.File

// Tópico 09: recursos que precisam ser fechados (arquivo, conexão, stream).
// use { } fecha o recurso no fim do bloco, mesmo se der erro no meio. É o try-with-resources do Java e
// o using do C#. Funciona com qualquer classe que implemente AutoCloseable.

class ConexaoDrive(private val pasta: String) : AutoCloseable {
    init {
        println("  abriu conexão com $pasta")
    }

    fun listar(): List<String> = listOf("Formulário V3.pdf", "Orçamento.xlsx")

    override fun close() = println("  fechou conexão com $pasta")
}

fun recursos() {
    ConexaoDrive("Ciclos Horizonte").use { conexao ->
        println("  arquivos: ${conexao.listar()}")
    }

    // erro no meio: o close roda antes do catch
    try {
        ConexaoDrive("Borealis Software").use { error("falha no meio da leitura") }
    } catch (e: IllegalStateException) {
        println("  erro tratado: ${e.message}")
    }

    // arquivo de verdade: escreve, lê linha a linha (o leitor fecha sozinho no fim do use) e apaga
    val arquivo = File.createTempFile("estudos", ".csv")
    arquivo.writeText("PRJ0101;Ciclos Horizonte\nPRJ0102;Aurora Têxtil\n")
    arquivo.bufferedReader().use { leitor ->
        leitor.lineSequence().forEach { println("  linha: $it") }
    }
    println("  apagou o temporário? ${arquivo.delete()}")
}
