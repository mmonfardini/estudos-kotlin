# 05 · Interfaces

**Ideia:** interface é um contrato (o que a classe sabe fazer). Uma classe implementa várias interfaces, mas herda de uma classe só. Nos três, a interface pode ter método com corpo (implementação padrão).

| | Kotlin | Java | C# |
|---|---|---|---|
| Declarar | `interface Avaliavel` | `interface Avaliavel` | `interface IAvaliavel` (prefixo I é convenção) |
| Implementar | `class X : Avaliavel` | `class X implements Avaliavel` | `class X : IAvaliavel` |
| Método com corpo | direto na interface | `default` (Java 8+) | corpo na interface (C# 8+), só visível pelo tipo da interface |
| Propriedade na interface | `val nome: String` | não tem (método `nome()`) | `string Nome { get; }` |
| Testar e converter | `if (c is Pesado)` (smart cast) | `if (c instanceof Pesado p)` | `if (c is IPesado p)` |
| Sobrescrever | `override` obrigatório | `@Override` (opcional, recomendado) | sem palavra para interface; `override` só em classe |

**Exercício:** crie a interface `Exportavel` com `fun exportar(): String` e faça dois critérios exportarem em formatos diferentes (CSV e texto).
