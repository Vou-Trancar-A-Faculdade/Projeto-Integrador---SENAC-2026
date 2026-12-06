# Sistema de Cadastro de Clientes e Contatos

Projeto Integrador desenvolvido em **Java Console**, utilizando matrizes bidimensionais (`String[][]`) para armazenamento de dados em memória.

O projeto trabalha com redimensionamento manual de matrizes, organização em funções e comparação de textos caractere por caractere. Conforme as regras da atividade, não utiliza coleções (`ArrayList`, `List` e `Map`) nem classes de entidade para representar clientes e contatos.

## 📋 Sobre o sistema

O sistema permite cadastrar clientes e gerenciar seus canais de comunicação, como telefone, WhatsApp, e-mail, Instagram, site e LinkedIn.

A relação entre clientes e contatos é de **um para muitos (1:N)**. Cada cliente pode possuir vários contatos, e cada contato fica vinculado a um cliente.

### Principais funcionalidades

- **CRUD de clientes** com inclusão, listagem, consulta por código, alteração e exclusão.
- **Código automático** gerado a partir do maior código cadastrado mais um.
- **Exclusão em cascata**, removendo o cliente e todos os seus contatos vinculados.
- **Ordenação alfabética manual** dos clientes por nome, utilizando Bubble Sort.
- **CRUD de contatos** com validação da existência do cliente antes do cadastro.
- **Listagem geral de contatos** com o nome do cliente, obtido por um cruzamento manual entre as matrizes.
- **Listagem de contatos por cliente**.
- **Relatórios gerenciais** com totais, média de contatos por cliente e quantidade de clientes sem contato.
- **Tabelas com colunas alinhadas** para apresentação dos registros.
- **Matrizes dinâmicas**, recriadas com uma linha a mais nas inclusões ou uma linha a menos nas exclusões.
- **Carga de dados de teste por CSV**, com conferência das colunas e dos vínculos entre clientes e contatos.

## 🚀 Como compilar e executar

### Pré-requisitos

- Java JDK 8 ou superior.
- Comandos `java` e `javac` configurados no terminal.

### Passo a passo

1. Clone o repositório ou baixe os arquivos do projeto.

   ```bash
   git clone https://github.com/Vou-Trancar-A-Faculdade/Projeto-Integrador---SENAC-2026.git
   cd Projeto-Integrador---SENAC-2026
   ```

2. Na pasta que contém o arquivo `Main.java`, compile o programa.

   ```bash
   javac -encoding UTF-8 Main.java
   ```

3. Execute o sistema.

   ```bash
   java Main
   ```

4. Para carregar a base fornecida, escolha **4 - Carregar dados de teste (CSV)** no menu principal.

### Dados de teste (CSV)

Mantenha `Main.java`, [clientes.csv](clientes.csv) e [contatos.csv](contatos.csv) na mesma pasta. Execute `java Main` a partir dessa pasta, pois o programa procura os CSVs na pasta de trabalho da execução.

- `clientes.csv`: 20 clientes, com 8 colunas por registro.
- `contatos.csv`: 30 contatos, com 5 colunas por registro.
- Os arquivos usam UTF-8, vírgula como separador e uma linha de cabeçalho, ignorada na carga.

A opção 4 substitui os dados da sessão pelos registros dos CSVs. Cadastros, alterações e exclusões acontecem nas matrizes em memória e não modificam os arquivos. Se a carga falhar, os dados que já estavam na sessão são mantidos.

## 🧭 Menus do sistema

### Menu principal

```text
1 - Gerenciar clientes
2 - Gerenciar contatos
3 - Relatórios
4 - Carregar dados de teste (CSV)
0 - Sair
```

### Menu de clientes

```text
1 - Incluir cliente
2 - Listar clientes
3 - Consultar cliente por código
4 - Alterar cliente
5 - Apagar cliente e seus contatos
6 - Ordenar por nome
0 - Voltar
```

### Menu de contatos

```text
1 - Incluir contato
2 - Listar contatos de todos os clientes
3 - Listar contatos de um cliente
4 - Alterar contato
5 - Apagar contato
0 - Voltar
```

### Menu de relatórios

```text
1 - Clientes e total de contatos
2 - Sumarização de dados
0 - Voltar
```

## 🗂️ Estrutura das matrizes

As matrizes são inicializadas no método `main` com zero linhas e passadas por parâmetro entre as funções.

```java
String[][] clientes = new String[0][8];
String[][] contatos = new String[0][5];
```

Cada linha representa um registro, e cada coluna armazena uma informação desse registro.

### Matriz `clientes`

| Índice | Campo | Descrição |
|---|---|---|
| `[0]` | Código | Identificador gerado automaticamente pelo maior código existente mais um |
| `[1]` | Nome | Nome completo ou razão social do cliente |
| `[2]` | CPF/CNPJ | Documento do cliente |
| `[3]` | Data de nascimento | Data no formato `DD/MM/AAAA` |
| `[4]` | Sexo | Identificação por `M` ou `F` |
| `[5]` | Cidade | Município do cliente |
| `[6]` | Estado | Sigla da UF, como `SP` ou `MG` |
| `[7]` | Status | Situação do cadastro, como `ATIVO` ou `INATIVO` |

### Matriz `contatos`

| Índice | Campo | Descrição |
|---|---|---|
| `[0]` | Código do contato | Identificador gerado automaticamente pelo maior código existente mais um |
| `[1]` | Código do cliente | Referência ao código armazenado na coluna `[0]` da matriz `clientes` |
| `[2]` | Tipo | Categoria do contato, como telefone, WhatsApp, e-mail ou Instagram |
| `[3]` | Valor | Número, endereço ou nome de usuário do contato |
| `[4]` | Status | Situação do contato, definido como `ATIVO` no cadastro |

