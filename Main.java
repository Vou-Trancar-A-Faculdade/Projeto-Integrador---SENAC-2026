/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import java.util.Scanner;
/**
 *
 * @author matheus.gsluna
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Scanner sc = new Scanner(System.in);

    String [] []clientes = new String [0] [8];
    String [] [] contatos = new String [0] [5];

System.out.println(compararNomeCharPorChar("Ágata", "Bruno")); 
System.out.println(compararNomeCharPorChar("André", "Andre"));
System.out.println(compararNomeCharPorChar("João", "José"));
System.out.println(compararNomeCharPorChar("Érica", "Carlos"));


    }
    
    // Primeira função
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
    
    // Segunda Função
    
    static int compararNomeCharPorChar (String a, String b) {
        
        a = a.toUpperCase();
        b = b.toUpperCase();
        
        int menorTamanho;
        
        if (a.length() < b.length()) {
            menorTamanho = a.length();}
        
        else {
            menorTamanho = b.length ();
        }
        
        for (int i = 0; i  < menorTamanho; i++) {
            
            char letraA = removerAcento(a.charAt (i));
            char letraB = removerAcento (b.charAt (i));
            
            if (letraA < letraB) {
                return -1; }
            
            if (letraA > letraB) {
                return 1;
            }
        }
        
        if (a.length() < b.length()) {
            
            return -1;
        }
        
        if (a.length() > b.length()){
            return 1;
        }
        
        return 0;
        
        
        
        
        
        
    }
}
