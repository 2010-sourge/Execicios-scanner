package ExercicioScanner;

import java.util.Scanner;

public class EX20 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Você está logado? (true/false): ");
        boolean logado = sc.nextBoolean();

        if (logado == true) {
            System.out.println("Bem-vindo ao sistema.");
        }

        sc.close();
    }
}
