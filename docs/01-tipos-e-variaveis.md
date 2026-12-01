# 01 · Tipos e variáveis

**Ideia:** os três são de tipagem estática (o tipo é decidido na compilação e não muda), mas cada um deixa você escrever menos de um jeito diferente.

| | Kotlin | Java | C# |
|---|---|---|---|
| Não muda depois de atribuída | `val` | `final` | `const` (compilação) / `readonly` (campo) |
| Pode mudar | `var` | variável comum | variável comum |
| Inferir o tipo | sempre (`val x = 1`) | `var` (só variável local) | `var` (só variável local) |
| Primitivo à parte | não existe | sim: `int` vs `Integer` | tipo de valor (`int`, `decimal`) vs referência |
| Dinheiro | `BigDecimal` | `BigDecimal` | `decimal` nativo |
| Texto com variável | `"$nome"` | `"" + nome` ou `String.format` | `$"{nome}"` |
| Conversão int → long | explícita (`toLong()`) | automática | automática |
| Escolher por condição | `if` é expressão, `when` | ternário `?:`, `switch` com `->` | ternário `?:`, `switch` com padrões |

**O que olhar no código:** o `when` sem argumento do Kotlin e o `switch` com `< 1_000_000m` do C# comparam faixas; o `switch` do Java só compara valores, por isso a faixa ficou em `if/else`.

**Exercício:** some `0.1 + 0.2` em `double` e compare com `0.3` (imprima a soma e o resultado do `==`). Depois faça a mesma conta com `decimal` (C#) ou `BigDecimal` (Java/Kotlin). Por que o `double` erra, e por que isso importa num orçamento?
