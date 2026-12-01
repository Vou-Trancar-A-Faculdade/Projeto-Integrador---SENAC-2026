public class relatorioSumarizacao {

    static void relatorioSumarizacao(String[][] clientes, String[][] contatos) {
        int clientesSemContato = 0;

        for (int i = 0; i < clientes.length; i++) {
            int totalContatosCliente = 0;

            for (int j = 0; j < contatos.length; j++) {
                if (Main.compararNomeCharPorChar(clientes[i][0], contatos[j][1]) == 0) {
                    totalContatosCliente++;
                }
            }

            if (totalContatosCliente == 0) {
                clientesSemContato++;
            }
        }

        double mediaContatosPorCliente = 0.0;

        if (clientes.length > 0) {
            mediaContatosPorCliente = (double) contatos.length / clientes.length;
        }

        System.out.println("\n=== SUMARIZAÇÃO DE DADOS ===");
        System.out.println("------------------------------------------------------");
        System.out.printf("%-36s | %-10s%n", "Indicador", "Valor");
        System.out.println("------------------------------------------------------");
        System.out.printf("%-36s | %-10d%n", "Total de clientes", clientes.length);
        System.out.printf("%-36s | %-10d%n", "Total de contatos", contatos.length);
        System.out.printf("%-36s | %-10.2f%n", "Média de contatos por cliente", mediaContatosPorCliente);
        System.out.printf("%-36s | %-10d%n", "Clientes sem contato", clientesSemContato);
        System.out.println("------------------------------------------------------");
    }
}
