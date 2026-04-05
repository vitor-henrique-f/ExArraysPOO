
package arraydeobjetos;


public class ArrayDeObjetos {

    public static void main(String[] args) {

      Aluno[] alunos = new Aluno[3];
     
      alunos[0] = new Aluno("Ana", 8.5);
      alunos[1] = new Aluno("Carlos", 7.0);
      alunos[2] = new Aluno("Julia", 9.2);
      
      for (int i = 0; i < alunos.length; i++) {
            System.out.println("Nome: " + alunos[i].getNome());
            System.out.println("Nota: " + alunos[i].getNota());
            System.out.println();
        }
      
      double soma = 0;

        for (int i = 0; i < alunos.length; i++) {
            soma += alunos[i].getNota();
        }

        double media = soma / alunos.length;

        System.out.println("Média da turma: " + media);

        System.out.println("\nAlunos acima da média:");

        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].getNota() > media) {
                System.out.println(alunos[i].getNome() + " - " + alunos[i].getNota());
            }
      
    }
    
}
}    

