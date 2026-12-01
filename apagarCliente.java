static String[][] apagarCliente(String[][] clientes, String codigo) {

    int indice = buscarClientePorCodigo(clientes, codigo);

    if (indice == -1) {
        return clientes;
    }

    clientes = removerLinha(clientes, indice);

    return clientes;
}
