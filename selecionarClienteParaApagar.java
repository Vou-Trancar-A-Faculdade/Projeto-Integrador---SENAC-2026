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
