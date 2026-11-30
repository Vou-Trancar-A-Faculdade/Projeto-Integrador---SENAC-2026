# Gustavo — Listagens e plano de testes

Parte responsável pela apresentação dos clientes e pela listagem dos contatos de um cliente específico.

## Funções

| Função | Responsabilidade |
|---|---|
| `limparLinha` | Preenche as posições de uma linha com texto vazio |
| `cabecalhoClientes` | Exibe os títulos das colunas da tabela de clientes |
| `linhaCliente` | Exibe os oito campos de um cliente |
| `listarClientesTabela` | Apresenta todos os clientes cadastrados em tabela |
| `listarContatosPorCliente` | Filtra e apresenta os contatos vinculados ao cliente escolhido |

## Integração

A tabela de clientes apresenta código, nome, CPF/CNPJ, nascimento, sexo, cidade, estado e status.

A listagem de contatos por cliente utiliza as funções de busca, comparação de códigos e formatação disponíveis no `Main`.

As funções informam quando a matriz está vazia, o cliente não existe ou o cliente escolhido está sem contatos.

## Responsabilidade adicional

Preparação e execução do plano de testes, com registro dos passos, resultados esperados e resultados obtidos.
