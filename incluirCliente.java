
import java.util.Scanner;

public class incluirCliente {
    static String[][] incluirClientes(String[][] clientes, Scanner sc ) {
        
        int maiorCodigo = 0;
        
    // Encontrar o maior código cadastrado
    for (int i = 0; i < clientes.length; i++) {
        int codigoAtual = 0;
        
        for (int j = 0; j < clientes[i][0].length(); j++ ) {
            codigoAtual = codigoAtual * 10
                        + (clientes[i][0].charAt(j) - '0');
        }
        if (codigoAtual > maiorCodigo) {
            maiorCodigo = codigoAtual;
        }
    }
    
    
    //Gerar código automaticamente
    String codigoNovo = "" + (maiorCodigo + 1);
    
    //Solicitar informações
    System.out.println("=== CADASTRO DE CLIENTE");
    
    System.out.println("NOME: ");
    String nome = sc.nextLine();
    
    System.out.println("CPF/CNPJ: ");
    String cpfCnpj = sc.nextLine();
    
    System.out.println("DATA DE NASCIMENTO: ");
    String dataNasc = sc.nextLine();

    System.out.println("SEXO: ");
    String sexo = sc.nextLine().toUpperCase();

    System.out.println("CIDADE: ");
    String cidade = sc.nextLine();
    
    System.out.println("ESTADO: ");
    String estado = sc.nextLine().toUpperCase();
    
    System.out.println("STATUS: ");
    String status = sc.nextLine().toUpperCase();

    //Aumentar matriz
    clientes = aumentarMatrizClientes(clientes);
    
    //Preenche nova linha
    int ultimaLinha = clientes.length - 1; 
    
    clientes[ultimaLinha][0] = codigoNovo;
    clientes[ultimaLinha][1] = nome;
    clientes[ultimaLinha][2] = cpfCnpj;
    clientes[ultimaLinha][3] = dataNasc;
    clientes[ultimaLinha][4] = sexo;
    clientes[ultimaLinha][5] = estado;
    clientes[ultimaLinha][6] = cidade;
    clientes[ultimaLinha][7] = status;
    
        System.out.println("Cliente cadastrado com sucesso!");
        System.out.println("Código; " + codigoNovo);
        
     return clientes;
    
    }
}
