
package numerospares;

import java.util.Scanner;


public class NumerosPares {

    
    public static void main(String[] args) {

       Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[8];
        int contadorPares = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("\nNúmeros pares:");

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
                contadorPares++;
            }
        }
        
    System.out.println("\nQuantidade de números pares: " + contadorPares);
}
}
