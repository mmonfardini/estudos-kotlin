package br.com.estudos.t08excecoes

// Tópico 08: exceções.
// Kotlin não tem exceção "checada": nenhuma função é obrigada a declarar ou tratar o que lança (em Java,
// sim). try é expressão (devolve valor) e runCatching transforma o erro em valor (Result).

class OrcamentoInvalidoException(val rubrica: String, mensagem: String) : Exception(mensagem)

private val tetos = mapOf("Obras" to 30.0, "Equipamentos" to 70.0)

fun validarRubrica(rubrica: String, percentual: Double) {
    val teto = tetos[rubrica] ?: return            // rubrica sem teto: nada a validar
    if (percentual > teto) {
        throw OrcamentoInvalidoException(rubrica, "$rubrica com $percentual% passa do teto de $teto%")
    }
}

fun excecoes() {
    for ((rubrica, percentual) in listOf("Obras" to 25.0, "Obras" to 35.0, "Software" to 90.0)) {
        try {
            validarRubrica(rubrica, percentual)
            println("$rubrica $percentual%: ok")
        } catch (e: OrcamentoInvalidoException) {
            println("Recusado (${e.rubrica}): ${e.message}")
        } finally {
            println("  conferido: $rubrica")          // finally roda sempre, com ou sem erro
        }
    }

    // try como expressão: o valor do bloco que terminou
    val prazo = try {
        "96 meses".substringBefore(" ").toInt()
    } catch (e: NumberFormatException) {
        0
    }
    println("Prazo lido: $prazo")

    // runCatching: o erro vira um valor do tipo Result, sem try/catch
    val r = runCatching { validarRubrica("Equipamentos", 80.0) }
    println("runCatching: sucesso=${r.isSuccess}, erro=${r.exceptionOrNull()?.message}")
}
