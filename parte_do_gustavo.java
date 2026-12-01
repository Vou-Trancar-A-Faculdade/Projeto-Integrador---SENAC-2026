import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] clientes = new String[0][8];
        String[][] contatos = new String[0][5];
    }

    static void limparLinha(String[] linha) {
        for (int i = 0; i < linha.length; i++) {
            linha[i] = "";
        }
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
}
