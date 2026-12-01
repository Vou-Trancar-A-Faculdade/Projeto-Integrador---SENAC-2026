import java.util.Scanner;

public class incluirContato {

    static String[][] incluirContato(String[][] contatos, String[][] clientes, Scanner sc) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado. Cadastre um cliente primeiro.");
            return contatos;
        }

        System.out.println("\n=== CADASTRO DE CONTATO ===");
        System.out.println("Digite o código do cliente:");
        String codigoCliente = sc.nextLine();

        int indiceCliente = Main.buscarClientePorCodigo(clientes, codigoCliente);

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
        contatos = Main.aumentarMatrizContatos(contatos);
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
}
