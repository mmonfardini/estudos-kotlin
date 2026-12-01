# 03 · Coleções

**Ideia:** lista, mapa e conjunto existem nos três; o que muda é onde ficam as operações de filtrar e transformar.

| | Kotlin | Java | C# |
|---|---|---|---|
| Lista só leitura | `listOf(...)` | `List.of(...)` | `IReadOnlyList<T>` / `[...]` |
| Lista mutável | `mutableListOf()` | `new ArrayList<>()` | `new List<T>()` |
| Mapa / conjunto | `mapOf`, `setOf` | `Map.of`, `Set.of` | `Dictionary`, `HashSet` |
| Filtrar / transformar | `filter { }`, `map { }` | `stream().filter().map().toList()` | `Where()`, `Select()`, `ToList()` (LINQ) |
| Somar | `sumOf { }` | `mapToDouble(...).sum()` | `Sum(...)` |
| Agrupar | `groupBy { }` | `Collectors.groupingBy` | `GroupBy(...)` |
| Remover por regra | `removeAll { }` | `removeIf(...)` | `RemoveAll(...)` |
| Comparar texto | `==` | `equals` (nunca `==`) | `==` |

**O que olhar no código:** no Java tudo passa por `stream()` e volta com `toList()`/`collect`; no Kotlin as operações estão na própria lista; no C# o LINQ ainda tem a "sintaxe de consulta" (`from d in ... select`), parecida com SQL.

**Exercício:** a partir da lista de despesas, monte o quadro de usos e fontes: total por rubrica, em ordem decrescente de valor, sem a rubrica "Consultoria".
