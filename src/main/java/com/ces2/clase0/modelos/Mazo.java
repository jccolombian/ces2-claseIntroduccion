package com.ces2.clase0.modelos;

public class Mazo {

    private Carta[] cartas;

    public Mazo() {
        cartas = new Carta[8];
        cartas[0] = new Carta(1, Carta.Palo.TREBOL);
        cartas[1] = new Carta(2, Carta.Palo.TREBOL);
        cartas[2] = new Carta(1, Carta.Palo.DIAMANTE);
        cartas[3] = new Carta(2, Carta.Palo.DIAMANTE);
        cartas[4] = new Carta(1, Carta.Palo.PICA);
        cartas[5] = new Carta(2, Carta.Palo.PICA);
        cartas[6] = new Carta(1, Carta.Palo.CORAZON);
        cartas[7] = new Carta(2, Carta.Palo.CORAZON);
    }

    public StringBuilder imprimir() {
        StringBuilder datos = new StringBuilder("Listado completo del mazo de cartas: <br>");
        for (Carta carta : cartas)
            datos.append(carta.imprimir()).append("<br>");
        return datos;
    }

    public String sacarUnaCarta() {
        String datos = "<br>Una carta elegida al azar:<br>";
        Carta carta = cartas[(int) (Math.random() * 8)];
        datos += carta.imprimir();
        switch (carta.retornarPalo()) {
            case CORAZON:
                datos += " Gana 4 puntos";
                break;
            case DIAMANTE:
                datos += " Gana 3 puntos";
                break;
            case PICA:
                datos += " Gana 2 puntos";
                break;
            case TREBOL:
                datos += " Gana 1 puntos";
                break;
        }
        return datos;
    }
}
