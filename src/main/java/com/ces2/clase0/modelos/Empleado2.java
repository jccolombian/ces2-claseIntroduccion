package com.ces2.clase0.modelos;

public class Empleado2 extends Persona{

    public Empleado2(String name, Double sal){
        super(name,sal);
    }
    public String aumentarPago(int porcentaje) {
        String resultado = "<br>Aumento no aprobado. Para el EMPLEADO: "+getNombre();
        resultado += "<br>El "+porcentaje+" excede el "+TOPE_AUMENTO+"%";
        if (porcentaje <= TOPE_AUMENTO) {
            resultado = "<br>Salario anterior: "+getSalario();
            setSalario(getSalario()+(getSalario()*porcentaje));
            resultado += "<br>Aumento aprobado. Del "+porcentaje+"% del salario. EMPLEADO: "+getNombre();
            resultado += "<br> Salario nuevo: "+getSalario();
        }

        return resultado;

    }

}
