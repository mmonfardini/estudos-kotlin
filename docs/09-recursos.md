# 09 · Recursos que precisam ser fechados

**Ideia:** arquivo, conexão e stream precisam ser fechados mesmo quando dá erro no meio. Os três têm uma forma de garantir isso sem escrever `finally` à mão.

| | Kotlin | Java | C# |
|---|---|---|---|
| Contrato | `AutoCloseable` / `Closeable` | `AutoCloseable` | `IDisposable` |
| Método que fecha | `close()` | `close()` | `Dispose()` |
| Fechar no fim do bloco | `recurso.use { }` | `try (var r = ...) { }` | `using (var r = ...) { }` |
| Fechar no fim do escopo | não tem | não tem | `using var r = ...;` |
| Vários recursos | `use` aninhado | `try (var a = ...; var b = ...)` | vários `using` |

**O que olhar na saída:** "abriu" e "fechou" aparecem mesmo quando o bloco lança erro.

**Exercício:** grave um CSV de despesas num arquivo temporário e leia de volta somando os valores, fechando o arquivo do jeito de cada linguagem.
