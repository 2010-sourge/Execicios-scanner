package ExercicioScanner;

import java.util.Scanner;

public class EX01 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite sua cidade: ");
        String cidade = sc.nextLine();

        System.out.println("\nApresentação:");
        System.out.println("Olá! Meu nome é " + nome +
                ", tenho " + idade + " anos e moro em " + cidade + ".");

        sc.close();
    }
}
