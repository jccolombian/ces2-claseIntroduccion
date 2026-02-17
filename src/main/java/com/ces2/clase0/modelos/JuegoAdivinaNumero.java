package com.ces2.clase0.modelos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

public class JuegoAdivinaNumero  implements Juego {

    private int numAdivina;
    public static int intentos;
    @Min(1)
    @Max(10)
    @Positive
    private int numero;

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public JuegoAdivinaNumero() {
    }

    @Override
    public void iniciar(String j1, String j2) {
        numAdivina = 1 + (int) (Math.random() * 10);
    }

    @Override
    public String jugar() {
        int numero = getNumero();
        String resultado = "";

        if (numAdivina < numero)
            resultado = "Salió: "+numAdivina+"<br>El número a adivinar es menor<br>";
        else if (numAdivina > numero)
            resultado = "Salió: "+numAdivina+"<br>El número a adivinar es mayor<br>";
        else
            resultado = finalizar();
        intentos++;

        return resultado;
    }

    @Override
    public String finalizar() {
        return "Salió: "+numAdivina+"<br>Ganaste luego de " + intentos + " intentos";
    }
}
