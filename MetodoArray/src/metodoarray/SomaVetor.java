
package metodoarray;



public class SomaVetor {
    
    public static int somar(int[] vetor) {
        int soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            soma += vetor[i];
        }
        System.out.println("\nO resultado da soma é: " + soma);
        return soma;
    }    
    
}
