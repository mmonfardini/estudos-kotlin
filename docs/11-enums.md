# 11 · Enums

**Ideia:** um conjunto fechado de valores com nome. Em Kotlin e Java o enum é uma classe de verdade (tem campo e método); em C# é só um número com nome, e o comportamento vai em métodos de extensão.

| | Kotlin | Java | C# |
|---|---|---|---|
| Declarar | `enum class Edital(val prazo: Int)` | `enum Edital { FINEP(96); ... }` | `enum Edital { Finep, Fapes }` |
| Campo e método | sim | sim | não: usa `static class` com extensão |
| Todos os valores | `Edital.entries` | `Edital.values()` | `Enum.GetValues<Edital>()` |
| De texto para enum | `Edital.valueOf("FINEP")` | `Edital.valueOf("FINEP")` | `Enum.Parse<Edital>("Finep")` |
| `when`/`switch` completo | sem `else` | sem `default` (switch expression) | precisa de `_ =>` |
| Mapa por enum | `EnumMap` (da JVM) | `EnumMap` | `Dictionary` |

**Exercício:** acrescente o edital `TECNOVA` com prazo de 24 meses e não reembolsável, e veja quantos lugares cada linguagem obriga você a mudar.
