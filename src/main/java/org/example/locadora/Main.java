package org.example.locadora;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Filme> catalogo = new ArrayList<>();
        catalogo.add(new Filme("Interestelar", "Ficção Científica", 8.00));
        catalogo.add(new Filme("O Poderoso Chefão", "Drama", 6.00));
        catalogo.add(new Filme("Velocidade Furiosa", "Ação", 5.00));

        System.out.println("=== Catálogo ===");
        for (Filme f : catalogo) f.exibir();

        Aluguel a1 = new Aluguel("Lucas", catalogo.get(0), 3);
        Aluguel a2 = new Aluguel("Carla", catalogo.get(2), 1);

        System.out.println("\n=== Aluguéis Ativos ===");
        a1.exibir();
        a2.exibir();

        System.out.println("\n=== Catálogo Atualizado ===");
        for (Filme f : catalogo) f.exibir();

        System.out.println("\n=== Devoluções ===");
        a1.devolver();

        System.out.println("\nTotal de aluguéis realizados: " + Aluguel.getTotalAlugueis());
    }
}
