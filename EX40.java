package ExercicioScanner;

import java.util.Scanner;

public class EX40 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o total gasto pelo cliente no mês: ");
        double totalGasto = sc.nextDouble();

        if (totalGasto <= 100) {
            System.out.println("Cliente comum.");
        } else if (totalGasto <= 500) {
            System.out.println("Cliente bronze.");
        } else if (totalGasto <= 1000) {
            System.out.println("Cliente prata.");
        } else {
            System.out.println("Cliente ouro.");
        }

        sc.close();

    }
    }

