package org.example.exercicios;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Carro> carros = new ArrayList<>();
    static ArrayList<Cliente> clientes = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Cadastrar carro");
            System.out.println("2 - Listar carros");
            System.out.println("3 - Cadastrar cliente");
            System.out.println("4 - Listar clientes");
            System.out.println("5 - Aplicar desconto em carro");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrarCarro();
                case 2 -> listarCarros();
                case 3 -> cadastrarCliente();
                case 4 -> listarClientes();
                case 5 -> aplicarDesconto();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        Carro.imprimirTotal();
    }

    static void cadastrarCarro() {
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();
        System.out.print("Ano: ");
        int ano = scanner.nextInt();
        System.out.print("Preço: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();
        carros.add(new Carro(marca, modelo, ano, preco));
        System.out.println("Carro cadastrado!");
    }

    static void listarCarros() {
        if (carros.isEmpty()) {
            System.out.println("Nenhum carro cadastrado.");
            return;
        }
        for (int i = 0; i < carros.size(); i++) {
            System.out.println("\n[" + i + "]");
            carros.get(i).exibir();
            System.out.println("Idade: " + carros.get(i).idadeDoCarro() + " anos");
        }
    }

    static void cadastrarCliente() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        clientes.add(new Cliente(nome, cpf, telefone));
        System.out.println("Cliente cadastrado!");
    }

    static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (Cliente cl : clientes) {
            System.out.println("---");
            cl.exibir();
        }
    }

    static void aplicarDesconto() {
        listarCarros();
        if (carros.isEmpty()) return;
        System.out.print("Índice do carro: ");
        int idx = scanner.nextInt();
        System.out.print("Desconto (%): ");
        double desconto = scanner.nextDouble();
        scanner.nextLine();
        if (idx >= 0 && idx < carros.size()) {
            Carro c = carros.get(idx);
            double novoPreco = c.getPreco() * (1 - desconto / 100);
            c.setPreco(novoPreco);
            System.out.printf("Novo preço: R$ %.2f%n", novoPreco);
        } else {
            System.out.println("Índice inválido.");
        }
    }
}
