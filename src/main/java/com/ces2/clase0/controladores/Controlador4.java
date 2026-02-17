package com.ces2.clase0.controladores;

import com.ces2.clase0.modelos.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class Controlador4 {


    @GetMapping("/ejemplo19")
    public String ejemplo19(Model model){

        StringBuilder resultado = new StringBuilder();

        List<Aumento> empleados = new ArrayList<>();
        empleados.add(new Empleado("Antonio", 3_000_000.0));
        empleados.add(new Contratista("Diego", 50_000.0));
        empleados.add(new Empleado("Luciana", 5_000_000.0));
        empleados.add(new Contratista("Mariana", 32_000.0));
        empleados.add(new Empleado("Oscar", 2_000_000.0));
        empleados.add(new Contratista("Lina", 52_000.0));
        empleados.add(new Empleado("Sara", 4_000_000.0));
        empleados.add(new Empleado("Luis", 5_000_000.0));

        for (Aumento empleado : empleados) {
            Empleado currentEmpleado;
            Contratista currentContratista;
            if (empleado instanceof Empleado) {
                currentEmpleado = (Empleado) empleado;
                // do some employee processing here
                resultado.append(currentEmpleado).append("<br>");
            } else if (empleado instanceof Contratista) {
                currentContratista = (Contratista) empleado;
                // do some contractor processing here
                resultado.append(currentContratista).append("<br>");
            }
        }

        resultado.append("Aumentando salarios: <br>");

        resultado.append(empleados.get(0).aumentarPago(12)).append("<br>");
        resultado.append(empleados.get(1).aumentarPago(8)).append("<br>");
        resultado.append(empleados.get(2).aumentarPago(23)).append("<br>");
        resultado.append(empleados.get(3).aumentarPago(30)).append("<br>");
        resultado.append(empleados.get(4).aumentarPago(25)).append("<br>");
        resultado.append(empleados.get(5).aumentarPago(10)).append("<br>");


        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/ejemplo20")
    public String ejemplo20(Model model){

        StringBuilder resultado = new StringBuilder();

        List<Aumento> empleados = new ArrayList<>();
        empleados.add(new Empleado("Antonio", 3_000_000.0));
        empleados.add(new Contratista("Diego", 50_000.0));
        empleados.add(new Empleado("Luciana", 5_000_000.0));
        empleados.add(new Contratista("Mariana", 32_000.0));
        empleados.add(new Empleado("Oscar", 2_000_000.0));
        empleados.add(new Contratista("Lina", 52_000.0));
        empleados.add(new Empleado("Sara", 4_000_000.0));
        empleados.add(new Empleado("Luis", 5_000_000.0));

        resultado.append("Aumentando un 18% a todos: <br>");

        for(Aumento a: empleados){
            resultado.append( ( (Aumento)a).aumentarPago((18)) ).append("<br>");
        }

        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/ejemplo21")
    public String ejemplo21(Model model){

        StringBuilder resultado = new StringBuilder();

        List<Persona> empleados = new ArrayList<>();
        empleados.add(new Empleado2("Antonio", 3_000_000.0));
        empleados.add(new Contratista2("Diego", 50_000.0));
        empleados.add(new Empleado2("Luciana", 5_000_000.0));
        empleados.add(new Contratista2("Mariana", 32_000.0));
        empleados.add(new Empleado2("Oscar", 2_000_000.0));
        empleados.add(new Contratista2("Lina", 52_000.0));
        empleados.add(new Empleado2("Sara", 4_000_000.0));
        empleados.add(new Empleado2("Luis", 5_000_000.0));

        for (Persona empleado : empleados) {
            Empleado2 currentEmpleado;
            Contratista2 currentContratista;
            if (empleado instanceof Empleado2) {
                currentEmpleado = (Empleado2) empleado;
                // do some employee processing here
                resultado.append(currentEmpleado).append("<br>");
            } else if (empleado instanceof Contratista2) {
                currentContratista = (Contratista2) empleado;
                // do some contractor processing here
                resultado.append(currentContratista).append("<br>");
            }
        }

        resultado.append("Aumentando salarios: <br>");

        resultado.append(empleados.get(0).promover(12)).append("<br>");
        resultado.append(empleados.get(1).promover(8)).append("<br>");
        resultado.append(empleados.get(2).promover(23)).append("<br>");
        resultado.append(empleados.get(3).promover(30)).append("<br>");
        resultado.append(empleados.get(4).promover(25)).append("<br>");
        resultado.append(empleados.get(5).promover(10)).append("<br>");


        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/ejemplo22")
    public String ejemplo22(Model model){

        StringBuilder resultado = new StringBuilder();

        List<Persona> empleados = new ArrayList<>();
        empleados.add(new Empleado2("Antonio", 3_000_000.0));
        empleados.add(new Contratista2("Diego", 50_000.0));
        empleados.add(new Empleado2("Luciana", 5_000_000.0));
        empleados.add(new Contratista2("Mariana", 32_000.0));
        empleados.add(new Empleado2("Oscar", 2_000_000.0));
        empleados.add(new Contratista2("Lina", 52_000.0));
        empleados.add(new Empleado2("Sara", 4_000_000.0));
        empleados.add(new Empleado2("Luis", 5_000_000.0));

        resultado.append("Aumentando un 18% a todos: <br>");

        for(Persona a: empleados){
            resultado.append( ( (Persona)a).promover((18)) ).append("<br>");
        }

        model.addAttribute("resultado",resultado);
        return "vista5";
    }


}
