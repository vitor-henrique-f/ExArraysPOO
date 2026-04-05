
package metodoarray;

import java.util.Scanner;

public class MetodoArray {


    public static void main(String[] args) {

      Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        SomaVetor.somar(numeros);
       
    }
    
}
