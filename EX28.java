package ExercicioScanner;

import java.util.Scanner;

public class EX28 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o saldo da conta: ");
        double saldo = sc.nextDouble();

        System.out.print("Digite o valor do saque: ");
        double saque = sc.nextDouble();

        if (saque <= saldo) {
            double saldoRestante = saldo - saque;

            System.out.println("Saque realizado com sucesso.");
            System.out.println("Saldo restante: R$ " + saldoRestante);

        } else {
            System.out.println("Saldo insuficiente.");
        }

        sc.close();
    }
}
