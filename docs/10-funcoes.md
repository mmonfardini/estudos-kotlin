# 10 · Funções como valor

**Ideia:** função pode ir numa variável, ser parâmetro e ser devolvida por outra função (função de ordem superior). É a base de `filter`, `map` e LINQ.

| | Kotlin | Java | C# |
|---|---|---|---|
| Tipo de função | `(Double) -> Double` | `Function<Double, Double>` | `Func<decimal, decimal>` |
| Sem retorno | `() -> Unit` | `Runnable` / `Consumer<T>` | `Action` / `Action<T>` |
| Lambda | `{ v -> v * 0.1 }` ou `{ it * 0.1 }` | `v -> v * 0.1` | `v => v * 0.1m` |
| Referência a função | `::formatarReais` | `Classe::metodo` | o nome do método |
| Compor | `{ v -> f(g(v)) }` | `g.andThen(f)` | `v => f(g(v))` |
| Closure muda variável de fora | sim | não: precisa ser "efetivamente final" | sim |

**O que olhar no código:** a closure que conta chamadas. Em Java a variável capturada não pode mudar, por isso o contador é um `AtomicInteger`.

**Exercício:** escreva `fun regraDoTeto(teto: Double): (Double) -> Double` que devolve uma função que corta qualquer valor acima do teto, e aplique a uma lista de despesas.
