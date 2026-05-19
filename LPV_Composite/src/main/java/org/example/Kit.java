package org.example;

import java.util.ArrayList;
import java.util.List;

public class Kit extends Item {
    private List<Item> itens;

    public Kit(String descricao) {
        super(descricao);
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        this.itens.add(item);
    }

    public void removerItem(Item item) {
        this.itens.remove(item);
    }

    @Override
    public String obterItem() {
        String saida = "Kit: " + this.getDescricao() + "\n";
        for (Item item : itens) {
            saida += item.obterItem();
        }
        return saida;
    }
}
