package br.com.stockmanager.service;
import br.com.stockmanager.model.Produto;
import java.util.ArrayList;

public class ProdutoService {

    private final ArrayList<Produto> produtos = new ArrayList<>();
    private int proximoId = 1;

    public Produto cadastrarProduto(String nome, double preco, int quantidade, int estoqueMin) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome nao pode estar vazio."
            );
        }

        if (!Double.isFinite(preco) || preco <= 0) {
            throw new IllegalArgumentException(
                    "O preco deve ser positivo e valido."
            );
        }

        if (quantidade < 0) {
            throw new IllegalArgumentException(
                    "A quantidade nao pode ser negativa."
            );
        }

        if (estoqueMin < 0) {
            throw new IllegalArgumentException(
                    "O estoque minimo nao pode ser negativo."
            );
        }

        Produto produto = new Produto(
                proximoId,
                nome,
                preco,
                quantidade,
                estoqueMin
        );

        produtos.add(produto);
        proximoId++;

        return produto;
    }

    public ArrayList<Produto> listarProdutos() {
        return new ArrayList<>(produtos);
    }
}
