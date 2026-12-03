package ExercicioScanner;

import java.util.Scanner;

public class EX09 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("A temperatura em Fahrenheit é: " + fahrenheit + " °F");

        sc.close();
    }
}
