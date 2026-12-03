package ExercicioScanner;

import java.util.Scanner;

public class EX25 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.print("Você tem CNH? (true ou false): ");
        boolean temCNH = sc.nextBoolean();

        if (idade >= 18 && temCNH == true) {
            System.out.println("Pode dirigir.");
        } else {
            System.out.println("Não pode dirigir.");
        }

        sc.close();
    }
}
