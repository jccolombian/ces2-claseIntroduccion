package com.ces2.clase0.modelos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Operacion {

    @NotNull(message = "Número 1 es obligatorio")
    @Min(value = 0, message = "Valor debe ser positivo")
    protected int valor1;

    @NotNull(message = "Número 2 es obligatorio")
    @Min(value = 0, message = "Valor debe ser positivo")
    protected int valor2;

    protected int resultado;

    public Operacion() {
    }

    public int getValor1() {
        return valor1;
    }

    public void setValor1(int valor1) {
        this.valor1 = valor1;
    }

    public int getValor2() {
        return valor2;
    }

    public void setValor2(int valor2) {
        this.valor2 = valor2;
    }

    public int getResultado() {
        return resultado;
    }

    public void setResultado(int resultado) {
        this.resultado = resultado;
    }
}
