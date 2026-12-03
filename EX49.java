package ExercicioScanner;

import java.util.Scanner;

public class EX49 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        int tipo;
        double litros, preco = 0, total;

        System.out.println("===== POSTO DE COMBUSTÍVEL =====");
        System.out.println("1 - Gasolina - R$ 5,80");
        System.out.println("2 - Etanol - R$ 4,20");
        System.out.println("3 - Diesel - R$ 6,00");

        System.out.print("Escolha o tipo de combustível: ");
        tipo = sc.nextInt();

        System.out.print("Digite a quantidade de litros: ");
        litros = sc.nextDouble();

        switch (tipo) {
            case 1:
                preco = 5.80;
                break;

            case 2:
                preco = 4.20;
                break;

            case 3:
                preco = 6.00;
                break;

            default:
                System.out.println("Tipo de combustível inválido!");
        }

        total = preco * litros;

        if (tipo >= 1 && tipo <= 3) {
            System.out.println("Valor total a pagar: R$ " + total);
        }

        sc.close();
    }
}
