package ExercicioScanner;

import java.util.Scanner;

public class EX29 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valorCompra = sc.nextDouble();

        double valorFinal;

        if (valorCompra >= 200) {
            valorFinal = valorCompra - (valorCompra * 0.10);
        } else {
            valorFinal = valorCompra;
        }

        System.out.println("Valor final da compra: R$ " + valorFinal);

        sc.close();
    }
}
