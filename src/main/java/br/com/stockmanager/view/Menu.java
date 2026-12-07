package br.com.stockmanager.view;
import java.util.Scanner;
import java.util.ArrayList;
import br.com.stockmanager.model.Produto;
import br.com.stockmanager.service.ProdutoService;
import br.com.stockmanager.model.Movimentacao;

public class Menu {
    private Scanner scanner = new Scanner(System.in);
    private ProdutoService produtoService = new ProdutoService();

    public void exibirMenu(){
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
    }

    private int lerOpcao() {

        if (scanner.hasNextInt()) {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            return opcao;
        }

            System.out.println("Digite um numero valido!");
            scanner.nextLine();
            return -1;
    }

    private void cadastrarProduto() {

        System.out.println("\n##### CADASTRO DE PRODUTO #####");

        try {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Preco: R$ ");
            double preco = Double.parseDouble(
                    scanner.nextLine()
            );

            System.out.print("Quantidade: ");
            int quantidade = Integer.parseInt(
                    scanner.nextLine()
            );

            System.out.print("Estoque minimo: ");
            int estoqueMin = Integer.parseInt(
                    scanner.nextLine()
            );

            Produto produto = produtoService.cadastrarProduto(
                    nome, preco, quantidade, estoqueMin
            );

            System.out.println("\nProduto cadastrado com sucesso");
            System.out.println(produto);

        } catch (NumberFormatException e) {

            System.out.println("Digite valores numericos validos!");

        } catch (IllegalArgumentException e) {

            System.out.println("Erro: " + e.getMessage());
        }
    }


    private void listarProdutos() {

        System.out.println("\n##### PRODUTOS CADASTRADOS #####");

        ArrayList<Produto> produtos =
                produtoService.listarProdutos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        for (Produto produto : produtos) {
            System.out.println(produto);
        }

        System.out.println("##### Valor Financeiro do estoque #####");
        for(Produto produto : produtoService.listarProdutos()){
            System.out.printf(
                    "Produto: %s | Valor: %.2f | Quantidade: %d | Total: %.2f%n",
                    produto.getNome(),
                    produto.getPreco(),
                    produto.getQuantidade(),
                    produtoService.calcularValorEstoque());
        }
        System.out.println("\nTotal de produtos: " + produtos.size());
    }


    private void buscarProduto() {

        System.out.println("\n##### BUSCAR PRODUTO #####");

        try {
            System.out.print("Digite o ID do produto: ");
            int id = Integer.parseInt(scanner.nextLine());

            Produto produto = produtoService.buscarProdutoPorId(id);

            if (produto == null) {
                System.out.println("Produto nao encontrado.");
            } else {
                System.out.println(produto);
            }

        } catch (NumberFormatException e) {
            System.out.println("Digite um ID valido!");
        }
    }

