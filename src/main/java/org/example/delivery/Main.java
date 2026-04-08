package org.example.delivery;

public class Main {
    public static void main(String[] args) {
        Pedido p1 = new Pedido("Amanda Oliveira", "Rua das Flores, 123");
        p1.adicionarItem(new Produto("Pizza Calabresa", 45.00, 1));
        p1.adicionarItem(new Produto("Refrigerante 2L", 10.00, 2));

        Pedido p2 = new Pedido("Roberto Mendes", "Av. Brasil, 456");
        p2.adicionarItem(new Produto("Hamburguer Duplo", 32.00, 2));
        p2.adicionarItem(new Produto("Fritas Grande", 15.00, 1));
        p2.adicionarItem(new Produto("Suco Natural", 8.00, 2));

        p1.exibir();
        System.out.println();
        p2.exibir();

        System.out.println("\n=== Atualizando status do pedido #1 ===");
        p1.avancarStatus();
        p1.avancarStatus();
        p1.avancarStatus();

        System.out.println("\nTotal de pedidos realizados: " + Pedido.getTotalPedidos());
    }
}
