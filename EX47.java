package ExercicioScanner;

import java.util.Scanner;

public class EX47 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        int opcao, quantidade;
        double preco = 0, total;

        System.out.println("===== CARDÁPIO =====");
        System.out.println("1 - Hambúrguer - R$ 25,00");
        System.out.println("2 - Pizza - R$ 40,00");
        System.out.println("3 - Salada - R$ 18,00");
        System.out.println("4 - Refrigerante - R$ 8,00");

        System.out.print("Escolha uma opção: ");
        opcao = sc.nextInt();

        System.out.print("Digite a quantidade: ");
        quantidade = sc.nextInt();

        switch (opcao) {
            case 1:
                preco = 25.00;
                break;

            case 2:
                preco = 40.00;
                break;

            case 3:
                preco = 18.00;
                break;

            case 4:
                preco = 8.00;
                break;

            default:
                System.out.println("Opção inválida!");
        }

        total = preco * quantidade;

        if (opcao >= 1 && opcao <= 4) {
            System.out.println("Valor total do pedido: R$ " + total);
        }

        sc.close();
    }
}
