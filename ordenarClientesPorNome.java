static String[][] ordenarClientesPorNome(String[][] clientes) {

    for (int i = 0; i < clientes.length - 1; i++) {
        for (int j = 0; j < clientes.length - 1 - i; j++) {

            if (compararNomeCharPorChar(clientes[j][1], clientes[j + 1][1]) > 0) {
                trocarLinhas(clientes, j, j + 1);
            }
        }
    }

    return clientes;
}
