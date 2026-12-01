package br.com.estudos.t03colecoes

// Tópico 03: coleções.
// listOf/mapOf/setOf criam coleções só de leitura; mutableListOf/mutableMapOf permitem mudar.
// filter/map/sumOf rodam direto na coleção e devolvem uma coleção NOVA (a original não muda).
// Em Java o mesmo se faz com Stream; em C#, com LINQ.

// data class: uma linha para um tipo com campos (tópico 04)
data class Despesa(val rubrica: String, val descricao: String, val valor: Double)

fun colecoes() {
    val despesas = listOf(
        Despesa("Equipamentos", "Linha de pintura eletrostática", 1_200_000.0),
        Despesa("Equipamentos", "Centro de usinagem CNC", 900_000.0),
        Despesa("Software", "Licença do MES (24 meses)", 180_000.0),
        Despesa("Consultoria", "Consultoria empresarial", 60_000.0),
        Despesa("Obras", "Adequação do galpão", 150_000.0),
    )

    // filter + map: "it" é cada item
    val equipamentos = despesas.filter { it.rubrica == "Equipamentos" }.map { it.descricao }
    println("Equipamentos: $equipamentos")

    // soma e agrupamento: groupBy devolve Map<String, List<Despesa>>
    val total = despesas.sumOf { it.valor }
    val porRubrica: Map<String, Double> =
        despesas.groupBy { it.rubrica }.mapValues { (_, itens) -> itens.sumOf { it.valor } }
    println("Total: $total")
    porRubrica.forEach { (rubrica, soma) -> println("  $rubrica: $soma") }

    // any / all / count respondem perguntas sobre a lista
    println("Tem consultoria? ${despesas.any { it.rubrica == "Consultoria" }}")

    // cópia mutável: a regra do edital não apoia consultoria empresarial
    val ajustadas = despesas.toMutableList()
    ajustadas.removeAll { it.rubrica == "Consultoria" }
    println("Depois do ajuste: ${ajustadas.size} itens, total ${ajustadas.sumOf { it.valor }}")

    // Set não repete; Map acessa por chave
    val rubricas: Set<String> = despesas.map { it.rubrica }.toSet()
    val porDescricao: Map<String, Double> = despesas.associate { it.descricao to it.valor }
    println("Rubricas: $rubricas")
    println("Valor da usinagem: ${porDescricao["Centro de usinagem CNC"]}")

    // ordenar sem mudar a original
    val maiores = despesas.sortedByDescending { it.valor }.take(2).map { it.descricao }
    println("Duas maiores: $maiores")
}
