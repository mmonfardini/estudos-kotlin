package br.com.estudos.t07generics

// Tópico 07: generics.
// <T> é um tipo que quem usa escolhe: a mesma classe serve para Resultado<Double>, Resultado<String>...
// sem perder a checagem do compilador e sem cast. "out T" diz que a classe só PRODUZ T (covariância):
// por isso um Resultado<Nothing> serve onde se espera qualquer Resultado<T>.

sealed class Resultado<out T> {
    data class Ok<T>(val valor: T) : Resultado<T>()
    data class Erro(val motivo: String) : Resultado<Nothing>()    // Nothing: o tipo "sem valor nenhum"
}

// "1.200.000,50" (formato brasileiro) vira 1200000.5, ou um Erro explicando por quê
fun lerValor(texto: String): Resultado<Double> {
    val numero = texto.replace(".", "").replace(",", ".").toDoubleOrNull()
    return if (numero != null) Resultado.Ok(numero) else Resultado.Erro("valor inválido: '$texto'")
}

// função genérica com restrição: T precisa saber se comparar (compareTo)
fun <T : Comparable<T>> maior(itens: List<T>): T? {
    if (itens.isEmpty()) return null
    var maior = itens[0]
    for (item in itens) if (item > maior) maior = item   // ">" chama compareTo por baixo
    return maior
}

// classe genérica: pagina qualquer lista
class Pagina<T>(private val itens: List<T>, private val tamanho: Int) {
    val total: Int get() = (itens.size + tamanho - 1) / tamanho
    fun pagina(n: Int): List<T> = itens.drop((n - 1) * tamanho).take(tamanho)
}

fun generics() {
    for (texto in listOf("1.200.000,50", "abc")) {
        when (val r = lerValor(texto)) {
            is Resultado.Ok -> println("Ok: ${r.valor}")
            is Resultado.Erro -> println("Erro: ${r.motivo}")
        }
    }
    println("Maior valor: ${maior(listOf(900_000.0, 1_200_000.0, 180_000.0))}")
    println("Maior código: ${maior(listOf("PRJ0101", "PRJ0102", "PRJ0103"))}")
    println("Lista vazia: ${maior(emptyList<Int>())}")
    val projetos = Pagina(listOf("Ciclos Horizonte", "Borealis Software", "Cerrado Alimentos", "Delta Cerâmica", "Equinócio Energia"), 2)
    println("Páginas: ${projetos.total}; página 2: ${projetos.pagina(2)}; página 3: ${projetos.pagina(3)}")
}
