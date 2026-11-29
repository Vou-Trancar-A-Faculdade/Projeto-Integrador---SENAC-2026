Sistema de Cadastro de Clientes e Contatos
Projeto Integrador desenvolvido em Java (Console) utilizando matrizes bidimensionais (String[][]) como estrutura principal de armazenamento em memória, sem uso de coleções (ArrayList, List, Map) ou orientação a objetos para entidades.

📋 Sobre o Sistema
O sistema simula um gerenciador empresarial com relacionamento 1 para muitos (1:N) entre Clientes e Contatos (um cliente pode possuir vários contatos, como Telefone, WhatsApp, E-mail, Instagram, Site, etc.).
Principais Funcionalidades
CRUD Completo de Clientes: Inclusão com código sequencial automático, listagem alinhada em tabela, consulta por código, alteração de dados, exclusão em cascata (remove o cliente e todos os seus contatos vinculados) e ordenação alfabética manual por nome (Bubble Sort).
CRUD Completo de Contatos: Inclusão vinculada a um cliente existente, listagem geral com JOIN manual (exibindo o nome do cliente), listagem filtrada por cliente, alteração de tipo/valor e exclusão.
Relatórios Gerenciais: Listagem de clientes com o total de contatos de cada um e sumarização geral de dados (totais, média de contatos por cliente e clientes sem contato).
Matrizes Dinâmicas: Redimensionamento exato a cada inclusão (+1 linha) ou exclusão (-1 linha).

🚀 Como Compilar e Executar
Pré-requisitos
Java JDK (versão 8 ou superior) instalado e configurado no terminal.
Passo a passo
Clone o repositório ou baixe os arquivos do projeto:
git clone <URL_DO_REPOSITORIO>
cd <PASTA_DO_PROJETO>
Compile o arquivo principal:
javac Main.java
Execute o programa:
java Main

🧭 Menus do Sistema
Menu Principal
1 - Gerenciar clientes
2 - Gerenciar contatos
3 - Relatórios
0 - Sair
Menu de Clientes
1 - Incluir cliente
2 - Listar clientes (todos os clientes)
3 - Consultar cliente por código
4 - Alterar cliente
5 - Apagar cliente (exclui também seus contatos)
6 - Ordenar por nome
0 - Voltar
Menu de Contatos
1 - Incluir contato
2 - Listar contatos (todos os clientes)
3 - Listar contatos de um cliente
4 - Alterar contato
5 - Apagar contato
0 - Voltar
Menu de Relatórios
1 - Clientes e total de contatos
2 - Sumarização de dados
0 - Voltar

🗂️ Estrutura das Matrizes
As matrizes são inicializadas no método main com 0 linhas (new String[0][8] e new String[0][5]) e repassadas por parâmetro entre as funções.
Matriz clientes (8 colunas)
Índice
Campo
Descrição
[0]
Código
Identificador único gerado automaticamente (maior código + 1)
[1]
Nome
Nome completo ou razão social do cliente
[2]
CPF/CNPJ
Documento do cliente
[3]
Data de nascimento
Data no formato DD/MM/AAAA
[4]
Sexo
M ou F
[5]
Cidade
Município do cliente
[6]
Estado
Sigla da UF (ex.: SP, MG)
[7]
Status
Situação do cadastro (ATIVO / INATIVO)

Matriz contatos (5 colunas)
Índice
Campo
Descrição
[0]
Código contato
Identificador único gerado automaticamente (maior código + 1)
[1]
Código cliente
Chave estrangeira referente à coluna [0] da matriz clientes
[2]
Tipo
Categoria do contato (Telefone, WhatsApp, Email, Instagram, etc.)
[3]
Valor
Número, endereço ou usuário do contato
[4]
Status
Situação do contato (ATIVO por padrão)


