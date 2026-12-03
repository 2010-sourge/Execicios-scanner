package ExercicioScanner;

import java.util.Scanner;

public class EX41 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        String mensagem = (idade >= 18) ? "Maior de idade." : "Menor de idade.";

        System.out.println(mensagem);

        sc.close();
    }
}
