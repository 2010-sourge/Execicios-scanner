package ExercicioScanner;

import java.util.Scanner;

public class Ex02 {
    static void main() {
        Scanner sc = new Scanner(System.in);


        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("Digite a idade: ");
        int idade = sc.nextInt();

        System.out.print("Digite a nota final: ");
        double nota = sc.nextDouble();

        System.out.println("\nO aluno " + nome +
                " tem " + idade + " anos e obteve nota final " + nota + ".");

        sc.close();
    }
}
