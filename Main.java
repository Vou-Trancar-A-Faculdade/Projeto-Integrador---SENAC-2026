package main;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] clientes = new String[0][8];
        String[][] contatos = new String[0][5];

        System.out.println(compararNomeCharPorChar("Ágata", "Bruno")); 
        System.out.println(compararNomeCharPorChar("André", "Andre"));
        System.out.println(compararNomeCharPorChar("João", "José"));
        System.out.println(compararNomeCharPorChar("Érica", "Carlos"));
    }
    
    static void limparLinha(String[] linha) {
        for (int i = 0; i < linha.length; i++) {
            linha[i] = "";
        }
    }

    static void cabecalhoClientes() {
        System.out.println("------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n", 
                          "CODIGO", "NOME", "CPF/CNPJ", "NASCIMENTO", "SEXO", "CIDADE", "ESTADO", "STATUS");
        System.out.println("------------------------------------------------------------------------------------------------------------------");
    }

    static void linhaCliente(String[] cliente) {
        System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
                          cliente[0], cliente[1], cliente[2], cliente[3], cliente[4], cliente[5], cliente[6], cliente[7]);
    }

    static void listarClientesTabela(String[][] clientes) {
        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        cabecalhoClientes();
        for (int i = 0; i < clientes.length; i++) {
            linhaCliente(clientes[i]);
        }
        System.out.println("------------------------------------------------------------------------------------------------------------------");
    }
    
    static char removerAcento(char letra) {
        switch (letra) {
            case 'Á':
            case 'À':
            case 'Â':
            case 'Ã':
            case 'Ä':
                return 'A';

            case 'É':
            case 'È':
            case 'Ê':
            case 'Ë':
                return 'E';

            case 'Í':
            case 'Ì':
            case 'Î':
            case 'Ï':
                return 'I';

            case 'Ó':
            case 'Ò':
            case 'Ô':
            case 'Õ':
            case 'Ö':
                return 'O';

            case 'Ú':
            case 'Ù':
            case 'Û':
            case 'Ü':
                return 'U';

            case 'Ç':
                return 'C';

            default:
                return letra;
        }
    }
    
    static int compararNomeCharPorChar(String a, String b) {
        a = a.toUpperCase();
        b = b.toUpperCase();
        
        int menorTamanho;
        
        if (a.length() < b.length()) {
            menorTamanho = a.length();
        } else {
            menorTamanho = b.length();
        }
        
        for (int i = 0; i < menorTamanho; i++) {
            char letraA = removerAcento(a.charAt(i));
            char letraB = removerAcento(b.charAt(i));
            
            if (letraA < letraB) {
                return -1;
            }
            
            if (letraA > letraB) {
                return 1;
            }
        }
        
        if (a.length() < b.length()) {
            return -1;
        }
        
        if (a.length() > b.length()) {
            return 1;
        }
        
        return 0;
    }
}
