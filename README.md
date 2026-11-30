# Matheus — Ordenação, exclusão em cascata e integração

Parte responsável pela comparação manual de nomes, ordenação dos clientes e integração das funcionalidades no método `main`.

## Funções

| Função | Responsabilidade |
|---|---|
| `compararNomeCharPorChar` | Compara nomes manualmente, caractere por caractere |
| `trocarLinhas` | Troca duas linhas de posição em uma matriz |
| `ordenarClientesPorNome` | Ordena os clientes pelo nome utilizando Bubble Sort |
| `selecionarClienteParaApagar` | Localiza o cliente e solicita confirmação da exclusão |
| `apagarCliente` | Remove o cliente selecionado |
| `apagarContatosDoCliente` | Remove todos os contatos vinculados ao cliente excluído |
| `main` | Inicializa os dados e controla a navegação entre os menus |

## Integração

O método `main` cria as matrizes e o único Scanner do sistema, passando esses dados por parâmetro para as funções.

Os menus são executados em estruturas de repetição. Cada opção é tratada em um bloco `switch`.

Na exclusão em cascata, o `main` atualiza a matriz de clientes e a matriz de contatos.

A ordenação utiliza a comparação manual de nomes e a troca de linhas. No `Main` integrado, `removerAcento` auxilia a comparação.

## Dependências

As operações utilizam as funções de busca, remoção de linhas, listagem e menus implementadas pelos demais integrantes.
