package ExercicioScanner;

import java.util.Scanner;

public class EX26 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valorCompra = sc.nextDouble();

        if (valorCompra >= 150) {
            System.out.println("Frete grátis.");
        } else {
            System.out.println("Frete de R$ 20,00.");
        }

        sc.close();
    }
}
