package ExercicioScanner;

import java.util.Scanner;

public class EX24 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("Número par.");
        } else {
            System.out.println("Número ímpar.");
        }

        sc.close();
    }
}
