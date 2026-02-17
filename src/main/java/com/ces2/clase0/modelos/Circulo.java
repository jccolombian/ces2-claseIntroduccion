package com.ces2.clase0.modelos;

public class Circulo {
    private final double PI ;
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
        this.PI =  3.14159265358979323846;
    }

    public double retornarPerimetro() {
        return 2 * PI * radio;
    }

    @Override
    public String toString() {
        return "Circulo{" +
                "PI=" + PI +
                ", radio=" + radio +
                '}';
    }
}
