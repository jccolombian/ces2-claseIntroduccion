package com.ces2.clase0.modelos;

public class Persona2 {

    private static final int MAYOREDAD = 18;
    private String nombre;
    private int edad;

    public Persona2(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String imprimir() {
        return nombre + " " + edad;
    }

    public String retornarNombre() {
        return nombre;
    }

    public boolean esMayor() {
        return edad >= MAYOREDAD;
    }

    public String salario(int salario){
        final int salarioMinimo = 2_000_000;
        String resultado =  (salario>salarioMinimo)? "SI":"NO";
        return "Gana más del mínimo: " + resultado + " : SALARIO: "+salario;
    }

}
