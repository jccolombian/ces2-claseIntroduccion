package com.ces2.clase0.modelos;

public class Contratista implements Aumento{
    private String nombre;
    private Double valorHora;

    public Contratista(String nombre, Double hora) {
        this.nombre = nombre;
        this.valorHora = hora;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getvalorHora() {
        return valorHora;
    }

    public void setvalorHora(Double salario) {
        this.valorHora = salario;
    }

    @Override
    public String aumentarPago(int porcentaje) {
        String resultado = "<br>Aumento no aprobado. Para el CONTRATISTA: "+getNombre();
        resultado += "<br>El "+porcentaje+" excede el "+INCREASE_CAP+"%";
        if (porcentaje <= INCREASE_CAP) {
            resultado = "<br>Valor hora anterior: "+getvalorHora();
            this.valorHora += (this.valorHora*porcentaje);
            resultado += "<br>Aumento aprobado. Del "+porcentaje+"% del valor de la hora. CONTRATISTA: "+getNombre();
            resultado += "<br> Valor hora nuevo: "+getvalorHora();
        }

        return resultado;
    }

    @Override
    public String toString() {
        return "Contratista{" +
                "nombre='" + nombre + '\'' +
                ", valorHora=" + valorHora +
                '}';
    }
}
