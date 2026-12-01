# 04 · Classes e records

**Ideia:** um tipo "só com dados" (projeto, despesa) tem uma forma curta nos três; um tipo com regra continua sendo uma classe comum.

| | Kotlin | Java | C# |
|---|---|---|---|
| Tipo só de dados | `data class` | `record` (Java 16+) | `record` |
| Ler um campo | `p.codigo` (propriedade) | `p.codigo()` (método) | `p.Codigo` (propriedade) |
| Cópia mudando um campo | `p.copy(valor = 1.0)` | à mão (`comValor`) | `p with { Valor = 1m }` |
| Comparar conteúdo | `==` | `equals` | `==` (em record) |
| Comparar referência | `===` | `==` | `ReferenceEquals` |
| Validar ao criar | `init { require(...) }` | construtor compacto | inicializador da propriedade |
| Propriedade calculada | `val total get() = ...` | método `getTotal()` | `decimal Total => ...` |
| Desestruturar | `val (a, b) = p` | não tem (só acessores) | `var (a, b, _) = p` |

**O que olhar no código:** `==` em Java compara referência; em Kotlin e C# (record) compara conteúdo. É a pegadinha número 1 de quem troca de linguagem.

**Exercício:** crie o tipo `Meta(numero, descricao, prazoMeses)` com validação de prazo entre 1 e 96 meses, e uma classe `Cronograma` que só aceita metas com número que ainda não existe.
