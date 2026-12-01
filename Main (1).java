import java.util.Scanner;

public class Main {

    static int buscarClientePorCodigo(String[][] clientes, String codigo) {
        int achou = -1;
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i][0].equals(codigo)) {
                achou = i;
            }
        }
        return achou;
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

    static String[][] removerLinha(String[][] m, int indice) {
        if (m.length == 0 || indice < 0 || indice >= m.length) {
            return m;
        }
        String[][] nova = new String[m.length - 1][m[0].length];
        int k = 0;
        for (int i = 0; i < m.length; i++) {
            if (i != indice) {
                for (int j = 0; j < m[i].length; j++) {
                    nova[k][j] = m[i][j];
                }
                k = k + 1;
            }
        }
        return nova;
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
}
