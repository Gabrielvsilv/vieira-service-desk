# Vieira Service Desk

Aplicação Java de console para cadastro de usuários e gerenciamento de chamados de suporte. O projeto pratica orientação a objetos, separação de responsabilidades e testes unitários, com armazenamento de dados em memória durante a execução.

## Funcionalidades implementadas

- Cadastro de usuários com ID sequencial, nome e e-mail.
- Validação de nome e e-mail obrigatórios, formato de e-mail e rejeição de e-mails duplicados, sem diferenciar maiúsculas de minúsculas.
- Abertura de chamados com ID sequencial, título, descrição e solicitante. No menu, o solicitante deve ser um usuário já cadastrado.
- Validação de título, descrição e solicitante obrigatórios.
- Remoção de espaços nas extremidades dos dados ao cadastrar usuários e abrir chamados.
- Rejeição de chamados com o mesmo título para o mesmo solicitante, sem diferenciar maiúsculas de minúsculas no título.
- Listagem de usuários e chamados pelo menu do console.
- Busca por ID nas classes de serviço, utilizada pelo fluxo da aplicação.
- Criação de chamados com status `ABERTO` e alteração para `ABERTO`, `EM_ANDAMENTO`, `RESOLVIDO` ou `FECHADO`.
- Tratamento de entradas numéricas inválidas e exibição de mensagens de validação no console.

## Tecnologias utilizadas

| Tecnologia | Utilização |
| --- | --- |
| Java 21 | Linguagem e versão de compilação definida no `pom.xml` |
| Apache Maven | Gerenciamento de dependências, compilação e execução dos testes |
| JUnit Jupiter 6.0.1 | Testes unitários |
| Maven Compiler Plugin 3.15.0 | Compilação com `release` 21 |
| Maven Surefire Plugin 3.6.0 | Execução dos testes automatizados |

O projeto utiliza classes da biblioteca padrão do Java, como `Scanner`, `List` e `ArrayList`. A codificação configurada no Maven é UTF-8.

## Conceitos praticados

- Orientação a objetos: classes, objetos, construtores, encapsulamento e associação entre chamado e usuário.
- Enumeração para representar os status dos chamados.
- Organização em pacotes e separação entre modelos, serviços e interação com o usuário.
- Coleções para armazenamento em memória e retorno de cópias não modificáveis das listas.
- Validações com condicionais, expressões regulares e tratamento de exceções.
- Estruturas de repetição, `switch` e leitura de dados pelo console.
- Testes unitários com asserções de valores e de exceções esperadas.

## Organização e responsabilidades

O pacote base é `br.com.vieira.servicedesk`.

| Componente | Responsabilidade |
| --- | --- |
| `model` | Representar os dados: `Usuario`, `Chamado` e o enum `StatusChamado`. Um chamado mantém uma referência ao seu solicitante e começa com status `ABERTO`. |
| `service` | Aplicar validações, controlar IDs sequenciais, manter as listas em memória e disponibilizar cadastro, abertura, listagem, busca e alteração de status. Contém `UsuarioService` e `ChamadoService`. |
| `Application` | Classe de entrada com o método `main`. Exibe o menu, lê os dados com `Scanner`, chama os serviços e apresenta os resultados. |
| `test` | Diretório `src/test/java`, com testes das classes de serviço no pacote `br.com.vieira.servicedesk.service`. |

## Estrutura resumida

```text
vieira-service-desk/
├── .gitignore
├── README.md
├── pom.xml
├── docs/
│   └── Arquitetura_Vieira_Service_Desk.pdf
└── src/
    ├── main/
    │   ├── java/br/com/vieira/servicedesk/
    │   │   ├── Application.java
    │   │   ├── model/
    │   │   │   ├── Usuario.java
    │   │   │   ├── Chamado.java
    │   │   │   └── StatusChamado.java
    │   │   └── service/
    │   │       ├── UsuarioService.java
    │   │       └── ChamadoService.java
    │   └── resources/
    └── test/java/br/com/vieira/servicedesk/service/
        ├── UsuarioServiceTest.java
        └── ChamadoServiceTest.java
```

A pasta `target/` é gerada pelo Maven e está ignorada pelo Git.

