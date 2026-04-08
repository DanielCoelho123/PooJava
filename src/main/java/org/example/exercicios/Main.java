package org.example.exercicios;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Carro> carros = new ArrayList<>();

        carros.add(new Carro("Toyota", "Corolla", 2020, 95000.0));
        carros.add(new Carro("Honda", "Civic", 2019, 87000.0));
        carros.add(new Carro()); // construtor sem argumentos

        for (Carro c : carros) {
            c.exibir();
            System.out.println("Idade: " + c.idadeDoCarro() + " anos");
            System.out.println("---");
        }

        Carro.imprimirTotal();
        System.out.println("Ano do primeiro carro da história: " + Carro.ANO_PRIMEIRO_CARRO);
    }
}
