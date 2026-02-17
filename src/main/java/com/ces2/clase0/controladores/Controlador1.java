package com.ces2.clase0.controladores;

import com.ces2.clase0.modelos.Banco;
import com.ces2.clase0.modelos.Operacion;
import com.ces2.clase0.modelos.Resta;
import com.ces2.clase0.modelos.Suma;
import jakarta.validation.Valid;
import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Controlador1 {

    @GetMapping("/ejemplo1")
    public String ejemplo1(Model model){

        Banco banco1=new Banco();
        banco1.operar();
        String depositos = banco1.depositosTotales();

        model.addAttribute("resultado",depositos);
        model.addAttribute("cliente1",banco1.getCliente1());
        return "vista1";
    }

    String resultado = "";

    @GetMapping("/numeros")
    public String ejemplo2(Model model){
        model.addAttribute("operacion",new Operacion());
        model.addAttribute("resultado",resultado);
        return "vista2";
    }

    @PostMapping("/procesarDatos")
    public String procesarDatos(@RequestParam(value = "valor1", defaultValue = "0") String valor1,
                                  @RequestParam(value = "valor2", defaultValue = "0") String valor2,
                                  @Valid @ModelAttribute("operacion") Operacion operacion,
                                  BindingResult operacionBindingResult,
                                  Model model) {

        if (operacionBindingResult.hasErrors()) {
            for (FieldError error : operacionBindingResult.getFieldErrors()) {
                System.out.println("Field: " + error.getField());
                System.out.println("Error message: " + error.getDefaultMessage());
            }
            return "vista2";
        }

        Suma suma = new Suma();
        suma.setValor1(Integer.parseInt(valor1));
        suma.setValor2(Integer.parseInt(valor2));
        suma.operar();

        resultado += "El resultado de la suma es: ";
        resultado += suma.getResultado() + "<br/>";

        Resta resta = new Resta();
        resta.setValor1(Integer.parseInt(valor1));
        resta.setValor2(Integer.parseInt(valor2));
        resta.operar();

        resultado += "El resultado de la resta es: ";
        resultado += resta.getResultado() + "<br/>";

        model.addAttribute("resultado",resultado);
        model.addAttribute("operacion",new Operacion());
        return "vista2";
    }

}
