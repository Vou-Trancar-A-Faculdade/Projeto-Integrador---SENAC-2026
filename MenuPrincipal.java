import java.util.Scanner;

public class MenuPrincipal {

    public static int exibirMenuPrincipal(Scanner sc) {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1 - Gerenciar clientes");
        System.out.println("2 - Gerenciar contatos");
        System.out.println("3 - Relatórios");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
        return Integer.parseInt(sc.nextLine());
    }
}
