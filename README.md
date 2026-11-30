# Geovanna — Estrutura e listagem de contatos

Parte responsável pelo crescimento da matriz de contatos e pela apresentação dos contatos em tabelas.

## Funções

| Função | Responsabilidade |
|---|---|
| `aumentarMatrizContatos` | Cria uma matriz com uma linha adicional e copia os contatos existentes |
| `cabecalhoContatos` | Exibe o cabeçalho da tabela com o nome do cliente |
| `linhaContato` | Exibe um contato acompanhado do nome do cliente |
| `cabecalhoContatoSimples` | Exibe o cabeçalho da tabela simplificada |
| `linhaContatoSimples` | Exibe os cinco campos de um contato |
| `listarContatosTabela` | Lista todos os contatos com o nome do cliente vinculado |

## Integração

A matriz de contatos possui cinco colunas, destinadas ao código do contato, código do cliente, tipo, valor e status.

A listagem utiliza `buscarClientePorCodigo` para localizar o nome de cada cliente. Esse cruzamento é realizado manualmente entre as matrizes.

Os cabeçalhos e as funções de impressão também são utilizados nas operações de alteração e exclusão.

## Responsabilidades adicionais

Elaboração do README principal e da apresentação do projeto.
