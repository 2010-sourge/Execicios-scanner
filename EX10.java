package ExercicioScanner;

import java.util.Scanner;

public class EX10 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do funcionário: ");
        String nome = sc.nextLine();

        System.out.print("Digite o cargo: ");
        String cargo = sc.nextLine();

        System.out.print("Digite o salário: R$ ");
        double salario = sc.nextDouble();

        System.out.print("O funcionário está ativo? (true/false): ");
        boolean ativo = sc.nextBoolean();

        System.out.println("\nDados do funcionário:");
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$ " + salario);
        System.out.println("Está ativo: " + ativo);

        sc.close();
    }
}
