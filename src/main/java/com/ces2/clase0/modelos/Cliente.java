package com.ces2.clase0.modelos;

public class Cliente {

    private String nombre;
    private int monto;

    public Cliente(String nom) {
        nombre=nom;
        monto=0;
    }

    public void depositar(int m) {
        monto=monto+m;
    }

    public void extraer(int m) {
        monto=monto-m;
    }

    public int retornarMonto() {
        return monto;
    }

    public String imprimir() {
        return nombre+" tiene depositado la suma de "+monto;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", monto=" + monto +
                '}';
    }
}
