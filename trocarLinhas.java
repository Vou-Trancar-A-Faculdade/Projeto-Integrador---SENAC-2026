static void trocarLinhas(String[][] m, int i, int j) {
    if (i < 0 || j < 0 || i >= m.length || j >= m.length) {
        return;
    }

    String[] linhaTemporaria = m[i];
    m[i] = m[j];
    m[j] = linhaTemporaria;
}
