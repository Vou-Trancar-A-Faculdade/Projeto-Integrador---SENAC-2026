static String[][] apagarContatosDoCliente(String[][] contatos, String codCliente) {

    if (codCliente == null) {
        return contatos;
    }

    for (int i = contatos.length - 1; i >= 0; i--) {

        if (compararNomeCharPorChar(contatos[i][1], codCliente) == 0) {
            contatos = removerLinha(contatos, i);
        }
    }

    return contatos;
}
