package org.example.exercicios;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Carro> carros = new ArrayList<>();

        Carro c1 = new Carro();
        c1.setMarca("Toyota");
        c1.setModelo("Corolla");
        c1.setAno(2020);
        c1.setPreco(95000.0);

        Carro c2 = new Carro();
        c2.setMarca("Honda");
        c2.setModelo("Civic");
        c2.setAno(2019);
        c2.setPreco(87000.0);

        Carro c3 = new Carro();
        c3.setMarca("Ford");
        c3.setModelo("Ka");
        c3.setAno(1800); // ano inválido — deve exibir erro
        c3.setPreco(42000.0);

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