⚙️ Lista de Funções Implementadas
Clientes
aumentarMatrizClientes(String[][] clientes) — Cria uma nova matriz de clientes com +1 linha e copia os registros.
incluirCliente(String[][] clientes, Scanner sc) — Lê os dados, gera o código sequencial e insere o cliente.
listarClientesTabela(String[][] clientes) — Exibe todos os clientes em formato de tabela alinhada.
buscarClientePorCodigo(String[][] clientes, String codigo) — Retorna o índice da linha do cliente ou -1.
consultarCliente(String[][] clientes, Scanner sc) — Busca e exibe um cliente específico pelo código.
alterarCliente(String[][] clientes, Scanner sc) — Atualiza os dados de um cliente mantendo seu código original.
selecionarClienteParaApagar(String[][] clientes, Scanner sc) — Exibe o cliente escolhido e solicita confirmação (S/N).
apagarCliente(String[][] clientes, String codigo) — Remove o cliente da matriz.
apagarContatosDoCliente(String[][] contatos, String codCliente) — Remove em cascata todos os contatos vinculados ao cliente excluído.
ordenarClientesPorNome(String[][] clientes) — Ordena os clientes em ordem alfabética utilizando Bubble Sort e comparação caractere por caractere.
Contatos
aumentarMatrizContatos(String[][] contatos) — Cria uma nova matriz de contatos com +1 linha e copia os registros.
incluirContato(String[][] contatos, String[][] clientes, Scanner sc) — Valida a existência do cliente e cadastra um novo contato.
listarContatosTabela(String[][] contatos, String[][] clientes) — Lista todos os contatos cruzando o código com o nome do cliente (JOIN manual).
listarContatosPorCliente(String[][] contatos, String[][] clientes, Scanner sc) — Filtra e exibe apenas os contatos de um cliente específico.
buscarContatoPorCodigo(String[][] contatos, String codigo) — Retorna o índice da linha do contato ou -1.
alterarContato(String[][] contatos, String[][] clientes, Scanner sc) — Altera o tipo e o valor de um contato existente.
apagarContato(String[][] contatos, String[][] clientes, Scanner sc) — Exclui um contato após confirmação.
Auxiliares, Menus e Relatórios
compararNomeCharPorChar(String a, String b) — Compara duas Strings manualmente usando charAt() e toUpperCase().
trocarLinhas(String[][] m, int i, int j) — Troca duas linhas de posição em uma matriz.
copiarLinha(String[] origem, String[] destino) — Copia célula por célula entre dois vetores.
limparLinha(String[] linha) — Preenche todas as posições de uma linha com texto vazio ("").
removerLinha(String[][] m, int indice) — Cria uma nova matriz com -1 linha omitindo o índice removido.
cabecalhoClientes() / linhaCliente(String[] cliente) — Formatação da tabela de clientes.
cabecalhoContatos() / linhaContato(String[] contato, String nomeCliente) — Formatação da tabela de contatos com nome do cliente.
cabecalhoContatoSimples() / linhaContatoSimples(String[] contato) — Formatação da tabela de contatos sem nome do cliente.
exibirMenuPrincipal(Scanner sc) / exibirMenuClientes(Scanner sc) / exibirMenuContatos(Scanner sc) / exibirMenuRelatorios(Scanner sc) — Exibição e leitura das opções dos menus.
relatorioClientesComTotalContatos(String[][] clientes, String[][] contatos) — Exibe a quantidade de contatos por cliente e os totais gerais.
relatorioSumarizacao(String[][] clientes, String[][] contatos) — Exibe totais, média de contatos por cliente e quantidade de clientes sem contato.

👥 Integrantes e Divisão de Tarefas
Integrante
Responsabilidades
Matheus
Comparação manual de nomes (compararNomeCharPorChar), troca de linhas (trocarLinhas), ordenação alfabética (ordenarClientesPorNome), exclusão em cascata (selecionarClienteParaApagar, apagarCliente, apagarContatosDoCliente), método main e integração final.
Kaiky
Administração do repositório GitHub, crescimento da matriz de clientes (aumentarMatrizClientes), cadastros (incluirCliente, incluirContato) e relatórios (relatorioClientesComTotalContatos, relatorioSumarizacao).
João
Buscas por código (buscarClientePorCodigo, buscarContatoPorCodigo), remoção de linha (removerLinha) e operações de alteração/exclusão (alterarCliente, alterarContato, apagarContato).
Gustavo
Limpeza de linha (limparLinha), tabela de clientes (cabecalhoClientes, linhaCliente, listarClientesTabela), listagem filtrada (listarContatosPorCliente) e plano de testes.
Geovanna
Crescimento da matriz de contatos (aumentarMatrizContatos), tabelas e listagem geral de contatos com JOIN manual (cabecalhoContatos, linhaContato, cabecalhoContatoSimples, linhaContatoSimples, listarContatosTabela), documentação (README.md) e apresentação.
Eduardo
Gestão do quadro Trello, cópia de linha (copiarLinha), os 4 menus do sistema (exibirMenuPrincipal, exibirMenuClientes, exibirMenuContatos, exibirMenuRelatorios) e consulta de cliente (consultarCliente).


