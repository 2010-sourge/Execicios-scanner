package ExercicioScanner;

import java.util.Scanner;

public class EX15 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura atual: ");
        double temperatura = sc.nextDouble();

        if (temperatura > 30) {
            System.out.println("Está muito quente hoje.");
        }

        sc.close();
    }
}
