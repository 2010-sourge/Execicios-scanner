package ExercicioScanner;

import java.util.Scanner;

public class EX44 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valorCompra = sc.nextDouble();

        double frete = (valorCompra >= 150) ? 0 : 20;

        System.out.println("Valor do frete: R$ " + frete);

        sc.close();
    }
}
