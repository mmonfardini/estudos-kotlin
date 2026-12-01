# 07 · Generics

**Ideia:** um tipo que quem usa escolhe (`Resultado<Double>`, `Pagina<String>`), sem perder a checagem do compilador e sem cast.

| | Kotlin | Java | C# |
|---|---|---|---|
| Classe genérica | `class Pagina<T>` | `class Pagina<T>` | `class Pagina<T>` |
| Restrição | `<T : Comparable<T>>` | `<T extends Comparable<T>>` | `where T : IComparable<T>` |
| Tipo "nenhum valor" | `Nothing` (serve para qualquer T) | não tem | não tem |
| Em tempo de execução | apagado (como Java) | apagado (type erasure) | guardado (`typeof(T)` funciona) |
| Tipos primitivos no T | sim (Int) | não: `List<Integer>`, nunca `List<int>` | sim, sem custo de boxing |

**O que olhar no código:** `Resultado.Erro` no Kotlin é `Resultado<Nothing>` e serve para qualquer `Resultado<T>`; em Java e C# o `Erro<T>` precisa repetir o tipo.

**Exercício:** escreva `fun <T> primeiroOuPadrao(itens: List<T>, padrao: T): T` (e o equivalente nas outras duas) e use com uma lista de projetos vazia.
