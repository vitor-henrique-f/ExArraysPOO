
package controledeprodutos;


public class ControleDeProdutos {

    
    public static void main(String[] args) {

        Produto[] produtos = new Produto[5];

        produtos[0] = new Produto("Notebook", 3500);
        produtos[1] = new Produto("Mouse", 80);
        produtos[2] = new Produto("Teclado", 150);
        produtos[3] = new Produto("Monitor", 900);
        produtos[4] = new Produto("Headset", 250);

        Produto maisCaro = produtos[0];
        double total = 0;

        for (int i = 0; i < produtos.length; i++) {

            total += produtos[i].getPreco();

            if (produtos[i].getPreco() > maisCaro.getPreco()) {
                maisCaro = produtos[i];
            }
        }

        System.out.println("Produto mais caro: " + maisCaro.getNome());
        System.out.println("Preço: " + maisCaro.getPreco());

        System.out.println("\nValor total do estoque: " + total);
    }

    }
    