    private void atualizarProduto() {

        System.out.println("\n##### ATUALIZAR PRODUTO #####");

        try {
            System.out.print("Digite o ID do produto: ");
            int id = Integer.parseInt(scanner.nextLine());

            Produto produto = produtoService.buscarProdutoPorId(id);

            if (produto == null) {
                System.out.println("Produto nao encontrado.");
                return;
            }

            System.out.println("\nDados atuais:");
            System.out.println(produto);

            System.out.print("\nNovo nome: ");
            String nome = scanner.nextLine();

            System.out.print("Novo preco: R$ ");
            double preco = Double.parseDouble(
                    scanner.nextLine()
            );

            System.out.print("Novo estoque minimo: ");
            int estoqueMinimo = Integer.parseInt(
                    scanner.nextLine()
            );

            boolean atualizado = produtoService.atualizarProduto(id, nome, preco, estoqueMinimo);

            if (atualizado) {
                System.out.println("Produto atualizado com sucesso!");
            } else {
                System.out.println("Produto nao encontrado.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Digite valores numericos validos!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }


    private void excluirProduto() {

        System.out.println("\n##### EXCLUIR PRODUTO #####");

        try {
            System.out.print("Digite o ID do produto: ");
            int id = Integer.parseInt(scanner.nextLine());

            Produto produto = produtoService.buscarProdutoPorId(id);

            if (produto == null) {
                System.out.println("Produto nao encontrado.");
                return;
            }

            System.out.println(produto);

            System.out.print("Confirma a exclusao? (S/N): ");
            String confirmacao = scanner.nextLine();

            if (confirmacao.equalsIgnoreCase("S")) {

                if (produtoService.excluirProduto(id)) {
                    System.out.println("Produto excluido com sucesso!");
                } else {
                    System.out.println("Produto nao encontrado.");
                }

            } else {
                System.out.println("Exclusao cancelada.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Digite um ID valido!");
        }
    }

    private void entradaEstoque(){

        System.out.println("\n##### ENTRADA DE ESTOQUE #####");

        try {
            System.out.println("ID do produto: ");
            int id = Integer.parseInt(scanner.nextLine());

            Produto produto = produtoService.buscarProdutoPorId(id);

            if(produto == null){
                System.out.println("Produto nao encontrado");
                return;
            }

            System.out.println(produto);

            System.out.println("Quantidade de entrada: ");
            int quantidade = Integer.parseInt(scanner.nextLine());

            if(produtoService.entradaEstoque(id, quantidade)){
                System.out.println("Entrada registrada com sucesso!");

                System.out.println("Estoque atual: " + produto.getQuantidade());
            }
        }catch (NumberFormatException e){
            System.out.println("digite valores numericos validos!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void saidaEstoque() {
        System.out.println("\n##### SAIDA DE ESTOQUE #####");

        try {
            System.out.println("ID do produto: ");
            int id = Integer.parseInt(scanner.nextLine());

            Produto produto = produtoService.buscarProdutoPorId(id);

            if (produto == null) {
                System.out.println("Produto nao encontrado");
                return;
            }

            System.out.println(produto);

            System.out.println("Quantidade de saida: ");
            int quantidade = Integer.parseInt(scanner.nextLine());

            if (produtoService.saidaEstoque(id, quantidade)) {
                System.out.println("Saida registrada com sucesso!");

                System.out.println("Estoque atual: " + produto.getQuantidade());

                if(produto.estoqueBaixo()){
                    System.out.println("Produto com estoque baixo!");
                }
            }
        } catch(NumberFormatException e){
            System.out.println("Digite valores numericos validos");
        } catch (IllegalArgumentException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }


    private void listarEstoqueBaixo() {

        System.out.println("\n##### PRODUTOS COM ESTOQUE BAIXO #####");

        ArrayList<Produto> produtos = produtoService.listarEstoqueBaixo();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto com estoque baixo.");
            return;
        }

        for (Produto produto : produtos) {
            System.out.println(produto);

            int faltam = produto.getEstoqueMin() - produto.getQuantidade();

            System.out.println("Reposicao necessaria: " + faltam + " unidades.");

            System.out.println("---------------------------");
        }
        System.out.println("Total de produtos com estoque baixo: " + produtos.size());
    }


    private void listarMovimentacoes() {

        System.out.println("\n##### HISTORICO DE MOVIMENTACOES #####");

        ArrayList<Movimentacao> movimentacoes = produtoService.listarMovimentacoes();

        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentacao registrada.");
            return;
        }

        for (Movimentacao movimentacao : movimentacoes) {
            System.out.println(movimentacao);
        }

        System.out.println("\nTotal de movimentacoes: " + movimentacoes.size());
    }


    public void exibir() {
        int opcao;

        do {

        exibirMenu();
        opcao = lerOpcao();


            switch (opcao) {
                case 1:
                    cadastrarProduto();
                    break;

                case 2:
                    listarProdutos();
                    break;

                case 3:
                    buscarProduto();
                    break;

                case 4:
                    atualizarProduto();
                    break;

                case 5:
                    excluirProduto();
                    break;

                case 6:
                    entradaEstoque();
                    break;

                case 7:
                    saidaEstoque();
                    break;

                case 8:
                    listarEstoqueBaixo();
                    break;

                case 9:
                    listarMovimentacoes();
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
