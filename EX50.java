package ExercicioScanner;

import java.util.Scanner;

public class EX50 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        int plano, meses;
        String nomePlano = "";
        double valorMensal = 0;
        double valorSemDesconto, desconto = 0, valorFinal;

        System.out.println("===== PLANOS =====");
        System.out.println("1 - Básico - R$ 29,90 por mês");
        System.out.println("2 - Intermediário - R$ 59,90 por mês");
        System.out.println("3 - Premium - R$ 99,90 por mês");

        System.out.print("Escolha o plano: ");
        plano = sc.nextInt();

        System.out.print("Digite a quantidade de meses: ");
        meses = sc.nextInt();

        switch (plano) {
            case 1:
                nomePlano = "Básico";
                valorMensal = 29.90;
                break;

            case 2:
                nomePlano = "Intermediário";
                valorMensal = 59.90;
                break;

            case 3:
                nomePlano = "Premium";
                valorMensal = 99.90;
                break;

            default:
                System.out.println("Plano inválido!");
        }

        if (plano >= 1 && plano <= 3 && meses > 0) {

            valorSemDesconto = valorMensal * meses;

            if (meses >= 12) {
                desconto = valorSemDesconto * 0.10;
            }

            valorFinal = valorSemDesconto - desconto;

            System.out.println("\n===== RESUMO DO CONTRATO =====");
            System.out.println("Nome do plano: " + nomePlano);
            System.out.println("Valor mensal: R$ " + valorMensal);
            System.out.println("Quantidade de meses: " + meses);
            System.out.println("Valor sem desconto: R$ " + valorSemDesconto);
            System.out.println("Valor do desconto: R$ " + desconto);
            System.out.println("Valor final do contrato: R$ " + valorFinal);
        } else if (meses <= 0) {
            System.out.println("Quantidade de meses inválida!");
        }

        sc.close();
    }
}
