
package controledeprodutos;


public class Produto {
    
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido");
        }
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setPreco(double preco){
        if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido");
        }
    }
    
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
    
}
