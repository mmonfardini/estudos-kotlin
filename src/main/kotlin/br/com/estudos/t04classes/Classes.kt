package br.com.estudos.t04classes

// Tópico 04: classes e data classes.
// O construtor primário fica na própria linha da classe; val/var no parâmetro já cria a propriedade.
// data class gera equals, hashCode, toString, copy e desestruturação (em Java: record; em C#: record).

data class Projeto(val codigo: String, val empresa: String, val valor: Double) {
    // init roda na criação: bom lugar para validar
    init {
        require(valor > 0) { "Valor precisa ser positivo: $valor" }
    }
}

// Classe comum com regra. A lista é privada: quem usa só enxerga adicionar() e total.
class Orcamento(val projeto: Projeto) {
    private val itens = mutableListOf<Pair<String, Double>>()

    // propriedade calculada: o get roda a cada leitura
    val total: Double
        get() = itens.sumOf { it.second }

    fun adicionar(descricao: String, valor: Double) {
        require(valor > 0) { "Valor precisa ser positivo: $valor" }
        itens += descricao to valor          // "a to b" cria um Pair(a, b)
    }

    override fun toString() = "Orcamento(${projeto.codigo}, ${itens.size} itens, total=$total)"
}

fun classes() {
    val horizonte = Projeto("PRJ0101", "Ciclos Horizonte", 2_500_000.0)
    val copia = horizonte.copy(valor = 2_400_000.0)          // copy: muda só um campo
    println(horizonte)                                         // toString gerado
    println("Igual por valor? ${horizonte == Projeto("PRJ0101", "Ciclos Horizonte", 2_500_000.0)}")   // == compara conteúdo
    println("Mesma referência? ${horizonte === Projeto("PRJ0101", "Ciclos Horizonte", 2_500_000.0)}") // === compara referência
    println("Cópia: $copia")

    // desestruturação: vem de graça nas data classes
    val (codigo, empresa) = horizonte
    println("Desestruturado: $codigo / $empresa")

    val orcamento = Orcamento(horizonte)
    orcamento.adicionar("Linha de pintura", 1_200_000.0)
    orcamento.adicionar("Centro de usinagem CNC", 900_000.0)
    println(orcamento)
    try {
        orcamento.adicionar("Erro", -1.0)
    } catch (e: IllegalArgumentException) {
        println("Validação lançou: ${e.message}")
    }
}
