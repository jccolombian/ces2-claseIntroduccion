package com.ces2.clase0.modelos;

public class Resta2 extends Operacion2{

    public Resta2(int valor1, int valor2) {
        super(valor1, valor2);
    }

    @Override
    public void operar() {
        resultado = valor1 - valor2;
    }

    @Override
    public String imprimir(){
        return "Resta: "+valor1+" y "+valor2+" : "+resultado;
    }
}
