import java.util.Scanner;

public class MenuRelatorios {

    public static int exibirMenuRelatorios(Scanner sc) {
        System.out.println("\n=== MENU RELATÓRIOS ===");
        System.out.println("1 - Clientes e total de contatos");
        System.out.println("2 - Sumarização de dados");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");
        return Integer.parseInt(sc.nextLine());
    }
}
