package com.designpatterns.facade;

public class HomeTheaterFacade {
    TV tv;
    SomSurround somSurround;
    Luzes luzes;

    public HomeTheaterFacade(TV tv, SomSurround somSurround, Luzes luzes) {
        this.tv = tv;
        this.somSurround = somSurround;
        this.luzes = luzes;
    }

    public void assistirFilme() {
        luzes.apagar();
        luzes.setIntensidade(2);
        tv.ligar();
        tv.setCanal(7);
        somSurround.ligar();
        somSurround.setVolume(8);
    }

    public void desligarTudo() {
        somSurround.desligar();
        tv.desligar();
        luzes.acender();
    }
}
