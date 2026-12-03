package ExercicioScanner;

import java.util.Scanner;

public class EX19 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("Número negativo.");
        }

        sc.close();
    }
}
