package org.example.exercicios;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Carro> carros = new ArrayList<>();

        Carro c1 = new Carro();
        c1.marca = "Toyota";
        c1.modelo = "Corolla";
        c1.ano = 2020;
        c1.preco = 95000.0;

        Carro c2 = new Carro();
        c2.marca = "Honda";
        c2.modelo = "Civic";
        c2.ano = 2019;
        c2.preco = 87000.0;

        Carro c3 = new Carro();
        c3.marca = "Ford";
        c3.modelo = "Ka";
        c3.ano = 2015;
        c3.preco = 42000.0;

        carros.add(c1);
        carros.add(c2);
        carros.add(c3);

        for (Carro c : carros) {
            c.exibir();
            System.out.println("Idade: " + c.idadeDoCarro() + " anos");
            System.out.println("---");
        }
    }
}
