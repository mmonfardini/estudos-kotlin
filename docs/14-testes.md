# 14 · Testes unitários

**Ideia:** o mesmo checklist do tópico 13 testado nas três linguagens, cada uma com o framework mais comum e a estrutura de pastas que ele espera.

| | Kotlin | Java | C# |
|---|---|---|---|
| Framework | `kotlin.test` sobre JUnit 5 | JUnit 5 (Jupiter) | xUnit |
| Onde fica | `src/test/kotlin` | `src/test/java` | outro projeto: `Estudos.Tests/` |
| Marcar teste | `@Test` | `@Test` | `[Fact]` |
| Comparar | `assertEquals(esperado, atual)` | `assertEquals(esperado, atual)` | `Assert.Equal(esperado, atual)` |
| Esperar exceção | `assertFailsWith<X> { }` | `assertThrows(X.class, () -> ...)` | `Assert.Throws<X>(() => ...)` |
| Rodar | `gradle test` | `mvn test` | `dotnet test Estudos.Tests` |

**O que olhar na estrutura:** em C# o teste é um projeto separado que referencia o principal (`ProjectReference`), e o projeto principal precisa ignorar a pasta dos testes (`Compile Remove`). Em Kotlin e Java o teste fica no mesmo projeto, em `src/test`.

**Exercício:** escreva o teste de `vencendoEm(dias)` (o exercício do tópico 13) antes de implementar, veja falhar e depois faça passar.
