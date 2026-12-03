package ExercicioScanner;

import java.util.Scanner;

public class EX18 {
    static void main() {

        Scanner sc = new Scanner(System.in);


        System.out.print("Digite a porcentagem de presença do aluno: ");
        double presenca = sc.nextDouble();

        if (presenca >= 75) {
            System.out.println("Presença suficiente.");
        }

        sc.close();
    }
}
