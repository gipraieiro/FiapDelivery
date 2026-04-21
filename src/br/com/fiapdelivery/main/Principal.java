package br.com.fiapdelivery.main;

import br.com.fiapdelivery.model.*;

public class Principal {
    public static void main(String[] args) {

        Caminhao caminhao = new Caminhao("ABC1234", 500.0, 6);
        Pacote pacote1 = new Pacote("BR999", 10.5, "Pendente");
        Rota rota1 = new Rota(pacote1, caminhao);

        rota1.iniciarEntrega();
        System.out.println("Status do pacote 1: " + pacote1.getStatus());

        Moto moto = new Moto("XYZ9876", 20.0, true);
        Pacote pacote2 = new Pacote("BR1000", 2.0, "Pendente");
        Rota rota2 = new Rota(pacote2, moto);

        rota2.iniciarEntrega();
        System.out.println("Status do pacote 2: " + pacote2.getStatus());
    }
}