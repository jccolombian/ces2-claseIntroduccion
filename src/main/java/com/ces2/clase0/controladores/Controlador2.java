package com.ces2.clase0.controladores;

import com.ces2.clase0.modelos.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Controlador2 {

    @GetMapping("/ejemplo3")
    public String ejemplo3(Model model){
        String resultado = "Valor del atributo estático cantidad: " + PersonaPrueba.cantidad;
        PersonaPrueba persona1 = new PersonaPrueba("Juan",30);
        resultado += "<br/>" + persona1.imprimir();

        resultado += "Valor del atributo estático cantidad: " + PersonaPrueba.cantidad;
        PersonaPrueba persona2 = new PersonaPrueba("Ana",20);
        resultado += "<br/>" + persona2.imprimir();

        resultado += "Valor del atributo estático cantidad: " + PersonaPrueba.cantidad;
        PersonaPrueba persona3 = new PersonaPrueba("Luis",10);
        resultado += "<br/>" + persona3.imprimir();

        resultado += "Valor del atributo estático cantidad: " + PersonaPrueba.cantidad;

        resultado += "Consultando a persona2: "+ persona2.cantidad;

        model.addAttribute("resultado",resultado);
        return "vista3";
    }

    @GetMapping("/ejemplo4")
    public String ejemplo4(Model model){

        PersonaPrueba persona1 = new PersonaPrueba("Juan", 33);
        PersonaPrueba persona2 = new PersonaPrueba("Ana", 50);
        String resultado = persona1.imprimir();
        resultado += "<br/>" + persona2.imprimir();
        PersonaPrueba personaMayor = PersonaPrueba.mayor(persona1, persona2);
        resultado += "<br/>" + "Persona con mayor edad";
        resultado += "<br/>" + personaMayor.imprimir();

        model.addAttribute("resultado",resultado);
        return "vista3";
    }

    @GetMapping("/ejemplo5")
    public String ejemplo5(Model model){

        Circulo circulo1 = new Circulo(5);

        String resultado = "El perimetro del circulo";
        resultado += "<br>" + circulo1;
        resultado += "<br>es " + circulo1.retornarPerimetro();
        model.addAttribute("resultado",resultado);
        return "vista3";
    }

    @GetMapping("/ejemplo6")
    public String ejemplo6(Model model){

        CajaDeAhorro caja1 = new CajaDeAhorro("21222333", 1000);
        CajaDeAhorro caja2 = new CajaDeAhorro("36454444");



        String resultado = "Primer cliente:";
        resultado += "<br>" + caja1.imprimir();
        resultado += "<br> Segundo cliente:";
        resultado += "<br>" + caja2.imprimir();
        model.addAttribute("resultado",resultado);
        return "vista3";
    }

    @GetMapping("/ejemplo7")
    public String ejemplo7(Model model){

        Persona2 persona1 = new Persona2("Juan", 23);

        String resultado = "P";

        if (persona1.esMayor())
            resultado = "Es mayor de edad " + persona1.retornarNombre();
        else
            resultado = "No es mayor de edad " + persona1.retornarNombre();

        resultado += "<br>" + persona1.salario(2_300_000);

        model.addAttribute("resultado",resultado);
        return "vista3";
    }

    String resultado = "";

    @GetMapping("/numeros2")
    public String ejemplo8Numeros(Model model){
        model.addAttribute("operacion",new Operacion());
        model.addAttribute("operaciones",Operaciones.values());
        model.addAttribute("resultado",resultado);
        return "vista4";
    }

    @PostMapping("/procesarDatosEnums")
    public String procesarDatosEnums(@RequestParam(value = "valor1", defaultValue = "0") int valor1,
                                @RequestParam(value = "valor2", defaultValue = "0") int valor2,
                                     @RequestParam(value = "operaciones", defaultValue = "0") String operacionSelect,
                                @Valid @ModelAttribute("operacion") Operacion operacion,
                                BindingResult operacionBindingResult,
                                Model model) {
        String resultado = "";
        if (operacionBindingResult.hasErrors()) {
            for (FieldError error : operacionBindingResult.getFieldErrors()) {
                System.out.println("Field: " + error.getField());
                System.out.println("Error message: " + error.getDefaultMessage());
            }
            model.addAttribute("operaciones",Operaciones.values());
            return "vista4";
        }

        if (Operaciones.valueOf(operacionSelect) == Operaciones.SUMA) {
            Suma suma = new Suma();
            suma.setValor1(valor1);
            suma.setValor2(valor2);
            suma.operar();

            resultado += "El resultado de la suma es: ";
            resultado += suma.getResultado() + "<br/>";
        }

        if (Operaciones.valueOf(operacionSelect) == Operaciones.RESTA) {

            Resta resta = new Resta();
            resta.setValor1(valor1);
            resta.setValor2(valor2);
            resta.operar();

            resultado += "El resultado de la resta es: ";
            resultado += resta.getResultado() + "<br/>";

        }

        if (Operaciones.valueOf(operacionSelect) == Operaciones.MULTIPLICACION
                || Operaciones.valueOf(operacionSelect) == Operaciones.DIVISION) {
            resultado += "Operación inválida";
        }

        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/ejemplo9")
    public String ejemplo9(Model model){

        String resultado = "";
        Mazo mazo = new Mazo();
        resultado = String.valueOf(mazo.imprimir());
        resultado += mazo.sacarUnaCarta();

        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/ejemplo10")
    public String ejemplo10(Model model){

        String resultado = "";
        Mes mes1 = Mes.AGOSTO;
        resultado = mes1 + " " + mes1.retornarNumero(); // AGOSTO 8

        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/ejemplo11")
    public String ejemplo11(Model model){

        String resultado = "";
        for (Mes mes : Mes.values())
            resultado += mes + " " + mes.retornarNumero()+"<br>";

        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/ejemplo12")
    public String ejemplo12(Model model){

        String resultado = "";

        resultado += "Máximo y mínimo valor para un tipo de dato byte:<br>";
        resultado += Byte.MIN_VALUE + " " + Byte.MAX_VALUE+"<br>";
        resultado += "Máximo y mínimo valor para un tipo de dato short:<br>";
        resultado += Short.MIN_VALUE + " " + Short.MAX_VALUE+"<br>";
        resultado += "Máximo y mínimo valor para un tipo de dato int:<br>";
        resultado += Integer.MIN_VALUE + " " + Integer.MAX_VALUE+"<br>";
        resultado += "Máximo y mínimo valor para un tipo de dato long:<br>";
        resultado += Long.MIN_VALUE + " " + Long.MAX_VALUE+"<br>";
        resultado += "Máximo y mínimo valor para un tipo de dato float:<br>";
        resultado += Float.MIN_VALUE + " " + Float.MAX_VALUE+"<br>";
        resultado += "Máximo y mínimo valor para un tipo de dato double:<br>";
        resultado += Double.MIN_VALUE + " " + Double.MAX_VALUE+"<br>";

        model.addAttribute("resultado",resultado);
        return "vista5";
    }

}
