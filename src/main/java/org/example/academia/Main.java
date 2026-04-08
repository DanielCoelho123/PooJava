package org.example.academia;

public class Main {
    public static void main(String[] args) {
        Academia academia = new Academia("FitLife");

        academia.matricular(new Aluno("Marcos Souza", "111.222.333-44", "MENSAL"));
        academia.matricular(new Aluno("Julia Ramos", "555.666.777-88", "TRIMESTRAL"));
        academia.matricular(new Aluno("Pedro Costa", "999.000.111-22", "ANUAL"));

        academia.listarAtivos();

        academia.cancelarMatricula("555.666.777-88");

        academia.listarAtivos();

        System.out.printf("%nReceita mensal estimada: R$ %.2f%n", academia.receitaMensal());
        System.out.println("Total de alunos cadastrados: " + Aluno.getTotalAlunos());
    }
}
