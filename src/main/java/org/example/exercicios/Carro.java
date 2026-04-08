package org.example.exercicios;

public class Carro {
    String marca;
    String modelo;
    int ano;
    double preco;

    void exibir() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Preço: R$ " + preco);
    }

    int idadeDoCarro() {
        return 2026 - ano;
    }
}
