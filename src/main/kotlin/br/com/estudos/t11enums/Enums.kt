package br.com.estudos.t11enums

// Tópico 11: enums.
// Em Kotlin (e Java) o enum é uma classe de verdade: cada valor pode ter campos e métodos. Em C#, o
// enum é só um número com nome, e o comportamento fica em métodos de extensão.

enum class Edital(val nome: String, val prazoMaximoMeses: Int, val reembolsavel: Boolean) {
    FINEP("FINEP Inovacred", 96, true),
    FAPES("FAPES NEC", 24, false),
    EMBRAPII("EMBRAPII", 36, false);       // ";" separa os valores dos membros da classe

    fun aceitaPrazo(meses: Int) = meses in 1..prazoMaximoMeses
}

fun modalidade(e: Edital): String = when (e) {     // sem else: o compilador sabe que são só 3
    Edital.FINEP -> "crédito (devolve com juros)"
    Edital.FAPES -> "subvenção (não devolve)"
    Edital.EMBRAPII -> "cofinanciamento com instituto"
}

fun enums() {
    for (e in Edital.entries) {                     // entries: todos os valores, na ordem declarada
        println("${e.name} (${e.ordinal}): ${e.nome}, até ${e.prazoMaximoMeses} meses, ${modalidade(e)}")
    }
    val lido = Edital.valueOf("FAPES")              // texto -> enum (lança se não existir)
    println("FAPES aceita 36 meses? ${lido.aceitaPrazo(36)}")
    println("Reembolsáveis: ${Edital.entries.filter { it.reembolsavel }}")
    val seguro = Edital.entries.firstOrNull { it.name == "TECNOVA" }   // sem exceção
    println("TECNOVA existe? ${seguro != null}")
}
