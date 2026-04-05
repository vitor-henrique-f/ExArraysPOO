
package buscapornome;

import java.util.Scanner;


public class BuscaPorNome {

   
    public static void main(String[] args) {

      Scanner scanner = new Scanner(System.in);

        Aluno[] alunos = new Aluno[5];

        alunos[0] = new Aluno("Ana", 8.0);
        alunos[1] = new Aluno("Carlos", 7.5);
        alunos[2] = new Aluno("Julia", 9.0);
        alunos[3] = new Aluno("Pedro", 6.5);
        alunos[4] = new Aluno("Marina", 8.8);

        System.out.print("Digite o nome do aluno para buscar: ");
        String busca = scanner.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < alunos.length; i++) {

            if (alunos[i].getNome().equals(busca)) {
                System.out.println("Aluno encontrado!");
                System.out.println("Posição no array: " + i);
                encontrado = true;
                break;
            }

        }

        if (!encontrado) {
            System.out.println("Aluno não encontrado.");
        }

    }
    
}
