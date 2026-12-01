public class listarContatosTabela {

    static void listarContatosTabela(String[][] contatos, String[][] clientes) {
        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        cabecalhoContatos.cabecalhoContatos();
        for (int i = 0; i < contatos.length; i++) {
            int indiceCliente = buscarClientePorCodigo(clientes, contatos[i][1]);
            String nomeCliente = "Cliente nao encontrado";
            if (indiceCliente != -1) {
                nomeCliente = clientes[indiceCliente][1];
            }
            linhaContato.linhaContato(contatos[i], nomeCliente);
        }
    }
}