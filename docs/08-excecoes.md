# 08 · Exceções

**Ideia:** os três lançam e capturam exceções do mesmo jeito; a diferença grande é a exceção "checada" do Java.

| | Kotlin | Java | C# |
|---|---|---|---|
| Exceção própria | `class X : Exception(msg)` | `class X extends Exception` | `class X : Exception` |
| Checada (obrigado a tratar ou declarar) | não existe | sim: tudo que estende `Exception` e não `RuntimeException` | não existe |
| Declarar que lança | não precisa (`@Throws` só para Java ler) | `throws X` na assinatura | não precisa |
| try como expressão | sim: `val x = try { } catch { }` | não | não |
| Capturar só se | `catch` + `if` dentro | `catch` + `if` dentro | `catch (X e) when (condição)` |
| Erro vira valor | `runCatching { }` (Result) | não tem nativo | não tem nativo |
| `finally` | sim | sim | sim |

**Exercício:** crie `PrazoInvalidoException` e lance quando uma meta tiver prazo acima de 96 meses. Em Java, faça uma versão checada e uma não checada e compare quem é obrigado a mudar.
