# Eduardo — Menus e funções auxiliares

Parte responsável pela navegação do sistema, consulta de clientes e cópia de linhas das matrizes.

## Funções

| Função | Responsabilidade |
|---|---|
| `exibirMenuPrincipal` | Exibe as opções principais e retorna a escolha do usuário |
| `exibirMenuClientes` | Exibe as operações disponíveis para clientes |
| `exibirMenuContatos` | Exibe as operações disponíveis para contatos |
| `exibirMenuRelatorios` | Exibe os relatórios disponíveis |
| `consultarCliente` | Consulta um cliente pelo código e apresenta seus dados em tabela |
| `copiarLinha` | Copia os elementos de uma linha para outra |

## Integração

Os menus recebem o Scanner criado no método `main` e retornam a opção escolhida. O tratamento das opções acontece nos blocos `switch` do `main`.

A consulta utiliza `buscarClientePorCodigo`, `cabecalhoClientes` e `linhaCliente`.

A função `copiarLinha` auxilia a reconstrução das matrizes durante a remoção de registros.

## Responsabilidade adicional

Organização e acompanhamento das tarefas do grupo no Trello.
