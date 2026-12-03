package ExercicioScanner;

import java.util.Scanner;

public class EX23 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu saldo: ");
        double saldo = sc.nextDouble();

        System.out.print("Digite o valor do produto: ");
        double valorProduto = sc.nextDouble();

        if (saldo >= valorProduto) {
            System.out.println("Compra aprovada.");
        } else {
            System.out.println("Saldo insuficiente.");
        }

        sc.close();
    }
}
