package org.example.exercicios;

public class Carro {
    private String marca;
    private String modelo;
    private int ano;
    private double preco;
    static int totalCarros = 0;
    static final int ANO_PRIMEIRO_CARRO = 1886;

    public Carro() {
        this.marca = "Desconhecido";
        this.modelo = "Desconhecido";
        this.ano = 2000;
        this.preco = 0.0;
        totalCarros++;
    }

    public Carro(String marca, String modelo, int ano, double preco) {
        this.marca = marca;
        this.modelo = modelo;
        setAno(ano);
        this.preco = preco;
        totalCarros++;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAno() { return ano; }
    public void setAno(int ano) {
        if (ano >= ANO_PRIMEIRO_CARRO && ano <= 2026) {
            this.ano = ano;
        } else {
            System.out.println("Ano inválido: " + ano + ". Deve estar entre 1886 e 2026.");
        }
    }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public static void imprimirTotal() {
        System.out.println("Total de carros instanciados: " + totalCarros);
    }

    public void exibir() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Preço: R$ " + preco);
    }

    public int idadeDoCarro() {
        return 2026 - ano;
    }
}
