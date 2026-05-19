package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KitTest {

    @Test
    public void deveRetornarDescricaoDoKitVazio() {
        Kit kitTransito = new Kit("Kit Básico");

        assertEquals("Kit: Kit Básico\n", kitTransito.obterItem());
    }

    @Test
    public void deveRetornarItensDoKitComPecas() {
        Kit kitEscolar = new Kit("Kit Uniforme Escolar");

        Peca peca1 = new Peca("Camisa Branca", 2);
        Peca peca2 = new Peca("Calça Azul", 1);

        kitEscolar.adicionarItem(peca1);
        kitEscolar.adicionarItem(peca2);

        String resultadoEsperado = "Kit: Kit Uniforme Escolar\n" +
                "Peça: Camisa Branca - Quantidade: 2\n" +
                "Peça: Calça Azul - Quantidade: 1\n";

        assertEquals(resultadoEsperado, kitEscolar.obterItem());
    }

    @Test
    public void deveRetornarEstruturaComSubKits() {
        Kit loteAtacado = new Kit("Lote Distribuidora");

        Kit kitInverno = new Kit("Combo Inverno");
        Peca casaco = new Peca("Moletom Preto", 1);
        kitInverno.adicionarItem(casaco);

        Peca pecaAvulsa = new Peca("Boné Aba Reta", 5);

        loteAtacado.adicionarItem(kitInverno);
        loteAtacado.adicionarItem(pecaAvulsa);

        String resultadoEsperado = "Kit: Lote Distribuidora\n" +
                "Kit: Combo Inverno\n" +
                "Peça: Moletom Preto - Quantidade: 1\n" +
                "Peça: Boné Aba Reta - Quantidade: 5\n";

        assertEquals(resultadoEsperado, loteAtacado.obterItem());
    }

    @Test
    public void deveRemoverItemDoKitComSucesso() {
        Kit kitPromocional = new Kit("Kit Verão");
        Peca peca1 = new Peca("Camiseta Regata", 1);
        Peca peca2 = new Peca("Bermuda Tactel", 1);

        kitPromocional.adicionarItem(peca1);
        kitPromocional.adicionarItem(peca2);

        kitPromocional.removerItem(peca2);

        String resultadoEsperado = "Kit: Kit Verão\n" +
                "Peça: Camiseta Regata - Quantidade: 1\n";

        assertEquals(resultadoEsperado, kitPromocional.obterItem());
    }
}