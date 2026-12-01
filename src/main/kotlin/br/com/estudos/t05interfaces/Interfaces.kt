package br.com.estudos.t05interfaces

// Tópico 05: interfaces.
// Interface é um contrato: diz O QUE a classe sabe fazer, não COMO. Uma classe implementa várias
// interfaces, mas herda de uma classe só. Em Kotlin a interface pode ter propriedade (abstrata) e
// método com corpo (implementação padrão), que a classe pode aceitar ou sobrescrever.

interface Avaliavel {
    val nome: String
    fun nota(): Int                                  // sem corpo: quem implementa é obrigado a escrever
    fun resumo(): String = "$nome: ${nota()}/10"     // com corpo: padrão, dá para sobrescrever
}

interface Pesado {
    val peso: Int
}

// implementa as duas interfaces, separadas por vírgula
class CriterioInovacao(private val ineditoNoBrasil: Boolean) : Avaliavel, Pesado {
    override val nome = "Inovação"
    override val peso = 3
    override fun nota() = if (ineditoNoBrasil) 9 else 6
}

class CriterioImpacto(private val empregosGerados: Int) : Avaliavel, Pesado {
    override val nome = "Impacto"
    override val peso = 2
    override fun nota() = minOf(10, empregosGerados / 5)
    override fun resumo() = "$nome: ${nota()}/10 ($empregosGerados empregos)"   // troca o padrão
}

class CriterioEquipe(private val doutores: Int) : Avaliavel {
    override val nome = "Equipe"
    override fun nota() = if (doutores >= 2) 8 else 5
}

fun interfaces() {
    // a lista é do tipo da interface: cada item pode ser de uma classe diferente
    val criterios: List<Avaliavel> = listOf(CriterioInovacao(true), CriterioImpacto(32), CriterioEquipe(1))
    criterios.forEach { println(it.resumo()) }      // polimorfismo: cada um responde do seu jeito

    // média ponderada só dos critérios que também são Pesado
    var soma = 0
    var pesos = 0
    for (c in criterios) {
        if (c is Pesado) {            // smart cast: dentro do if, c é Avaliavel E Pesado
            soma += c.nota() * c.peso
            pesos += c.peso
        }
    }
    println("Média ponderada (só critérios com peso): %.2f".format(soma.toDouble() / pesos))
}
