
public class aumentarMatrizClientes {

    static String[][] aumentarMatrizClientes(String[][] clientes) {

        String[][] novaMatriz = new String[clientes.length + 1][8];

        for (int i = 0; i < clientes.length; i++) {
            for (int j = 0; j < 8; j++) {
                novaMatriz[i][j] = clientes[i][j];
            }
        }
        return novaMatriz;
    }

}
