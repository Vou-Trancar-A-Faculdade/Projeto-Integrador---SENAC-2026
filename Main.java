import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] clientes = new String[0][8]; 
        String[][] contatos = new String[0][5];
        int opcaoPrincipal;

        do {
            opcaoPrincipal = exibirMenuPrincipal(sc);

            switch (opcaoPrincipal) {
                case 1:
                    int opcaoClientes;

                    do {
                        opcaoClientes = exibirMenuClientes(sc);

                        switch (opcaoClientes) {
                            case 1:
                                clientes = incluirCliente(clientes, sc);
                                break;
                            case 2:
                                listarClientesTabela(clientes);
                                break;
                            case 3:
                                consultarCliente(clientes, sc);
                                break;
                            case 4:
                                clientes = alterarCliente(clientes, sc);
                                break;
                            case 5:
                                String codigoCliente = selecionarClienteParaApagar(clientes, sc);

                                if (codigoCliente != null) {
                                    clientes = apagarCliente(clientes, codigoCliente);
                                    contatos = apagarContatosDoCliente(contatos, codigoCliente);
                                    System.out.println("Cliente e contatos vinculados apagados com sucesso.");
                                }
                                break;
                            case 6:
                                clientes = ordenarClientesPorNome(clientes);
                                listarClientesTabela(clientes);
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Opção inválida.");
                        }
                    } while (opcaoClientes != 0);

                    break;

                case 2:
                    int opcaoContatos;

                    do {
                        opcaoContatos = exibirMenuContatos(sc);

                        switch (opcaoContatos) {
                            case 1:
                                contatos = incluirContato(contatos, clientes, sc);
                                break;
                            case 2:
                                listarContatosTabela(contatos, clientes);
                                break;
                            case 3:
                                listarContatosPorCliente(contatos, clientes, sc);
                                break;
                            case 4:
                                contatos = alterarContato(contatos, clientes, sc);
                                break;
                            case 5:
                                contatos = apagarContato(contatos, clientes, sc);
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Opção inválida.");
                        }
                    } while (opcaoContatos != 0);

                    break;

                case 3:
                    int opcaoRelatorios;

                    do {
                        opcaoRelatorios = exibirMenuRelatorios(sc);

                        switch (opcaoRelatorios) {
                            case 1:
                                relatorioClientesComTotalContatos(clientes, contatos);
                                break;
                            case 2:
                                relatorioSumarizacao(clientes, contatos);
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Opção inválida.");
                        }
                    } while (opcaoRelatorios != 0);

                    break;

                case 4:
                    try {
                        String[][] clientesCarregados = carregarCSV("clientes.csv", 8);
                        String[][] contatosCarregados = carregarCSV("contatos.csv", 5);

                        for (int i = 0; i < contatosCarregados.length; i++) {
                            if (buscarClientePorCodigo(clientesCarregados, contatosCarregados[i][1]) == -1) {
                                throw new IOException("O contato " + contatosCarregados[i][0]
                                        + " está vinculado a um cliente inexistente.");
                            }
                        }

                        clientes = clientesCarregados;
                        contatos = contatosCarregados;
                        System.out.println("Clientes carregados: " + clientes.length);
                        System.out.println("Contatos carregados: " + contatos.length);
                    } catch (IOException e) {
                        System.out.println("Não foi possível carregar os CSVs: " + e.getMessage());
                        System.out.println("Os dados da sessão foram mantidos.");
                    }
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcaoPrincipal != 0);

        sc.close();
    }

    static String[][] carregarCSV(String arquivo, int colunas) throws IOException {
        String[][] matriz = new String[0][colunas];

        try (BufferedReader leitor = Files.newBufferedReader(Paths.get(arquivo), StandardCharsets.UTF_8)) {
            String cabecalho = leitor.readLine();
            if (cabecalho == null || cabecalho.split(",", -1).length != colunas) {
                throw new IOException(arquivo + ": cabeçalho inválido. Use " + colunas
                        + " colunas separadas por vírgula.");
            }

            String linha;
            int numeroLinha = 1;

            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(",", -1);
                if (dados.length != colunas) {
                    throw new IOException(arquivo + ": linha " + numeroLinha
                            + " deve ter " + colunas + " colunas.");
                }

                if (colunas == 8) {
                    matriz = aumentarMatrizClientes(matriz);
                } else {
                    matriz = aumentarMatrizContatos(matriz);
                }

                int ultimaLinha = matriz.length - 1;
                for (int i = 0; i < colunas; i++) {
                    matriz[ultimaLinha][i] = dados[i].trim();
                }
                matriz[ultimaLinha][colunas - 1] = dados[colunas - 1].trim().toUpperCase();
            }
        }

        return matriz;
    }

    static int exibirMenuPrincipal(Scanner sc) {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1 - Gerenciar clientes");
        System.out.println("2 - Gerenciar contatos");
        System.out.println("3 - Relatórios");
        System.out.println("4 - Carregar dados de teste (CSV)");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");

        String entrada = sc.nextLine();
        if (entrada.length() == 1 && entrada.charAt(0) >= '0' && entrada.charAt(0) <= '9') {
            return entrada.charAt(0) - '0';
        }
        return -1;
    }

    static int exibirMenuClientes(Scanner sc) {
        System.out.println("\n=== GERENCIAR CLIENTES ===");
        System.out.println("1 - Incluir cliente");
        System.out.println("2 - Listar clientes (todos os clientes)");
        System.out.println("3 - Consultar cliente por código");
        System.out.println("4 - Alterar cliente");
        System.out.println("5 - Apagar cliente");
        System.out.println("6 - Ordenar por nome");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");

        String entrada = sc.nextLine();
        if (entrada.length() == 1 && entrada.charAt(0) >= '0' && entrada.charAt(0) <= '9') {
            return entrada.charAt(0) - '0';
        }
        return -1;
    }

    static int exibirMenuContatos(Scanner sc) {
        System.out.println("\n=== GERENCIAR CONTATOS ===");
        System.out.println("1 - Incluir contato");
        System.out.println("2 - Listar contatos (Todos os clientes)");
        System.out.println("3 - Listar contatos de um cliente");
        System.out.println("4 - Alterar contato");
        System.out.println("5 - Apagar contato");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");

        String entrada = sc.nextLine();
        if (entrada.length() == 1 && entrada.charAt(0) >= '0' && entrada.charAt(0) <= '9') {
            return entrada.charAt(0) - '0';
        }
        return -1;
    }

    static int exibirMenuRelatorios(Scanner sc) {
        System.out.println("\n=== RELATÓRIOS ===");
        System.out.println("1 - Clientes e total de contatos");
        System.out.println("2 - Sumarização de dados");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");

        String entrada = sc.nextLine();
        if (entrada.length() == 1 && entrada.charAt(0) >= '0' && entrada.charAt(0) <= '9') {
            return entrada.charAt(0) - '0';
        }
        return -1;
    }

    static String[][] incluirCliente(String[][] clientes, Scanner sc) {
        int maiorCodigo = 0;

        // Encontrar o maior código, mesmo com a matriz fora de ordem.
        for (int i = 0; i < clientes.length; i++) {
            int codigoAtual = 0;

            for (int j = 0; j < clientes[i][0].length(); j++) {
                codigoAtual = codigoAtual * 10
                        + (clientes[i][0].charAt(j) - '0');
            }

            if (codigoAtual > maiorCodigo) {
                maiorCodigo = codigoAtual;
            }
        }

        String codigoNovo = "" + (maiorCodigo + 1);

        System.out.println("\n=== CADASTRO DE CLIENTE ===");

        System.out.println("NOME: ");
        String nome = sc.nextLine();

        System.out.println("CPF/CNPJ: ");
        String cpfCnpj = sc.nextLine();

        System.out.println("DATA DE NASCIMENTO: ");
        String dataNasc = sc.nextLine();

        System.out.println("SEXO: ");
        String sexo = sc.nextLine().toUpperCase();

        System.out.println("CIDADE: ");
        String cidade = sc.nextLine();

        System.out.println("ESTADO: ");
        String estado = sc.nextLine().toUpperCase();

        System.out.println("STATUS: ");
        String status = sc.nextLine().toUpperCase();

        clientes = aumentarMatrizClientes(clientes);
        int ultimaLinha = clientes.length - 1;

        clientes[ultimaLinha][0] = codigoNovo;
        clientes[ultimaLinha][1] = nome;
        clientes[ultimaLinha][2] = cpfCnpj;
        clientes[ultimaLinha][3] = dataNasc;
        clientes[ultimaLinha][4] = sexo;
        clientes[ultimaLinha][5] = cidade;
        clientes[ultimaLinha][6] = estado;
        clientes[ultimaLinha][7] = status;

        System.out.println("Cliente cadastrado com sucesso!");
        System.out.println("Código: " + codigoNovo);

        return clientes;
    }

    static void listarClientesTabela(String[][] clientes) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        cabecalhoClientes();
        for (int i = 0; i < clientes.length; i++) {
            linhaCliente(clientes[i]);
        }
        System.out.println("------------------------------------------------------------------------------------------------------------------");
    }

    static int buscarClientePorCodigo(String[][] clientes, String codigo) {
        int achou = -1;
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i][0].equals(codigo)) {
                achou = i;
            }
        }
        return achou;
    }

    static void consultarCliente(String[][] clientes, Scanner sc) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.print("Digite o código do cliente: ");
        String codigo = sc.nextLine();

        int indice = buscarClientePorCodigo(clientes, codigo);

        if (indice == -1) {
            System.out.println("Cliente não encontrado.");
        } else {
            cabecalhoClientes();
            linhaCliente(clientes[indice]);
            System.out.println("------------------------------------------------------------------------------------------------------------------");
        }
    }

    static String[][] alterarCliente(String[][] clientes, Scanner sc) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return clientes;
        }
        listarClientesTabela(clientes);
        System.out.print("Qual cliente deseja alterar => ");
        String cod = sc.nextLine();
        int idx = buscarClientePorCodigo(clientes, cod);

        if (idx == -1) {
            System.out.println("Cliente nao encontrado.");
            return clientes;
        }

        cabecalhoClientes();
        linhaCliente(clientes[idx]);
        System.out.print("Deseja alterar este cliente? (S/N) ");
        String resp = sc.nextLine();
        resp = resp.toUpperCase();

        if (resp.equals("S")) {
            String texto;

            System.out.print("Novo nome: ");
            clientes[idx][1] = sc.nextLine();
            System.out.print("Novo CPF/CNPJ: ");
            clientes[idx][2] = sc.nextLine();
            System.out.print("Nova data de nascimento: ");
            clientes[idx][3] = sc.nextLine();

            System.out.print("Novo sexo: ");
            texto = sc.nextLine();
            clientes[idx][4] = texto.toUpperCase();

            System.out.print("Nova cidade: ");
            clientes[idx][5] = sc.nextLine();

            System.out.print("Novo estado: ");
            texto = sc.nextLine();
            clientes[idx][6] = texto.toUpperCase();

            System.out.print("Novo status: ");
            texto = sc.nextLine();
            clientes[idx][7] = texto.toUpperCase();

            System.out.println("Cliente alterado com sucesso.");
        } else {
            System.out.println("Alteracao cancelada.");
        }
        return clientes;
    }

    static String selecionarClienteParaApagar(String[][] clientes, Scanner sc) {

        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return null;
        }

        listarClientesTabela(clientes);

        System.out.print("Qual cliente deseja apagar => ");
        String codigoCliente = sc.nextLine();

        int indice = buscarClientePorCodigo(clientes, codigoCliente);

        if (indice == -1) {
            System.out.println("Cliente não encontrado.");
            return null;
        }

        System.out.println("\nCliente encontrado:");
        cabecalhoClientes();
        linhaCliente(clientes[indice]);

        System.out.print("Confirma exclusão? (S/N) ");
        String confirmacao = sc.nextLine().toUpperCase();

        if (confirmacao.length() == 1 && confirmacao.charAt(0) == 'S') {
            return codigoCliente;
        }

        System.out.println("Exclusão cancelada.");
        return null;
    }

    static String[][] apagarCliente(String[][] clientes, String codigo) {

        int indice = buscarClientePorCodigo(clientes, codigo);

        if (indice == -1) {
            return clientes;
        }

        clientes = removerLinha(clientes, indice);

        return clientes;
    }

    static String[][] apagarContatosDoCliente(String[][] contatos, String codCliente) {

        if (codCliente == null) {
            return contatos;
        }

        for (int i = contatos.length - 1; i >= 0; i--) {

            if (compararNomeCharPorChar(contatos[i][1], codCliente) == 0) {
                contatos = removerLinha(contatos, i);
            }
        }

        return contatos;
    }

    static String[][] ordenarClientesPorNome(String[][] clientes) {

        for (int i = 0; i < clientes.length - 1; i++) {
            for (int j = 0; j < clientes.length - 1 - i; j++) {

                if (compararNomeCharPorChar(clientes[j][1], clientes[j + 1][1]) > 0) {
                    trocarLinhas(clientes, j, j + 1);
                }
            }
        }

        return clientes;
    }

    static String[][] incluirContato(String[][] contatos, String[][] clientes, Scanner sc) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado. Cadastre um cliente primeiro.");
            return contatos;
        }

        System.out.println("\n=== CADASTRO DE CONTATO ===");
        System.out.println("Digite o código do cliente:");
        String codigoCliente = sc.nextLine();

        int indiceCliente = buscarClientePorCodigo(clientes, codigoCliente);

        if (indiceCliente == -1) {
            System.out.println("Cliente não encontrado. Contato não cadastrado.");
            return contatos;
        }

        System.out.println("Cliente encontrado: " + clientes[indiceCliente][1]);

        System.out.println("Digite o tipo do contato:");
        String tipo = sc.nextLine();

        System.out.println("Digite o valor do contato:");
        String valor = sc.nextLine();

        int maiorCodigo = 0;

        for (int i = 0; i < contatos.length; i++) {
            int codigoAtual = 0;

            for (int j = 0; j < contatos[i][0].length(); j++) {
                codigoAtual = codigoAtual * 10
                        + (contatos[i][0].charAt(j) - '0');
            }

            if (codigoAtual > maiorCodigo) {
                maiorCodigo = codigoAtual;
            }
        }

        String codigoNovo = "" + (maiorCodigo + 1);
        contatos = aumentarMatrizContatos(contatos);
        int ultimaLinha = contatos.length - 1;

        contatos[ultimaLinha][0] = codigoNovo;
        contatos[ultimaLinha][1] = clientes[indiceCliente][0];
        contatos[ultimaLinha][2] = tipo;
        contatos[ultimaLinha][3] = valor;
        contatos[ultimaLinha][4] = "ATIVO";

        System.out.println("Contato cadastrado com sucesso!");
        System.out.println("Código: " + codigoNovo);

        return contatos;
    }

    static void listarContatosTabela(String[][] contatos, String[][] clientes) {
        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        cabecalhoContatos();
        for (int i = 0; i < contatos.length; i++) {
            int indiceCliente = buscarClientePorCodigo(clientes, contatos[i][1]);
            String nomeCliente = "Cliente nao encontrado";
            if (indiceCliente != -1) {
                nomeCliente = clientes[indiceCliente][1];
            }
            linhaContato(contatos[i], nomeCliente);
        }
    }

    static void listarContatosPorCliente(String[][] contatos, String[][] clientes, Scanner sc) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        listarContatosTabela(contatos, clientes);
        System.out.print("Selecione o cliente que quer listar os contatos => ");
        String codCliente = sc.nextLine();

        int idxCliente = buscarClientePorCodigo(clientes, codCliente);
        if (idxCliente == -1) {
            System.out.println("Cliente nao encontrado.");
            return;
        }

        String nomeCliente = clientes[idxCliente][1];
        boolean encontrou = false;

        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][1].equals(codCliente)) {
                if (!encontrou) {
                    cabecalhoContatos();
                    encontrou = true;
                }
                linhaContato(contatos[i], nomeCliente);
            }
        }

        if (!encontrou) {
            System.out.println("Este cliente nao possui contatos cadastrados.");
        } else {
            System.out.println("----------------------------------------------------------------------------------------------------");
        }
    }

    static int buscarContatoPorCodigo(String[][] contatos, String codigo) {
        int achou = -1;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][0].equals(codigo)) {
                achou = i;
            }
        }
        return achou;
    }

    static String[][] alterarContato(String[][] contatos, String[][] clientes, Scanner sc) {
        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return contatos;
        }
        listarContatosTabela(contatos, clientes);
        System.out.print("Qual contato deseja alterar => ");
        String cod = sc.nextLine();
        int idx = buscarContatoPorCodigo(contatos, cod);

        if (idx == -1) {
            System.out.println("Contato nao encontrado.");
            return contatos;
        }

        cabecalhoContatoSimples();
        linhaContatoSimples(contatos[idx]);
        System.out.print("Deseja alterar este contato? (S/N) ");
        String resp = sc.nextLine();
        resp = resp.toUpperCase();

        if (resp.equals("S")) {
            System.out.print("Novo tipo: ");
            contatos[idx][2] = sc.nextLine();
            System.out.print("Novo valor: ");
            contatos[idx][3] = sc.nextLine();
            System.out.println("Contato alterado com sucesso.");
        } else {
            System.out.println("Alteracao cancelada.");
        }
        return contatos;
    }

    static String[][] apagarContato(String[][] contatos, String[][] clientes, Scanner sc) {
        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return contatos;
        }
        listarContatosTabela(contatos, clientes);
        System.out.print("Qual contato deseja apagar => ");
        String cod = sc.nextLine();
        int idx = buscarContatoPorCodigo(contatos, cod);

        if (idx == -1) {
            System.out.println("Contato nao encontrado.");
            return contatos;
        }

        cabecalhoContatoSimples();
        linhaContatoSimples(contatos[idx]);
        System.out.print("Confirma exclusao? (S/N) ");
        String resp = sc.nextLine();
        resp = resp.toUpperCase();

        if (resp.equals("S")) {
            contatos = removerLinha(contatos, idx);
            System.out.println("Contato apagado com sucesso.");
        } else {
            System.out.println("Exclusao cancelada.");
        }
        return contatos;
    }

    static void relatorioClientesComTotalContatos(String[][] clientes, String[][] contatos) {
        System.out.println("\n=== CLIENTES E TOTAL DE CONTATOS ===");
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-8s | %-30s | %-18s%n",
                "Código", "Nome", "Total de contatos");
        System.out.println("----------------------------------------------------------------");

        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
        }

        for (int i = 0; i < clientes.length; i++) {
            int totalContatosCliente = 0;

            for (int j = 0; j < contatos.length; j++) {
                if (compararNomeCharPorChar(clientes[i][0], contatos[j][1]) == 0) {
                    totalContatosCliente++;
                }
            }

            System.out.printf("%-8s | %-30s | %-18d%n",
                    clientes[i][0], clientes[i][1], totalContatosCliente);
        }

        System.out.println("----------------------------------------------------------------");
        System.out.println("Total de clientes: " + clientes.length);
        System.out.println("Total de contatos: " + contatos.length);
    }

    static void relatorioSumarizacao(String[][] clientes, String[][] contatos) {
        int clientesSemContato = 0;

        for (int i = 0; i < clientes.length; i++) {
            int totalContatosCliente = 0;

            for (int j = 0; j < contatos.length; j++) {
                if (compararNomeCharPorChar(clientes[i][0], contatos[j][1]) == 0) {
                    totalContatosCliente++;
                }
            }

            if (totalContatosCliente == 0) {
                clientesSemContato++;
            }
        }

        double mediaContatosPorCliente = 0.0;

        if (clientes.length > 0) {
            mediaContatosPorCliente = (double) contatos.length / clientes.length;
        }

        System.out.println("\n=== SUMARIZAÇÃO DE DADOS ===");
        System.out.println("------------------------------------------------------");
        System.out.printf("%-36s | %-10s%n", "Indicador", "Valor");
        System.out.println("------------------------------------------------------");
        System.out.printf("%-36s | %-10d%n", "Total de clientes", clientes.length);
        System.out.printf("%-36s | %-10d%n", "Total de contatos", contatos.length);
        System.out.printf("%-36s | %-10.2f%n", "Média de contatos por cliente", mediaContatosPorCliente);
        System.out.printf("%-36s | %-10d%n", "Clientes sem contato", clientesSemContato);
        System.out.println("------------------------------------------------------");
    }

    static String[][] aumentarMatrizClientes(String[][] clientes) {
        String[][] novaMatriz = new String[clientes.length + 1][8];

        for (int i = 0; i < clientes.length; i++) {
            for (int j = 0; j < 8; j++) {
                novaMatriz[i][j] = clientes[i][j];
            }
        }

        return novaMatriz;
    }

    static String[][] aumentarMatrizContatos(String[][] contatos) {

        String[][] novaMatriz = new String[contatos.length + 1][5];

        for(int i = 0; i < contatos.length; i++) {

            for (int j = 0; j < 5; j++) {

                novaMatriz[i][j] = contatos[i][j];
            }
        }
        return novaMatriz;
    }

    static void copiarLinha(String[] origem, String[] destino) {
        for (int i = 0; i < origem.length; i++) {
            destino[i] = origem[i];
        }
    }

    static void limparLinha(String[] linha) {
        for (int i = 0; i < linha.length; i++) {
            linha[i] = "";
        }
    }

    static String[][] removerLinha(String[][] m, int indice) {
        if (m.length == 0 || indice < 0 || indice >= m.length) {
            return m;
        }
        String[][] nova = new String[m.length - 1][m[0].length];
        int k = 0;
        for (int i = 0; i < m.length; i++) {
            if (i != indice) {
                copiarLinha(m[i], nova[k]);
                k = k + 1;
            }
        }
        return nova;
    }

    static void trocarLinhas(String[][] m, int i, int j) {
        if (i < 0 || j < 0 || i >= m.length || j >= m.length) {
            return;
        }

        String[] linhaTemporaria = m[i];
        m[i] = m[j];
        m[j] = linhaTemporaria;
    }

    static void cabecalhoClientes() {
        System.out.println("------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
                          "CODIGO", "NOME", "CPF/CNPJ", "NASCIMENTO", "SEXO", "CIDADE", "ESTADO", "STATUS");
        System.out.println("------------------------------------------------------------------------------------------------------------------");
    }

    static void linhaCliente(String[] cliente) {
        System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
                          cliente[0], cliente[1], cliente[2], cliente[3], cliente[4], cliente[5], cliente[6], cliente[7]);
    }

    static void cabecalhoContatos () {

        System.out.printf("%-8s | %-8s | %-20s | %-12s | %-25s | %-8s%n",
            "CodCont",
            "CodCli",
            "Nome Cliente",
            "Tipo",
            "Valor",
            "Status");

           System.out.println("-----------------------------------------------------------------------------------------------");

    }

    static void linhaContato(String[] contato, String nomeCliente) {
        System.out.printf("%-8s | %-8s | %-20s | %-12s | %-25s | %-8s%n",
                contato[0],
                contato[1],
                nomeCliente,
                contato[2],
                contato[3],
                contato[4]);
    }

    static void cabecalhoContatoSimples () {

        System.out.printf("%-8s | %-8s | %-12s | %-25s | %-8s%n",
                "CodCont",
                "CodCli",
                "Tipo",
                "Valor",
                "Status");
    }

    static void linhaContatoSimples(String[] contato) {

        System.out.printf("%-8s | %-8s | %-12s | %-25s | %-8s%n",
                contato[0],
                contato[1],
                contato[2],
                contato[3],
                contato[4]);

    }

    static void listarContatosSimples(String[][] contatos) {
        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        cabecalhoContatoSimples();

        for (int i = 0; i < contatos.length; i++) {
            linhaContatoSimples(contatos[i]);
        }
    }

    static String buscarNomeCliente(String[][] clientes, String codigoCliente) {
        for (int i = 0; i < clientes.length; i++) {
            if (codigoCliente.equals(clientes[i][0])) {
                return clientes[i][1];
            }
        }

        return "Cliente não encontrado";
    }

    static char removerAcento(char letra) {
        switch (letra) {
            case 'Á':
            case 'À':
            case 'Â':
            case 'Ã':
            case 'Ä':
                return 'A';

            case 'É':
            case 'È':
            case 'Ê':
            case 'Ë':
                return 'E';

            case 'Í':
            case 'Ì':
            case 'Î':
            case 'Ï':
                return 'I';

            case 'Ó':
            case 'Ò':
            case 'Ô':
            case 'Õ':
            case 'Ö':
                return 'O';

            case 'Ú':
            case 'Ù':
            case 'Û':
            case 'Ü':
                return 'U';

            case 'Ç':
                return 'C';

            default:
                return letra;
        }
    }

    static int compararNomeCharPorChar(String a, String b) {
        a = a.toUpperCase();
        b = b.toUpperCase();

        int menorTamanho;

        if (a.length() < b.length()) {
            menorTamanho = a.length();
        } else {
            menorTamanho = b.length();
        }

        for (int i = 0; i < menorTamanho; i++) {
            char letraA = removerAcento(a.charAt(i));
            char letraB = removerAcento(b.charAt(i));

            if (letraA < letraB) {
                return -1;
            }

            if (letraA > letraB) {
                return 1;
            }
        }

        if (a.length() < b.length()) {
            return -1;
        }

        if (a.length() > b.length()) {
            return 1;
        }

        return 0;
    }
}