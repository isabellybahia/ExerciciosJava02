// Nome: Isabelly Alves T Bahia
// Matrícula: 1261946888

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        

        Scanner scanner = new Scanner (System.in);

        System.out.print ("Digite Lado A: ");
        int LadoA = scanner.nextInt();

        System.out.print ("Digite LadoB: ");
        int LadoB = scanner.nextInt();

        System.out.print("Digite LadoC:");
        int LadoC = scanner.nextInt();

        if (LadoA==LadoB && LadoA==LadoC) {
            System.out.print("Triângulo Equilátero.");

        } else if (LadoA==LadoB && LadoA!= LadoC) {
            System.out.print("Triângulo Isósceles.");

         } else {

            System.out.print("Triângulo Escaleno.");
         }


                
                    
                
    }



    }

