package ExercicioScanner;

import java.util.Scanner;

public class EX08 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double numero = sc.nextDouble();

        double dobro = numero * 2;
        double metade = numero / 2;

        System.out.println("O dobro é: " + dobro);
        System.out.println("A metade é: " + metade);

        sc.close();
    }
}
