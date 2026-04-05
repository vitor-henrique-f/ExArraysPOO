
package minisistemacadastro;

import java.util.Scanner;

public class MiniSistemaCadastro {

    public static void main(String[] args) {

       Scanner scanner = new Scanner(System.in);

        Cliente[] clientes = new Cliente[5];
        int quantidade = 0;

        int opcao;

        do {

            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    if (quantidade >= clientes.length) {
                        System.out.println("Array cheio! Não é possível cadastrar mais clientes.");
                    } else {

                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();

                        System.out.print("Email: ");
                        String email = scanner.nextLine();

                        clientes[quantidade] = new Cliente(nome, email);
                        quantidade++;

                        System.out.println("Cliente cadastrado com sucesso!");
                    }

                    break;

                case 2:

                    if (quantidade == 0) {
                        System.out.println("Nenhum cliente cadastrado.");
                    } else {

                        for (int i = 0; i < quantidade; i++) {
                            System.out.println("\nCliente " + (i + 1));
                            System.out.println("Nome: " + clientes[i].getNome());
                            System.out.println("Email: " + clientes[i].getEmail());
                        }

                    }

                    break;

                case 3:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while (opcao != 3);
        
    }
    
}
