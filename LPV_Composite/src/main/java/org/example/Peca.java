package org.example;


public class Peca extends Item {
    private int quantidade;

    public Peca(String descricao, int quantidade) {
        super(descricao);
        this.quantidade = quantidade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String obterItem() {
        return "Peça: " + this.getDescricao() + " - Quantidade: " + this.quantidade + "\n";
    }
}