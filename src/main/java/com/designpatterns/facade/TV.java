package com.designpatterns.facade;

import java.util.ArrayList;
import java.util.List;

public class TV {
    List<String> operacoesRealizadas;

    public TV() {
        this.operacoesRealizadas = new ArrayList<>();
    }

    public void ligar() {
        operacoesRealizadas.add("TV ligada");
    }

    public void desligar() {
        operacoesRealizadas.add("TV desligada");
    }

    public void setCanal(int canal) {
        operacoesRealizadas.add("TV no canal " + canal);
    }

    public List<String> getOperacoesRealizadas() {
        return operacoesRealizadas;
    }
}
