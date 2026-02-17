package com.ces2.clase0.modelos;

public abstract class Lista {

    public class Nodo {
        int info;
        Nodo sig;
    }

    protected Nodo raiz;

    public abstract void insertar(int x);

    public abstract int extraer(int x);

    public String imprimir() {
        StringBuilder salida = new StringBuilder();
        Nodo reco = raiz;
        while (reco != null) {
            salida.append(reco.info).append(" ");
            reco = reco.sig;
        }
        salida.append("<br>");
        return salida.toString();
    }

}
