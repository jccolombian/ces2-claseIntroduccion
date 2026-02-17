package com.ces2.clase0.modelos;

public class CajaDeAhorro {

    private final String documento;
    private float monto;

    public CajaDeAhorro(String documento, float monto) {
        this.documento = documento;
        this.monto = monto;
    }

    public CajaDeAhorro(String documento) {
        this.documento = documento;
        this.monto = 0;
    }

    public String imprimir() {
        return "Documento:" + documento + "  Saldo:" + monto;
    }

}
