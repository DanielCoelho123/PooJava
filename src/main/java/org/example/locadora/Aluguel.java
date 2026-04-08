package org.example.locadora;

public class Aluguel {
    private String nomeCliente;
    private Filme filme;
    private int dias;
    private static int totalAlugueis = 0;
    private int numeroAluguel;

    public Aluguel(String nomeCliente, Filme filme, int dias) {
        this.nomeCliente = nomeCliente;
        this.filme = filme;
        this.dias = dias;
        totalAlugueis++;
        this.numeroAluguel = totalAlugueis;
        filme.setDisponivel(false);
    }

    public double calcularTotal() {
        return filme.getPrecoDiaria() * dias;
    }

    public void devolver() {
        filme.setDisponivel(true);
        System.out.println("Filme '" + filme.getTitulo() + "' devolvido. Total pago: R$ " + calcularTotal());
    }

    public void exibir() {
        System.out.printf("Aluguel #%d | Cliente: %s | Filme: %s | Dias: %d | Total: R$ %.2f%n",
                numeroAluguel, nomeCliente, filme.getTitulo(), dias, calcularTotal());
    }

    public static int getTotalAlugueis() { return totalAlugueis; }
}
