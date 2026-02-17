package com.ces2.clase0.modelos;

public class PersonaPrueba {

    private String nombre;
    private int edad;
    public static int cantidad;

    public PersonaPrueba(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        cantidad++;
    }

    public String imprimir() {
        return nombre + " " + edad + " ";
    }

    public static PersonaPrueba mayor(PersonaPrueba per1, PersonaPrueba per2) {

        if (per1.edad >= per2.edad)
            return per1;
        else
            return per2;
    }

}
