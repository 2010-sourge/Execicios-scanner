package ExercicioScanner;

import java.util.Scanner;

public class EX04 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String produto = sc.nextLine();

        System.out.print("Digite o valor unitário: ");
        double valor = sc.nextDouble();

        System.out.print("Digite a quantidade comprada: ");
        int quantidade = sc.nextInt();

        double total = valor * quantidade;

        System.out.println("Produto: " + produto);
        System.out.println("Valor total da compra: R$ " + total);

        sc.close();
    }
}
