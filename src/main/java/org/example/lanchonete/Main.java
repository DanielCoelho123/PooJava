package org.example.lanchonete;

public class Main {
    public static void main(String[] args) {
        Pedido p1 = new Pedido("Carlos");
        p1.adicionarItem(new Lanche("X-Burguer", 18.50, 2));
        p1.adicionarItem(new Lanche("Suco de Laranja", 7.00, 1));
        p1.adicionarItem(new Lanche("Batata Frita", 12.00, 1));

        Pedido p2 = new Pedido("Fernanda");
        p2.adicionarItem(new Lanche("Hot Dog", 14.00, 3));
        p2.adicionarItem(new Lanche("Refrigerante", 6.00, 2));

        p1.exibirPedido();
        System.out.println();
        p2.exibirPedido();

        System.out.println("\nTotal de pedidos realizados: " + Pedido.getTotalPedidos());
    }
}
