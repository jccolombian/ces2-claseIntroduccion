package com.ces2.clase0.modelos;

public class Empleado implements Aumento{

    private String nombre;
    private Double salario;

    public Empleado(String nombre, Double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    @Override
    public String aumentarPago(int porcentaje) {
        String resultado = "<br>Aumento no aprobado. Para el EMPLEADO: "+getNombre();
        resultado += "<br>El "+porcentaje+" excede el "+INCREASE_CAP+"%";
        if (porcentaje <= INCREASE_CAP) {
            resultado = "<br>Salario anterior: "+getSalario();
            this.salario += (this.salario*porcentaje);
            resultado += "<br>Aumento aprobado. Del "+porcentaje+"% del salario. EMPLEADO: "+getNombre();
            resultado += "<br> Salario nuevo: "+getSalario();
        }

        return resultado;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", salario=" + salario +
                '}';
    }
}
