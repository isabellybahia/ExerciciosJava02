// Nome: Isabelly Alves T Bahia
// Matricula: 1261946888

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println ("Digite um número: ");
        int numero = scanner.nextInt();

        if (numero % 2 == 0) { 
        System.out.println("O numero é par.");

        } else {

            System.out.println("O número é ímpar."); 
        }
}

}