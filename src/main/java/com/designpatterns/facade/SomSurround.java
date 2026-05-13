package com.designpatterns.facade;

import java.util.ArrayList;
import java.util.List;

public class SomSurround {
    List<String> operacoesRealizadas;

    public SomSurround() {
        this.operacoesRealizadas = new ArrayList<>();
    }

    public void ligar() {
        operacoesRealizadas.add("Som ligado");
    }

    public void desligar() {
        operacoesRealizadas.add("Som desligado");
    }

    public void setVolume(int volume) {
        operacoesRealizadas.add("Volume em " + volume);
    }

    public List<String> getOperacoesRealizadas() {
        return operacoesRealizadas;
    }
}
