
package inverterarray;

import java.util.Scanner;


public class InverterArray {

    public static void main(String[] args) {

      Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[4];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        int[] resultado = MetInverter.inverter(numeros);

        System.out.println("\nArray invertido:");
        for (int i = 0; i < resultado.length; i++) {
            System.out.print(resultado[i] + " ");
        }


    }
    
}
