// Nome: Isabelly Alves T Bahia
// Matrícula: 1261946888

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner (System.in);
    double valor1, valor2, resultado;
    char operador;

    System.out.print ("Digite o valor1: ");
        valor1 = scanner.nextDouble();

    System.out.print ("Digite a operação (+,-,*, /)");

    operador = scanner.next()charAt(0);

    System.out.print ("Digite o valor2: ");
        double valor2 = scanner.nextDouble();

    switch (operador) {
        case '+' :
        resultado = valor1 + valor2;

    System.out.println("Resultado:" + resultado);
      break;
         case '-':
        resultado = valor1 - valor2;
    System.out.println("Resultado:" + resultado);
     break;
         case '*':
        resultado = valor1 * valor2;
    System.out.println ("Resultado:" + resultado);
    break;
         case '/':
    if (valor2 != 0) {
        resultado = valor1/valor2;
    System.out.println("Resultado:" + resultado);

     } else { 
                    
    System.out.println("Erro: Divisão por Zero");
    }

    break;
    System.out.println ("Resultado:" + resultado);
    break;
    default:
        System.out.println ("Operador invalido.");




    



 





    }
}
