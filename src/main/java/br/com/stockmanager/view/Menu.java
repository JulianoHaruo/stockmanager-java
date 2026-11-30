package br.com.stockmanager.view;
import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in);

    public void exibir() {
        int opcao;

        do {
            System.out.println("\n##### GERENCIAMENTO DE ESTOQUE #####");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produto");
            System.out.println("4 - Atualizar produto");
            System.out.println("5 - Excluir produto");
            System.out.println("6 - Entrada de estoque");
            System.out.println("7 - Saida de estoque");
            System.out.println("8 - Estoque baixo");
            System.out.println("9 - Historico");
            System.out.println("0 - Sair");
            System.out.println("################################");
            System.out.print("Escolha uma opcao: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();

            } else {
                System.out.println("Digite um numero valido!");
                opcao = 0;
            }

            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar produto");
                    break;

                case 2:
                    System.out.println("Listar produtos");
                    break;

                case 3:
                    System.out.println("Buscar produto");
                    break;

                case 4:
                    System.out.println("Atualizar produto");
                    break;

                case 5:
                    System.out.println("Excluir produto");
                    break;

                case 6:
                    System.out.println("Entrada de estoque");
                    break;

                case 7:
                    System.out.println("Saida de estoque");
                    break;

                case 8:
                    System.out.println("Estoque baixo");
                    break;

                case 9:
                    System.out.println("Historico");
                    break;

                case 0:
                    System.out.println("Encerrando Gerenciador");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }
}
