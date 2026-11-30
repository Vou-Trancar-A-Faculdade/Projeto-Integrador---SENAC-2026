# Kaiky — Cadastros e relatórios

Parte responsável pela entrada de dados de clientes e contatos e pela geração dos relatórios do sistema.

## Funções

| Função | Responsabilidade |
|---|---|
| `aumentarMatrizClientes` | Cria uma matriz com uma linha adicional e oito colunas |
| `incluirCliente` | Solicita os dados e cadastra um cliente com código automático |
| `incluirContato` | Valida o cliente e cadastra um contato vinculado |
| `relatorioClientesComTotalContatos` | Mostra a quantidade de contatos por cliente e os totais gerais |
| `relatorioSumarizacao` | Mostra os totais, a média de contatos por cliente e os clientes sem contato |

## Regras dos cadastros

- O código é gerado pelo maior código existente mais um.
- Sexo, estado e status do cliente são convertidos para letras maiúsculas.
- O contato exige um cliente existente.
- Novos contatos recebem o status `ATIVO`.
- A média dos relatórios utiliza `double` e trata a divisão por zero.

## Integração

As funções utilizam `buscarClientePorCodigo`, `aumentarMatrizContatos` e `compararNomeCharPorChar`.

As funções de cadastro retornam a matriz atualizada, que deve ser reatribuída pelo método `main`.

## Responsabilidade adicional

Organização do repositório GitHub, das branches individuais e dos merges das entregas do grupo.
