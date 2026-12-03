package ExercicioScanner;

import java.util.Scanner;

public class EX07 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora? R$ ");
        double valorHora = sc.nextDouble();

        System.out.print("Quantas horas trabalhou no mês? ");
        int horas = sc.nextInt();

        double salarioBruto = valorHora * horas;

        System.out.println("Seu salário bruto é: R$ " + salarioBruto);

        sc.close();
    }
}
