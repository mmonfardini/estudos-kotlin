package br.com.estudos

import br.com.estudos.t01tipos.tipos
import br.com.estudos.t02nulos.nulos
import br.com.estudos.t03colecoes.colecoes
import br.com.estudos.t04classes.classes
import br.com.estudos.t05interfaces.interfaces
import br.com.estudos.t06heranca.heranca
import br.com.estudos.t07generics.generics
import br.com.estudos.t08excecoes.excecoes
import br.com.estudos.t09recursos.recursos
import br.com.estudos.t10funcoes.funcoes
import br.com.estudos.t11enums.enums
import br.com.estudos.t12assincrono.assincrono
import br.com.estudos.t13checklist.checklist

// Ponto de entrada. Em Kotlin, main pode ficar solta no arquivo (função de nível superior), sem
// classe em volta: o compilador gera por trás uma classe chamada MainKt (o nome do arquivo + Kt).
// Em Java e em C#, todo código precisa morar dentro de uma classe.
fun main(args: Array<String>) {
    // ::tipos é uma referência à função (não chama, só aponta para ela)
    val topicos = mapOf(
        "01" to ::tipos,
        "02" to ::nulos,
        "03" to ::colecoes,
        "04" to ::classes,
        "05" to ::interfaces,
        "06" to ::heranca,
        "07" to ::generics,
        "08" to ::excecoes,
        "09" to ::recursos,
        "10" to ::funcoes,
        "11" to ::enums,
        "12" to ::assincrono,
        "13" to ::checklist,
    )
    // sem argumento roda todos; com argumento ("02 03") roda só os pedidos
    val escolhidos = if (args.isEmpty()) topicos.keys.toList() else args.toList()
    for (chave in escolhidos) {
        val topico = topicos[chave]
        if (topico == null) {
            println("Tópico $chave não existe")
            continue
        }
        println("=== Tópico $chave ===")
        topico()
        println()
    }
}
