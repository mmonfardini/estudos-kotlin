# 13 · Mini projeto: checklist de habilitação

**Ideia:** juntar os tópicos anteriores num caso real: o checklist de documentos de um projeto (como o de um edital de fomento). Documento com data de entrega e validade, situação (ok, pendente, vencido), percentual pronto e se pode submeter.

| Usa | Kotlin | Java | C# |
|---|---|---|---|
| Tipo de dados | `data class Documento` | `record Documento` | `record Documento` |
| Data sem hora | `LocalDate` (java.time) | `LocalDate` | `DateOnly` |
| Pode não ter data | `LocalDate?` | `LocalDate` nulo (ou `Optional`) | `DateOnly?` |
| Situação | `enum class` | `enum` | `enum` |
| Regra ao adicionar | `require` | `IllegalArgumentException` | `ArgumentException` |

**O que olhar no código:** a data de "hoje" entra pelo construtor em vez de ler o relógio. Assim o resultado não muda de um dia para o outro, e o tópico 14 consegue testar.

**Exercício:** acrescente `vencendoEm(dias: Int)`: os documentos que vencem nos próximos N dias, para avisar o cliente antes.
