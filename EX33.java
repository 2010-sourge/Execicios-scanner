package ExercicioScanner;

import java.util.Scanner;

public class EX33 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu salário: ");
        double salario = sc.nextDouble();

        if (salario <= 1500) {
            System.out.println("Salário baixo.");
        } else if (salario <= 3000) {
            System.out.println("Salário médio.");
        } else if (salario <= 7000) {
            System.out.println("Salário bom.");
        } else {
            System.out.println("Salário alto.");
        }

        sc.close();
    }
}
