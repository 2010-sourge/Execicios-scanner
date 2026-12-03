package ExercicioScanner;

import java.util.Scanner;

public class EX03 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu ano de nascimento: ");
        int anoNascimento = sc.nextInt();

        int idade = 2026 - anoNascimento;

        System.out.println("Sua idade aproximada é: " + idade + " anos.");

        sc.close();
    }
}
