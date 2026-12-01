# estudos-kotlin

Estudo de **Kotlin** lado a lado com Java, C#: os três repositórios têm **os mesmos exemplos**, com o mesmo domínio (um projeto de inovação, o orçamento e as despesas), para comparar o que muda de uma linguagem para outra. Cada arquivo é comentado em português.

Repositórios irmãos: [estudos-java](https://github.com/mmonfardini/estudos-java) · [estudos-csharp](https://github.com/mmonfardini/estudos-csharp)

## Estrutura do projeto

Build: Gradle (`build.gradle.kts`).

```
estudos-kotlin/
├── build.gradle.kts         build: plugin do Kotlin, JDK 21, classe de entrada
├── settings.gradle.kts      nome do projeto
├── src/main/kotlin/br/com/estudos/
│   ├── Main.kt              ponto de entrada (vira a classe MainKt)
│   ├── t01tipos/Tipos.kt
│   ├── t02nulos/Nulos.kt
│   ├── t03colecoes/Colecoes.kt
│   └── t04classes/Classes.kt
└── docs/                    um guia por tópico, comparando com Java e C#
```
A pasta segue o `package` por convenção (o Kotlin não obriga, o Java obriga).

## Como rodar

```bash
gradle run                     # todos os tópicos
gradle run --args="02 03"      # só os tópicos 02 e 03
```
Precisa de JDK 21 e Gradle 8. No IntelliJ: abrir a pasta e rodar `Main.kt`.

## Tópicos

| # | Tópico | Código | Guia (comparação com as outras duas) |
|---|---|---|---|
| 01 | Tipos e variáveis | `t01`/`T01` | [docs/01-tipos-e-variaveis.md](docs/01-tipos-e-variaveis.md) |
| 02 | Null e opcionais | `t02`/`T02` | [docs/02-null-e-opcionais.md](docs/02-null-e-opcionais.md) |
| 03 | Coleções | `t03`/`T03` | [docs/03-colecoes.md](docs/03-colecoes.md) |
| 04 | Classes e records | `t04`/`T04` | [docs/04-classes-e-records.md](docs/04-classes-e-records.md) |

Próximos: 05 interfaces e herança · 06 generics · 07 exceções · 08 async e concorrência · 09 mini projeto (o mesmo domínio nas três).

## Como estudar

1. Leia o guia do tópico (a tabela de comparação).
2. Abra o mesmo tópico nos três repositórios lado a lado e rode.
3. Faça o exercício do fim do guia **sem olhar a resposta**; depois compare com as outras duas linguagens.
