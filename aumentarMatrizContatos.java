public class aumentarMatrizContatos {
    
    static String[][] aumentarMatrizContatos(String[][] contatos) {
        
        String[][] novaMatriz = new String[contatos.length + 1][5];
        
        for(int i = 0; i < contatos.length; i++) {
            
            for (int j = 0; j < 5; j++) {
                
                novaMatriz[i][j] = contatos[i][j];
            }
        }
        return novaMatriz;
    }
}
