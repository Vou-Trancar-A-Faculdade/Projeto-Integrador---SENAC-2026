package main;

public class limparLinha {
    static void limparLinha(String[] linha) {
        for (int i = 0; i < linha.length; i++) {
            linha[i] = "";
        }
    }
}
