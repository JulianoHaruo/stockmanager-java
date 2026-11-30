package br.com.stockmanager.model;

public class Produto {

    private int id;
    private String nome;
    private double preco;
    private int quantidade;
    private int estoqueMin;

    public Produto(int id, String nome, double preco, int quantidade, int estoqueMin) {

        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.estoqueMin = estoqueMin;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getEstoqueMin() {
        return estoqueMin;
    }

    public void setEstoqueMin(int estoqueMin) {
        this.estoqueMin = estoqueMin;
    }

    public boolean estoqueBaixo() {
        return quantidade < estoqueMin;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Produto: %s | Preco: R$ %.2f | " +
                        "Quantidade: %d | Estoque minimo: %d", id, nome, preco, quantidade, estoqueMin
        );
    }
}
