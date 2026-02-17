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

import java.util.ArrayList;

@Controller
public class Controlador3 {

    @GetMapping("/ejemplo13")
    public String ejemplo13(Model model){

        String resultado = "";

        Pila pila1 = new Pila();
        pila1.insertar(20);
        pila1.insertar(5);
        pila1.insertar(600);
        resultado = pila1.imprimir();

        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/ejemplo14")
    public String ejemplo14(Model model){

        String resultado = "";

        Cola cola1 = new Cola();
        cola1.insertar(20);
        cola1.insertar(5);
        cola1.insertar(600);
        resultado = cola1.imprimir();
        // cola1.extraer(20);
        // resultado = cola1.imprimir();

        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/juego1")
    public String juego1(Model model){
        model.addAttribute("juego",new JuegoDeDados());
        return "vista6";
    }

    @PostMapping("/procesarJuego1")
    public String procesarJuego1(@RequestParam(value = "jugador1") String jugador1,
                                @RequestParam(value = "jugador2") String jugador2,
                                @Valid @ModelAttribute("juego") JuegoDeDados JuegoDeDados,
                                BindingResult juegoBindingResult,
                                Model model) {

        if (juegoBindingResult.hasErrors()) {
            for (FieldError error : juegoBindingResult.getFieldErrors()) {
                System.out.println("Field: " + error.getField());
                System.out.println("Error message: " + error.getDefaultMessage());
            }
            return "vista6";
        }

        String resultado = "";
        JuegoDeDados.iniciar(jugador1,jugador2);
        resultado = JuegoDeDados.jugar();
        resultado += JuegoDeDados.finalizar();

        model.addAttribute("resultado",resultado);
        return "vista5";
    }

    @GetMapping("/juego2")
    public String juego2(Model model){
        String resultado = "";
        model.addAttribute("resultado",resultado);
        model.addAttribute("juego",new JuegoAdivinaNumero());
        return "vista7";
    }

    @PostMapping("/procesarJuego2")
    public String procesarJuego2(@RequestParam(value = "numero") int numero,
                                 @Valid @ModelAttribute("juego") JuegoAdivinaNumero juegoAdivinaNumero,
                                 BindingResult juegoAdivinaBindingResult,
                                 Model model) {

        String resultado = "";

        if (juegoAdivinaBindingResult.hasErrors()) {
            for (FieldError error : juegoAdivinaBindingResult.getFieldErrors()) {
                System.out.println("Field: " + error.getField());
                System.out.println("Error message: " + error.getDefaultMessage());
            }

            model.addAttribute("resultado",resultado);
            return "vista7";
        }

        juegoAdivinaNumero.setNumero(numero);
        juegoAdivinaNumero.iniciar("","");
        resultado = juegoAdivinaNumero.jugar()+"<br>";

        model.addAttribute("resultado",resultado);
        model.addAttribute("juego",juegoAdivinaNumero);
        return "vista7";
    }

    @GetMapping("/ejemplo18")
    public String ejemplo18(Model model){

        StringBuilder resultado = new StringBuilder();

        ArrayList<Operacion2> lista1 = new ArrayList<Operacion2>();
        lista1.add(new Suma2(2, 34));
        lista1.add(new Resta2(3, 2));
        lista1.add(new Suma2(100, 1));
        for (Operacion2 op : lista1) {
            op.operar();
            resultado.append(op.imprimir()).append("<br>");
        }

        model.addAttribute("resultado", resultado.toString());
        return "vista5";
    }

}
