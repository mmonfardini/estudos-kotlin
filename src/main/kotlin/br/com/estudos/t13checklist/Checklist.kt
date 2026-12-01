package br.com.estudos.t13checklist

import java.time.LocalDate

// Tópico 13: mini projeto. Checklist de habilitação de um projeto (como o de um edital de fomento).
// Junta os tópicos anteriores: data class, null, coleções, enum e exceção. A data de "hoje" entra pelo
// construtor em vez de ler o relógio: o resultado não muda de um dia para o outro e dá para testar.

enum class Situacao { OK, PENDENTE, VENCIDO }

data class Documento(
    val nome: String,
    val obrigatorio: Boolean,
    val entregueEm: LocalDate?,         // null = ainda não entregue
    val validoAte: LocalDate?,          // null = não vence
) {
    fun situacao(hoje: LocalDate): Situacao = when {
        entregueEm == null -> Situacao.PENDENTE
        validoAte != null && validoAte.isBefore(hoje) -> Situacao.VENCIDO
        else -> Situacao.OK
    }
}

class Checklist(private val hoje: LocalDate) {
    private val documentos = mutableListOf<Documento>()

    fun adicionar(documento: Documento) {
        require(documentos.none { it.nome.equals(documento.nome, ignoreCase = true) }) {
            "Documento repetido: ${documento.nome}"
        }
        documentos += documento
    }

    fun pendencias(): List<String> = documentos
        .filter { it.obrigatorio && it.situacao(hoje) != Situacao.OK }
        .map { "${it.nome} (${it.situacao(hoje)})" }

    fun percentualPronto(): Int {
        val obrigatorios = documentos.filter { it.obrigatorio }
        if (obrigatorios.isEmpty()) return 100
        return obrigatorios.count { it.situacao(hoje) == Situacao.OK } * 100 / obrigatorios.size
    }

    fun podeSubmeter() = pendencias().isEmpty()
}

fun checklist() {
    val c = Checklist(hoje = LocalDate.of(2026, 11, 30))
    c.adicionar(Documento("CND Federal", true, LocalDate.of(2026, 10, 1), LocalDate.of(2027, 3, 30)))
    c.adicionar(Documento("FGTS", true, LocalDate.of(2026, 9, 1), LocalDate.of(2026, 11, 15)))
    c.adicionar(Documento("Balanço 2025", true, null, null))
    c.adicionar(Documento("Carta de apoio", false, null, null))
    println("Pronto: ${c.percentualPronto()}%")
    println("Pendências: ${c.pendencias()}")
    println("Pode submeter? ${c.podeSubmeter()}")
    try {
        c.adicionar(Documento("cnd federal", true, null, null))
    } catch (e: IllegalArgumentException) {
        println("Recusado: ${e.message}")
    }
}
