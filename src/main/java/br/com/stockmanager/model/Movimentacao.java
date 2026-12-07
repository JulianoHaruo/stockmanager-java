package br.com.stockmanager.model;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimentacao {

    private final int idProduto;
    private final String nomeProduto;
    private final String tipo;
    private final int quantidade;
    private final LocalDateTime dataHora;

    public Movimentacao(int idProduto, String nomeProduto, String tipo, int quantidade) {
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.dataHora = LocalDateTime.now();
    }

    public int getIdProduto() {
        return idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public String getTipo() {
        return tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    @Override
    public String toString(){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        return String.format("[%s] | ID: %d | Produto: %s | Tipo: %s | Quantidade: %d",
                dataHora.format(formato), idProduto, nomeProduto, tipo, quantidade);
    }
}
