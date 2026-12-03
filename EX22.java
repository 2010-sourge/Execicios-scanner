package ExercicioScanner;

import java.util.Scanner;

public class EX22 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a nota final do aluno: ");
        double nota = sc.nextDouble();

        if (nota >= 7) {
            System.out.println("Aprovado.");
        } else {
            System.out.println("Reprovado.");
        }

        sc.close();
    }
}
