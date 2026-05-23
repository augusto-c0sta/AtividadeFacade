package app;

import facade.ViagemFacade;
import model.Cliente;

public class Main {

    public static void main(String[] args) {

        ViagemFacade facade = new ViagemFacade();

        // cenario 1
        Cliente cliente1 = new Cliente("João", "joao@email.com");
        facade.reservarViagem(cliente1, "Recife");

        System.out.println();

        // cenwrio   2
        Cliente cliente2 = new Cliente("Maria", "maria@email.com");
        facade.reservarViagem(cliente2, "São Paulo");
    }
}