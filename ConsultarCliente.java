import java.util.Scanner;

public class ConsultarCliente {

    public static void consultarCliente(String[][] clientes, Scanner sc) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.print("Digite o código do cliente: ");
        String codigo = sc.nextLine();

        int indice = -1;
        for (int i = 0; i < clientes.length; i++) {
            if (codigo.equals(clientes[i][0])) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Cliente não encontrado.");
        } else {
            Main.cabecalhoClientes();
            Main.linhaCliente(clientes[indice]);
            System.out.println("------------------------------------------------------------------------------------------------------------------");
        }
    }
}
