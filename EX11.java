package ExercicioScanner;


import java.util.Scanner;

public class EX11 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        if (idade >= 18) {
            System.out.println("Entrada permitida.");
        }

        sc.close();

    }
}
