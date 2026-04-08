package org.example.delivery;

import java.util.ArrayList;

public class Pedido {
    private String nomeCliente;
    private String endereco;
    private String status; // RECEBIDO, PREPARANDO, SAIU_ENTREGA, ENTREGUE
    private ArrayList<Produto> itens = new ArrayList<>();
    private static final double TAXA_ENTREGA = 5.00;
    private static int totalPedidos = 0;
    private int numeroPedido;

    public Pedido(String nomeCliente, String endereco) {
        this.nomeCliente = nomeCliente;
        this.endereco = endereco;
        this.status = "RECEBIDO";
        totalPedidos++;
        this.numeroPedido = totalPedidos;
    }

    public void adicionarItem(Produto produto) {
        itens.add(produto);
    }

    public void avancarStatus() {
        status = switch (status) {
            case "RECEBIDO" -> "PREPARANDO";
            case "PREPARANDO" -> "SAIU_ENTREGA";
            case "SAIU_ENTREGA" -> "ENTREGUE";
            default -> status;
        };
        System.out.println("Pedido #" + numeroPedido + " agora está: " + status);
    }

    public double calcularTotal() {
        double subtotal = 0;
        for (Produto p : itens) subtotal += p.subtotal();
        return subtotal + TAXA_ENTREGA;
    }

    public void exibir() {
        System.out.println("=== Pedido #" + numeroPedido + " — " + nomeCliente + " ===");
        System.out.println("Endereço: " + endereco);
        System.out.println("Status: " + status);
        System.out.println("Itens:");
        for (Produto p : itens) p.exibir();
        System.out.printf("Taxa de entrega: R$ %.2f%n", TAXA_ENTREGA);
        System.out.printf("TOTAL: R$ %.2f%n", calcularTotal());
    }

    public static int getTotalPedidos() { return totalPedidos; }
}
