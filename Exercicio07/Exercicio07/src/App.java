//Nome: Isabelly Alves T Bahia
//Matricula: 1261946888

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner (System.in);
        int nota;

        System.out.print("Digite a nota (0 a 100): ");

        nota = scanner.nextInt();

        while (nota < 0 || nota > 100) {
        System.out.println("Erro: nota inválida! Digite novamente.");

        System.out.print("Digite a nota (0 a 100): ");
            nota = scanner.nextInt();

        if (nota >= 90) {
            System.out.println("Conceito: A");

        } else if (nota >= 75 && nota < 90) {
            System.out.println("Conceito: B");

        } else if (nota >= 60 && nota < 75) {
            System.out.println("Conceito: C");
            
        } else {
            System.out.println("Conceito: D (Reprovado)");
        }


        }


    }
}
 