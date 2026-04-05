
package inverterarray;

public class MetInverter {
    
    public static int[] inverter(int[] vetor) {

        int[] invertido = new int[vetor.length];

        for (int i = 0; i < vetor.length; i++) {
            invertido[i] = vetor[vetor.length - 1 - i];
        }
                
        return invertido;
    
}
}