package br.com.estudos.t01tipos

// Tópico 01: tipos e variáveis.
// val = referência que não muda depois de atribuída (como final em Java); var = pode mudar.
// O tipo é inferido pelo compilador, mas é estático: depois de inferido, não muda nunca.
// Em Kotlin não existe tipo primitivo à parte: Int, Double, Boolean já são os tipos (o compilador
// decide sozinho quando usar o primitivo da JVM por baixo).
fun tipos() {
    val empresa = "Ciclos Horizonte"            // String (inferido)
    val fundacao: Int = 1988            // tipo escrito à mão: opcional quando é óbvio
    var colaboradores = 182             // var: pode receber outro valor, do mesmo tipo
    colaboradores += 10
    val valorProjeto = 2_500_000.00     // Double; o _ só ajuda a ler o número
    val aprovado = false                // Boolean
    val inicial = 'M'                   // Char: aspas simples

    // String template: $variavel ou ${expressão}
    println("$empresa, fundada em $fundacao, tem $colaboradores colaboradores")
    println("Idade da empresa em 2026: ${2026 - fundacao} anos")

    // Conversão é sempre explícita: Int não vira Long sozinho (em Java e C#, alargar é automático).
    val emLong: Long = colaboradores.toLong()
    val deVolta: Int = emLong.toInt()
    val numero = "42".toInt()               // lança NumberFormatException se não for número
    val seguro = "abc".toIntOrNull()        // devolve null em vez de lançar (tópico 02)
    println("long=$emLong, int=$deVolta, de texto=$numero, seguro=$seguro, inicial=$inicial, aprovado=$aprovado")

    // if é expressão: devolve valor. Por isso Kotlin não tem o operador ternário (a ? b : c).
    val porte = if (colaboradores > 250) "grande" else "média"
    // when é o switch do Kotlin, também como expressão; sem argumento, cada ramo é uma condição.
    val faixa = when {
        valorProjeto < 1_000_000 -> "até 1 mi"
        valorProjeto < 5_000_000 -> "de 1 a 5 mi"
        else -> "acima de 5 mi"
    }
    println("Porte: $porte; faixa do projeto: $faixa")

    // when com argumento: compara valores, como o switch de Java e C#
    val tipoEdital = "FINEP"
    val prazoMeses = when (tipoEdital) {
        "FINEP" -> 96
        "FAPES" -> 24
        else -> 12
    }
    println("Prazo máximo ($tipoEdital): $prazoMeses meses")
    println("Valor formatado: R$ %,.2f".format(valorProjeto))
}
