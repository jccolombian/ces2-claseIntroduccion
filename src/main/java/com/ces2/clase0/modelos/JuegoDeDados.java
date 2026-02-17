package com.ces2.clase0.modelos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class JuegoDeDados implements Juego{

    private int dado1, dado2;

    @NotNull
    @NotBlank
    @Size(min = 2, max = 30)
    private String jugador1;

    @NotNull
    @NotBlank
    @Size(min = 2, max = 30)
    private String jugador2;

    public JuegoDeDados() {

    }

    public String getJugador1() {
        return jugador1;
    }

    public void setJugador1(String jugador1) {
        this.jugador1 = jugador1;
    }

    public String getJugador2() {
        return jugador2;
    }

    public void setJugador2(String jugador2) {
        this.jugador2 = jugador2;
    }

    public void iniciar(String j, String j2) {
        jugador1 = j;
        jugador2 = j2;
    }

    public String jugar() {
        String resultado = "";
        dado1 = 1 + (int) (Math.random() * 6);
        dado2 = 1 + (int) (Math.random() * 6);
        resultado = jugador1 + " le salió el valor " + dado1 + "<br>";
        resultado += jugador2 + " le salió el valor " + dado2 + "<br>";
        return resultado;
    }

    public String finalizar() {
        String resultado = "";
        if (dado1 > dado2)
            resultado = "Gano " + jugador1 + " con un valor de " + dado1 + "<br>";
        else if (dado2 > dado1)
            resultado += "Gano " + jugador2 + " con un valor de " + dado2 + "<br>";
        else
            resultado += "Empataron los dos jugadores con el valor " + dado1 + "<br>";
        return resultado;
    }
}
