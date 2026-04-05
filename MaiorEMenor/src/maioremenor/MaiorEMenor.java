
package maioremenor;

import java.util.Scanner;


public class MaiorEMenor {

    
    public static void main(String[] args) {

      Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        int maior = numeros[0];
        int menor = numeros[0];
        int posMaior = 0;
        int posMenor = 0;

        for (int i = 1; i < numeros.length; i++) {

            if (numeros[i] > maior) {
                maior = numeros[i];
                posMaior = i;
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
                posMenor = i;
            }
        }

        System.out.println("\nMaior número: " + maior);
        System.out.println("Posição do maior: " + posMaior);

        System.out.println("\nMenor número: " + menor);
        System.out.println("Posição do menor: " + posMenor);


    }
    
}
