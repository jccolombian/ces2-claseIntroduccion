package com.ces2.clase0.modelos;

public class Cola extends Lista{

    public void insertar(int x) {
        Nodo nuevo = new Nodo();
        nuevo.info = x;
        if (raiz == null) {
            nuevo.sig = raiz;
            raiz = nuevo;
        } else {
            Nodo reco = raiz;
            while (reco.sig != null)
                reco = reco.sig;
            reco.sig = nuevo;
        }
    }

    public int extraer(int x) {
        if (raiz == null)
            return Integer.MAX_VALUE;
        else {
            int valor = raiz.info;
            raiz = raiz.sig;
            return valor;
        }
    }

}
