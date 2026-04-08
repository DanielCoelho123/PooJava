package org.example.lanchonete;

import java.util.ArrayList;

public class Pedido {
    private String nomeCliente;
    private ArrayList<Lanche> itens = new ArrayList<>();
    private static int totalPedidos = 0;
    private int numeroPedido;

    public Pedido(String nomeCliente) {
        this.nomeCliente = nomeCliente;
        totalPedidos++;
        this.numeroPedido = totalPedidos;
    }

    public void adicionarItem(Lanche lanche) {
        itens.add(lanche);
    }

    public double calcularTotal() {
        double total = 0;
        for (Lanche l : itens) {
            total += l.subtotal();
        }
        return total;
    }

    public void exibirPedido() {
        System.out.println("=== Pedido #" + numeroPedido + " — " + nomeCliente + " ===");
        for (Lanche l : itens) {
            l.exibir();
        }
        System.out.printf("TOTAL: R$ %.2f%n", calcularTotal());
    }

    public static int getTotalPedidos() { return totalPedidos; }
}
