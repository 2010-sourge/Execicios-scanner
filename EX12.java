package ExercicioScanner;

import java.util.Scanner;

public class EX12 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a nota do aluno: ");
        double nota = sc.nextDouble();

        if (nota >= 7) {
            System.out.println("Aluno aprovado.");
        }

        sc.close();
    }
}
