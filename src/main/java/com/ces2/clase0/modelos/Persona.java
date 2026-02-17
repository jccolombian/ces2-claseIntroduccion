package com.ces2.clase0.modelos;

public abstract class Persona {

    private String nombre;
    private Double salario; // para el contratista seria la hora
    int TOPE_AUMENTO = 20;

    public Persona(String nom,Double sal){
        this.nombre = nom;
        this.salario = sal;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getNombre(){
        return "Nombre: " + nombre;
    }

    private String darDiaLibre(){
        return "Día libre para: "+getNombre()+"<br>";
    }
    public String promover(int porcentaje){
        String resultado = "Dando un acenso a: "+getNombre()+"<br>";
        resultado += darDiaLibre()+"<br>";
        //calling an abstract method
        resultado += aumentarPago(porcentaje);
        return resultado;
    }
    // an abstract method to be implemented in subclasses
    public abstract String aumentarPago(int porcentaje);

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", salario=" + salario +
                '}';
    }
}


