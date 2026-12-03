package ExercicioScanner;

import java.util.Scanner;

public class EX13 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o saldo da sua conta: R$ ");
        double saldo = sc.nextDouble();

        if (saldo > 0) {
            System.out.println("Você possui saldo disponível.");
        }

        sc.close();
    }
}
