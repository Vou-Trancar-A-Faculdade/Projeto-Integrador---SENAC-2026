import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] clientes = new String[0][8];
        String[][] contatos = new String[0][5];

        clientes = incluirCliente(clientes, sc);
        clientes = incluirCliente(clientes, sc);

        System.out.println("\n=== CLIENTES CADASTRADOS ===");
        listarClientesTabela(clientes);

        // Usa o código do primeiro cliente para testar o cadastro de contato.
        contatos = incluirContato(contatos, clientes[0][0], sc);

        System.out.println("\n=== CONTATOS COM NOME DO CLIENTE ===");
        listarContatosTabela(contatos, clientes);

        System.out.println("\n=== CONTATOS SIMPLES ===");
        listarContatosSimples(contatos);

        sc.close();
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

        for (int i = 0; i < contatos.length; i++) {
            for (int j = 0; j < 5; j++) {
                novaMatriz[i][j] = contatos[i][j];
            }
        }

        return novaMatriz;
    }

    static String[][] incluirCliente(String[][] clientes, Scanner sc) {
        int maiorCodigo = 0;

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

    static String[][] incluirContato(String[][] contatos, String codigoCliente, Scanner sc) {
        String codigoContato = "" + (contatos.length + 1);

        System.out.println("\n=== CADASTRO DE CONTATO ===");
        System.out.println("Código do cliente: " + codigoCliente);

        System.out.println("TIPO (ex.: telefone ou e-mail): ");
        String tipo = sc.nextLine();

        System.out.println("VALOR: ");
        String valor = sc.nextLine();

        System.out.println("STATUS: ");
        String status = sc.nextLine().toUpperCase();

        contatos = aumentarMatrizContatos(contatos);
        int ultimaLinha = contatos.length - 1;

        contatos[ultimaLinha][0] = codigoContato;
        contatos[ultimaLinha][1] = codigoCliente;
        contatos[ultimaLinha][2] = tipo;
        contatos[ultimaLinha][3] = valor;
        contatos[ultimaLinha][4] = status;

        System.out.println("Contato cadastrado com sucesso!");

        return contatos;
    }

    static void limparLinha(String[] linha) {
        for (int i = 0; i < linha.length; i++) {
            linha[i] = "";
        }
    }

    static void cabecalhoClientes() {
        System.out.println("------------------------------------------------------------------------------------------------------------------");
        System.out.printf(
                "%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s%n",
                "CODIGO", "NOME", "CPF/CNPJ", "NASCIMENTO",
                "SEXO", "CIDADE", "ESTADO", "STATUS"
        );
        System.out.println("------------------------------------------------------------------------------------------------------------------");
    }

    static void linhaCliente(String[] cliente) {
        System.out.printf(
                "%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s%n",
                cliente[0], cliente[1], cliente[2], cliente[3],
                cliente[4], cliente[5], cliente[6], cliente[7]
        );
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

    static void cabecalhoContatos() {
        System.out.printf(
                "%-8s | %-8s | %-20s | %-12s | %-25s | %-8s%n",
                "CodCont", "CodCli", "Nome Cliente", "Tipo", "Valor", "Status"
        );
        System.out.println("-----------------------------------------------------------------------------------------------");
    }

    static void linhaContato(String[] contato, String nomeCliente) {
        System.out.printf(
                "%-8s | %-8s | %-20s | %-12s | %-25s | %-8s%n",
                contato[0], contato[1], nomeCliente,
                contato[2], contato[3], contato[4]
        );
    }

    static void cabecalhoContatoSimples() {
        System.out.printf(
                "%-8s | %-8s | %-12s | %-25s | %-8s%n",
                "CodCont", "CodCli", "Tipo", "Valor", "Status"
        );
    }

    static void linhaContatoSimples(String[] contato) {
        System.out.printf(
                "%-8s | %-8s | %-12s | %-25s | %-8s%n",
                contato[0], contato[1], contato[2], contato[3], contato[4]
        );
    }

    static void listarContatosTabela(String[][] contatos, String[][] clientes) {
        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        cabecalhoContatos();

        for (int i = 0; i < contatos.length; i++) {
            String codigoCliente = contatos[i][1];
            String nomeCliente = buscarNomeCliente(clientes, codigoCliente);
            linhaContato(contatos[i], nomeCliente);
        }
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