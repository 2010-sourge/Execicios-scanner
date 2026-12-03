package ExercicioScanner;

import java.util.Scanner;

public class EX17 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: R$ ");
        double valor = sc.nextDouble();

        if (valor >= 100) {
            System.out.println("Cliente ganhou desconto.");
        }

        sc.close();
    }
}
