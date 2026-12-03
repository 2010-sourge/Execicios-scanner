package ExercicioScanner;

import java.util.Scanner;

public class EX14 {
    static void main() {

       Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de produtos no estoque: ");
        int quantidade = sc.nextInt();

        if (quantidade > 0) {
            System.out.println("Produto disponível para venda.");
        }

        sc.close();
    }
}
