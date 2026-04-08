package org.example.locadora;

public class Filme {
    private String titulo;
    private String genero;
    private double precoDiaria;
    private boolean disponivel;

    public Filme(String titulo, String genero, double precoDiaria) {
        this.titulo = titulo;
        this.genero = genero;
        this.precoDiaria = precoDiaria;
        this.disponivel = true;
    }

    public String getTitulo() { return titulo; }
    public double getPrecoDiaria() { return precoDiaria; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public void exibir() {
        System.out.printf("Título: %s | Gênero: %s | Diária: R$ %.2f | %s%n",
                titulo, genero, precoDiaria, disponivel ? "DISPONÍVEL" : "ALUGADO");
    }
}
