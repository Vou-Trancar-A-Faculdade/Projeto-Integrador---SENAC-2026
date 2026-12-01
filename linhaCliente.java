package main;

public class linhaCliente {
    static void linhaCliente(String[] cliente) {
        System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
                          cliente[0], cliente[1], cliente[2], cliente[3], cliente[4], cliente[5], cliente[6], cliente[7]);
    }
}
