package ExercicioScanner;

import java.util.Scanner;

public class EX37 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valorCompra = sc.nextDouble();

        double desconto;

        if (valorCompra <= 100) {
            desconto = 0;
        } else if (valorCompra <= 300) {
            desconto = 0.05;
        } else if (valorCompra <= 500) {
            desconto = 0.10;
        } else {
            desconto = 0.15;
        }

        double valorDesconto = valorCompra * desconto;
        double valorFinal = valorCompra - valorDesconto;

        System.out.println("Valor original: R$ " + valorCompra);
        System.out.println("Desconto: R$ " + valorDesconto);
        System.out.println("Valor final: R$ " + valorFinal);

        sc.close();
    }
}
