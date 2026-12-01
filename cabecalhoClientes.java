package main;

public class cabecalhoClientes {
    static void cabecalhoClientes() {
        System.out.println("------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
                          "CODIGO", "NOME", "CPF/CNPJ", "NASCIMENTO", "SEXO", "CIDADE", "ESTADO", "STATUS");
        System.out.println("------------------------------------------------------------------------------------------------------------------");
    }
}
