package org.example.academia;

import java.util.ArrayList;

public class Academia {
    private String nome;
    private ArrayList<Aluno> alunos = new ArrayList<>();

    public Academia(String nome) {
        this.nome = nome;
    }

    public void matricular(Aluno aluno) {
        alunos.add(aluno);
        System.out.println("Aluno matriculado: " + aluno.getNome());
    }

    public void cancelarMatricula(String cpf) {
        for (Aluno a : alunos) {
            if (a.getCpf().equals(cpf)) {
                a.desativar();
                System.out.println("Matrícula cancelada: " + a.getNome());
                return;
            }
        }
        System.out.println("Aluno não encontrado: " + cpf);
    }

    public void listarAtivos() {
        System.out.println("\n=== Alunos Ativos — " + nome + " ===");
        for (Aluno a : alunos) {
            if (a.isAtivo()) a.exibir();
        }
    }

    public double receitaMensal() {
        double total = 0;
        for (Aluno a : alunos) {
            if (a.isAtivo()) total += a.mensalidade();
        }
        return total;
    }
}
