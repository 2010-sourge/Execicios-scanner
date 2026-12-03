package ExercicioScanner;

import java.util.Scanner;

public class EX43 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        String resultado = (numero % 2 == 0) ? "Número par." : "Número ímpar.";

        System.out.println(resultado);

        sc.close();
    }
}
