# 02 · Null

**Ideia:** o mesmo problema ("pode não ter valor") resolvido em três níveis de proteção.

| | Kotlin | Java | C# |
|---|---|---|---|
| Diz no tipo que pode ser null | `String?` | `Optional<String>` (convenção) | `string?` (com `Nullable` ligado) |
| Usar sem checar | **erro de compilação** | compila e estoura na execução | **aviso** do compilador |
| Chamar só se tiver valor | `x?.length` | `opt.map(String::length)` | `x?.Length` |
| Valor padrão | `x ?: "padrão"` | `opt.orElse("padrão")` | `x ?? "padrão"` |
| Rodar só se tiver valor | `x?.let { }` | `opt.ifPresent(...)` | `if (x is not null)` |
| Forçar ("confia") | `x!!` | `opt.get()` | `x!` (só cala o aviso) |
| Exceção | `NullPointerException` | `NullPointerException` | `NullReferenceException` |

**O que olhar na saída:** `Tamanho: 15 / null` no Kotlin e no Java, `Tamanho: 15 / ` no C#: null dentro de `$"..."` vira texto vazio.

**Exercício:** escreva `buscarEmpresa(codigo)` que devolve o nome ou nada, e imprima `"Empresa: <nome>"` ou `"Empresa: não cadastrada"` sem nenhum `if`.