## Pré-requisitos

- JDK 21 ou superior, com suporte à compilação para Java 21.
- Apache Maven instalado e disponível no terminal pelo comando `mvn`.
- Git para clonar o repositório.
- Acesso à internet na primeira compilação para baixar dependências e plugins ainda não disponíveis no cache local do Maven.

Confira o ambiente:

```shell
java -version
mvn -version
git --version
```

O comando `mvn -version` também informa qual JDK o Maven está utilizando.

## Como clonar o repositório

Substitua `<URL_DO_REPOSITORIO>` pela URL real do repositório:

```shell
git clone <URL_DO_REPOSITORIO> vieira-service-desk
cd vieira-service-desk
```

## Como compilar

Na raiz do projeto, onde está o `pom.xml`, execute:

```shell
mvn clean compile
```

O Maven compila o código principal para `target/classes`, utilizando a configuração de Java 21 do `pom.xml`.

## Como executar a aplicação

Após compilar, execute a classe principal:

```shell
java -cp target/classes br.com.vieira.servicedesk.Application
```

Esse comando utiliza as classes compiladas e não depende de configuração adicional no `pom.xml`.

O menu oferece as opções:

```text
1 - Cadastrar usuário
2 - Abrir chamado
3 - Listar chamados
4 - Listar usuários
5 - Alterar status do chamado
0 - Sair
```

Cadastre um usuário primeiro e utilize o ID exibido para abrir um chamado. A alteração de status também solicita o ID do chamado.

## Como executar os testes

Para limpar os arquivos gerados, compilar o código principal e os testes e executar a suíte:

```shell
mvn clean test
```

Para executar os testes sem a etapa de limpeza:

```shell
mvn test
```

O `pom.xml` declara o JUnit Jupiter como dependência de teste e configura o Maven Surefire Plugin. Os relatórios são gerados em `target/surefire-reports/`.

### Testes automatizados existentes

São nove testes unitários distribuídos em duas classes:

| Classe | Quantidade | Cenários verificados |
| --- | --- | --- |
| `UsuarioServiceTest` | 5 | Cadastro com dados válidos; rejeição de nome vazio; rejeição de e-mail malformado; rejeição de e-mail duplicado com diferenças de maiúsculas e minúsculas; remoção de espaços e rejeição de duplicidade após essa normalização. |
| `ChamadoServiceTest` | 4 | Abertura com ID inicial e status `ABERTO`; rejeição de título vazio; remoção de espaços e rejeição de título duplicado para o mesmo solicitante; alteração de status para `RESOLVIDO`. |

Os testes criam instâncias dos serviços e verificam seus resultados e exceções, sem interação com o menu. A suíte atual não cobre todos os caminhos de validação nem o fluxo interativo de `Application`.

Na validação com `mvn clean test` realizada em 3 de dezembro de 2026, o resultado foi `BUILD SUCCESS`: **9 testes executados, 0 falhas, 0 erros e 0 ignorados**.

## Limitações atuais

- **Os dados ficam armazenados apenas em memória**, em listas mantidas pelos serviços. Ao encerrar a aplicação, usuários e chamados são perdidos; os contadores de IDs reiniciam em uma nova execução.
- A interação acontece pelo terminal.
- O menu não oferece edição ou exclusão de usuários e chamados, nem autenticação ou perfis de acesso.
- A alteração de status aceita qualquer um dos quatro valores definidos, sem regras de transição ou histórico de alterações.
- Não há atribuição de técnicos, prioridade, prazos ou acompanhamento por data.
- A rejeição de título duplicado para o mesmo solicitante também se aplica a chamados resolvidos ou fechados.

## Possíveis evoluções futuras

As ideias abaixo são possibilidades e **ainda não estão implementadas**:

- Adicionar persistência para manter os dados entre execuções.
- Implementar edição, exclusão e filtros de consulta.
- Criar regras de transição de status e histórico dos chamados.
- Adicionar responsáveis técnicos, prioridades e datas de abertura e resolução.
- Implementar autenticação e permissões de acesso.
- Ampliar os testes para outros cenários de validação e para a interação pelo console.

## Autor

Gabriel Vieira Silva
