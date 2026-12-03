package ExercicioScanner;

import java.util.Scanner;

public class EX16 {
    static void main() {

        Scanner sc = new Scanner(System.in);


        System.out.print("Digite a velocidade do veículo: ");
        int velocidade = sc.nextInt();

        if (velocidade > 80) {
            System.out.println("Você foi multado.");
        }

        sc.close();
    }
}
