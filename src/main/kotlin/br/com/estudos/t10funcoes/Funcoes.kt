package br.com.estudos.t10funcoes

// Tópico 10: funções como valor.
// Função pode ir numa variável, ser parâmetro e ser devolvida (função de ordem superior).
// O tipo de uma função se escreve (Double) -> Double. Em Java é Function<Double, Double>; em C#, Func.

// recebe uma função como parâmetro
fun aplicar(valor: Double, regra: (Double) -> Double): Double = regra(valor)

// devolve uma função: cada chamada fabrica uma regra de desconto diferente
fun desconto(percentual: Double): (Double) -> Double = { valor -> valor * (1 - percentual / 100) }

fun formatarReais(valor: Double) = "R$ %,.2f".format(valor)

fun funcoes() {
    val contrapartida: (Double) -> Double = { it * 0.10 }      // "it" = o único parâmetro
    println("Contrapartida de 10%: ${formatarReais(aplicar(2_500_000.0, contrapartida))}")

    val menos5 = desconto(5.0)
    println("Com 5% de desconto: ${formatarReais(aplicar(1_000_000.0, menos5))}")

    // composição: uma função depois da outra
    val descontoEContrapartida = { valor: Double -> contrapartida(menos5(valor)) }
    println("Desconto e depois contrapartida: ${formatarReais(descontoEContrapartida(1_000_000.0))}")

    // referência a uma função que já existe
    println(listOf(1_200_000.0, 900_000.0).map(::formatarReais))

    // closure: a lambda lembra da variável de fora e pode mudá-la (em Java, não pode)
    var chamadas = 0
    val contar: () -> Unit = { chamadas++ }
    repeat(3) { contar() }
    println("Chamadas contadas pela closure: $chamadas")
}
