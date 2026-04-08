package org.example.exercicios;

public class Main {
    public static void main(String[] args) {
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

        c1.exibir();
        System.out.println("Idade: " + c1.idadeDoCarro() + " anos");
        System.out.println("---");
        c2.exibir();
        System.out.println("Idade: " + c2.idadeDoCarro() + " anos");
    }
}
