package com.ces2.clase0.modelos;

public class Carta {

    public enum Palo {
        TREBOL, DIAMANTE, CORAZON, PICA
    };

    private int numero;
    private Palo palo;

    Carta(int numero, Palo palo) {
        this.numero = numero;
        this.palo = palo;
    }

    public String imprimir() {
        return numero + " - " + palo.toString().toLowerCase();
    }

    public Palo retornarPalo() {
        return palo;
    }

}
