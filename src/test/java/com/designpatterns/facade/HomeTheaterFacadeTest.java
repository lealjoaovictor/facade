package com.designpatterns.facade;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HomeTheaterFacadeTest {
    @Test
    void tvDeveExecutarSuasOperacoesIsoladamente() {
        TV tv = new TV();
        tv.ligar();
        tv.setCanal(5);
        tv.desligar();

        assertEquals(3, tv.getOperacoesRealizadas().size());
        assertEquals("TV ligada", tv.getOperacoesRealizadas().get(0));
        assertEquals("TV no canal 5", tv.getOperacoesRealizadas().get(1));
        assertEquals("TV desligada", tv.getOperacoesRealizadas().get(2));
    }

    @Test
    void somDeveExecutarSuasOperacoesIsoladamente() {
        SomSurround som = new SomSurround();
        som.ligar();
        som.setVolume(5);

        assertEquals(2, som.getOperacoesRealizadas().size());
        assertEquals("Som ligado", som.getOperacoesRealizadas().get(0));
        assertEquals("Volume em 5", som.getOperacoesRealizadas().get(1));
    }

    @Test
    void luzesDevemExecutarSuasOperacoesIsoladamente() {
        Luzes luzes = new Luzes();
        luzes.apagar();
        luzes.setIntensidade(3);

        assertEquals(2, luzes.getOperacoesRealizadas().size());
        assertEquals("Luzes apagadas", luzes.getOperacoesRealizadas().get(0));
        assertEquals("Intensidade em 3", luzes.getOperacoesRealizadas().get(1));
    }

    @Test
    void assistirFilmeDeveCoordenarTodosOsSubsistemas() {
        TV tv = new TV();
        SomSurround som = new SomSurround();
        Luzes luzes = new Luzes();
        HomeTheaterFacade facade = new HomeTheaterFacade(tv, som, luzes);

        facade.assistirFilme();

        assertEquals(2, luzes.getOperacoesRealizadas().size());
        assertEquals(2, tv.getOperacoesRealizadas().size());
        assertEquals(2, som.getOperacoesRealizadas().size());
    }

    @Test
    void assistirFilmeDeveApagarAsLuzesAntesDeLigarATV() {
        TV tv = new TV();
        SomSurround som = new SomSurround();
        Luzes luzes = new Luzes();
        HomeTheaterFacade facade = new HomeTheaterFacade(tv, som, luzes);

        facade.assistirFilme();

        assertEquals("Luzes apagadas", luzes.getOperacoesRealizadas().get(0));
        assertEquals("Intensidade em 2", luzes.getOperacoesRealizadas().get(1));
        assertEquals("TV ligada", tv.getOperacoesRealizadas().get(0));
        assertEquals("TV no canal 7", tv.getOperacoesRealizadas().get(1));
        assertEquals("Som ligado", som.getOperacoesRealizadas().get(0));
        assertEquals("Volume em 8", som.getOperacoesRealizadas().get(1));
    }

    @Test
    void desligarTudoDeveReverterTodosOsSubsistemas() {
        TV tv = new TV();
        SomSurround som = new SomSurround();
        Luzes luzes = new Luzes();
        HomeTheaterFacade facade = new HomeTheaterFacade(tv, som, luzes);

        facade.desligarTudo();

        assertEquals("Som desligado", som.getOperacoesRealizadas().get(0));
        assertEquals("TV desligada", tv.getOperacoesRealizadas().get(0));
        assertEquals("Luzes acesas", luzes.getOperacoesRealizadas().get(0));
    }

    @Test
    void cicloCompletoAssistirFilmeEDepoisDesligarTudo() {
        TV tv = new TV();
        SomSurround som = new SomSurround();
        Luzes luzes = new Luzes();
        HomeTheaterFacade facade = new HomeTheaterFacade(tv, som, luzes);

        facade.assistirFilme();
        facade.desligarTudo();

        List<String> opsTV = tv.getOperacoesRealizadas();
        assertEquals(3, opsTV.size());
        assertTrue(opsTV.contains("TV ligada"));
        assertTrue(opsTV.contains("TV desligada"));
    }

    @Test
    void subsistemasDevemContinuarAcessiveisDiretamenteSemPassarPelaFacade() {
        TV tv = new TV();
        SomSurround som = new SomSurround();
        Luzes luzes = new Luzes();
        HomeTheaterFacade facade = new HomeTheaterFacade(tv, som, luzes);

        // a fachada nao esconde os subsistemas - eles continuam acessiveis
        tv.setCanal(99);
        som.setVolume(15);

        assertTrue(tv.getOperacoesRealizadas().contains("TV no canal 99"));
        assertTrue(som.getOperacoesRealizadas().contains("Volume em 15"));
    }
}
