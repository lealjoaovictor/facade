package com.designpatterns.facade;

import java.util.ArrayList;
import java.util.List;

public class Luzes {
    List<String> operacoesRealizadas;

    public Luzes() {
        this.operacoesRealizadas = new ArrayList<>();
    }

    public void acender() {
        operacoesRealizadas.add("Luzes acesas");
    }

    public void apagar() {
        operacoesRealizadas.add("Luzes apagadas");
    }

    public void setIntensidade(int intensidade) {
        operacoesRealizadas.add("Intensidade em " + intensidade);
    }

    public List<String> getOperacoesRealizadas() {
        return operacoesRealizadas;
    }
}
