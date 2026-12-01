public class relatorioClientesComTotalContatos {

    static void relatorioClientesComTotalContatos(String[][] clientes, String[][] contatos) {
        System.out.println("\n=== CLIENTES E TOTAL DE CONTATOS ===");
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-8s | %-30s | %-18s%n",
                "Código", "Nome", "Total de contatos");
        System.out.println("----------------------------------------------------------------");

        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
        }

        for (int i = 0; i < clientes.length; i++) {
            int totalContatosCliente = 0;

            for (int j = 0; j < contatos.length; j++) {
                if (Main.compararNomeCharPorChar(clientes[i][0], contatos[j][1]) == 0) {
                    totalContatosCliente++;
                }
            }

            System.out.printf("%-8s | %-30s | %-18d%n",
                    clientes[i][0], clientes[i][1], totalContatosCliente);
        }

        System.out.println("----------------------------------------------------------------");
        System.out.println("Total de clientes: " + clientes.length);
        System.out.println("Total de contatos: " + contatos.length);
    }
}
