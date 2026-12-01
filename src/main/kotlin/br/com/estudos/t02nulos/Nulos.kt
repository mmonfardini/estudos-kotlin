package br.com.estudos.t02nulos

// Tópico 02: null.
// Em Kotlin o tipo diz se aceita null: String nunca é null; String? pode ser.
// O compilador obriga a tratar o null antes de usar: o NullPointerException do Java vira erro de
// compilação. É a maior diferença prática entre Kotlin e Java.

private val editais = mapOf("PRJ0101" to "FINEP Inovacred", "PRJ0102" to "Tecnova III")

// o "?" no tipo de retorno avisa quem chama: pode não ter edital
fun buscarEdital(codigo: String): String? = editais[codigo]

fun nulos() {
    val achado: String? = buscarEdital("PRJ0101")
    val faltando: String? = buscarEdital("PRJ0000")

    // ?. (safe call) chama só se não for null; senão o resultado inteiro é null
    println("Tamanho: ${achado?.length} / ${faltando?.length}")

    // ?: (Elvis) dá um valor padrão quando é null
    val edital = faltando ?: "sem edital"
    println("Edital: $edital")

    // smart cast: dentro do if, o compilador sabe que não é null e libera o uso direto
    if (achado != null) {
        println("Maiúsculo: ${achado.uppercase()}")
    }

    // let: roda o bloco só quando não é null; "it" é o valor
    faltando?.let { println("Nunca imprime: $it") }
    achado?.let { println("Com let: $it") }

    // !! força: "eu garanto que não é null". Se for, lança NullPointerException. Evite.
    try {
        println(faltando!!.length)
    } catch (e: NullPointerException) {
        println("!! em null lançou ${e.javaClass.simpleName}")
    }
}
