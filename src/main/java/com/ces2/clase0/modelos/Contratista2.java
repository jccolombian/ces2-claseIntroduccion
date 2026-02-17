package com.ces2.clase0.modelos;

public class Contratista2 extends Persona{

    public Contratista2(String name, Double sal){
        super(name,sal);
    }

    @Override
    public String aumentarPago(int porcentaje) {
        String resultado = "<br>Aumento no aprobado. Para el CONTRATISTA: "+getNombre();
        resultado += "<br>El "+porcentaje+" excede el "+TOPE_AUMENTO+"%";
        if (porcentaje <= TOPE_AUMENTO) {
            resultado = "<br>Valor hora anterior: "+getSalario();
            setSalario(getSalario()+(getSalario()*porcentaje));
            resultado += "<br>Aumento aprobado. Del "+porcentaje+"% del valor de la hora. CONTRATISTA: "+getNombre();
            resultado += "<br> Valor hora nuevo: "+getSalario();
        }

        return resultado;
    }
}
