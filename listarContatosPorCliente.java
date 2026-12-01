package main;

import java.util.Scanner;

public class listarContatosPorCliente {
    /*
     * Método pronto para ser colado no Main.java do grupo (onde estão buscarClientePorCodigo,
     * listarContatosTabela, cabecalhoContatos e linhaContato).
     */
    static void listarContatosPorCliente(String[][] contatos, String[][] clientes, Scanner sc) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        // listarContatosTabela(contatos, clientes);
        System.out.print("Selecione o cliente que quer listar os contatos => ");
        String codCliente = sc.nextLine();

        // int idxCliente = buscarClientePorCodigo(clientes, codCliente);
        // if (idxCliente == -1) {
        //     System.out.println("Cliente nao encontrado.");
        //     return;
        // }
        //
        // String nomeCliente = clientes[idxCliente][1];
        // boolean encontrou = false;
        //
        // for (int i = 0; i < contatos.length; i++) {
        //     if (contatos[i][1].equals(codCliente)) {
        //         if (!encontrou) {
        //             cabecalhoContatos();
        //             encontrou = true;
        //         }
        //         linhaContato(contatos[i], nomeCliente);
        //     }
        // }
        //
        // if (!encontrou) {
        //     System.out.println("Este cliente nao possui contatos cadastrados.");
        // } else {
        //     System.out.println("----------------------------------------------------------------------------------------------------");
        // }
    }
}
