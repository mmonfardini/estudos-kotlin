package br.com.estudos.t06heranca

// Tópico 06: herança e tipos selados.
// Em Kotlin as classes são fechadas por padrão: para herdar, a mãe precisa ser "open" ou "abstract".
// sealed fecha a lista de filhas (todas no mesmo pacote/módulo): o compilador conhece todas e o when
// fica completo sem else. Se alguém criar uma filha nova, todo when que esqueceu dela para de compilar.

sealed class Despesa(val descricao: String, val valor: Double) {
    abstract fun rubrica(): String                                   // cada filha é obrigada a implementar
    open fun detalhe() = "$descricao (R$ %,.2f)".format(valor)       // open: a filha pode trocar
}

class Equipamento(descricao: String, valor: Double, val temRodas: Boolean) : Despesa(descricao, valor) {
    override fun rubrica() = "Equipamentos"
}

class Software(descricao: String, valor: Double, val licenca: Boolean, val meses: Int?) : Despesa(descricao, valor) {
    override fun rubrica() = "Software"
    // super chama a versão da mãe e acrescenta
    override fun detalhe() = super.detalhe() + if (licenca) ", licença de ${meses ?: "?"} meses" else ", aquisição"
}

class Consultoria(descricao: String, valor: Double, val ligadaAInovacao: Boolean) : Despesa(descricao, valor) {
    override fun rubrica() = "Consultoria"
}

// Regras comuns em editais de crédito para inovação: equipamento de movimentação ou com rodas não é apoiado;
// consultoria só se ligada à inovação; licença de software precisa da quantidade de meses.
fun motivoDeRecusa(d: Despesa): String? = when (d) {     // sem else: o sealed garante que cobre todas
    is Equipamento -> if (d.temRodas) "equipamento de movimentação ou com rodas" else null
    is Software -> if (d.licenca && d.meses == null) "licença sem a quantidade de meses" else null
    is Consultoria -> if (!d.ligadaAInovacao) "consultoria de caráter geral" else null
}

fun heranca() {
    val despesas = listOf(
        Equipamento("Linha de pintura eletrostática", 1_200_000.0, temRodas = false),
        Equipamento("Empilhadeira elétrica", 300_000.0, temRodas = true),
        Software("MES", 180_000.0, licenca = true, meses = 24),
        Software("Módulo do ERP", 50_000.0, licenca = true, meses = null),
        Consultoria("Consultoria empresarial", 60_000.0, ligadaAInovacao = false),
        Consultoria("Parametrização da linha de pintura", 80_000.0, ligadaAInovacao = true),
    )
    for (d in despesas) {
        val motivo = motivoDeRecusa(d)
        println("[${d.rubrica()}] ${d.detalhe()}: ${motivo?.let { "NÃO ($it)" } ?: "elegível"}")
    }
    val elegivel = despesas.filter { motivoDeRecusa(it) == null }.sumOf { it.valor }
    println("Total elegível: R$ %,.2f".format(elegivel))
}
