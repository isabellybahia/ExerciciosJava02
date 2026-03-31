//Nome: Isabelly Alves Teixeira Bahia 
//Matrícula: 1261946888

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner (System.in);
        System.out.print("Digite um numero de saída: ");

        int N = scanner.nextInt();
        int multiplicador = 1;
         while (multiplicador <= 10) {
            System.out.println(N + " x " + multiplicador + " = " + (N * multiplicador));
            multiplicador++; 
            }


    }
}
