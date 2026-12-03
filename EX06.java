package ExercicioScanner;

import java.util.Scanner;

public class EX06 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a medida em metros: ");
        double metros = sc.nextDouble();

        double centimetros = metros * 100;

        System.out.println("A medida em centímetros é: " + centimetros + " cm");

        sc.close();
    }
}
