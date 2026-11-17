public class linhaContato {
    
    static void linhaContato(String[] contato, String nomeCliente) {
        System.out.printf("%-8s | %-8s | %-20s | %-12s | %-25s | %-8s%n",
                contato[0],
                contato[1],
                nomeCliente,
                contato[2],
                contato[3],
                contato[4]);
    }
    
}
