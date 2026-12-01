# 06 · Herança e tipos selados

**Ideia:** herança reaproveita código da classe mãe; o tipo selado fecha a lista de filhas, e o compilador passa a saber todas as opções (o `when`/`switch` fica completo sem `else`).

| | Kotlin | Java | C# |
|---|---|---|---|
| Classe pode ser herdada | só se `open` ou `abstract` | sempre, a menos que `final` | sempre, a menos que `sealed` |
| Hierarquia fechada | `sealed class` | `sealed ... permits` (Java 17+) | não existe (só proibir herança com `sealed`) |
| Método que a filha pode trocar | `open fun` | qualquer método não final | `virtual` |
| Chamar a mãe | `super.detalhe()` | `super.detalhe()` | `base.Detalhe()` |
| Decidir por tipo | `when (d) { is Equipamento -> }` | `switch (d) { case Equipamento e -> }` | `d switch { Equipamento e => }` |
| Precisa de `else`/`default` | não, se for sealed | não, se for sealed | sim, sempre (`_ =>`) |

**Regra de negócio do exemplo:** são regras comuns em editais de crédito para inovação: equipamento de movimentação ou com rodas não é apoiado; consultoria só se ligada à inovação; licença de software precisa dos meses.

**Exercício:** acrescente a despesa `Obra(descricao, valor, percentualDoTotal)` e a regra "obra acima de 30% do total não é elegível". Repare onde o compilador reclama em cada linguagem.
