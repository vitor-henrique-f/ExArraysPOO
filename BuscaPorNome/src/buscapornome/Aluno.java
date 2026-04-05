
package buscapornome;


public class Aluno {
    
    private String nome;
    private double nota;

    public Aluno(String nome, double nota) {
        this.nome = nome;
        if (nota > 0) {
            this.nota = nota;
        } else {
            System.out.println("Nota inválida");
        }
    }

    public void setNome(String nome){
       this.nome = nome;
    }
    
    public void setNota(double nota){
        if (nota > 0) {
            this.nota = nota;
        } else {
            System.out.println("Nota inválida");
        }
    }
    
    public String getNome() {
        return nome;
    }

    public double getNota() {
        return nota;
    }
    
}
