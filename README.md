# João — Buscas, alterações e exclusão de contatos

Parte responsável pela localização de registros por código e pelas operações de alteração e remoção.

## Funções

| Função | Responsabilidade |
|---|---|
| `buscarClientePorCodigo` | Retorna o índice do cliente encontrado ou `-1` |
| `buscarContatoPorCodigo` | Retorna o índice do contato encontrado ou `-1` |
| `removerLinha` | Reconstrói a matriz omitindo a linha selecionada |
| `alterarCliente` | Atualiza os dados de um cliente após confirmação |
| `alterarContato` | Atualiza o tipo e o valor de um contato após confirmação |
| `apagarContato` | Remove um contato após confirmação |

## Integração

As buscas são utilizadas por várias funções do sistema para localizar os registros nas matrizes.

As alterações preservam os códigos dos registros. A alteração de contato também preserva o vínculo com o cliente.

A remoção cria uma matriz com uma linha a menos e utiliza `copiarLinha` para preservar os demais registros.

As operações utilizam as funções de listagem e formatação do `Main` para apresentar o registro escolhido antes da confirmação.
