# 12 · Código assíncrono

**Ideia:** esperar rede ou disco sem travar. Os três rodam várias esperas em paralelo e juntam os resultados; a forma muda bastante.

| | Kotlin | Java | C# |
|---|---|---|---|
| Função que espera | `suspend fun` | método que devolve `CompletableFuture<T>` | `async Task<T>` |
| Esperar | chamar direto (dentro de corrotina) | `.join()` / `.get()` | `await` |
| Rodar em paralelo | `async { }` + `awaitAll()` | `supplyAsync(...)` + `allOf` | `Task.WhenAll(...)` |
| Pausa sem travar thread | `delay(300)` | `Thread.sleep` numa thread virtual (Java 21) | `await Task.Delay(300)` |
| Ponte com código normal | `runBlocking { }` | `.join()` | `.GetAwaiter().GetResult()` (ou `async Task Main`) |
| Biblioteca | `kotlinx-coroutines` (dependência) | nativo | nativo |

**O que olhar na saída:** 3 buscas de 300 ms em paralelo terminam em menos de 900 ms; 2 em sequência levam 600 ms ou mais.

**Exercício:** busque os pareceres de 5 projetos em paralelo, mas pare de esperar depois de 1 segundo (`withTimeout`, `orTimeout`, `WaitAsync`).
