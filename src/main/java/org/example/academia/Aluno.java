package org.example.academia;

public class Aluno {
    private String nome;
    private String cpf;
    private String plano; // MENSAL, TRIMESTRAL, ANUAL
    private boolean ativo;
    private static int totalAlunos = 0;

    public Aluno(String nome, String cpf, String plano) {
        this.nome = nome;
        this.cpf = cpf;
        this.plano = plano.toUpperCase();
        this.ativo = true;
        totalAlunos++;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public boolean isAtivo() { return ativo; }
    public void desativar() { this.ativo = false; }

    public double mensalidade() {
        return switch (plano) {
            case "TRIMESTRAL" -> 89.90;
            case "ANUAL" -> 69.90;
            default -> 119.90; // MENSAL
        };
    }

    public void exibir() {
        System.out.printf("Nome: %s | CPF: %s | Plano: %s | Mensalidade: R$ %.2f | Status: %s%n",
                nome, cpf, plano, mensalidade(), ativo ? "ATIVO" : "INATIVO");
    }

    public static int getTotalAlunos() { return totalAlunos; }
}
