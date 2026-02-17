package com.ces2.clase0.modelos;

public abstract class Operacion2 {

    protected int valor1, valor2, resultado;

    public Operacion2(int valor1, int valor2) {
        this.valor1 = valor1;
        this.valor2 = valor2;
    }

    public abstract String imprimir();

    public abstract void operar();
}
