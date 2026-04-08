package org.example.exercicios;

public class Cliente {
    private String nome;
    private String cpf;
    private String telefone;

    // Construtor 1: sem argumentos
    public Cliente() {
        this.nome = "Sem nome";
        this.cpf = "000.000.000-00";
        this.telefone = "Não informado";
    }

    // Construtor 2: apenas nome e CPF
    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = "Não informado";
    }

    // Construtor 3: nome, CPF e telefone
    public Cliente(String nome, String cpf, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }

    public void exibir() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Telefone: " + telefone);
    }
}
