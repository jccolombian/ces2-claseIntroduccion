package com.ces2.clase0.modelos;

public class Banco {

    private Cliente cliente1,cliente2,cliente3;

    public Banco() {
        cliente1 = new Cliente("Juan");
        cliente2 = new Cliente("Ana");
        cliente3 = new Cliente("Pedro");
    }

    public void operar() {
        cliente1.depositar (100);
        cliente2.depositar (150);
        cliente3.depositar (200);
        cliente3.extraer (150);
    }

    public String depositosTotales ()
    {
        int t = cliente1.retornarMonto () + cliente2.retornarMonto () + cliente3.retornarMonto ();
        String resultado = "El total de dinero en el banco es: " + t +"<br/>";
        resultado += "<br/>" + cliente1.imprimir();
        resultado += "<br/>" + cliente2.imprimir();
        resultado += "<br/>" + cliente3.imprimir();
        return resultado;
    }

    public Cliente getCliente1() {
        return cliente1;
    }
}
