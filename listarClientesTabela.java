package main;

public class listarClientesTabela {
    static void listarClientesTabela(String[][] clientes) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        cabecalhoClientes.cabecalhoClientes();
        for (int i = 0; i < clientes.length; i++) {
            linhaCliente.linhaCliente(clientes[i]);
        }
        System.out.println("------------------------------------------------------------------------------------------------------------------");
    }
}
