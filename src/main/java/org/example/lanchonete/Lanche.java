package org.example.lanchonete;

public class Lanche {
    private String nome;
    private double preco;
    private int quantidade;

    public Lanche(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }

    public double subtotal() {
        return preco * quantidade;
    }

    public void exibir() {
        System.out.printf("%s x%d — R$ %.2f cada | Subtotal: R$ %.2f%n",
                nome, quantidade, preco, subtotal());
    }
}