## ⚙️ Funções implementadas

### Clientes

| Função | Responsabilidade |
|---|---|
| `aumentarMatrizClientes(String[][] clientes)` | Cria uma matriz com uma linha a mais e copia os clientes existentes |
| `incluirCliente(String[][] clientes, Scanner sc)` | Lê os dados, gera o código automático e cadastra o cliente |
| `listarClientesTabela(String[][] clientes)` | Exibe os clientes em uma tabela com colunas alinhadas |
| `buscarClientePorCodigo(String[][] clientes, String codigo)` | Retorna o índice do cliente encontrado ou `-1` |
| `consultarCliente(String[][] clientes, Scanner sc)` | Busca e exibe um cliente pelo código |
| `alterarCliente(String[][] clientes, Scanner sc)` | Atualiza os dados do cliente mantendo seu código |
| `selecionarClienteParaApagar(String[][] clientes, Scanner sc)` | Seleciona o cliente e solicita confirmação da exclusão |
| `apagarCliente(String[][] clientes, String codigo)` | Remove o cliente da matriz |
| `apagarContatosDoCliente(String[][] contatos, String codCliente)` | Remove todos os contatos vinculados ao cliente excluído |
| `ordenarClientesPorNome(String[][] clientes)` | Ordena os clientes por nome utilizando Bubble Sort e comparação manual |

### Contatos

| Função | Responsabilidade |
|---|---|
| `aumentarMatrizContatos(String[][] contatos)` | Cria uma matriz com uma linha a mais e copia os contatos existentes |
| `incluirContato(String[][] contatos, String[][] clientes, Scanner sc)` | Verifica a existência do cliente e cadastra o contato |
| `listarContatosTabela(String[][] contatos, String[][] clientes)` | Exibe todos os contatos com o nome do cliente correspondente |
| `listarContatosPorCliente(String[][] contatos, String[][] clientes, Scanner sc)` | Exibe os contatos de um cliente específico |
| `buscarContatoPorCodigo(String[][] contatos, String codigo)` | Retorna o índice do contato encontrado ou `-1` |
| `alterarContato(String[][] contatos, String[][] clientes, Scanner sc)` | Atualiza o tipo e o valor de um contato |
| `apagarContato(String[][] contatos, String[][] clientes, Scanner sc)` | Exclui um contato após confirmação |

### Auxiliares e formatação

| Função | Responsabilidade |
|---|---|
| `compararNomeCharPorChar(String a, String b)` | Compara textos manualmente utilizando `charAt()` e `toUpperCase()` |
| `trocarLinhas(String[][] m, int i, int j)` | Troca duas linhas de posição em uma matriz |
| `copiarLinha(String[] origem, String[] destino)` | Copia os valores de um vetor para outro |
| `limparLinha(String[] linha)` | Preenche as posições de uma linha com texto vazio |
| `removerLinha(String[][] m, int indice)` | Cria uma matriz com uma linha a menos, omitindo o registro removido |
| `carregarCSV(String arquivo, int colunas)` | Lê um CSV em UTF-8, ignora o cabeçalho e valida o número de campos antes de retornar a matriz |
| `cabecalhoClientes()` | Imprime o cabeçalho da tabela de clientes |
| `linhaCliente(String[] cliente)` | Imprime os dados de um cliente em uma linha da tabela |
| `cabecalhoContatos()` | Imprime o cabeçalho da tabela de contatos com o nome do cliente |
| `linhaContato(String[] contato, String nomeCliente)` | Imprime um contato com o nome do cliente vinculado |
| `cabecalhoContatoSimples()` | Imprime o cabeçalho da tabela simplificada de contatos |
| `linhaContatoSimples(String[] contato)` | Imprime os dados do contato na tabela simplificada |

### Menus

| Função | Responsabilidade |
|---|---|
| `exibirMenuPrincipal(Scanner sc)` | Exibe o menu principal e retorna a opção escolhida |
| `exibirMenuClientes(Scanner sc)` | Exibe o menu de clientes e retorna a opção escolhida |
| `exibirMenuContatos(Scanner sc)` | Exibe o menu de contatos e retorna a opção escolhida |
| `exibirMenuRelatorios(Scanner sc)` | Exibe o menu de relatórios e retorna a opção escolhida |

### Relatórios

| Função | Responsabilidade |
|---|---|
| `relatorioClientesComTotalContatos(String[][] clientes, String[][] contatos)` | Exibe a quantidade de contatos de cada cliente e os totais gerais |
| `relatorioSumarizacao(String[][] clientes, String[][] contatos)` | Exibe o total de clientes, o total de contatos, a média de contatos por cliente e a quantidade de clientes sem contato |

## 👥 Integrantes e divisão de tarefas

| Integrante | Responsabilidades |
|---|---|
| **Matheus** | Comparação manual de nomes, troca de linhas, ordenação alfabética, exclusão em cascata, método `main` e integração final |
| **Kaiky** | Administração do repositório GitHub, crescimento da matriz de clientes, inclusão de clientes e contatos e implementação dos relatórios |
| **João** | Buscas por código, remoção de linhas, alteração de clientes e contatos e exclusão de contatos |
| **Gustavo** | Limpeza de linhas, formatação e listagem de clientes, listagem de contatos por cliente e plano de testes |
| **Geovanna** | Crescimento da matriz de contatos, formatação e listagem geral de contatos, documentação `README.md` e apresentação |
| **Eduardo** | Gestão do quadro Trello, cópia de linhas, implementação dos quatro menus e consulta de clientes |
